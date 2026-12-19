package com.yy.hiyo.gamelist.home.roogamematch.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum SexOption extends Enum<SexOption> {
    private static final /* synthetic */ SexOption[] $VALUES = null;
    public static final SexOption ALL = null;
    public static final SexOption FEMALE = null;
    public static final SexOption MALE = null;

    private static final /* synthetic */ SexOption[] $values() {
        return new SexOption[]{ALL, MALE, FEMALE};
    }

    static {
        ALL = new SexOption("ALL", 0);
        MALE = new SexOption("MALE", 1);
        FEMALE = new SexOption("FEMALE", 2);
        $VALUES = $values();
    }

    private SexOption(String r1, int r2) {
        super(r1, r2);
    }

    public static SexOption valueOf(String r1) {
        return (SexOption) Enum.valueOf(SexOption.class, r1);
    }

    public static SexOption[] values() {
        return (SexOption[]) $VALUES.clone();
    }
}
