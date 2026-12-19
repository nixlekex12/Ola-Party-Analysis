package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class LikeDbCursor extends Cursor<LikeDb> {
    private static final LikeDb_.a k = null;
    private static final int l = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<LikeDb> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<LikeDb> a(Transaction r2, long r3, BoxStore r5) {
            return new LikeDbCursor(r2, r3, r5);
        }
    }

    static {
        k = LikeDb_.__ID_GETTER;
        l = LikeDb_.uid.id;
    }

    public LikeDbCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, LikeDb_.__INSTANCE, r10);
    }

    public long B(LikeDb r20) {
        long r2 = Cursor.collect004000(this.b, r20.id, 3, l, r20.uid, 0, 0, 0, 0, 0, 0);
        r20.id = r2;
        return r2;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(LikeDb r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(LikeDb r3) {
        return B(r3);
    }

    public long w(LikeDb r3) {
        return k.b(r3);
    }
}
