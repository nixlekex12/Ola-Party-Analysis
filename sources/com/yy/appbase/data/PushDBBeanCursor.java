package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class PushDBBeanCursor extends Cursor<PushDBBean> {
    private static final PushDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<PushDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<PushDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new PushDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = PushDBBean_.__ID_GETTER;
        l = PushDBBean_.pushId.id;
        m = PushDBBean_.pushTitle.id;
        n = PushDBBean_.pushContent.id;
        o = PushDBBean_.channelType.id;
        p = PushDBBean_.payload.id;
        q = PushDBBean_.receivedTime.id;
    }

    public PushDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, PushDBBean_.__INSTANCE, r10);
    }

    public long B(PushDBBean r33) {
        String r8 = r33.pushTitle;
        if (r8 == null) goto L5;
        int r7 = m;
    L6:
        String r10 = r33.pushContent;
        if (r10 == null) goto L9;
        int r9 = n;
    L10:
        String r12 = r33.channelType;
        if (r12 == null) goto L13;
        int r11 = o;
    L14:
        String r14 = r33.payload;
        if (r14 == null) goto L17;
        int r13 = p;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        long r2 = Cursor.collect004000(this.b, r33.id, 2, l, r33.pushId, q, r33.receivedTime, 0, 0, 0, 0);
        r33.id = r2;
        return r2;
    L17:
        r13 = 0;
        goto L18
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
    public /* bridge */ /* synthetic */ long h(PushDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(PushDBBean r3) {
        return B(r3);
    }

    public long w(PushDBBean r3) {
        return k.b(r3);
    }
}
