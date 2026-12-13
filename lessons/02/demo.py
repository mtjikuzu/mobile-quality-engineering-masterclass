"""Bounded teaching model, not a native mobile test."""
for width in (320, 400):
    control = 360
    print("viewport", width, "fixed fits", control <= width, "adaptive fits", min(control,width) <= width)
