package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatSessionDBBeanCursor extends Cursor<ChatSessionDBBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final int E = 0;
    private static final ChatSessionDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private static final int w = 0;
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<ChatSessionDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ChatSessionDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ChatSessionDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = ChatSessionDBBean_.__ID_GETTER;
        l = ChatSessionDBBean_.sessionId.id;
        m = ChatSessionDBBean_.unReadCount.id;
        n = ChatSessionDBBean_.timestamp.id;
        o = ChatSessionDBBean_.canShowDuring.id;
        p = ChatSessionDBBean_.expiredTime.id;
        q = ChatSessionDBBean_.sessionType.id;
        r = ChatSessionDBBean_.uid.id;
        s = ChatSessionDBBean_.lastMsg.id;
        t = ChatSessionDBBean_.extend.id;
        u = ChatSessionDBBean_.extendTwo.id;
        v = ChatSessionDBBean_.extendMap.id;
        w = ChatSessionDBBean_.draft.id;
        x = ChatSessionDBBean_.unReadType.id;
        y = ChatSessionDBBean_.lastReqPostTime.id;
        z = ChatSessionDBBean_.isFirstShow.id;
        A = ChatSessionDBBean_.isStickTop.id;
        B = ChatSessionDBBean_.presentWeight.id;
        C = ChatSessionDBBean_.presentationTime.id;
        D = ChatSessionDBBean_.msgNotExposed.id;
        E = ChatSessionDBBean_.notArchiveInStrangerSessionContainer.id;
    }

    public ChatSessionDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ChatSessionDBBean_.__INSTANCE, r10);
    }

    public long B(ChatSessionDBBean r67) {
        String r8 = r67.sessionId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r67.lastMsg;
        if (r10 == null) goto L9;
        int r9 = s;
    L10:
        String r12 = r67.extend;
        if (r12 == null) goto L13;
        int r11 = t;
    L14:
        String r14 = r67.extendTwo;
        if (r14 == null) goto L17;
        int r13 = u;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r67.extendMap;
        if (r2 == null) goto L21;
        int r21 = v;
    L22:
        String r3 = r67.draft;
        if (r3 == null) goto L25;
        int r23 = w;
    L26:
        Cursor.collect313311(this.b, 0, 0, r21, r2, r23, r3, 0, null, 0, null, n, r67.timestamp, o, r67.a(), p, r67.b(), m, r67.unReadCount, q, r67.sessionType, x, r67.unReadType, 0, 0.0f, 0, 0.0d);
        Cursor.collect004000(this.b, 0, 0, r, r67.uid, y, r67.lastReqPostTime, C, r67.presentationTime, B, r67.presentWeight);
        long r4 = this.b;
        long r6 = r67.id;
        int r15 = z;
        if (r67.isFirstShow == false) goto L29;
        long r5 = 1;
    L30:
        int r16 = A;
        if (r67.isStickTop == false) goto L33;
        long r17 = 1;
    L34:
        int r18 = D;
        if (r67.msgNotExposed == false) goto L37;
        long r20 = 1;
    L38:
        int r22 = E;
        if (r67.notArchiveInStrangerSessionContainer == false) goto L41;
        long r24 = 1;
    L42:
        long r19 = Cursor.collect004000(r4, r6, 2, r15, r5, r16, r17, r18, r20, r22, r24);
        r67.id = r19;
        return r19;
    L41:
        r24 = 0;
        goto L42
    L37:
        r20 = 0;
        goto L38
    L33:
        r17 = 0;
        goto L34
    L29:
        r5 = 0;
        goto L30
    L25:
        r23 = 0;
        goto L26
    L21:
        r21 = 0;
        goto L22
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
    public /* bridge */ /* synthetic */ long h(ChatSessionDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ChatSessionDBBean r3) {
        return B(r3);
    }

    public long w(ChatSessionDBBean r3) {
        return k.b(r3);
    }
}
