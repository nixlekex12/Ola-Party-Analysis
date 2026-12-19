package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RechargeDbBeanCursor extends Cursor<RechargeDbBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final int E = 0;
    private static final int F = 0;
    private static final int G = 0;
    private static final RechargeDbBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private static final int w = 0;
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<RechargeDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<RechargeDbBean> a(Transaction r2, long r3, BoxStore r5) {
            return new RechargeDbBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = RechargeDbBean_.__ID_GETTER;
        l = RechargeDbBean_.orderId.id;
        m = RechargeDbBean_.productId.id;
        n = RechargeDbBean_.price.id;
        o = RechargeDbBean_.diamond.id;
        p = RechargeDbBean_.srcCurrencySymbol.id;
        q = RechargeDbBean_.chargeConfigId.id;
        r = RechargeDbBean_.useChannel.id;
        s = RechargeDbBean_.gpOrderId.id;
        t = RechargeDbBean_.purchaseToken.id;
        u = RechargeDbBean_.purchaseData.id;
        v = RechargeDbBean_.purchaseSign.id;
        w = RechargeDbBean_.gameId.id;
        x = RechargeDbBean_.state.id;
        y = RechargeDbBean_.startTime.id;
        z = RechargeDbBean_.retryCount.id;
        A = RechargeDbBean_.productType.id;
        B = RechargeDbBean_.payload.id;
        C = RechargeDbBean_.isCurrencyCodeEnable.id;
        D = RechargeDbBean_.revenueOrderId.id;
        E = RechargeDbBean_.msgIntercept.id;
        F = RechargeDbBean_.currencyType.id;
        G = RechargeDbBean_.platformPayType.id;
    }

    public RechargeDbBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, RechargeDbBean_.__INSTANCE, r10);
    }

    public long B(RechargeDbBean r93) {
        String r8 = r93.orderId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r93.productId;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r93.srcCurrencySymbol;
        if (r12 == null) goto L13;
        int r11 = p;
    L14:
        String r14 = r93.gpOrderId;
        if (r14 == null) goto L17;
        int r13 = s;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r93.purchaseToken;
        if (r2 == null) goto L21;
        int r21 = t;
    L22:
        String r3 = r93.purchaseData;
        if (r3 == null) goto L25;
        int r23 = u;
    L26:
        String r4 = r93.purchaseSign;
        if (r4 == null) goto L29;
        int r25 = v;
    L30:
        String r5 = r93.gameId;
        if (r5 == null) goto L33;
        int r27 = w;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r93.payload;
        if (r6 == null) goto L37;
        int r33 = B;
    L38:
        String r15 = r93.platformPayType;
        if (r15 == null) goto L41;
        int r35 = G;
    L42:
        Cursor.collect313311(this.b, 0, 0, r33, r6, r35, r15, 0, null, 0, null, o, r93.diamond, y, r93.startTime, D, r93.revenueOrderId, q, r93.chargeConfigId, r, r93.useChannel, x, r93.state, 0, 0.0f, n, r93.price);
        long r16 = this.b;
        long r17 = r93.id;
        int r72 = z;
        long r18 = r93.retryCount;
        int r75 = A;
        long r19 = r93.productType;
        int r78 = F;
        long r110 = r93.currencyType;
        int r81 = C;
        boolean r111 = r93.isCurrencyCodeEnable;
        long r20 = Cursor.collect313311(r16, r17, 2, 0, null, 0, null, 0, null, 0, null, r72, r18, r75, r19, r78, r110, r81, r111 ? 1 : 0, E, r93.msgIntercept ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r93.id = r20;
        return r20;
    L41:
        r35 = 0;
        goto L42
    L37:
        r33 = 0;
        goto L38
    L33:
        r27 = 0;
        goto L34
    L29:
        r25 = 0;
        goto L30
    L25:
        r23 = 0;
        goto L26
    L21:
        r21 = 0;
        goto L22
    L17:
        r13 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r7 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(RechargeDbBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(RechargeDbBean r3) {
        return B(r3);
    }

    public long w(RechargeDbBean r3) {
        return k.b(r3);
    }
}
