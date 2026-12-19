package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes.dex */
public final enum EncodeStrategy extends Enum<EncodeStrategy> {
    private static final /* synthetic */ EncodeStrategy[] $VALUES = null;
    public static final EncodeStrategy NONE = null;
    public static final EncodeStrategy SOURCE = null;
    public static final EncodeStrategy TRANSFORMED = null;

    static {
        EncodeStrategy r0 = new EncodeStrategy("SOURCE", 0);
        SOURCE = r0;
        EncodeStrategy r1 = new EncodeStrategy("TRANSFORMED", 1);
        TRANSFORMED = r1;
        EncodeStrategy r3 = new EncodeStrategy("NONE", 2);
        NONE = r3;
        $VALUES = new EncodeStrategy[]{r0, r1, r3};
    }

    private EncodeStrategy(String r1, int r2) {
        super(r1, r2);
    }

    public static EncodeStrategy valueOf(String r1) {
        return (EncodeStrategy) Enum.valueOf(EncodeStrategy.class, r1);
    }

    public static EncodeStrategy[] values() {
        return (EncodeStrategy[]) $VALUES.clone();
    }
}
