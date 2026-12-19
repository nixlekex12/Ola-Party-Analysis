package com.yy.mediaservice;

/* JADX INFO: loaded from: classes10.dex */
public final enum RtcProviderDef extends Enum<RtcProviderDef> {
    private static final /* synthetic */ RtcProviderDef[] $VALUES = null;
    public static final RtcProviderDef Aestron = null;
    public static final RtcProviderDef Argo = null;
    public static final RtcProviderDef Thunderbolt = null;
    public static final RtcProviderDef Zego = null;

    private static final /* synthetic */ RtcProviderDef[] $values() {
        return new RtcProviderDef[]{Thunderbolt, Argo, Zego, Aestron};
    }

    static {
        Thunderbolt = new RtcProviderDef("Thunderbolt", 0);
        Argo = new RtcProviderDef("Argo", 1);
        Zego = new RtcProviderDef("Zego", 2);
        Aestron = new RtcProviderDef("Aestron", 3);
        $VALUES = $values();
    }

    private RtcProviderDef(String r1, int r2) {
        super(r1, r2);
    }

    public static RtcProviderDef valueOf(String r1) {
        return (RtcProviderDef) Enum.valueOf(RtcProviderDef.class, r1);
    }

    public static RtcProviderDef[] values() {
        return (RtcProviderDef[]) $VALUES.clone();
    }
}
