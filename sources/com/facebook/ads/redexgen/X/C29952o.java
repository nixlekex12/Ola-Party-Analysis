package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29952o {
    public static C29952o A05;
    public static byte[] A06;
    public static final Object A07 = null;
    public final Context A00;
    public final Handler A01;
    public final ArrayList<C29932m> A02;
    public final HashMap<String, ArrayList<C29942n>> A03;
    public final HashMap<BroadcastReceiver, ArrayList<C29942n>> A04;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A06 = new byte[]{-116, -116, -78, -43, -40, -32, -47, -34, -116, -48, -43, -48, -116, -38, -37, -32, -116, -39, -51, -32, -49, -44, -90, -116, -111, -111, -73, -38, -35, -27, -42, -29, -111, -34, -46, -27, -44, -39, -42, -43, -110, -111, -111, -34, -46, -27, -44, -39, -82, -95, -23, -102, -23, -32, -102, -29, -24, -18, -33, -24, -18, -102, 126, -47, -63, -58, -61, -53, -61, 126, -88, -54, -37, -48, -42, -43, -121, -45, -48, -38, -37, -95, -121, 27, 62, 50, 48, 59, 17, 65, 62, 48, 51, 50, 48, 66, 67, 28, 48, 61, 48, 54, 52, 65, -51, -31, -12, -29, -24, -23, -18, -25, -96, -31, -25, -31, -23, -18, -13, -12, -96, -26, -23, -20, -12, -27, -14, -96, -80, -61, -47, -51, -54, -44, -57, -52, -59, 126, -46, -41, -50, -61, 126, -19, -17, 0, -11, -5, -6, -3, -5, 14, -1, 1, 9, 12, 19, 9, 6, 25, 6, 29, 34, 25, 14, -53, -60, -63, -60, -59, -51, -60, 118, -56, -69, -73, -55, -59, -60};
    }

    static {
        A03();
        A07 = new Object();
    }

    public C29952o(Context r3) {
        this.A04 = new HashMap();
        this.A03 = new HashMap();
        this.A02 = new ArrayList();
        this.A00 = r3;
        final Looper r1 = r3.getMainLooper();
        this.A01 = new HandlerC29922l(this, r1);
    }

    public static C29952o A00(Context r3) {
        Object r2 = A07;
        monitor-enter(r2);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A05 != null) goto L7;
        A05 = new C29952o(r3.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        C29952o r0 = A05;     // Catch: Throwable -> L10
        monitor-exit(r2);     // Catch: Throwable -> L10
        return r0;
    }

    private void A02() {
    L2:
        HashMap<BroadcastReceiver, ArrayList<C29942n>> r1 = this.A04;
        monitor-enter(r1);
        int r0 = this.A02.size();     // Catch: Throwable -> L21
        if (r0 <= 0) goto L6;
        C29932m[] r7 = new C29932m[r0];     // Catch: Throwable -> L21
        this.A02.toArray(r7);     // Catch: Throwable -> L21
        this.A02.clear();     // Catch: Throwable -> L21
        monitor-exit(r1);     // Catch: Throwable -> L21
        int r6 = 0;
    L11:
        int i = r7.length;
        if (r6 >= i) goto L2;
        C29932m r5 = r7[r6];
        int j = r5.A01.size();
        int nbr = 0;
    L14:
        if (nbr >= j) goto L19;
        C29942n r2 = r5.A01.get(nbr);
        if (r2.A01 == true) goto L18;
        r2.A02.onReceive(this.A00, r5.A00);
    L18:
        nbr = nbr + 1;
        goto L14
    L19:
        r6 = r6 + 1;
        goto L11
    L6:
        monitor-exit(r1);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void A04(C29952o r0) {
        r0.A02();
    }

    public final void A05(BroadcastReceiver r12) {
        HashMap<BroadcastReceiver, ArrayList<C29942n>> r9 = this.A04;
        monitor-enter(r9);
        ArrayList<C29942n> r10 = this.A04.remove(r12);     // Catch: Throwable -> L28
        if (r10 != null) goto L8;
        monitor-exit(r9);     // Catch: Throwable -> L28
        return;
    L8:
        int r8 = r10.size() - 1;     // Catch: Throwable -> L28
    L9:
        if (r8 < 0) goto L26;
        C29942n r6 = r10.get(r8);     // Catch: Throwable -> L28
        r6.A01 = true;     // Catch: Throwable -> L28
        int j = 0;
    L12:
        if (j >= r6.A03.countActions()) goto L25;
        String r4 = r6.A03.getAction(j);     // Catch: Throwable -> L28
        ArrayList<C29942n> r3 = this.A03.get(r4);     // Catch: Throwable -> L28
        if (r3 == null) goto L24;
        int i = r3.size();     // Catch: Throwable -> L28
        int i2 = i - 1;     // Catch: Throwable -> L28
    L16:
        if (i2 < 0) goto L22;
        C29942n r1 = r3.get(i2);     // Catch: Throwable -> L28
        if (r1.A02 != r12) goto L20;
        r1.A01 = true;     // Catch: Throwable -> L28
        r3.remove(i2);     // Catch: Throwable -> L28
    L20:
        i2 = i2 - 1;     // Catch: Throwable -> L28
        goto L16
    L22:
        if (r3.size() > 0) goto L24;
        this.A03.remove(r4);     // Catch: Throwable -> L28
    L24:
        j = j + 1;     // Catch: Throwable -> L28
        goto L12
    L25:
        r8 = r8 - 1;     // Catch: Throwable -> L28
        goto L9
    L26:
        monitor-exit(r9);     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        throw th;
    }

    public final void A06(BroadcastReceiver r8, IntentFilter r9) {
        HashMap<BroadcastReceiver, ArrayList<C29942n>> r6 = this.A04;
        monitor-enter(r6);
        C29942n r5 = new C29942n(r9, r8);     // Catch: Throwable -> L16
        ArrayList<C29942n> r1 = this.A04.get(r8);     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
        r1 = new ArrayList(1);     // Catch: Throwable -> L16
        this.A04.put(r8, r1);     // Catch: Throwable -> L16
    L7:
        r1.add(r5);     // Catch: Throwable -> L16
        int r3 = 0;
    L9:
        if (r3 >= r9.countActions()) goto L14;
        String r2 = r9.getAction(r3);     // Catch: Throwable -> L16
        ArrayList<C29942n> r4 = this.A03.get(r2);     // Catch: Throwable -> L16
        if (r4 != null) goto L13;
        r4 = new ArrayList(1);     // Catch: Throwable -> L16
        this.A03.put(r2, r4);     // Catch: Throwable -> L16
    L13:
        r4.add(r5);     // Catch: Throwable -> L16
        r3 = r3 + 1;     // Catch: Throwable -> L16
        goto L9
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public final boolean A07(Intent r23) {
        HashMap<BroadcastReceiver, ArrayList<C29942n>> r7 = this.A04;
        monitor-enter(r7);
        String r16 = r23.getAction();     // Catch: Throwable -> L53
        String r6 = r23.resolveTypeIfNeeded(this.A00.getContentResolver());     // Catch: Throwable -> L53
        Uri r19 = r23.getData();     // Catch: Throwable -> L53
        String action = r23.getScheme();     // Catch: Throwable -> L53
        Set<String> r20 = r23.getCategories();     // Catch: Throwable -> L53
        if ((r23.getFlags() & 8) == 0) goto L7;
        boolean debug = true;
    L8:
        if (debug == false) goto L10;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L53
        String type = A01(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 15, 14);     // Catch: Throwable -> L53
        StringBuilder r4 = r3.append(type).append(r6);     // Catch: Throwable -> L53
        String type2 = A01(62, 8, 14);     // Catch: Throwable -> L53
        StringBuilder r5 = r4.append(type2).append(action);     // Catch: Throwable -> L53
        String type3 = A01(51, 11, 42);     // Catch: Throwable -> L53
        r5.append(type3).append(r23).toString();     // Catch: Throwable -> L53
    L10:
        HashMap<String, ArrayList<C29942n>> r1 = this.A03;     // Catch: Throwable -> L53
        String type4 = r23.getAction();     // Catch: Throwable -> L53
        ArrayList<C29942n> r8 = r1.get(type4);     // Catch: Throwable -> L53
        if (r8 == null) goto L50;
        if (debug == false) goto L14;
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L53
        String type5 = A01(70, 13, 23);     // Catch: Throwable -> L53
        r9.append(type5).append(r8).toString();     // Catch: Throwable -> L53
    L14:
        ArrayList r10 = null;
        int r2 = 0;
    L16:
        if (r2 >= r8.size()) goto L39;
        C29942n r11 = r8.get(r2);     // Catch: Throwable -> L53
        if (debug == false) goto L21;
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L53
        String type6 = A01(LocationRequest.PRIORITY_LOW_POWER, 24, 48);     // Catch: Throwable -> L53
        r12.append(type6).append(r11.A03).toString();     // Catch: Throwable -> L53
    L21:
        if (r11.A00 == true) goto L38;
        int r13 = r11.A03.match(r16, r6, action, r19, r20, A01(83, 21, 127));     // Catch: Throwable -> L53
        if (r13 < 0) goto L30;
        if (debug == false) goto L27;
        String r0 = A01(24, 27, 33) + Integer.toHexString(r13);     // Catch: Throwable -> L53
    L27:
        if (r10 != null) goto L29;
        r10 = new ArrayList();     // Catch: Throwable -> L53
    L29:
        r10.add(r11);     // Catch: Throwable -> L53
        r11.A00 = true;     // Catch: Throwable -> L53
        goto L38
    L30:
        if (debug == false) goto L38;
        switch(r13) {
            case -4: goto L36;
            case -3: goto L35;
            case -2: goto L34;
            case -1: goto L33;
            default: goto L32;
        };     // Catch: Throwable -> L53
    L32:
        String r14 = A01(165, 14, 6);     // Catch: Throwable -> L53
    L37:
        String r15 = A01(0, 24, 28) + r14;     // Catch: Throwable -> L53
        goto L38
    L33:
        r14 = A01(161, 4, 89);     // Catch: Throwable -> L53
        goto L37
    L34:
        r14 = A01(157, 4, 85);     // Catch: Throwable -> L53
        goto L37
    L35:
        r14 = A01(143, 6, 60);     // Catch: Throwable -> L53
        goto L37
    L36:
        r14 = A01(149, 8, 74);     // Catch: Throwable -> L53
    L38:
        r2 = r2 + 1;     // Catch: Throwable -> L53
        goto L16
    L39:
        if (r10 == null) goto L50;
        int r17 = 0;
    L42:
        if (r17 >= r10.size()) goto L44;
        ((C29942n) r10.get(r17)).A00 = false;     // Catch: Throwable -> L53
        r17 = r17 + 1;     // Catch: Throwable -> L53
        goto L42
    L44:
        this.A02.add(new C29932m(r23, r10));     // Catch: Throwable -> L53
        if (this.A01.hasMessages(1) == true) goto L47;
        this.A01.sendEmptyMessage(1);     // Catch: Throwable -> L53
    L47:
        monitor-exit(r7);     // Catch: Throwable -> L53
        return true;
    L50:
        monitor-exit(r7);     // Catch: Throwable -> L53
        return false;
    L7:
        debug = false;
    L53:
        th = move-exception;
        throw th;
    }
}
