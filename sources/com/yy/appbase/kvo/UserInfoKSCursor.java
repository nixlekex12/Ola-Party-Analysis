package com.yy.appbase.kvo;

import com.yy.appbase.db.StringsConverter;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class UserInfoKSCursor extends Cursor<UserInfoKS> {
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
    private static final int f878J = 0;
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
    private static final UserInfoKS_.a l = null;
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
    static final class a implements io.objectbox.internal.b<UserInfoKS> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<UserInfoKS> a(Transaction r2, long r3, BoxStore r5) {
            return new UserInfoKSCursor(r2, r3, r5);
        }
    }

    static {
        l = UserInfoKS_.__ID_GETTER;
        m = UserInfoKS_.uid.id;
        n = UserInfoKS_.vid.id;
        o = UserInfoKS_.avatar.id;
        p = UserInfoKS_.country.id;
        q = UserInfoKS_.birthday.id;
        r = UserInfoKS_.nick.id;
        s = UserInfoKS_.sex.id;
        t = UserInfoKS_.sign.id;
        u = UserInfoKS_.vlv.id;
        v = UserInfoKS_.ovid.id;
        w = UserInfoKS_.hometown.id;
        x = UserInfoKS_.om.id;
        y = UserInfoKS_.firstLoginTime.id;
        z = UserInfoKS_.lastLastLoginTime.id;
        A = UserInfoKS_.region.id;
        B = UserInfoKS_.lastLoginLocation.id;
        C = UserInfoKS_.job.id;
        D = UserInfoKS_.hn.id;
        E = UserInfoKS_.hideLocation.id;
        F = UserInfoKS_.hideRecomm.id;
        G = UserInfoKS_.atype.id;
        H = UserInfoKS_.locationTude.id;
        I = UserInfoKS_.certification.id;
        f878J = UserInfoKS_.shadowUid.id;
        K = UserInfoKS_.label.id;
        L = UserInfoKS_.finishAll.id;
        M = UserInfoKS_.city.id;
        N = UserInfoKS_.userType.id;
        O = UserInfoKS_.ver.id;
        P = UserInfoKS_.album.id;
        Q = UserInfoKS_.updateType.id;
        R = UserInfoKS_.flatBit.id;
        S = UserInfoKS_.avatar3d.id;
        T = UserInfoKS_.scene.id;
        U = UserInfoKS_.shot3d.id;
        V = UserInfoKS_.regSource.id;
        W = UserInfoKS_.lastModifyGenderTime.id;
    }

    public UserInfoKSCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, UserInfoKS_.__INSTANCE, r10);
        this.k = new StringsConverter();
    }

    public long B(UserInfoKS r95) {
        String r8 = r95.avatar;
        if (r8 == null) goto L5;
        int r7 = o;
    L6:
        String r10 = r95.country;
        if (r10 == null) goto L9;
        int r9 = p;
    L10:
        String r12 = r95.birthday;
        if (r12 == null) goto L13;
        int r11 = q;
    L14:
        String r14 = r95.nick;
        if (r14 == null) goto L17;
        int r13 = r;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r95.sign;
        if (r2 == null) goto L21;
        int r21 = t;
    L22:
        String r3 = r95.hometown;
        if (r3 == null) goto L25;
        int r23 = w;
    L26:
        String r4 = r95.region;
        if (r4 == null) goto L29;
        int r25 = A;
    L30:
        String r5 = r95.lastLoginLocation;
        if (r5 == null) goto L33;
        int r27 = B;
    L34:
        Cursor.collect400000(this.b, 0, 0, r21, r2, r23, r3, r25, r4, r27, r5);
        String r6 = r95.job;
        if (r6 == null) goto L37;
        int r33 = C;
    L38:
        String r15 = r95.locationTude;
        if (r15 == null) goto L41;
        int r35 = H;
    L42:
        String r16 = r95.certification;
        if (r16 == null) goto L45;
        int r37 = I;
    L46:
        String r17 = r95.label;
        if (r17 == null) goto L49;
        int r39 = K;
    L50:
        Cursor.collect400000(this.b, 0, 0, r33, r6, r35, r15, r37, r16, r39, r17);
        String r18 = r95.finishAll;
        if (r18 == null) goto L53;
        int r22 = L;
    L54:
        String r19 = r95.city;
        if (r19 == null) goto L57;
        int r24 = M;
    L58:
        List<String> r20 = r95.album;
        if (r20 == null) goto L61;
        int r26 = P;
    L62:
        String r28 = r95.avatar3d;
        if (r28 == null) goto L65;
        int r29 = S;
    L66:
        long r30 = this.b;
        if (r26 == 0) goto L69;
        String r31 = this.k.convertToDatabaseValue2(r20);
    L70:
        Cursor.collect400000(r30, 0, 0, r22, r18, r24, r19, r26, r31, r29, r28);
        String r32 = r95.scene;
        if (r32 == null) goto L73;
        int r34 = T;
    L74:
        String r36 = r95.shot3d;
        if (r36 == null) goto L77;
        int r38 = U;
    L78:
        Integer r40 = r95.regSource;
        if (r40 == null) goto L81;
        int r54 = V;
    L82:
        long r41 = this.b;
        int r42 = m;
        long r43 = r95.uid;
        int r44 = n;
        long r45 = r95.vid;
        int r47 = u;
        long r110 = r95.vlv;
        int r50 = s;
        int r111 = r95.sex;
        int r52 = N;
        int r112 = r95.userType;
        if (r54 == 0) goto L85;
        int r55 = r40.intValue();
    L86:
        Cursor.collect313311(r41, 0, 0, r34, r32, r38, r36, 0, null, 0, null, r42, r43, r44, r45, r47, r110, r50, r111, r52, r112, r54, r55, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, v, r95.ovid, x, r95.om, y, r95.firstLoginTime, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, z, r95.lastLastLoginTime, D, r95.hn, E, r95.hideLocation, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        Cursor.collect004000(this.b, 0, 0, F, r95.hideRecomm, G, r95.atype, f878J, r95.shadowUid, O, r95.ver);
        long r46 = Cursor.collect004000(this.b, r95.id, 2, Q, r95.updateType, R, r95.flatBit, W, r95.lastModifyGenderTime, 0, 0);
        r95.id = r46;
        return r46;
    L85:
        r55 = 0;
        goto L86
    L81:
        r54 = 0;
        goto L82
    L77:
        r38 = 0;
        goto L78
    L73:
        r34 = 0;
        goto L74
    L69:
        r31 = null;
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
    public /* bridge */ /* synthetic */ long h(UserInfoKS r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(UserInfoKS r3) {
        return B(r3);
    }

    public long w(UserInfoKS r3) {
        return l.b(r3);
    }
}
