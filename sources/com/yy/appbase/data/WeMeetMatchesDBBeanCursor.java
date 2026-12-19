package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class WeMeetMatchesDBBeanCursor extends Cursor<WeMeetMatchesDBBean> {
    private static final WeMeetMatchesDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<WeMeetMatchesDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<WeMeetMatchesDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new WeMeetMatchesDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = WeMeetMatchesDBBean_.__ID_GETTER;
        l = WeMeetMatchesDBBean_.uid.id;
        m = WeMeetMatchesDBBean_.time.id;
        n = WeMeetMatchesDBBean_.avatar.id;
        o = WeMeetMatchesDBBean_.nick.id;
        p = WeMeetMatchesDBBean_.sex.id;
        q = WeMeetMatchesDBBean_.isOnline.id;
        r = WeMeetMatchesDBBean_.isRead.id;
        s = WeMeetMatchesDBBean_.isSendToMsg.id;
    }

    public WeMeetMatchesDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, WeMeetMatchesDBBean_.__INSTANCE, r10);
    }

    public long B(WeMeetMatchesDBBean r39) {
        String r7 = r39.avatar;
        if (r7 == null) goto L5;
        int r6 = n;
    L6:
        String r9 = r39.nick;
        if (r9 == null) goto L9;
        int r8 = o;
    L10:
        long r1 = this.b;
        long r3 = r39.id;
        int r14 = l;
        long r13 = r39.uid;
        int r18 = m;
        long r15 = r39.time;
        int r21 = p;
        long r16 = r39.sex;
        int r25 = q;
        boolean r12 = r39.isOnline;
        int r26 = r;
        boolean r17 = r39.isRead;
        long r2 = Cursor.collect313311(r1, r3, 3, r6, r7, r8, r9, 0, null, 0, null, r14, r13, r18, r15, r21, r16, r25, r12 ? 1 : 0, r26, r17 ? 1 : 0, s, r39.isSendToMsg ? 1 : 0, 0, 0.0f, 0, 0.0d);
        r39.id = r2;
        return r2;
    L9:
        r8 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(WeMeetMatchesDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(WeMeetMatchesDBBean r3) {
        return B(r3);
    }

    public long w(WeMeetMatchesDBBean r3) {
        return k.b(r3);
    }
}
