package com.xiaomi.push;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes4.dex */
public final enum cz extends Enum<cz> {
    public static final cz A = null;
    public static final cz B = null;
    public static final cz C = null;
    public static final cz D = null;
    public static final cz E = null;
    public static final cz F = null;
    public static final cz G = null;
    public static final cz H = null;
    public static final cz I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final cz f859J = null;
    public static final cz K = null;
    public static final cz a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ cz[] f282a = null;
    public static final cz b = null;
    public static final cz c = null;
    public static final cz d = null;
    public static final cz e = null;
    public static final cz f = null;
    public static final cz g = null;
    public static final cz h = null;
    public static final cz i = null;
    public static final cz j = null;
    public static final cz k = null;
    public static final cz l = null;
    public static final cz m = null;
    public static final cz n = null;
    public static final cz o = null;
    public static final cz p = null;
    public static final cz q = null;
    public static final cz r = null;
    public static final cz s = null;
    public static final cz t = null;
    public static final cz u = null;
    public static final cz v = null;
    public static final cz w = null;
    public static final cz x = null;
    public static final cz y = null;
    public static final cz z = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f283a;

    static {
        cz r0 = new cz("Registration", 0, 1);
        a = r0;
        cz r1 = new cz("UnRegistration", 1, 2);
        b = r1;
        cz r2 = new cz("Subscription", 2, 3);
        c = r2;
        cz r5 = new cz("UnSubscription", 3, 4);
        d = r5;
        cz r7 = new cz("SendMessage", 4, 5);
        e = r7;
        cz r9 = new cz("AckMessage", 5, 6);
        f = r9;
        cz r11 = new cz("SetConfig", 6, 7);
        g = r11;
        cz r13 = new cz("ReportFeedback", 7, 8);
        h = r13;
        cz r15 = new cz("Notification", 8, 9);
        i = r15;
        cz r14 = new cz("Command", 9, 10);
        j = r14;
        cz r12 = new cz("MultiConnectionBroadcast", 10, 11);
        k = r12;
        cz r10 = new cz("MultiConnectionResult", 11, 12);
        l = r10;
        cz r8 = new cz("ConnectionKick", 12, 13);
        m = r8;
        cz r6 = new cz("ApnsMessage", 13, 14);
        n = r6;
        cz r4 = new cz("IOSDeviceTokenWrite", 14, 15);
        o = r4;
        cz r3 = new cz("SaveInvalidRegId", 15, 16);
        p = r3;
        cz r16 = new cz("ApnsCertChanged", 16, 17);
        q = r16;
        cz r17 = new cz("RegisterDevice", 17, 18);
        r = r17;
        cz r18 = new cz("ExpandTopicInXmq", 18, 19);
        s = r18;
        cz r19 = new cz("SendMessageNew", 19, 22);
        t = r19;
        cz r20 = new cz("ExpandTopicInXmqNew", 20, 23);
        u = r20;
        cz r21 = new cz("DeleteInvalidMessage", 21, 24);
        v = r21;
        cz r22 = new cz("BadAction", 22, 99);
        w = r22;
        cz r23 = new cz("Presence", 23, 100);
        x = r23;
        cz r24 = new cz("FetchOfflineMessage", 24, 101);
        y = r24;
        cz r25 = new cz("SaveJob", 25, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        z = r25;
        cz r26 = new cz("Broadcast", 26, 103);
        A = r26;
        cz r27 = new cz("BatchPresence", 27, LocationRequest.PRIORITY_LOW_POWER);
        B = r27;
        cz r28 = new cz("BatchMessage", 28, LocationRequest.PRIORITY_NO_POWER);
        C = r28;
        cz r29 = new cz("StatCounter", 29, 107);
        D = r29;
        cz r30 = new cz("FetchTopicMessage", 30, 108);
        E = r30;
        cz r31 = new cz("DeleteAliasCache", 31, 109);
        F = r31;
        cz r32 = new cz("UpdateRegistration", 32, 110);
        G = r32;
        cz r33 = new cz("BatchMessageNew", 33, 112);
        H = r33;
        cz r34 = new cz("PublicWelfareMessage", 34, 113);
        I = r34;
        cz r35 = new cz("RevokeMessage", 35, 114);
        f859J = r35;
        cz r36 = new cz("SimulatorJob", 36, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        K = r36;
        f282a = new cz[]{r0, r1, r2, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r3, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36};
    }

    private cz(String r1, int r2, int r3) {
        super(r1, r2);
        this.f283a = r3;
    }

    public static cz a(int r1) {
        if (r1 == 200) goto L84;
        switch(r1) {
            case 1: goto L82;
            case 2: goto L80;
            case 3: goto L78;
            case 4: goto L76;
            case 5: goto L74;
            case 6: goto L72;
            case 7: goto L70;
            case 8: goto L68;
            case 9: goto L66;
            case 10: goto L64;
            case 11: goto L62;
            case 12: goto L60;
            case 13: goto L58;
            case 14: goto L56;
            case 15: goto L54;
            case 16: goto L52;
            case 17: goto L50;
            case 18: goto L48;
            case 19: goto L46;
            default: goto L5;
        };
    L5:
        switch(r1) {
            case 22: goto L44;
            case 23: goto L42;
            case 24: goto L40;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 99: goto L38;
            case 100: goto L36;
            case 101: goto L34;
            case 102: goto L32;
            case 103: goto L30;
            case 104: goto L28;
            case 105: goto L26;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 107: goto L24;
            case 108: goto L22;
            case 109: goto L20;
            case 110: goto L18;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 112: goto L16;
            case 113: goto L14;
            case 114: goto L12;
            default: goto L9;
        };
    L9:
        return null;
    L12:
        return f859J;
    L14:
        return I;
    L16:
        return H;
    L18:
        return G;
    L20:
        return F;
    L22:
        return E;
    L24:
        return D;
    L26:
        return C;
    L28:
        return B;
    L30:
        return A;
    L32:
        return z;
    L34:
        return y;
    L36:
        return x;
    L38:
        return w;
    L40:
        return v;
    L42:
        return u;
    L44:
        return t;
    L46:
        return s;
    L48:
        return r;
    L50:
        return q;
    L52:
        return p;
    L54:
        return o;
    L56:
        return n;
    L58:
        return m;
    L60:
        return l;
    L62:
        return k;
    L64:
        return j;
    L66:
        return i;
    L68:
        return h;
    L70:
        return g;
    L72:
        return f;
    L74:
        return e;
    L76:
        return d;
    L78:
        return c;
    L80:
        return b;
    L82:
        return a;
    L84:
        return K;
    }

    public static cz valueOf(String r1) {
        return (cz) Enum.valueOf(cz.class, r1);
    }

    public static cz[] values() {
        return (cz[]) f282a.clone();
    }

    public int a() {
        return this.f283a;
    }
}
