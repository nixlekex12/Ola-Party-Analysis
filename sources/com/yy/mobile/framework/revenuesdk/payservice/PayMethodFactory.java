package com.yy.mobile.framework.revenuesdk.payservice;

import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.H5PayMethod;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod;

/* JADX INFO: loaded from: classes10.dex */
final enum PayMethodFactory extends Enum<PayMethodFactory> {
    private static final /* synthetic */ PayMethodFactory[] $VALUES = null;
    public static final PayMethodFactory GOOGLE_PLAY = null;
    static final com.yy.mobile.framework.revenuesdk.a enablePaymentFailureRetries = null;
    final String clazz;
    IPayMethod method;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PayType.values().length];
            a = r0;
            r0[PayType.GOOGLE_PLAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PayType.PAYTM_PAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
        PayMethodFactory r0 = new PayMethodFactory("GOOGLE_PLAY", 0, "com.yy.mobile.framework.revenue.gppay.PayMethodImpl");
        GOOGLE_PLAY = r0;
        $VALUES = new PayMethodFactory[]{r0};
        enablePaymentFailureRetries = new com.yy.mobile.framework.revenuesdk.a(false);
    }

    private PayMethodFactory(String r1, int r2, String r3) {
        super(r1, r2);
        this.clazz = r3;
    }

    private IPayMethod getPayMethodImpl() {
        IPayMethod r0 = this.method;
        if (r0 == null) goto L5;
        return r0;
    L5:
        initPayMethod();
        return this.method;
    }

    private void initPayMethod() {
        IPayMethod r0 = (IPayMethod) Class.forName(this.clazz).newInstance();     // Catch: Exception -> L4
        this.method = r0;     // Catch: Exception -> L4
        r0.enablePaymentFailureRetries(enablePaymentFailureRetries.a());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        this.method = new DefaultPayMethod();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("AppPayServiceImpl", "init PayMethod error.clazz = " + this.clazz, e);
    }

    public static IPayMethod valueOf(PayType r1) {
        int r2 = a.a[r1.ordinal()];
        if (r2 == 1) goto L11;
        if (r2 == 2) goto L9;
        return new DefaultPayMethod();
    L9:
        return new H5PayMethod();
    L11:
        return GOOGLE_PLAY.getPayMethodImpl();
    }

    public static PayMethodFactory valueOf(String r1) {
        return (PayMethodFactory) Enum.valueOf(PayMethodFactory.class, r1);
    }

    public static PayMethodFactory[] values() {
        return (PayMethodFactory[]) $VALUES.clone();
    }
}
