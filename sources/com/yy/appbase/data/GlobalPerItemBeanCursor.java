package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalPerItemBeanCursor extends Cursor<GlobalPerItemBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final int E = 0;
    private static final int F = 0;
    private static final int G = 0;
    private static final GlobalPerItemBean_.a k = null;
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
    static final class a implements io.objectbox.internal.b<GlobalPerItemBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GlobalPerItemBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GlobalPerItemBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = GlobalPerItemBean_.__ID_GETTER;
        l = GlobalPerItemBean_.index.id;
        m = GlobalPerItemBean_.time.id;
        n = GlobalPerItemBean_.perfType.id;
        o = GlobalPerItemBean_.subPT.id;
        p = GlobalPerItemBean_.actT.id;
        q = GlobalPerItemBean_.actI.id;
        r = GlobalPerItemBean_.cTime.id;
        s = GlobalPerItemBean_.result.id;
        t = GlobalPerItemBean_.size.id;
        u = GlobalPerItemBean_.startW.id;
        v = GlobalPerItemBean_.endW.id;
        w = GlobalPerItemBean_.isMT.id;
        x = GlobalPerItemBean_.appRT.id;
        y = GlobalPerItemBean_.foreT.id;
        z = GlobalPerItemBean_.curWST.id;
        A = GlobalPerItemBean_.foreG.id;
        B = GlobalPerItemBean_.firstO.id;
        C = GlobalPerItemBean_.netType.id;
        D = GlobalPerItemBean_.isSUF.id;
        E = GlobalPerItemBean_.eCode.id;
        F = GlobalPerItemBean_.uid.id;
        G = GlobalPerItemBean_.queueSize.id;
    }

    public GlobalPerItemBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GlobalPerItemBean_.__INSTANCE, r10);
    }

    public long B(GlobalPerItemBean r83) {
        String r8 = r83.time;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        String r10 = r83.actI;
        if (r10 == null) goto L9;
        int r9 = q;
    L10:
        String r12 = r83.startW;
        if (r12 == null) goto L13;
        int r11 = u;
    L14:
        String r14 = r83.endW;
        if (r14 == null) goto L17;
        int r13 = v;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r83.eCode;
        if (r2 == null) goto L21;
        int r21 = E;
    L22:
        Cursor.collect313311(this.b, 0, 0, r21, r2, 0, null, 0, null, 0, null, l, r83.index, F, r83.uid, G, r83.queueSize, n, r83.perfType, o, r83.subPT, p, r83.actT, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, r, r83.cTime, s, r83.result, t, r83.size, w, r83.isMT, x, r83.appRT, y, r83.foreT, 0, 0.0f, 0, 0.0d);
        long r3 = Cursor.collect313311(this.b, r83.id, 2, 0, null, 0, null, 0, null, 0, null, z, r83.curWST, A, r83.foreG, B, r83.firstO, C, r83.netType, D, r83.isSUF, 0, 0, 0, 0.0f, 0, 0.0d);
        r83.id = r3;
        return r3;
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
    public /* bridge */ /* synthetic */ long h(GlobalPerItemBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GlobalPerItemBean r3) {
        return B(r3);
    }

    public long w(GlobalPerItemBean r3) {
        return k.b(r3);
    }
}
