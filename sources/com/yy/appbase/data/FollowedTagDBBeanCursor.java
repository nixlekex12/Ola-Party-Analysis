package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowedTagDBBeanCursor extends Cursor<FollowedTagDBBean> {
    private static final FollowedTagDBBean_.a k = null;
    private static final int l = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<FollowedTagDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<FollowedTagDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new FollowedTagDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = FollowedTagDBBean_.__ID_GETTER;
        l = FollowedTagDBBean_.tid.id;
    }

    public FollowedTagDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, FollowedTagDBBean_.__INSTANCE, r10);
    }

    public long B(FollowedTagDBBean r35) {
        String r7 = r35.tid;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, 0, null, 0, null, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r35.id = r1;
        return r1;
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(FollowedTagDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(FollowedTagDBBean r3) {
        return B(r3);
    }

    public long w(FollowedTagDBBean r3) {
        return k.b(r3);
    }
}
