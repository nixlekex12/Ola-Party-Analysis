package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FaceDbBeanCursor extends Cursor<FaceDbBean> {
    private static final int A = 0;
    private static final FaceDbBean_.a k = null;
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
    static final class a implements io.objectbox.internal.b<FaceDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<FaceDbBean> a(Transaction r2, long r3, BoxStore r5) {
            return new FaceDbBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = FaceDbBean_.__ID_GETTER;
        l = FaceDbBean_.faceId.id;
        m = FaceDbBean_.name.id;
        n = FaceDbBean_.thumbnail.id;
        o = FaceDbBean_.mSvgaurl.id;
        p = FaceDbBean_.md5.id;
        q = FaceDbBean_.available.id;
        r = FaceDbBean_.type.id;
        s = FaceDbBean_.cases.id;
        t = FaceDbBean_.tabType.id;
        u = FaceDbBean_.tabId.id;
        v = FaceDbBean_.endTime.id;
        w = FaceDbBean_.isOffline.id;
        x = FaceDbBean_.banned.id;
        y = FaceDbBean_.randomResult.id;
        z = FaceDbBean_.cold.id;
        A = FaceDbBean_.settle.id;
    }

    public FaceDbBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, FaceDbBean_.__INSTANCE, r10);
    }

    public long B(FaceDbBean r67) {
        String r8 = r67.faceId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r67.name;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r67.thumbnail;
        if (r12 == null) goto L13;
        int r11 = n;
    L14:
        String r14 = r67.mSvgaurl;
        if (r14 == null) goto L17;
        int r13 = o;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r67.md5;
        if (r2 == null) goto L21;
        int r21 = p;
    L22:
        String r3 = r67.randomResult;
        if (r3 == null) goto L25;
        int r23 = y;
    L26:
        Cursor.collect313311(this.b, 0, 0, r21, r2, r23, r3, 0, null, 0, null, u, r67.tabId, v, r67.endTime, x, r67.banned, r, r67.type, s, r67.cases, t, r67.tabType, 0, 0.0f, 0, 0.0d);
        long r4 = this.b;
        long r5 = r67.id;
        int r54 = q;
        if (r67.available == false) goto L29;
        long r55 = 1;
    L30:
        int r57 = w;
        if (r67.isOffline == false) goto L33;
        long r58 = 1;
    L34:
        int r60 = z;
        if (r67.cold == false) goto L37;
        long r61 = 1;
    L38:
        int r63 = A;
        if (r67.isSettle() == false) goto L41;
        long r64 = 1;
    L42:
        long r6 = Cursor.collect004000(r4, r5, 2, r54, r55, r57, r58, r60, r61, r63, r64);
        r67.id = r6;
        return r6;
    L41:
        r64 = 0;
        goto L42
    L37:
        r61 = 0;
        goto L38
    L33:
        r58 = 0;
        goto L34
    L29:
        r55 = 0;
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
    public /* bridge */ /* synthetic */ long h(FaceDbBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(FaceDbBean r3) {
        return B(r3);
    }

    public long w(FaceDbBean r3) {
        return k.b(r3);
    }
}
