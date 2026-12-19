package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelMsgsBeanCursor extends Cursor<ChannelMsgsBean> {
    private static final ChannelMsgsBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<ChannelMsgsBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ChannelMsgsBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ChannelMsgsBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = ChannelMsgsBean_.__ID_GETTER;
        l = ChannelMsgsBean_.groupId.id;
        m = ChannelMsgsBean_.lastReadMsgId.id;
        n = ChannelMsgsBean_.unreadNum.id;
        o = ChannelMsgsBean_.lastMsgId.id;
        p = ChannelMsgsBean_.lastNotHiidenMsgId.id;
    }

    public ChannelMsgsBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ChannelMsgsBean_.__INSTANCE, r10);
    }

    private void w(ChannelMsgsBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(ChannelMsgsBean r3) {
        return k.b(r3);
    }

    public long C(ChannelMsgsBean r33) {
        String r8 = r33.groupId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r33.lastReadMsgId;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r33.lastMsgId;
        if (r12 == null) goto L13;
        int r11 = o;
    L14:
        String r14 = r33.lastNotHiidenMsgId;
        if (r14 == null) goto L17;
        int r13 = p;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        long r2 = Cursor.collect004000(this.b, r33.id, 2, n, r33.unreadNum, 0, 0, 0, 0, 0, 0);
        r33.id = r2;
        w(r33);
        a(r33.msgs, BaseCImMsgBean.class);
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
    public /* bridge */ /* synthetic */ long h(ChannelMsgsBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ChannelMsgsBean r3) {
        return C(r3);
    }
}
