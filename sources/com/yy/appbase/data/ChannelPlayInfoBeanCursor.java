package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPlayInfoBeanCursor extends Cursor<ChannelPlayInfoBean> {
    private static final ChannelPlayInfoBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<ChannelPlayInfoBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ChannelPlayInfoBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ChannelPlayInfoBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = ChannelPlayInfoBean_.__ID_GETTER;
        l = ChannelPlayInfoBean_.startTs.id;
        m = ChannelPlayInfoBean_.startOfDay.id;
        n = ChannelPlayInfoBean_.endTs.id;
        o = ChannelPlayInfoBean_.cid.id;
        p = ChannelPlayInfoBean_.mode.id;
        q = ChannelPlayInfoBean_.extJson.id;
        r = ChannelPlayInfoBean_.enterCode.id;
    }

    public ChannelPlayInfoBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ChannelPlayInfoBean_.__INSTANCE, r10);
    }

    public long B(ChannelPlayInfoBean r35) {
        String r7 = r35.cid;
        if (r7 == null) goto L5;
        int r6 = o;
    L6:
        String r9 = r35.extJson;
        if (r9 == null) goto L9;
        int r8 = q;
    L10:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, 0, null, 0, null, l, r35.startTs, m, r35.startOfDay, n, r35.endTs, p, r35.mode, r, r35.enterCode, 0, 0, 0, 0.0f, 0, 0.0d);
        r35.id = r1;
        return r1;
    L9:
        r8 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(ChannelPlayInfoBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ChannelPlayInfoBean r3) {
        return B(r3);
    }

    public long w(ChannelPlayInfoBean r3) {
        return k.b(r3);
    }
}
