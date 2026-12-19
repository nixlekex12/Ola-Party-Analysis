package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class OutOfLineBeanCursor extends Cursor<OutOfLineBean> {
    private static final OutOfLineBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<OutOfLineBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<OutOfLineBean> a(Transaction r2, long r3, BoxStore r5) {
            return new OutOfLineBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = OutOfLineBean_.__ID_GETTER;
        l = OutOfLineBean_.seq.id;
        m = OutOfLineBean_.sessionId.id;
        n = OutOfLineBean_.invalidType.id;
        o = OutOfLineBean_.uid.id;
        p = OutOfLineBean_.outOfLineSeq.id;
        q = OutOfLineBean_.isShowInUi.id;
        r = OutOfLineBean_.isNeverShow.id;
    }

    public OutOfLineBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, OutOfLineBean_.__INSTANCE, r10);
    }

    public long B(OutOfLineBean r39) {
        String r7 = r39.seq;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        String r9 = r39.sessionId;
        if (r9 == null) goto L9;
        int r8 = m;
    L10:
        String r11 = r39.outOfLineSeq;
        if (r11 == null) goto L13;
        int r10 = p;
    L14:
        long r1 = this.b;
        long r3 = r39.id;
        int r14 = o;
        long r13 = r39.uid;
        int r18 = n;
        long r15 = r39.invalidType;
        int r22 = q;
        if (r39.isShowInUi == false) goto L17;
        long r23 = 1;
    L18:
        long r2 = Cursor.collect313311(r1, r3, 3, r6, r7, r8, r9, r10, r11, 0, null, r14, r13, r18, r15, r22, r23, r, r39.isNeverShow ? 1 : 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r39.id = r2;
        return r2;
    L17:
        r23 = 0;
        goto L18
    L13:
        r10 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(OutOfLineBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(OutOfLineBean r3) {
        return B(r3);
    }

    public long w(OutOfLineBean r3) {
        return k.b(r3);
    }
}
