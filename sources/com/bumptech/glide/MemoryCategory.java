package com.bumptech.glide;

/* JADX INFO: loaded from: classes.dex */
public final enum MemoryCategory extends Enum<MemoryCategory> {
    private static final /* synthetic */ MemoryCategory[] $VALUES = null;
    public static final MemoryCategory HIGH = null;
    public static final MemoryCategory LOW = null;
    public static final MemoryCategory NORMAL = null;
    private final float multiplier;

    static {
        MemoryCategory r0 = new MemoryCategory("LOW", 0, 0.5f);
        LOW = r0;
        MemoryCategory r1 = new MemoryCategory("NORMAL", 1, 1.0f);
        NORMAL = r1;
        MemoryCategory r3 = new MemoryCategory("HIGH", 2, 1.5f);
        HIGH = r3;
        $VALUES = new MemoryCategory[]{r0, r1, r3};
    }

    private MemoryCategory(String r1, int r2, float r3) {
        super(r1, r2);
        this.multiplier = r3;
    }

    public static MemoryCategory valueOf(String r1) {
        return (MemoryCategory) Enum.valueOf(MemoryCategory.class, r1);
    }

    public static MemoryCategory[] values() {
        return (MemoryCategory[]) $VALUES.clone();
    }

    public float getMultiplier() {
        return this.multiplier;
    }
}
