package com.squareup.picasso;

/* JADX INFO: loaded from: classes4.dex */
public final enum MemoryPolicy extends Enum<MemoryPolicy> {
    private static final /* synthetic */ MemoryPolicy[] $VALUES = null;
    public static final MemoryPolicy NO_CACHE = null;
    public static final MemoryPolicy NO_STORE = null;
    final int index;

    static {
        MemoryPolicy r0 = new MemoryPolicy("NO_CACHE", 0, 1);
        NO_CACHE = r0;
        MemoryPolicy r1 = new MemoryPolicy("NO_STORE", 1, 2);
        NO_STORE = r1;
        $VALUES = new MemoryPolicy[]{r0, r1};
    }

    private MemoryPolicy(String r1, int r2, int r3) {
        super(r1, r2);
        this.index = r3;
    }

    static boolean shouldReadFromMemoryCache(int r1) {
        if ((r1 & NO_CACHE.index) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean shouldWriteToMemoryCache(int r1) {
        if ((r1 & NO_STORE.index) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static MemoryPolicy valueOf(String r1) {
        return (MemoryPolicy) Enum.valueOf(MemoryPolicy.class, r1);
    }

    public static MemoryPolicy[] values() {
        return (MemoryPolicy[]) $VALUES.clone();
    }
}
