package com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter;

/* JADX INFO: loaded from: classes6.dex */
public final enum SexOption extends Enum<SexOption> {
    private static final /* synthetic */ SexOption[] $VALUES = null;
    public static final SexOption ALL = null;
    public static final SexOption FEMALE = null;
    public static final SexOption MALE = null;
    private final int sex;

    private static final /* synthetic */ SexOption[] $values() {
        return new SexOption[]{ALL, FEMALE, MALE};
    }

    static {
        ALL = new SexOption("ALL", 0, -1);
        FEMALE = new SexOption("FEMALE", 1, 0);
        MALE = new SexOption("MALE", 2, 1);
        $VALUES = $values();
    }

    private SexOption(String r1, int r2, int r3) {
        super(r1, r2);
        this.sex = r3;
    }

    public static SexOption valueOf(String r1) {
        return (SexOption) Enum.valueOf(SexOption.class, r1);
    }

    public static SexOption[] values() {
        return (SexOption[]) $VALUES.clone();
    }

    public final int getSex() {
        return this.sex;
    }
}
