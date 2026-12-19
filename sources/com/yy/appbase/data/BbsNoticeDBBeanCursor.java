package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class BbsNoticeDBBeanCursor extends Cursor<BbsNoticeDBBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final int E = 0;
    private static final int F = 0;
    private static final int G = 0;
    private static final int H = 0;
    private static final int I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final int f873J = 0;
    private static final int K = 0;
    private static final int L = 0;
    private static final int M = 0;
    private static final int N = 0;
    private static final int O = 0;
    private static final int P = 0;
    private static final int Q = 0;
    private static final int R = 0;
    private static final int S = 0;
    private static final int T = 0;
    private static final int U = 0;
    private static final int V = 0;
    private static final BbsNoticeDBBean_.a k = null;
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
    static final class a implements io.objectbox.internal.b<BbsNoticeDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BbsNoticeDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BbsNoticeDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BbsNoticeDBBean_.__ID_GETTER;
        l = BbsNoticeDBBean_.ppostId.id;
        m = BbsNoticeDBBean_.postId.id;
        n = BbsNoticeDBBean_.postType.id;
        o = BbsNoticeDBBean_.pposttype.id;
        p = BbsNoticeDBBean_.type.id;
        q = BbsNoticeDBBean_.uid.id;
        r = BbsNoticeDBBean_.sex.id;
        s = BbsNoticeDBBean_.nick.id;
        t = BbsNoticeDBBean_.avatar.id;
        u = BbsNoticeDBBean_.age.id;
        v = BbsNoticeDBBean_.city.id;
        w = BbsNoticeDBBean_.content.id;
        x = BbsNoticeDBBean_.atType.id;
        y = BbsNoticeDBBean_.ts.id;
        z = BbsNoticeDBBean_.ptype.id;
        A = BbsNoticeDBBean_.pcontent.id;
        B = BbsNoticeDBBean_.pextend.id;
        C = BbsNoticeDBBean_.isReaded.id;
        D = BbsNoticeDBBean_.info.id;
        E = BbsNoticeDBBean_.jumpType.id;
        F = BbsNoticeDBBean_.ppostsource.id;
        G = BbsNoticeDBBean_.channelid.id;
        H = BbsNoticeDBBean_.channelname.id;
        I = BbsNoticeDBBean_.channelop.id;
        f873J = BbsNoticeDBBean_.pushSource.id;
        K = BbsNoticeDBBean_.reserveStr.id;
        L = BbsNoticeDBBean_.reserveInt.id;
        M = BbsNoticeDBBean_.reserveLong.id;
        N = BbsNoticeDBBean_.likeUserUidStr.id;
        O = BbsNoticeDBBean_.typeId.id;
        P = BbsNoticeDBBean_.jumpUrl.id;
        Q = BbsNoticeDBBean_.title.id;
        R = BbsNoticeDBBean_.url.id;
        S = BbsNoticeDBBean_.inviteAvatar.id;
        T = BbsNoticeDBBean_.inviteFriendData.id;
        U = BbsNoticeDBBean_.showLines.id;
        V = BbsNoticeDBBean_.currentMills.id;
    }

    public BbsNoticeDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BbsNoticeDBBean_.__INSTANCE, r10);
    }

    public long B(BbsNoticeDBBean r95) {
        String r8 = r95.ppostId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r95.postId;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r95.nick;
        if (r12 == null) goto L13;
        int r11 = s;
    L14:
        String r14 = r95.avatar;
        if (r14 == null) goto L17;
        int r13 = t;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r95.city;
        if (r2 == null) goto L21;
        int r21 = v;
    L22:
        String r3 = r95.content;
        if (r3 == null) goto L25;
        int r23 = w;
    L26:
        String r4 = r95.pcontent;
        if (r4 == null) goto L29;
        int r25 = A;
    L30:
        String r5 = r95.pextend;
        if (r5 == null) goto L33;
        int r27 = B;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r95.info;
        if (r6 == null) goto L37;
        int r33 = D;
    L38:
        String r15 = r95.channelid;
        if (r15 == null) goto L41;
        int r35 = G;
    L42:
        String r16 = r95.channelname;
        if (r16 == null) goto L45;
        int r37 = H;
    L46:
        String r17 = r95.reserveStr;
        if (r17 == null) goto L49;
        int r39 = K;
    L50:
        Cursor.collect400000(this.b, 0, 0, r33, r6, r35, r15, r37, r16, r39, r17);
        String r18 = r95.likeUserUidStr;
        if (r18 == null) goto L53;
        int r22 = N;
    L54:
        String r19 = r95.jumpUrl;
        if (r19 == null) goto L57;
        int r24 = P;
    L58:
        String r20 = r95.title;
        if (r20 == null) goto L61;
        int r26 = Q;
    L62:
        String r28 = r95.url;
        if (r28 == null) goto L65;
        int r29 = R;
    L66:
        Cursor.collect400000(this.b, 0, 0, r22, r18, r24, r19, r26, r20, r29, r28);
        String r30 = r95.inviteAvatar;
        if (r30 == null) goto L69;
        int r34 = S;
    L70:
        String r31 = r95.inviteFriendData;
        if (r31 == null) goto L73;
        int r36 = T;
    L74:
        Cursor.collect313311(this.b, 0, 0, r34, r30, r36, r31, 0, null, 0, null, q, r95.uid, y, r95.ts, M, r95.reserveLong, n, r95.postType, o, r95.pposttype, p, r95.type, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, V, r95.currentMills, r, r95.sex, u, r95.age, x, r95.atType, z, r95.ptype, E, r95.jumpType, 0, 0.0f, 0, 0.0d);
        Cursor.collect004000(this.b, 0, 0, F, r95.ppostsource, I, r95.channelop, f873J, r95.pushSource, L, r95.reserveInt);
        long r32 = this.b;
        long r38 = r95.id;
        int r210 = O;
        long r40 = r95.typeId;
        int r211 = U;
        long r41 = r95.showLines;
        int r310 = C;
        if (r95.isReaded == false) goto L77;
        long r110 = 1;
    L78:
        long r42 = Cursor.collect004000(r32, r38, 2, r210, r40, r211, r41, r310, r110, 0, 0);
        r95.id = r42;
        return r42;
    L77:
        r110 = 0;
        goto L78
    L73:
        r36 = 0;
        goto L74
    L69:
        r34 = 0;
        goto L70
    L65:
        r29 = 0;
        goto L66
    L61:
        r26 = 0;
        goto L62
    L57:
        r24 = 0;
        goto L58
    L53:
        r22 = 0;
        goto L54
    L49:
        r39 = 0;
        goto L50
    L45:
        r37 = 0;
        goto L46
    L41:
        r35 = 0;
        goto L42
    L37:
        r33 = 0;
        goto L38
    L33:
        r27 = 0;
        goto L34
    L29:
        r25 = 0;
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
    public /* bridge */ /* synthetic */ long h(BbsNoticeDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BbsNoticeDBBean r3) {
        return B(r3);
    }

    public long w(BbsNoticeDBBean r3) {
        return k.b(r3);
    }
}
