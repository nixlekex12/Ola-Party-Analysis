package com.google.android.datatransport;

/* JADX INFO: loaded from: classes2.dex */
public final enum Priority extends Enum<Priority> {
    private static final /* synthetic */ Priority[] $VALUES = null;
    public static final Priority DEFAULT = null;
    public static final Priority HIGHEST = null;
    public static final Priority VERY_LOW = null;

    static {
        Priority r0 = new Priority("DEFAULT", 0);
        DEFAULT = r0;
        Priority r1 = new Priority("VERY_LOW", 1);
        VERY_LOW = r1;
        Priority r3 = new Priority("HIGHEST", 2);
        HIGHEST = r3;
        $VALUES = new Priority[]{r0, r1, r3};
    }

    private Priority(String r1, int r2) {
        super(r1, r2);
    }

    public static Priority valueOf(String r1) {
        return (Priority) Enum.valueOf(Priority.class, r1);
    }

    public static Priority[] values() {
        return (Priority[]) $VALUES.clone();
    }
}
