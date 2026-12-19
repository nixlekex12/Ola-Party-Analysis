package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30856c {
    public static AnonymousClass00 A0A;
    public static List<String> A0B;
    public static byte[] A0C;
    public static String[] A0D;
    public static final String A0E = null;
    public static final Map<String, AnonymousClass06> A0F = null;
    public static final Map<String, C30876e> A0G = null;
    public long A00;
    public JA A01;
    public final Handler A02;
    public final C30866d A03;
    public final C31087f A04;
    public final List<Callable<Boolean>> A05;
    public final List<Callable<Boolean>> A06;
    public final Map<String, Bitmap> A07;
    public final boolean A08;
    public final boolean A09;

    public static String A08(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static AtomicBoolean A0D(ArrayList<Callable<Boolean>> r6) {
        ArrayList r3 = new ArrayList(r6.size());
        Iterator<Callable<Boolean>> r5 = r6.iterator();
    L3:
        boolean r4 = r5.hasNext();
        String[] r2 = A0D;
        String r1 = r2[3];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L6;
        A0D[5] = "";
        if (r4 == false) goto L10;
        Callable<Boolean> r7 = r5.next();
        r3.add(ExecutorC3452Lt.A02().submit(r7));
        goto L3
    L10:
        AtomicBoolean r8 = new AtomicBoolean(true);
        Iterator r9 = r3.iterator();     // Catch: Throwable -> L22 InterruptedException -> L24
    L12:
        if (r9.hasNext() == false) goto L26;
        Boolean r10 = (Boolean) ((Future) r9.next()).get();     // Catch: Throwable -> L22 InterruptedException -> L24
        if (r8.get() == false) goto L20;
        if (r10 == null) goto L20;
        if (r10.booleanValue() == false) goto L20;
        boolean r11 = true;
    L21:
        r8.set(r11);     // Catch: Throwable -> L22 InterruptedException -> L24
    L20:
        r11 = false;
    L26:
        return r8;
    L22:
        e = move-exception;
        Log.e(A0E, A08(86, 42, 61), e);
        r8.set(false);
        goto L26
    L6:
        throw new RuntimeException();
    }

    public static void A0F() {
        A0C = new byte[]{124, -81, 122, -81, -85, -126, 125, 127, 108, -101, 105, -105, 106, -103, -100, -104, 84, 81, 82, -125, 85, -128, -127, -128, -119, -89, -87, -82, -85, 102, -71, -70, -89, -72, -70, -85, -86, 116, -113, -83, -81, -76, -75, -70, -77, 108, -81, -69, -71, -68, -72, -79, -64, -79, 127, -99, -97, -92, -91, -86, -93, 92, -94, -99, -91, -88, -95, -96, 100, -126, -124, -119, -118, -113, -120, 65, -108, -107, -126, -109, -107, -122, -123, 79, 79, 79, -116, -65, -86, -84, -73, -69, -80, -74, -75, 103, -66, -81, -80, -77, -84, 103, -84, -65, -84, -86, -68, -69, -80, -75, -82, 103, -86, -88, -86, -81, -84, 103, -85, -74, -66, -75, -77, -74, -88, -85, -70, 117, -79, -81, -79, -74, -77, -111, -67, -69, -66, -70, -77, -62, -73, -67, -68, -106, -67, -67, -71, 120, 118, 120, 125, 122, 91, 118, 126, -127, -118, -121, 122, 93, -124, -124, -128, -120, -101, -120, -122, -104, -105, -120, -24, -21, -35, -32, -27, -24, -38, -35, -40, -19, -30, -26, -34, -40, -26, -20, -96, -107, -100, -92};
    }

    static {
        A0D = new String[]{"8gkZjHnxCvZyg7TzwjjGeSdvls9L7Gam", "fcbSC3ja3K2jNylkxCBC51G6bXitMdQ0", "2foOCT", "ocB0m3", "KfMQJM794wt5IuG", "feDb68pnVWWOEqV45c", "KnEa0S3Tnigt4irEXno07XBXpnYxFsFq", "aK1UKkDbG3zR1xh0x3umKxUvmkPLseuR"};
        A0F();
        A0E = C30856c.class.getSimpleName();
        A0F = Collections.synchronizedMap(new HashMap());
        A0G = Collections.synchronizedMap(new HashMap());
    }

    public C30856c(C31087f r3) {
        this.A07 = Collections.synchronizedMap(new HashMap());
        this.A04 = r3;
        this.A02 = new Handler(Looper.getMainLooper());
        this.A03 = C30866d.A06(r3.A01());
        this.A05 = new ArrayList();
        this.A06 = new ArrayList();
        this.A08 = C3369Ih.A2I(r3);
        this.A09 = C3369Ih.A2Q(r3, C3585Qw.A03());
    }

    public static /* synthetic */ long A00(C30856c r1) {
        return r1.A00;
    }

    public static /* synthetic */ Handler A01(C30856c r0) {
        return r0.A02;
    }

    public static /* synthetic */ AnonymousClass00 A02(C3779Ym r0) {
        return A03(r0);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.07] */
    public static synchronized AnonymousClass00 A03(C3779Ym r3) {
        monitor-enter(C30856c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A0A != null) goto L7;
        A0A = AnonymousClass01.A00(r3, new AnonymousClass07().A00(C3369Ih.A05(r3)).A02(r3.A04().A8z()).A01(-1).A03(C3369Ih.A0k(r3)).A04(C3369Ih.A2P(r3)).A05(), A05(r3));     // Catch: Throwable -> L10
    L7:
        AnonymousClass00 r0 = A0A;     // Catch: Throwable -> L10
        monitor-exit(C30856c.class);
        return r0;
    }

    public static AnonymousClass06 A04(C31087f r2, String r3) {
        AnonymousClass06 r1 = A0F.get(r3);
        if (C30886f.A06(r2) == false) goto L7;
        if (r1 == null) goto L7;
        AnonymousClass06 storedCacheData = new AnonymousClass06(r1);
        return storedCacheData;
    L7:
        AnonymousClass06 storedCacheData2 = new AnonymousClass06(r3);
        return storedCacheData2;
    }

    public static C3784Yr A05(C3779Ym r1) {
        return new C3784Yr(r1);
    }

    public static /* synthetic */ C30866d A06(C30856c r0) {
        return r0.A03;
    }

    public static /* synthetic */ C31087f A07(C30856c r0) {
        return r0.A04;
    }

    public static synchronized List<String> A09(C31087f r2) {
        monitor-enter(C30856c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A0B != null) goto L7;
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L10
        A0B = r0;     // Catch: Throwable -> L10
        A0J(r0, r2);     // Catch: Throwable -> L10
    L7:
        List<String> r1 = A0B;     // Catch: Throwable -> L10
        monitor-exit(C30856c.class);
        return r1;
    }

    public static /* synthetic */ Map A0A() {
        return A0G;
    }

    public static /* synthetic */ Map A0B() {
        return A0F;
    }

    public static /* synthetic */ Map A0C(C30856c r0) {
        return r0.A07;
    }

    public static /* synthetic */ AtomicBoolean A0E(ArrayList r0) {
        return A0D(r0);
    }

    public static /* synthetic */ void A0G(C30856c r0, J9 r1) {
        r0.A0I(r1);
    }

    public static void A0H(C31087f r4, String r5) {
        if (C30886f.A06(r4) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L14;
        C30876e r3 = A0G.get(r5);
        if (r3 == null) goto L15;
        r3.A00 = A08(186, 4, 35);
        C3779Ym r2 = r4.A01();
        R0 r1 = R0.A05(r2);
        String r0 = R0.A08(r2, AbstractC3431Ky.A00(r5));
        if (r0 != null) goto L11;
        r0 = r5;
    L11:
        C30886f.A04(r4, r3, r1.A0H(r0));
        return;
    L15:
        return;
    }

    private void A0I(J9 r6) {
        if (this.A01 != null) goto L5;
        return;
    L5:
        HashMap r4 = new HashMap();
        String r3 = C3438Lf.A04(this.A00);
        r4.put(A08(174, 12, 111), r3);
        this.A01.A04(r6, r4);
    }

    public static void A0J(List<String> cacheDirs, C31087f r2) {
        A0K(cacheDirs, C3927bn.A01(r2));
        A0K(cacheDirs, C30866d.A07(r2));
    }

    public static void A0K(List<String> r5, File r6) {
        if (r6 == null) goto L13;
        String r3 = r6.getPath();
        if (r3 == null) goto L14;
        String[] r2 = A0D;
        String r1 = r2[3];
        String path = r2[2];
        if (r1.length() != path.length()) goto L8;
        String[] r4 = A0D;
        r4[3] = "Vghlgc";
        r4[2] = "qwUey9";
        String path2 = A08(0, 0, 127);
        if (r3 == path2) goto L15;
        String path3 = r3.toLowerCase(Locale.getDefault());
        r5.add(path3);
        return;
    L15:
        return;
    L8:
        throw new RuntimeException();
    L14:
        return;
    }

    public static /* synthetic */ boolean A0L(C30856c r0) {
        return r0.A08;
    }

    public final Bitmap A0M(String r2) {
        return this.A07.get(r2);
    }

    public final Bitmap A0N(String r10, int r11, int r12) {
        if (this.A08 == false) goto L7;
        AnonymousClass06 r3 = A04(this.A04, r10);
        r3.A03 = A08(186, 4, 35);
        r3.A01 = r12;
        r3.A00 = r11;
        return A03(this.A04.A01()).AFH(r3, true).A00();
    L7:
        return this.A03.A0E(this.A04, r10, r11, r12, A08(170, 4, 114));
    }

    public final File A0O(String r5) {
        AnonymousClass06 r3 = A04(this.A04, r5);
        r3.A03 = A08(186, 4, 35);
        return A03(this.A04.A01()).AFI(r3);
    }

    public final File A0P(String r2) {
        if (this.A08 == false) goto L7;
        return A0O(r2);
    L7:
        return this.A03.A0F(r2);
    }

    public final String A0Q(String r2) {
        if (this.A08 == false) goto L7;
        return A0R(r2);
    L7:
        return this.A03.A0G(r2);
    }

    public final String A0R(String r5) {
        AnonymousClass06 r3 = A04(this.A04, r5);
        r3.A03 = A08(186, 4, 35);
        String r0 = A03(this.A04.A01()).AFK(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return r5;
    }

    public final String A0S(String r2) {
        if (this.A09 == false) goto L7;
        A0H(this.A04, r2);
        return r2;
    L7:
        return A0R(r2);
    }

    public final void A0T() {
        String r4 = A08(38, 16, 66);
        String r3 = A08(16, 8, 19);
        AbstractC3399Jp.A05(A08(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 19, 68), r4, r3);
    }

    public final void A0U() {
        String r4 = A08(54, 14, 50);
        String r3 = A08(0, 8, 64);
        AbstractC3399Jp.A05(A08(147, 16, 11), r4, r3);
    }

    public final void A0V() {
        this.A07.clear();
    }

    public final void A0W(C6U r10, C6V r11) {
        String r4 = A08(68, 18, 23);
        String r3 = A08(8, 8, 44);
        AbstractC3399Jp.A05(A08(163, 7, 25), r4, r3);
        this.A00 = System.currentTimeMillis();
        C30886f.A02(this.A04, r11, C30886f.A07, A08(24, 14, 60), -1);
        ArrayList r5 = new ArrayList(this.A05);
        ArrayList r6 = new ArrayList(this.A06);
        ExecutorC3452Lt.A03().execute(new C3785Ys(this, r5, r11, r10, r6));
        this.A05.clear();
        this.A06.clear();
    }

    public final void A0X(C6Y r3) {
        this.A05.add(new C6Z(this, r3));
    }

    public final void A0Y(C6Y r3) {
        r3.A05 = true;
        this.A06.add(new C6Z(this, r3));
    }

    public final void A0Z(C6Y r3) {
        r3.A05 = true;
        if (this.A09 == false) goto L6;
        this.A06.add(new C6X(this, r3));
        return;
    L6:
        this.A06.add(new C6Z(this, r3));
    }

    public final void A0a(C6Y r3) {
        if (this.A09 == false) goto L6;
        this.A05.add(new C6X(this, r3));
        return;
    L6:
        this.A05.add(new C6Z(this, r3));
    }

    public final void A0b(final C30836a r3) {
        Callable<Boolean> r1 = new CallableC30846b(this, r3);
        if (r3.A02 == true) goto L6;
        this.A05.add(r1);
        return;
    L6:
        this.A06.add(r1);
    }

    public final void A0c(C30836a r2) {
        r2.A02 = true;
        A0b(r2);
    }

    public final void A0d(JA r1) {
        this.A01 = r1;
    }
}
