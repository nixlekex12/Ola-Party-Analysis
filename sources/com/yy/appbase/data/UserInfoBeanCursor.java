package com.yy.appbase.data;

import com.yy.appbase.db.StringsConverter;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class UserInfoBeanCursor extends Cursor<UserInfoBean> {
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
    private static final int f875J = 0;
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
    private static final int W = 0;
    private static final UserInfoBean_.a l = null;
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
    private final StringsConverter k;

    @Internal
    static final class a implements io.objectbox.internal.b<UserInfoBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<UserInfoBean> a(Transaction r2, long r3, BoxStore r5) {
            return new UserInfoBeanCursor(r2, r3, r5);
        }
    }

    static {
        l = UserInfoBean_.__ID_GETTER;
        m = UserInfoBean_.uid.id;
        n = UserInfoBean_.vid.id;
        o = UserInfoBean_.avatar.id;
        p = UserInfoBean_.weight.id;
        q = UserInfoBean_.height.id;
        r = UserInfoBean_.country.id;
        s = UserInfoBean_.province.id;
        t = UserInfoBean_.city.id;
        u = UserInfoBean_.zodiac.id;
        v = UserInfoBean_.birthday.id;
        w = UserInfoBean_.nick.id;
        x = UserInfoBean_.sex.id;
        y = UserInfoBean_.sign.id;
        z = UserInfoBean_.mSexMutable.id;
        A = UserInfoBean_.mBindAccount.id;
        B = UserInfoBean_.mAccountType.id;
        C = UserInfoBean_.relationship.id;
        D = UserInfoBean_.mLastLoginLocation.id;
        E = UserInfoBean_.mHideLocation.id;
        F = UserInfoBean_.mHideRecomm.id;
        G = UserInfoBean_.hn.id;
        H = UserInfoBean_.firstLoginTime.id;
        I = UserInfoBean_.lastLastLoginTime.id;
        f875J = UserInfoBean_.vlv.id;
        K = UserInfoBean_.ovid.id;
        L = UserInfoBean_.album.id;
        M = UserInfoBean_.extend.id;
        N = UserInfoBean_.extendMap.id;
        O = UserInfoBean_.hometown.id;
        P = UserInfoBean_.job.id;
        Q = UserInfoBean_.ver.id;
        R = UserInfoBean_.atype.id;
        S = UserInfoBean_.om.id;
        T = UserInfoBean_.mUpdateType.id;
        U = UserInfoBean_.region.id;
        V = UserInfoBean_.label.id;
        W = UserInfoBean_.certification.id;
    }

    public UserInfoBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, UserInfoBean_.__INSTANCE, r10);
        this.k = new StringsConverter();
    }

    public long B(UserInfoBean r95) {
        String r8 = r95.avatar;
        if (r8 == null) goto L5;
        int r7 = o;
    L6:
        String r10 = r95.country;
        if (r10 == null) goto L9;
        int r9 = r;
    L10:
        String r12 = r95.province;
        if (r12 == null) goto L13;
        int r11 = s;
    L14:
        String r14 = r95.city;
        if (r14 == null) goto L17;
        int r13 = t;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r95.birthday;
        if (r2 == null) goto L21;
        int r21 = v;
    L22:
        String r3 = r95.nick;
        if (r3 == null) goto L25;
        int r23 = w;
    L26:
        String r4 = r95.sign;
        if (r4 == null) goto L29;
        int r25 = y;
    L30:
        String r5 = r95.mBindAccount;
        if (r5 == null) goto L33;
        int r27 = A;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r95.mAccountType;
        if (r6 == null) goto L37;
        int r33 = B;
    L38:
        String r15 = r95.mLastLoginLocation;
        if (r15 == null) goto L41;
        int r35 = D;
    L42:
        List<String> r16 = r95.album;
        if (r16 == null) goto L45;
        int r37 = L;
    L46:
        String r17 = r95.extend;
        if (r17 == null) goto L49;
        int r39 = M;
    L50:
        long r18 = this.b;
        if (r37 == 0) goto L53;
        String r19 = this.k.convertToDatabaseValue2(r16);
    L54:
        Cursor.collect400000(r18, 0, 0, r33, r6, r35, r15, r37, r19, r39, r17);
        String r20 = r95.extendMap;
        if (r20 == null) goto L57;
        int r22 = N;
    L58:
        String r24 = r95.hometown;
        if (r24 == null) goto L61;
        int r26 = O;
    L62:
        String r28 = r95.job;
        if (r28 == null) goto L65;
        int r29 = P;
    L66:
        String r30 = r95.region;
        if (r30 == null) goto L69;
        int r210 = U;
    L70:
        Cursor.collect400000(this.b, 0, 0, r22, r20, r26, r24, r29, r28, r210, r30);
        String r31 = r95.label;
        if (r31 == null) goto L73;
        int r34 = V;
    L74:
        String r32 = r95.certification;
        if (r32 == null) goto L77;
        int r36 = W;
    L78:
        Cursor.collect313311(this.b, 0, 0, r34, r31, r36, r32, 0, null, 0, null, m, r95.uid, n, r95.vid, u, r95.zodiac, p, r95.weight, q, r95.height, x, r95.sex, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, E, r95.mHideLocation, F, r95.mHideRecomm, G, r95.hn, z, r95.mSexMutable, C, r95.relationship, T, r95.mUpdateType, 0, 0.0f, 0, 0.0d);
        Cursor.collect004000(this.b, 0, 0, H, r95.firstLoginTime, I, r95.lastLastLoginTime, f875J, r95.vlv, K, r95.ovid);
        long r38 = Cursor.collect004000(this.b, r95.id, 2, Q, r95.ver, R, r95.atype, S, r95.om, 0, 0);
        r95.id = r38;
        return r38;
    L77:
        r36 = 0;
        goto L78
    L73:
        r34 = 0;
        goto L74
    L69:
        r210 = 0;
        goto L70
    L65:
        r29 = 0;
        goto L66
    L61:
        r26 = 0;
        goto L62
    L57:
        r22 = 0;
        goto L58
    L53:
        r19 = null;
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
    public /* bridge */ /* synthetic */ long h(UserInfoBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(UserInfoBean r3) {
        return B(r3);
    }

    public long w(UserInfoBean r3) {
        return l.b(r3);
    }
}
