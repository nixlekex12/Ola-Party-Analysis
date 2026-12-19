package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameRecordDbBeanCursor extends Cursor<RecommendGameRecordDbBean> {
    private static final RecommendGameRecordDbBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<RecommendGameRecordDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<RecommendGameRecordDbBean> a(Transaction r2, long r3, BoxStore r5) {
            return new RecommendGameRecordDbBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = RecommendGameRecordDbBean_.__ID_GETTER;
        l = RecommendGameRecordDbBean_.gid.id;
        m = RecommendGameRecordDbBean_.showTimes.id;
        n = RecommendGameRecordDbBean_.clicked.id;
    }

    public RecommendGameRecordDbBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, RecommendGameRecordDbBean_.__INSTANCE, r10);
    }

    public long B(RecommendGameRecordDbBean r39) {
        String r7 = r39.gid;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        long r1 = this.b;
        long r3 = r39.id;
        int r14 = m;
        long r13 = r39.showTimes;
        int r18 = n;
        if (r39.clicked == false) goto L9;
        long r20 = 1;
    L10:
        long r2 = Cursor.collect313311(r1, r3, 3, r6, r7, 0, null, 0, null, 0, null, r14, r13, r18, r20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r39.id = r2;
        return r2;
    L9:
        r20 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(RecommendGameRecordDbBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(RecommendGameRecordDbBean r3) {
        return B(r3);
    }

    public long w(RecommendGameRecordDbBean r3) {
        return k.b(r3);
    }
}
