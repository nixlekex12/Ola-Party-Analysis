package com.yy.mobile.framework.revenuesdk.payapi;

/* JADX INFO: loaded from: classes10.dex */
public final enum PayType extends Enum<PayType> {
    private static final /* synthetic */ PayType[] $VALUES = null;
    public static final PayType GOOGLE_PLAY = null;
    public static final PayType PAYTM_PAY = null;
    final String channel;
    final String method;

    static {
        PayType r0 = new PayType("GOOGLE_PLAY", 0, "Google", "Balance");
        GOOGLE_PLAY = r0;
        PayType r1 = new PayType("PAYTM_PAY", 1, "Dokypay", "Gate");
        PAYTM_PAY = r1;
        $VALUES = new PayType[]{r0, r1};
    }

    private PayType(String r1, int r2, String r3, String r4) {
        super(r1, r2);
        this.channel = r3;
        this.method = r4;
    }

    public static PayType valueOf(String r1) {
        return (PayType) Enum.valueOf(PayType.class, r1);
    }

    public static PayType[] values() {
        return (PayType[]) $VALUES.clone();
    }

    public String getChannel() {
        return this.channel;
    }

    public String getMethod() {
        return this.method;
    }
}
