package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class NoticeStartShowDBBeanCursor extends Cursor<NoticeStartShowDBBean> {
    private static final NoticeStartShowDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<NoticeStartShowDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<NoticeStartShowDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new NoticeStartShowDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = NoticeStartShowDBBean_.__ID_GETTER;
        l = NoticeStartShowDBBean_.mIndex.id;
        m = NoticeStartShowDBBean_.nick.id;
        n = NoticeStartShowDBBean_.avatar.id;
        o = NoticeStartShowDBBean_.ts.id;
        p = NoticeStartShowDBBean_.birthday.id;
        q = NoticeStartShowDBBean_.uid.id;
        r = NoticeStartShowDBBean_.sex.id;
    }

    public NoticeStartShowDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, NoticeStartShowDBBean_.__INSTANCE, r10);
    }

    public long B(NoticeStartShowDBBean r35) {
        String r7 = r35.getNick();
        if (r7 == null) goto L5;
        int r6 = m;
    L6:
        String r9 = r35.getAvatar();
        if (r9 == null) goto L9;
        int r8 = n;
    L10:
        String r11 = r35.getBirthday();
        if (r11 == null) goto L13;
        int r10 = p;
    L14:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, r10, r11, 0, null, l, r35.mIndex, o, r35.getTs(), q, r35.getUid(), r, r35.getSex(), 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r35.id = r1;
        return r1;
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
    public /* bridge */ /* synthetic */ long h(NoticeStartShowDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(NoticeStartShowDBBean r3) {
        return B(r3);
    }

    public long w(NoticeStartShowDBBean r3) {
        return k.b(r3);
    }
}
