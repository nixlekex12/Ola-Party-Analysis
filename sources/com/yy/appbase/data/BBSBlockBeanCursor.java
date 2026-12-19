package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BBSBlockBeanCursor extends Cursor<BBSBlockBean> {
    private static final BBSBlockBean_.a k = null;
    private static final int l = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<BBSBlockBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BBSBlockBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BBSBlockBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BBSBlockBean_.__ID_GETTER;
        l = BBSBlockBean_.postId.id;
    }

    public BBSBlockBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BBSBlockBean_.__INSTANCE, r10);
    }

    public long B(BBSBlockBean r35) {
        String r7 = r35.getPostId();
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
    public /* bridge */ /* synthetic */ long h(BBSBlockBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BBSBlockBean r3) {
        return B(r3);
    }

    public long w(BBSBlockBean r3) {
        return k.b(r3);
    }
}
