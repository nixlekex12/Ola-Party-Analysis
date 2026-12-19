package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountAuthDBBeanCursor extends Cursor<OfficialAccountAuthDBBean> {
    private static final OfficialAccountAuthDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<OfficialAccountAuthDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<OfficialAccountAuthDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new OfficialAccountAuthDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = OfficialAccountAuthDBBean_.__ID_GETTER;
        l = OfficialAccountAuthDBBean_.uid.id;
        m = OfficialAccountAuthDBBean_.updateTimeMills.id;
    }

    public OfficialAccountAuthDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, OfficialAccountAuthDBBean_.__INSTANCE, r10);
    }

    public long B(OfficialAccountAuthDBBean r20) {
        long r2 = Cursor.collect004000(this.b, r20.id, 3, l, r20.uid, m, r20.getUpdateTimeMills(), 0, 0, 0, 0);
        r20.id = r2;
        return r2;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(OfficialAccountAuthDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(OfficialAccountAuthDBBean r3) {
        return B(r3);
    }

    public long w(OfficialAccountAuthDBBean r3) {
        return k.b(r3);
    }
}
