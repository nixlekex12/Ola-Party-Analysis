package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class FriendSymbolInfoCursor extends Cursor<FriendSymbolInfo> {
    private static final FriendSymbolInfo_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<FriendSymbolInfo> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<FriendSymbolInfo> a(Transaction r2, long r3, BoxStore r5) {
            return new FriendSymbolInfoCursor(r2, r3, r5);
        }
    }

    static {
        k = FriendSymbolInfo_.__ID_GETTER;
        l = FriendSymbolInfo_.uid.id;
        m = FriendSymbolInfo_.type.id;
        n = FriendSymbolInfo_.level.id;
        o = FriendSymbolInfo_.symbolIcon.id;
        p = FriendSymbolInfo_.isWearing.id;
        q = FriendSymbolInfo_.hasShowPermit.id;
    }

    public FriendSymbolInfoCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, FriendSymbolInfo_.__INSTANCE, r10);
    }

    public long B(FriendSymbolInfo r39) {
        String r7 = r39.getSymbolIcon();
        if (r7 == null) goto L5;
        int r6 = o;
    L6:
        long r1 = this.b;
        long r3 = r39.id;
        int r14 = l;
        long r16 = r39.getUid();
        int r18 = m;
        long r13 = r39.getType();
        int r21 = n;
        long r15 = r39.getLevel();
        int r25 = p;
        boolean r26 = r39.isWearing();
        long r2 = Cursor.collect313311(r1, r3, 3, r6, r7, 0, null, 0, null, 0, null, r14, r16, r18, r13, r21, r15, r25, r26 ? 1 : 0, q, r39.getHasShowPermit() ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r39.id = r2;
        return r2;
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(FriendSymbolInfo r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(FriendSymbolInfo r3) {
        return B(r3);
    }

    public long w(FriendSymbolInfo r3) {
        return k.b(r3);
    }
}
