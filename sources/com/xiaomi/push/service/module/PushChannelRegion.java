package com.xiaomi.push.service.module;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final enum PushChannelRegion extends Enum<PushChannelRegion> {
    private static final /* synthetic */ PushChannelRegion[] $VALUES = null;
    public static final PushChannelRegion Europe = null;
    public static final PushChannelRegion Global = null;
    public static final PushChannelRegion India = null;
    public static final PushChannelRegion Russia = null;

    static {
        PushChannelRegion r0 = new PushChannelRegion("Global", 0);
        Global = r0;
        PushChannelRegion r1 = new PushChannelRegion("Europe", 1);
        Europe = r1;
        PushChannelRegion r3 = new PushChannelRegion("Russia", 2);
        Russia = r3;
        PushChannelRegion r5 = new PushChannelRegion("India", 3);
        India = r5;
        $VALUES = new PushChannelRegion[]{r0, r1, r3, r5};
    }

    private PushChannelRegion(String r1, int r2) {
        super(r1, r2);
    }

    public static PushChannelRegion valueOf(String r1) {
        return (PushChannelRegion) Enum.valueOf(PushChannelRegion.class, r1);
    }

    public static PushChannelRegion[] values() {
        return (PushChannelRegion[]) $VALUES.clone();
    }
}
