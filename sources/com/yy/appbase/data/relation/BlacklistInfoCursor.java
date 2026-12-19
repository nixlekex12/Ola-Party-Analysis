package com.yy.appbase.data.relation;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class BlacklistInfoCursor extends Cursor<BlacklistInfo> {
    private static final BlacklistInfo_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    @Internal
    static final class a implements b<BlacklistInfo> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BlacklistInfo> a(Transaction r2, long r3, BoxStore r5) {
            return new BlacklistInfoCursor(r2, r3, r5);
        }
    }

    static {
        k = BlacklistInfo_.__ID_GETTER;
        l = BlacklistInfo_.uid.id;
        m = BlacklistInfo_.timestamp.id;
        n = BlacklistInfo_.blacked.id;
    }

    public BlacklistInfoCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BlacklistInfo_.__INSTANCE, r10);
    }

    public long B(BlacklistInfo r20) {
        long r2 = this.b;
        long r4 = r20.id;
        int r7 = l;
        long r8 = r20.getUid();
        int r10 = m;
        long r11 = r20.getTimestamp();
        int r13 = n;
        if (r20.getBlacked() == false) goto L5;
        long r14 = 1;
    L6:
        long r3 = Cursor.collect004000(r2, r4, 3, r7, r8, r10, r11, r13, r14, 0, 0);
        r20.id = r3;
        return r3;
    L5:
        r14 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(BlacklistInfo r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BlacklistInfo r3) {
        return B(r3);
    }

    public long w(BlacklistInfo r3) {
        return k.b(r3);
    }
}
