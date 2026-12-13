"""Bounded teaching model, not a native mobile test."""
devices=["A","B","C","D","E"]
slots=2
for i in range(0,len(devices),slots): print("batch",i//slots+1,devices[i:i+slots])
print("batches:",(len(devices)+slots-1)//slots)
