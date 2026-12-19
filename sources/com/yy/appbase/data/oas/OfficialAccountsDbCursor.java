package com.yy.appbase.data.oas;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountsDbCursor extends Cursor<OfficialAccountsDb> {
    private static final OfficialAccountsDb_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;

    @Internal
    static final class a implements b<OfficialAccountsDb> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<OfficialAccountsDb> a(Transaction r2, long r3, BoxStore r5) {
            return new OfficialAccountsDbCursor(r2, r3, r5);
        }
    }

    static {
        k = OfficialAccountsDb_.__ID_GETTER;
        l = OfficialAccountsDb_.said.id;
        m = OfficialAccountsDb_.saType.id;
        n = OfficialAccountsDb_.ownerId.id;
        o = OfficialAccountsDb_.jumpType.id;
        p = OfficialAccountsDb_.ts.id;
        q = OfficialAccountsDb_.avatar.id;
    }

    public OfficialAccountsDbCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, OfficialAccountsDb_.__INSTANCE, r10);
    }

    private void w(OfficialAccountsDb r2) {
        r2.__boxStore = this.d;
    }

    public long B(OfficialAccountsDb r3) {
        return k.b(r3);
    }

    public long C(OfficialAccountsDb r36) {
        String r8 = r36.said;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r36.ownerId;
        if (r10 == null) goto L9;
        int r9 = n;
    L10:
        String r12 = r36.avatar;
        if (r12 == null) goto L13;
        int r11 = q;
    L14:
        long r2 = Cursor.collect313311(this.b, r36.id, 3, r7, r8, r9, r10, r11, r12, 0, null, p, r36.ts, m, r36.saType, o, r36.jumpType, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r36.id = r2;
        w(r36);
        a(r36.msgs, OfficialAccountsMsgDb.class);
        return r2;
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
    public /* bridge */ /* synthetic */ long h(OfficialAccountsDb r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(OfficialAccountsDb r3) {
        return C(r3);
    }
}
