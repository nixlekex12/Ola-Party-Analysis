package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BoxTestInfoDBBeanCursor extends Cursor<BoxTestInfoDBBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final BoxTestInfoDBBean_.a k = null;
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
    static final class a implements io.objectbox.internal.b<BoxTestInfoDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BoxTestInfoDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BoxTestInfoDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BoxTestInfoDBBean_.__ID_GETTER;
        l = BoxTestInfoDBBean_.uid.id;
        m = BoxTestInfoDBBean_.avatar.id;
        n = BoxTestInfoDBBean_.weight.id;
        o = BoxTestInfoDBBean_.height.id;
        p = BoxTestInfoDBBean_.country.id;
        q = BoxTestInfoDBBean_.province.id;
        r = BoxTestInfoDBBean_.city.id;
        s = BoxTestInfoDBBean_.zodiac.id;
        t = BoxTestInfoDBBean_.birthday.id;
        u = BoxTestInfoDBBean_.nick.id;
        v = BoxTestInfoDBBean_.sex.id;
        w = BoxTestInfoDBBean_.sign.id;
        x = BoxTestInfoDBBean_.mSexMutable.id;
        y = BoxTestInfoDBBean_.mBindAccount.id;
        z = BoxTestInfoDBBean_.mAccountType.id;
        A = BoxTestInfoDBBean_.relationship.id;
        B = BoxTestInfoDBBean_.mLastLoginLocation.id;
        C = BoxTestInfoDBBean_.extend.id;
        D = BoxTestInfoDBBean_.extendMap.id;
    }

    public BoxTestInfoDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BoxTestInfoDBBean_.__INSTANCE, r10);
    }

    public long B(BoxTestInfoDBBean r42) {
        String r8 = r42.avatar;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        String r10 = r42.country;
        if (r10 == null) goto L9;
        int r9 = p;
    L10:
        String r12 = r42.province;
        if (r12 == null) goto L13;
        int r11 = q;
    L14:
        String r14 = r42.city;
        if (r14 == null) goto L17;
        int r13 = r;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r42.birthday;
        if (r2 == null) goto L21;
        int r21 = t;
    L22:
        String r3 = r42.nick;
        if (r3 == null) goto L25;
        int r23 = u;
    L26:
        String r4 = r42.sign;
        if (r4 == null) goto L29;
        int r25 = w;
    L30:
        String r5 = r42.mBindAccount;
        if (r5 == null) goto L33;
        int r27 = y;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r42.mAccountType;
        if (r6 == null) goto L37;
        int r33 = z;
    L38:
        String r15 = r42.mLastLoginLocation;
        if (r15 == null) goto L41;
        int r35 = B;
    L42:
        String r16 = r42.extend;
        if (r16 == null) goto L45;
        int r37 = C;
    L46:
        String r17 = r42.extendMap;
        if (r17 == null) goto L49;
        int r39 = D;
    L50:
        Cursor.collect400000(this.b, 0, 0, r33, r6, r35, r15, r37, r16, r39, r17);
        Cursor.collect004000(this.b, 0, 0, l, r42.uid, s, r42.zodiac, n, r42.weight, o, r42.height);
        long r18 = Cursor.collect004000(this.b, r42.id, 2, v, r42.sex, x, r42.mSexMutable, A, r42.relationship, 0, 0);
        r42.id = r18;
        return r18;
    L49:
        r39 = 0;
        goto L50
    L45:
        r37 = 0;
        goto L46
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
    public /* bridge */ /* synthetic */ long h(BoxTestInfoDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BoxTestInfoDBBean r3) {
        return B(r3);
    }

    public long w(BoxTestInfoDBBean r3) {
        return k.b(r3);
    }
}
