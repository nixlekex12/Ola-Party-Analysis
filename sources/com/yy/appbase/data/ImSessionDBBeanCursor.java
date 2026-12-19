package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ImSessionDBBeanCursor extends Cursor<ImSessionDBBean> {
    private static final ImSessionDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<ImSessionDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ImSessionDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ImSessionDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = ImSessionDBBean_.__ID_GETTER;
        l = ImSessionDBBean_.sessionId.id;
        m = ImSessionDBBean_.uid.id;
        n = ImSessionDBBean_.toUserId.id;
    }

    public ImSessionDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ImSessionDBBean_.__INSTANCE, r10);
    }

    private void w(ImSessionDBBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(ImSessionDBBean r3) {
        return k.b(r3);
    }

    public long C(ImSessionDBBean r36) {
        String r8 = r36.sessionId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        long r2 = Cursor.collect313311(this.b, r36.id, 3, r7, r8, 0, null, 0, null, 0, null, m, r36.uid, n, r36.toUserId, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r36.id = r2;
        w(r36);
        a(r36.message, ImMessageDBBean.class);
        return r2;
    L5:
        r7 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(ImSessionDBBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ImSessionDBBean r3) {
        return C(r3);
    }
}
