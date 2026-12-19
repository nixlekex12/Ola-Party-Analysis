package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPushStatDBBeanCursor extends Cursor<ChannelPushStatDBBean> {
    private static final ChannelPushStatDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<ChannelPushStatDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ChannelPushStatDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ChannelPushStatDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = ChannelPushStatDBBean_.__ID_GETTER;
        l = ChannelPushStatDBBean_.itemId.id;
        m = ChannelPushStatDBBean_.cid.id;
        n = ChannelPushStatDBBean_.date.id;
        o = ChannelPushStatDBBean_.recCount.id;
        p = ChannelPushStatDBBean_.clickCount.id;
    }

    public ChannelPushStatDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ChannelPushStatDBBean_.__INSTANCE, r10);
    }

    public long B(ChannelPushStatDBBean r35) {
        String r7 = r35.itemId;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        String r9 = r35.cid;
        if (r9 == null) goto L9;
        int r8 = m;
    L10:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, 0, null, 0, null, n, r35.date, o, r35.recCount, p, r35.clickCount, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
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
    public /* bridge */ /* synthetic */ long h(ChannelPushStatDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ChannelPushStatDBBean r3) {
        return B(r3);
    }

    public long w(ChannelPushStatDBBean r3) {
        return k.b(r3);
    }
}
