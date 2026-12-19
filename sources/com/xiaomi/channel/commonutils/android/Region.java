package com.xiaomi.channel.commonutils.android;

/* JADX INFO: loaded from: classes4.dex */
public final enum Region extends Enum<Region> {
    private static final /* synthetic */ Region[] $VALUES = null;
    public static final Region Europe = null;
    public static final Region Global = null;
    public static final Region India = null;
    public static final Region Russia = null;

    static {
        Region r0 = new Region("Global", 0);
        Global = r0;
        Region r1 = new Region("Europe", 1);
        Europe = r1;
        Region r3 = new Region("Russia", 2);
        Russia = r3;
        Region r5 = new Region("India", 3);
        India = r5;
        $VALUES = new Region[]{r0, r1, r3, r5};
    }

    private Region(String r1, int r2) {
        super(r1, r2);
    }

    public static Region valueOf(String r1) {
        return (Region) Enum.valueOf(Region.class, r1);
    }

    public static Region[] values() {
        return (Region[]) $VALUES.clone();
    }
}
