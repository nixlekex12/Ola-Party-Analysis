package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class EffectMaskDBBeanCursor extends Cursor<EffectMaskDBBean> {
    private static final EffectMaskDBBean_.a k = null;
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

    @Internal
    static final class a implements io.objectbox.internal.b<EffectMaskDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<EffectMaskDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new EffectMaskDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = EffectMaskDBBean_.__ID_GETTER;
        l = EffectMaskDBBean_.index.id;
        m = EffectMaskDBBean_.id.id;
        n = EffectMaskDBBean_.operationType.id;
        o = EffectMaskDBBean_.name.id;
        p = EffectMaskDBBean_.md5.id;
        q = EffectMaskDBBean_.thumb.id;
        r = EffectMaskDBBean_.tip.id;
        s = EffectMaskDBBean_.url.id;
        t = EffectMaskDBBean_.resourceType.id;
        u = EffectMaskDBBean_.recommendPic.id;
        v = EffectMaskDBBean_.expandJson.id;
        w = EffectMaskDBBean_.expireTime.id;
        x = EffectMaskDBBean_.privilege.id;
    }

    public EffectMaskDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, EffectMaskDBBean_.__INSTANCE, r10);
    }

    public long B(EffectMaskDBBean r62) {
        String r8 = r62.operationType;
        if (r8 == null) goto L5;
        int r7 = n;
    L6:
        String r10 = r62.name;
        if (r10 == null) goto L9;
        int r9 = o;
    L10:
        String r12 = r62.md5;
        if (r12 == null) goto L13;
        int r11 = p;
    L14:
        String r14 = r62.thumb;
        if (r14 == null) goto L17;
        int r13 = q;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r62.tip;
        if (r2 == null) goto L21;
        int r21 = r;
    L22:
        String r3 = r62.url;
        if (r3 == null) goto L25;
        int r23 = s;
    L26:
        String r4 = r62.resourceType;
        if (r4 == null) goto L29;
        int r25 = t;
    L30:
        String r5 = r62.recommendPic;
        if (r5 == null) goto L33;
        int r27 = u;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r62.expandJson;
        if (r6 == null) goto L37;
        int r33 = v;
    L38:
        long r15 = Cursor.collect313311(this.b, r62.entityId, 2, r33, r6, 0, null, 0, null, 0, null, l, r62.index, w, r62.expireTime, m, r62.id, x, r62.privilege, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r62.entityId = r15;
        return r15;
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
    public /* bridge */ /* synthetic */ long h(EffectMaskDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(EffectMaskDBBean r3) {
        return B(r3);
    }

    public long w(EffectMaskDBBean r3) {
        return k.b(r3);
    }
}
