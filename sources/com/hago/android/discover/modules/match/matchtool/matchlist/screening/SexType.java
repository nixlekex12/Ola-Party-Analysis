package com.hago.android.discover.modules.match.matchtool.matchlist.screening;

/* JADX INFO: loaded from: classes3.dex */
public final enum SexType extends Enum<SexType> {
    private static final /* synthetic */ SexType[] $VALUES = null;
    public static final SexType BOTH = null;
    public static final SexType FEMALE = null;
    public static final SexType MALE = null;
    private long value;

    private static final /* synthetic */ SexType[] $values() {
        return new SexType[]{FEMALE, MALE, BOTH};
    }

    static {
        FEMALE = new SexType("FEMALE", 0, 0);
        MALE = new SexType("MALE", 1, 1);
        BOTH = new SexType("BOTH", 2, 3);
        $VALUES = $values();
    }

    private SexType(String r1, int r2, long r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SexType valueOf(String r1) {
        return (SexType) Enum.valueOf(SexType.class, r1);
    }

    public static SexType[] values() {
        return (SexType[]) $VALUES.clone();
    }

    public final long getValue() {
        return this.value;
    }

    public final void setValue(long r1) {
        this.value = r1;
    }
}
