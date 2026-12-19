package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class MatchRecordCursor extends Cursor<MatchRecord> {
    private static final MatchRecord_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<MatchRecord> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<MatchRecord> a(Transaction r2, long r3, BoxStore r5) {
            return new MatchRecordCursor(r2, r3, r5);
        }
    }

    static {
        k = MatchRecord_.__ID_GETTER;
        l = MatchRecord_.targetUid.id;
        m = MatchRecord_.matchType.id;
        n = MatchRecord_.isSponsorByMe.id;
        o = MatchRecord_.isFree.id;
        p = MatchRecord_.createAt.id;
    }

    public MatchRecordCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, MatchRecord_.__INSTANCE, r10);
    }

    public long B(MatchRecord r38) {
        long r2 = this.b;
        long r4 = r38.id;
        int r15 = l;
        long r16 = r38.getTargetUid();
        int r18 = p;
        long r19 = r38.getCreateAt();
        int r21 = m;
        long r13 = r38.getMatchType();
        int r24 = n;
        boolean r25 = r38.isSponsorByMe();
        long r3 = Cursor.collect313311(r2, r4, 3, 0, null, 0, null, 0, null, 0, null, r15, r16, r18, r19, r21, r13, r24, r25 ? 1 : 0, o, r38.isFree() ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r38.id = r3;
        return r3;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(MatchRecord r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(MatchRecord r3) {
        return B(r3);
    }

    public long w(MatchRecord r3) {
        return k.b(r3);
    }
}
