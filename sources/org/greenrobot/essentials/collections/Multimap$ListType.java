package org.greenrobot.essentials.collections;

/* JADX INFO: loaded from: classes12.dex */
public final enum Multimap$ListType extends Enum<Multimap$ListType> {
    private static final /* synthetic */ Multimap$ListType[] $VALUES = null;
    public static final Multimap$ListType LINKED = null;
    public static final Multimap$ListType REGULAR = null;
    public static final Multimap$ListType THREAD_SAFE = null;

    static {
        Multimap$ListType r0 = new Multimap$ListType("REGULAR", 0);
        REGULAR = r0;
        Multimap$ListType r1 = new Multimap$ListType("THREAD_SAFE", 1);
        THREAD_SAFE = r1;
        Multimap$ListType r3 = new Multimap$ListType("LINKED", 2);
        LINKED = r3;
        $VALUES = new Multimap$ListType[]{r0, r1, r3};
    }

    private Multimap$ListType(String r1, int r2) {
        super(r1, r2);
    }

    public static Multimap$ListType valueOf(String r1) {
        return (Multimap$ListType) Enum.valueOf(Multimap$ListType.class, r1);
    }

    public static Multimap$ListType[] values() {
        return (Multimap$ListType[]) $VALUES.clone();
    }
}
