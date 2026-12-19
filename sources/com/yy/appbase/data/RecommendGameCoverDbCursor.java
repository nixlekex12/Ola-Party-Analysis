package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameCoverDbCursor extends Cursor<RecommendGameCoverDb> {
    private static final RecommendGameCoverDb_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<RecommendGameCoverDb> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<RecommendGameCoverDb> a(Transaction r2, long r3, BoxStore r5) {
            return new RecommendGameCoverDbCursor(r2, r3, r5);
        }
    }

    static {
        k = RecommendGameCoverDb_.__ID_GETTER;
        l = RecommendGameCoverDb_.gameId.id;
        m = RecommendGameCoverDb_.videoUrl.id;
        n = RecommendGameCoverDb_.displayTimes.id;
    }

    public RecommendGameCoverDbCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, RecommendGameCoverDb_.__INSTANCE, r10);
    }

    public long B(RecommendGameCoverDb r35) {
        String r7 = r35.gameId;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        String r9 = r35.videoUrl;
        if (r9 == null) goto L9;
        int r8 = m;
    L10:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, 0, null, 0, null, n, r35.displayTimes, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r35.id = r1;
        return r1;
    L9:
        r8 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(RecommendGameCoverDb r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(RecommendGameCoverDb r3) {
        return B(r3);
    }

    public long w(RecommendGameCoverDb r3) {
        return k.b(r3);
    }
}
