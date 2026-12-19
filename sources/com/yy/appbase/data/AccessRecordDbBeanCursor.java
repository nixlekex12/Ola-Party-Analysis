package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class AccessRecordDbBeanCursor extends Cursor<AccessRecordDbBean> {
    private static final AccessRecordDbBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<AccessRecordDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<AccessRecordDbBean> a(Transaction r2, long r3, BoxStore r5) {
            return new AccessRecordDbBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = AccessRecordDbBean_.__ID_GETTER;
        l = AccessRecordDbBean_.uid.id;
        m = AccessRecordDbBean_.accessFrom.id;
        n = AccessRecordDbBean_.accessTime.id;
        o = AccessRecordDbBean_.nick.id;
        p = AccessRecordDbBean_.avatar.id;
        q = AccessRecordDbBean_.birthday.id;
        r = AccessRecordDbBean_.hometown.id;
        s = AccessRecordDbBean_.sex.id;
    }

    public AccessRecordDbBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, AccessRecordDbBean_.__INSTANCE, r10);
    }

    public long B(AccessRecordDbBean r33) {
        String r8 = r33.nick;
        if (r8 == null) goto L5;
        int r7 = o;
    L6:
        String r10 = r33.avatar;
        if (r10 == null) goto L9;
        int r9 = p;
    L10:
        String r12 = r33.birthday;
        if (r12 == null) goto L13;
        int r11 = q;
    L14:
        String r14 = r33.hometown;
        if (r14 == null) goto L17;
        int r13 = r;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        long r2 = Cursor.collect004000(this.b, r33.id, 2, l, r33.uid, n, r33.accessTime, s, r33.sex, m, r33.accessFrom);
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
    public /* bridge */ /* synthetic */ long h(AccessRecordDbBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(AccessRecordDbBean r3) {
        return B(r3);
    }

    public long w(AccessRecordDbBean r3) {
        return k.b(r3);
    }
}
