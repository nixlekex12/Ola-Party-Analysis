package com.yy.appbase.permission.checker;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements j {
    public v() {
    }

    private static boolean b(Context r1) throws Throwable {
        return new a(r1).a();
    }

    private static boolean c(Context r1) throws Throwable {
        return new e(r1).a();
    }

    private static boolean d(Context r1) throws Throwable {
        return new i(r1).a();
    }

    private static boolean e(Context r1) throws Throwable {
        return new b(r1).a();
    }

    private static boolean f(Context r1) throws Throwable {
        return new f(r1).a();
    }

    private static boolean g(Context r1) throws Throwable {
        return new l(r1).a();
    }

    private static boolean h(Context r1) throws Throwable {
        return new r(r1).a();
    }

    private static boolean i() throws Throwable {
        return new t().a();
    }

    public static boolean j() throws Throwable {
        return new m().a();
    }

    private static boolean k(Context r1) throws Throwable {
        return new p(r1).a();
    }

    private static boolean l(Context r1) throws Throwable {
        return new q(r1).a();
    }

    private static boolean m(Context r1) throws Throwable {
        return new c(r1).a();
    }

    private static boolean n(Context r1) throws Throwable {
        return new d(r1).a();
    }

    private static boolean o(Context r1) throws Throwable {
        return new g(r1.getContentResolver()).a();
    }

    private static boolean p() throws Throwable {
        return new u().a();
    }

    private boolean q(Context r5, String r6) {
        byte r0 = -1;
    L108:
        return false;
    L4:
        switch(r6.hashCode()) {
            case -2062386608: goto L73;
            case -1928411001: goto L70;
            case -1888586689: goto L67;
            case -1479758289: goto L64;
            case -1238066820: goto L61;
            case -895679497: goto L58;
            case -895673731: goto L55;
            case -406040016: goto L52;
            case -63024214: goto L49;
            case -5573545: goto L46;
            case 52602690: goto L43;
            case 112197485: goto L40;
            case 214526995: goto L37;
            case 463403621: goto L34;
            case 603653886: goto L31;
            case 610633091: goto L28;
            case 784519842: goto L25;
            case 952819282: goto L22;
            case 1271781903: goto L19;
            case 1365911975: goto L16;
            case 1831139720: goto L13;
            case 1977429404: goto L10;
            case 2133799037: goto L7;
            default: goto L75;
        };     // Catch: Throwable -> L108
    L75:
        switch(r0) {
            case 0: goto L106;
            case 1: goto L104;
            case 2: goto L102;
            case 3: goto L100;
            case 4: goto L98;
            case 5: goto L107;
            case 6: goto L96;
            case 7: goto L96;
            case 8: goto L94;
            case 9: goto L92;
            case 10: goto L107;
            case 11: goto L90;
            case 12: goto L88;
            case 13: goto L86;
            case 14: goto L107;
            case 15: goto L84;
            case 16: goto L107;
            case 17: goto L107;
            case 18: goto L82;
            case 19: goto L107;
            case 20: goto L107;
            case 21: goto L80;
            case 22: goto L78;
            default: goto L107;
        };     // Catch: Throwable -> L108
    L107:
        return true;
    L78:
        return p();
    L80:
        return i();
    L82:
        return h(r5);
    L84:
        return k(r5);
    L86:
        return l(r5);
    L88:
        return b(r5);
    L90:
        return n(r5);
    L92:
        return g(r5);
    L94:
        return j();
    L96:
        return d(r5);
    L98:
        return o(r5);
    L100:
        return f(r5);
    L102:
        return c(r5);
    L104:
        return m(r5);
    L106:
        return e(r5);
    L7:
        if (r6.equals("com.android.voicemail.permission.ADD_VOICEMAIL") == false) goto L75;
        r0 = 12;
        goto L75
    L10:
        if (r6.equals("android.permission.READ_CONTACTS") == false) goto L75;
        r0 = 3;
        goto L75
    L13:
        if (r6.equals("android.permission.RECORD_AUDIO") == false) goto L75;
        r0 = 8;
        goto L75
    L16:
        if (r6.equals("android.permission.WRITE_EXTERNAL_STORAGE") == false) goto L75;
        r0 = 22;
        goto L75
    L19:
        if (r6.equals("android.permission.GET_ACCOUNTS") == false) goto L75;
        r0 = 5;
        goto L75
    L22:
        if (r6.equals("android.permission.PROCESS_OUTGOING_CALLS") == false) goto L75;
        r0 = 14;
        goto L75
    L25:
        if (r6.equals("android.permission.USE_SIP") == false) goto L75;
        r0 = 13;
        goto L75
    L28:
        if (r6.equals("android.permission.WRITE_CALL_LOG") == false) goto L75;
        r0 = 11;
        goto L75
    L31:
        if (r6.equals("android.permission.WRITE_CALENDAR") == false) goto L75;
        r0 = 1;
        goto L75
    L34:
        if (r6.equals("android.permission.CAMERA") == false) goto L75;
        r0 = 2;
        goto L75
    L37:
        if (r6.equals("android.permission.WRITE_CONTACTS") == false) goto L75;
        r0 = 4;
        goto L75
    L40:
        if (r6.equals("android.permission.CALL_PHONE") == false) goto L75;
        r0 = 10;
        goto L75
    L43:
        if (r6.equals("android.permission.SEND_SMS") == false) goto L75;
        r0 = 16;
        goto L75
    L46:
        if (r6.equals("android.permission.READ_PHONE_STATE") == false) goto L75;
        r0 = 9;
        goto L75
    L49:
        if (r6.equals("android.permission.ACCESS_COARSE_LOCATION") == false) goto L75;
        r0 = 6;
        goto L75
    L52:
        if (r6.equals("android.permission.READ_EXTERNAL_STORAGE") == false) goto L75;
        r0 = 21;
        goto L75
    L55:
        if (r6.equals("android.permission.RECEIVE_SMS") == false) goto L75;
        r0 = 20;
        goto L75
    L58:
        if (r6.equals("android.permission.RECEIVE_MMS") == false) goto L75;
        r0 = 17;
        goto L75
    L61:
        if (r6.equals("android.permission.BODY_SENSORS") == false) goto L75;
        r0 = 15;
        goto L75
    L64:
        if (r6.equals("android.permission.RECEIVE_WAP_PUSH") == false) goto L75;
        r0 = 19;
        goto L75
    L67:
        if (r6.equals("android.permission.ACCESS_FINE_LOCATION") == false) goto L75;
        r0 = 7;
        goto L75
    L70:
        if (r6.equals("android.permission.READ_CALENDAR") == false) goto L75;
        r0 = 0;
        goto L75
    L73:
        if (r6.equals("android.permission.READ_SMS") == false) goto L75;
        r0 = 18;
        goto L75
    }

    @Override // com.yy.appbase.permission.checker.j
    public boolean a(@NonNull Context r5, @NonNull String... r6) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (q(r5, r6[r2]) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
