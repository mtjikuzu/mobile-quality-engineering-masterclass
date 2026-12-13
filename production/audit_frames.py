import argparse, json, subprocess, pathlib, math
p=argparse.ArgumentParser(); p.add_argument('video'); p.add_argument('alignment'); p.add_argument('output'); a=p.parse_args()
out=pathlib.Path(a.output); out.mkdir(parents=True,exist_ok=True)
m=json.loads(pathlib.Path(a.alignment).read_text())
probe=json.loads(subprocess.check_output(['ffprobe','-v','error','-show_streams','-show_format','-of','json',a.video],text=True))
(out/'probe.json').write_text(json.dumps(probe,indent=2))
length=float(probe['format']['duration']); assert length>0
samples=[]; previous=0
for s in m['sentences']:
    lo,hi=s['start_s'],s['end_s']; assert isinstance(lo,(int,float)) and isinstance(hi,(int,float)) and previous<=lo<hi<=length
    assert s['words'], 'Actual word-level alignment required'
    wlast=lo
    for word in s['words']:
        assert wlast<=word['start_s']<word['end_s']<=hi; wlast=word['end_s']
    assert lo<=s['trigger_s']<=hi
    previous=hi
    for label,t in [('start',lo),('middle',(lo+hi)/2),('end',hi)]: samples.append((s['id'],label,t))
    for i,t in enumerate(s['reveal_times_s']+[s['trigger_s']]):
        samples.extend([(s['id'],f'reveal{i}_before',t-0.04),(s['id'],f'reveal{i}_after',t+0.04)])
for i,t in enumerate(m['cuts_s']): samples.extend([('cut',f'{i}_before',t-.04),('cut',f'{i}_after',t+.04)])
report=[]
for i,(sid,label,t) in enumerate(samples):
    t=max(0,min(length-.05,t)); target=out/f'{i:04d}.png'
    subprocess.run(['ffmpeg','-v','error','-y','-ss',str(t),'-i',a.video,'-frames:v','1',str(target)],check=True)
    assert target.stat().st_size>0
    report.append({'sentence':sid,'sample':label,'time_s':t,'file':target.name,'verdict':'PENDING_HUMAN_REVIEW'})
(out/'frame_review.json').write_text(json.dumps(report,indent=2))
audio=subprocess.run(['ffmpeg','-hide_banner','-i',a.video,'-af','ebur128=peak=true','-f','null','-'],capture_output=True,text=True,check=True)
(out/'loudness.log').write_text(audio.stderr)
print(f'Extracted {len(report)} frames. Publication remains blocked pending review.')
