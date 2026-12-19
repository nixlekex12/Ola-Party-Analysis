package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class SubAccountDBBeanCursor extends Cursor<SubAccountDBBean> {
    private static final SubAccountDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<SubAccountDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<SubAccountDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new SubAccountDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = SubAccountDBBean_.__ID_GETTER;
        l = SubAccountDBBean_.subAccountId.id;
        m = SubAccountDBBean_.subAccountType.id;
        n = SubAccountDBBean_.ownerId.id;
        o = SubAccountDBBean_.name.id;
        p = SubAccountDBBean_.bulletin.id;
        q = SubAccountDBBean_.iconUrl.id;
        r = SubAccountDBBean_.createdTime.id;
        s = SubAccountDBBean_.status.id;
    }

    public SubAccountDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, SubAccountDBBean_.__INSTANCE, r10);
    }

    public long B(SubAccountDBBean r50) {
        String r8 = r50.subAccountId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r50.ownerId;
        if (r10 == null) goto L9;
        int r9 = n;
    L10:
        String r12 = r50.name;
        if (r12 == null) goto L13;
        int r11 = o;
    L14:
        String r14 = r50.bulletin;
        if (r14 == null) goto L17;
        int r13 = p;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r50.iconUrl;
        if (r2 == null) goto L21;
        int r21 = q;
    L22:
        long r3 = Cursor.collect313311(this.b, r50.id, 2, r21, r2, 0, null, 0, null, 0, null, r, r50.createdTime, m, r50.subAccountType, s, r50.status, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r3;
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
    public /* bridge */ /* synthetic */ long h(SubAccountDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(SubAccountDBBean r3) {
        return B(r3);
    }

    public long w(SubAccountDBBean r3) {
        return k.b(r3);
    }
}
