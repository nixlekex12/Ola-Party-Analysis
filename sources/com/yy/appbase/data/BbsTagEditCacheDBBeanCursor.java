package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BbsTagEditCacheDBBeanCursor extends Cursor<BbsTagEditCacheDBBean> {
    private static final BbsTagEditCacheDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<BbsTagEditCacheDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BbsTagEditCacheDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BbsTagEditCacheDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BbsTagEditCacheDBBean_.__ID_GETTER;
        l = BbsTagEditCacheDBBean_.tid.id;
        m = BbsTagEditCacheDBBean_.tagName.id;
        n = BbsTagEditCacheDBBean_.tagCover.id;
        o = BbsTagEditCacheDBBean_.tagDesc.id;
    }

    public BbsTagEditCacheDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BbsTagEditCacheDBBean_.__INSTANCE, r10);
    }

    public long B(BbsTagEditCacheDBBean r14) {
        String r6 = r14.tid;
        if (r6 == null) goto L5;
        int r5 = l;
    L6:
        String r8 = r14.tagName;
        if (r8 == null) goto L9;
        int r7 = m;
    L10:
        String r10 = r14.tagCover;
        if (r10 == null) goto L13;
        int r9 = n;
    L14:
        String r12 = r14.tagDesc;
        if (r12 == null) goto L17;
        int r11 = o;
    L18:
        long r0 = Cursor.collect400000(this.b, r14.id, 3, r5, r6, r7, r8, r9, r10, r11, r12);
        r14.id = r0;
        return r0;
    L17:
        r11 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L14
    L9:
        r7 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(BbsTagEditCacheDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BbsTagEditCacheDBBean r3) {
        return B(r3);
    }

    public long w(BbsTagEditCacheDBBean r3) {
        return k.b(r3);
    }
}
