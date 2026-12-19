package com.yy.hiyo.wallet.base.pay;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes9.dex */
public final enum PayPlatform extends Enum<PayPlatform> {
    private static final /* synthetic */ PayPlatform[] $VALUES = null;
    public static final PayPlatform CATAPPULT = null;
    public static final PayPlatform GOOGLE_PLAY = null;
    public static final PayPlatform HUAWEI = null;
    public static final PayPlatform XIAOMI = null;
    final String channel;
    final String method;
    final boolean useGp;

    static {
        PayPlatform r6 = new PayPlatform("GOOGLE_PLAY", 0, "Google", "Balance", true);
        GOOGLE_PLAY = r6;
        PayPlatform r0 = new PayPlatform("CATAPPULT", 1, "Catappult", "Balance", true);
        CATAPPULT = r0;
        PayPlatform r1 = new PayPlatform("HUAWEI", 2, "Huawei", "Balance", false);
        HUAWEI = r1;
        PayPlatform r2 = new PayPlatform("XIAOMI", 3, "Xiaomi", "Balance", false);
        XIAOMI = r2;
        $VALUES = new PayPlatform[]{r6, r0, r1, r2};
    }

    private PayPlatform(String r1, int r2, String r3, String r4, boolean r5) {
        super(r1, r2);
        this.channel = r3;
        this.method = r4;
        this.useGp = r5;
    }

    public static boolean isLocalPayChannel(String r5) {
        PayPlatform[] r0 = values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (p1.m(r5, r0[r3].channel) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean needImMsg(PayPlatform r1) {
        if (r1 == CATAPPULT) goto L5;
        return true;
    L5:
        return false;
    }

    public static PayPlatform valueOf(String r1) {
        return (PayPlatform) Enum.valueOf(PayPlatform.class, r1);
    }

    public static PayPlatform[] values() {
        return (PayPlatform[]) $VALUES.clone();
    }

    public String getChannel() {
        return this.channel;
    }

    public String getMethod() {
        return this.method;
    }

    public boolean isUseGp() {
        return this.useGp;
    }
}
