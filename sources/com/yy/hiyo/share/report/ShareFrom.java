package com.yy.hiyo.share.report;

/* JADX INFO: loaded from: classes9.dex */
public final enum ShareFrom extends Enum<ShareFrom> {
    private static final /* synthetic */ ShareFrom[] $VALUES = null;
    public static final ShareFrom FROM_APP = null;
    public static final ShareFrom FROM_H5 = null;
    private final int value;

    private static final /* synthetic */ ShareFrom[] $values() {
        return new ShareFrom[]{FROM_APP, FROM_H5};
    }

    static {
        FROM_APP = new ShareFrom("FROM_APP", 0, 1);
        FROM_H5 = new ShareFrom("FROM_H5", 1, 2);
        $VALUES = $values();
    }

    private ShareFrom(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShareFrom valueOf(String r1) {
        return (ShareFrom) Enum.valueOf(ShareFrom.class, r1);
    }

    public static ShareFrom[] values() {
        return (ShareFrom[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
