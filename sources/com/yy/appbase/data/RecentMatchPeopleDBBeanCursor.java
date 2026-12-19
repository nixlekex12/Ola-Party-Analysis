package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecentMatchPeopleDBBeanCursor extends Cursor<RecentMatchPeopleDBBean> {
    private static final RecentMatchPeopleDBBean_.a k = null;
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

    @Internal
    static final class a implements io.objectbox.internal.b<RecentMatchPeopleDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<RecentMatchPeopleDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new RecentMatchPeopleDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = RecentMatchPeopleDBBean_.__ID_GETTER;
        l = RecentMatchPeopleDBBean_.uid.id;
        m = RecentMatchPeopleDBBean_.avatar.id;
        n = RecentMatchPeopleDBBean_.name.id;
        o = RecentMatchPeopleDBBean_.timestamp.id;
        p = RecentMatchPeopleDBBean_.gameId.id;
        q = RecentMatchPeopleDBBean_.gameIcon.id;
        r = RecentMatchPeopleDBBean_.online.id;
        s = RecentMatchPeopleDBBean_.sex.id;
        t = RecentMatchPeopleDBBean_.extend.id;
        u = RecentMatchPeopleDBBean_.extendTwo.id;
        v = RecentMatchPeopleDBBean_.extendMap.id;
    }

    public RecentMatchPeopleDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, RecentMatchPeopleDBBean_.__INSTANCE, r10);
    }

    public long B(RecentMatchPeopleDBBean r50) {
        String r8 = r50.avatar;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        String r10 = r50.name;
        if (r10 == null) goto L9;
        int r9 = n;
    L10:
        String r12 = r50.gameId;
        if (r12 == null) goto L13;
        int r11 = p;
    L14:
        String r14 = r50.gameIcon;
        if (r14 == null) goto L17;
        int r13 = q;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r22 = r50.a();
        if (r22 == null) goto L21;
        int r21 = t;
    L22:
        String r24 = r50.c();
        if (r24 == null) goto L25;
        int r23 = u;
    L26:
        String r26 = r50.b();
        if (r26 == null) goto L29;
        int r25 = v;
    L30:
        long r2 = Cursor.collect313311(this.b, r50.id, 2, r21, r22, r23, r24, r25, r26, 0, null, l, r50.uid, o, r50.timestamp, s, r50.sex, r, r50.online ? 1 : 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r2;
        return r2;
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
    public /* bridge */ /* synthetic */ long h(RecentMatchPeopleDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(RecentMatchPeopleDBBean r3) {
        return B(r3);
    }

    public long w(RecentMatchPeopleDBBean r3) {
        return k.b(r3);
    }
}
