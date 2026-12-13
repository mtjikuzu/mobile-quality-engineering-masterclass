"""Bounded teaching model, not a native mobile test."""
tasks=[5]*10
workers=[tasks[i::5] for i in range(5)]
print("serial work units:",sum(tasks))
print("worker loads:",[sum(w) for w in workers])
print("ideal critical path units:",max(map(sum,workers)))
