package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class EffectItemDBBeanCursor extends Cursor<EffectItemDBBean> {
    private static final EffectItemDBBean_.a k = null;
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

    @Internal
    static final class a implements io.objectbox.internal.b<EffectItemDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<EffectItemDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new EffectItemDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = EffectItemDBBean_.__ID_GETTER;
        l = EffectItemDBBean_.index.id;
        m = EffectItemDBBean_.id.id;
        n = EffectItemDBBean_.operationType.id;
        o = EffectItemDBBean_.extend.id;
        p = EffectItemDBBean_.name.id;
        q = EffectItemDBBean_.md5.id;
        r = EffectItemDBBean_.thumb.id;
        s = EffectItemDBBean_.tip.id;
        t = EffectItemDBBean_.url.id;
        u = EffectItemDBBean_.dynamicThumb.id;
        v = EffectItemDBBean_.expandJson.id;
        w = EffectItemDBBean_.isDefault.id;
    }

    public EffectItemDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, EffectItemDBBean_.__INSTANCE, r10);
    }

    public long B(EffectItemDBBean r62) {
        String r8 = r62.operationType;
        if (r8 == null) goto L5;
        int r7 = n;
    L6:
        String r10 = r62.extend;
        if (r10 == null) goto L9;
        int r9 = o;
    L10:
        String r12 = r62.name;
        if (r12 == null) goto L13;
        int r11 = p;
    L14:
        String r14 = r62.md5;
        if (r14 == null) goto L17;
        int r13 = q;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r62.thumb;
        if (r2 == null) goto L21;
        int r21 = r;
    L22:
        String r3 = r62.tip;
        if (r3 == null) goto L25;
        int r23 = s;
    L26:
        String r4 = r62.url;
        if (r4 == null) goto L29;
        int r25 = t;
    L30:
        String r5 = r62.dynamicThumb;
        if (r5 == null) goto L33;
        int r27 = u;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r62.expandJson;
        if (r6 == null) goto L37;
        int r33 = v;
    L38:
        long r15 = this.b;
        long r16 = r62.entityId;
        int r41 = l;
        long r17 = r62.index;
        int r44 = m;
        long r18 = r62.id;
        int r47 = w;
        if (r62.isDefault == false) goto L41;
        long r19 = 1;
    L42:
        long r20 = Cursor.collect313311(r15, r16, 2, r33, r6, 0, null, 0, null, 0, null, r41, r17, r44, r18, r47, r19, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r62.entityId = r20;
        return r20;
    L41:
        r19 = 0;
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
    public /* bridge */ /* synthetic */ long h(EffectItemDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(EffectItemDBBean r3) {
        return B(r3);
    }

    public long w(EffectItemDBBean r3) {
        return k.b(r3);
    }
}
