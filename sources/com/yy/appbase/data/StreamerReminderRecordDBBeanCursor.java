package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamerReminderRecordDBBeanCursor extends Cursor<StreamerReminderRecordDBBean> {
    private static final StreamerReminderRecordDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<StreamerReminderRecordDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<StreamerReminderRecordDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new StreamerReminderRecordDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = StreamerReminderRecordDBBean_.__ID_GETTER;
        l = StreamerReminderRecordDBBean_.recordCode.id;
        m = StreamerReminderRecordDBBean_.uid.id;
        n = StreamerReminderRecordDBBean_.recordDate.id;
    }

    public StreamerReminderRecordDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, StreamerReminderRecordDBBean_.__INSTANCE, r10);
    }

    public long B(StreamerReminderRecordDBBean r35) {
        String r7 = r35.recordCode;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        String r9 = r35.recordDate;
        if (r9 == null) goto L9;
        int r8 = n;
    L10:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, 0, null, 0, null, m, r35.uid, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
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
    public /* bridge */ /* synthetic */ long h(StreamerReminderRecordDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(StreamerReminderRecordDBBean r3) {
        return B(r3);
    }

    public long w(StreamerReminderRecordDBBean r3) {
        return k.b(r3);
    }
}
