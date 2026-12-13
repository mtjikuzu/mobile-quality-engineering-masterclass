"""Bounded teaching model, not a native mobile test."""
import sys
checks={"unit":True,"Android smoke":True,"iOS smoke":sys.argv[1]=="pass"}
for name,ok in checks.items(): print(name,"PASS" if ok else "FAIL")
print("gate:","PASS" if all(checks.values()) else "BLOCK")
sys.exit(0 if all(checks.values()) else 1)
