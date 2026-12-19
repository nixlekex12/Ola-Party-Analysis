package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3391Jh implements RK {
    public static byte[] A07;
    public static String[] A08;
    public static final String A09 = null;
    public AnonymousClass89 A00;
    public Executor A01;
    public boolean A02;
    public RP A03;
    public final RU A04;
    public final RZ A05;
    public final InterfaceC3589Ra A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final RJ A01(RW r10) throws RX {
        String r7 = A07(220, 7, 7);
        HttpURLConnection r4 = null;
        C3396Jm r3 = null;
        boolean r8 = false;
        this.A02 = false;     // Catch: Exception -> L45 Throwable -> L83
        if (L0.A04() == false) goto L14;
        Proxy r1 = A09();     // Catch: Exception -> L45 Throwable -> L83
    L6:
        HttpURLConnection r5 = A08(r10.A05(), r1);     // Catch: Exception -> L45 Throwable -> L83
        A0H(r5, r10);     // Catch: Exception -> L45 Throwable -> L83
        A0G(r5, r10);     // Catch: Exception -> L45 Throwable -> L83
        if (this.A06.A98() == false) goto L9;
        this.A06.A9y(r5, r10.A06());     // Catch: Exception -> L45 Throwable -> L83
    L9:
        r5.connect();     // Catch: Exception -> L45 Throwable -> L83
        this.A02 = true;     // Catch: Exception -> L45 Throwable -> L83
        Set<String> r6 = this.A03.A01();     // Catch: Exception -> L45 Throwable -> L83
        Set<String> r2 = this.A03.A02();     // Catch: Exception -> L45 Throwable -> L83
        if (r6 != null) goto L12;
    L16:
        boolean r9 = false;
    L17:
        if (r2 == null) goto L22;
        if (r2.isEmpty() == true) goto L22;
        r8 = true;
    L22:
        if ((r5 instanceof HttpsURLConnection) == false) goto L31;
        if (r9 == true) goto L95;
        if (r8 == false) goto L31;
    L95:
        AbstractC3590Rb.A03((HttpsURLConnection) r5, r6, r2);     // Catch: Exception -> L26 CertificateException -> L28 Throwable -> L83
    L28:
        e = move-exception;
        this.A00.AA2(r7, C8A.A1z, new C8B(e));     // Catch: Exception -> L45 Throwable -> L83
    L26:
        e = move-exception;
        this.A00.AA2(r7, C8A.A1y, new C8B(e));     // Catch: Exception -> L45 Throwable -> L83
    L31:
        if (r5.getDoOutput() == false) goto L36;
        if (r10.A06() == null) goto L36;
        A00(r5, r10.A06());     // Catch: Exception -> L45 Throwable -> L83
    L36:
        if (r5.getDoInput() == false) goto L38;
        C3396Jm r11 = A06(r5);     // Catch: Exception -> L45 Throwable -> L83
    L40:
        if (this.A06.A98() == false) goto L42;
        this.A06.A9z(r11);
    L42:
        if (r5 == null) goto L44;
        r5.disconnect();
    L44:
        return r11;
    L38:
        r11 = new C3396Jm(r5, null);     // Catch: Exception -> L45 Throwable -> L83
        goto L40
    L12:
        if (r6.isEmpty() == true) goto L16;
        r9 = true;
        goto L17
    L14:
        r1 = null;
    L45:
        e = move-exception;
        r3 = A05(null);     // Catch: Exception -> L57 Throwable -> L71
        if (r3 == null) goto L97;
        if (r3.A83() <= 0) goto L97;
        if (this.A06.A98() == false) goto L53;
        this.A06.A9z(r3);
    L53:
        if (0 == 0) goto L55;
        r4.disconnect();
    L55:
        return r3;
    L97:
        throw new RX(e, r3);     // Catch: Throwable -> L83
    L57:
        Log.e(getClass().getSimpleName(), A07(117, 13, 53), e);     // Catch: Throwable -> L71
        if (r3 == null) goto L82;
        if (r3.A83() <= 0) goto L82;
        if (this.A06.A98() == false) goto L66;
        InterfaceC3589Ra r12 = this.A06;
        String[] r13 = A08;
        if (r13[0].charAt(28) == r13[2].charAt(28)) goto L70;
        String[] r14 = A08;
        r14[0] = "IlkFDbfWlXmKaUvETbHYmdNk6OEHYi1H";
        r14[2] = "BN3YcSqfdOqAJI6hng3gZMbRThXyngdJ";
        r12.A9z(r3);
        goto L66
    L70:
        throw new RuntimeException();
    L66:
        if (0 == 0) goto L68;
        r4.disconnect();
    L68:
        return r3;
    L82:
        throw new RX(e, r3);     // Catch: Throwable -> L83
    L71:
        if (r3 == null) goto L98;
        if (r3.A83() <= 0) goto L98;
        if (this.A06.A98() == false) goto L77;
        this.A06.A9z(r3);
    L77:
        if (0 == 0) goto L79;
        r4.disconnect();
    L79:
        return r3;
    L98:
        throw new RX(e, r3);     // Catch: Throwable -> L83
    L83:
        th = move-exception;
        if (this.A06.A98() == false) goto L87;
        this.A06.A9z(r3);
    L87:
        if (0 == 0) goto L89;
        r4.disconnect();
    L89:
        throw th;
    }

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A07 = new byte[]{16, 18, 55, 58, 95, 55, 53, 74, 71, 14, 74, 72, 15, 76, 90, 93, 67, 15, 14, 71, 93, 14, 64, 65, 90, 14, 79, 14, 88, 79, 66, 71, 74, 14, 123, 124, 98, 14, 65, 72, 14, 94, 102, 106, 9, 30, 106, 119, 106, 28, 16, 98, 100, 16, 13, 16, 55, 59, 111, 105, 98, 114, 117, 124, 59, 81, 17, 59, 50, Utf8.REPLACEMENT_BYTE, 46, 45, 59, 58, 94, 42, 55, 51, 59, 94, 67, 94, 1, 35, 50, 50, 47, 40, 33, 102, 50, 46, 35, 102, 46, 50, 50, 54, 102, 52, 35, 53, 54, 41, 40, 53, 35, 102, 50, 47, 43, 35, 34, 102, 41, 51, 50, 38, 13, 28, 31, 7, 26, 3, 72, 13, 26, 26, 7, 26, 34, 35, 49, 90, 79, 122, 107, 107, 119, 114, 120, 122, 111, 114, 116, 117, 52, 99, 54, 108, 108, 108, 54, 125, 116, 105, 118, 54, 110, 105, 119, 126, 117, 120, 116, 127, 126, 127, 32, 120, 115, 122, 105, 104, 126, 111, 38, 78, 79, 93, 54, 35, 47, 57, 62, 32, 108, 97, 39, 108, 97, 37, 24, 4, 4, 0, 94, 0, 2, 31, 8, 9, 56, 31, 3, 4, 127, 99, 99, 103, 57, 103, 101, 120, 111, 110, 71, 120, 101, 99, 52, Utf8.REPLACEMENT_BYTE, 46, 45, 53, 40, 49};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final RJ A0J(RW r30) throws RX {
        int r7 = 0;
        long r1 = System.currentTimeMillis();
        int r6 = r30.A02().A01();
        long r9 = r30.A02().A03();
        long r16 = System.currentTimeMillis() + ((long) r30.A02().A04());
    L3:
        long r3 = 0;
        if (A08[5].length() != 28) goto L6;
        A08[5] = "uw7CndVwumsNWx3tR5uVNB4kWYqq";
        if (r7 >= r6) goto L64;
        if (r16 <= System.currentTimeMillis()) goto L64;
    L21:
        e = move-exception;
        if (A0I(e, r1, r30) == true) goto L25;
    L27:
        RZ r14 = this.A05;
        if (A08[5].length() == 28) goto L36;
        A08[4] = "RTCgSwX4E1qAS9DeUF79c1CzYGzjCcSq";
        if (r14.ABU(e) == false) goto L40;
    L32:
        if (r7 >= (r6 - 1)) goto L40;
        if (r9 <= 0) goto L26;
        Thread.sleep(r9);     // Catch: InterruptedException -> L58
    L58:
        e = move-exception;
        AnonymousClass89 r8 = this.A00;
        long r10 = System.currentTimeMillis() - r1;
        if (r30.A04 != null) goto L63;
    L61:
        r8.A9t(r1, r10, 0, r3, 0, e);
        throw e;
    L63:
        r3 = r30.A04.length;
    L26:
        r7 = r7 + 1;
    L40:
        RJ r11 = e.A00();
        AnonymousClass89 r12 = this.A00;
        long r13 = System.currentTimeMillis() - r1;
        if (r11 != null) goto L43;
    L44:
        long r4 = 0;
    L46:
        if (r30.A04 != null) goto L53;
        long r15 = 0;
    L48:
        if (r11 != null) goto L52;
        int r17 = 0;
    L50:
        r12.A9t(r1, r13, r4, r15, r17, e);
        throw e;
    L52:
        r17 = r11.A83();
        goto L50
    L53:
        r15 = r30.A04.length;
        goto L48
    L43:
        if (r11.A68() == null) goto L44;
        byte[] r18 = r11.A68();
        String[] r19 = A08;
        if (r19[3].length() == r19[6].length()) goto L6;
        String[] r20 = A08;
        r20[3] = "kZCGiI5zGihRv0GXktBIsysHbk9bX5";
        r20[6] = "FynZg164G";
        r4 = r18.length;
        goto L46
    L36:
        A08[4] = "QCV1DKlppK5B8d9XgS0nl0pavHf";
        if (r14.ABU(e) == false) goto L40;
    L25:
        if (r7 >= (r6 - 1)) goto L27;
    L12:
        if (this.A06.A98() == false) goto L14;
        String r0 = (r7 + 1) + A07(37, 4, 115) + r6 + A07(56, 9, 70) + r30.A05();     // Catch: RX -> L21
    L14:
        r1 = System.currentTimeMillis();     // Catch: RX -> L21
        RJ r110 = A01(r30);     // Catch: RX -> L21
        if (r110 == null) goto L26;
        AnonymousClass89 r5 = this.A00;     // Catch: RX -> L21
        long r21 = System.currentTimeMillis() - r1;     // Catch: RX -> L21
        long r111 = r110.A68().length;     // Catch: RX -> L21
        if (r30.A04 != null) goto L19;
        long r112 = 0;
    L20:
        r5.A9t(r1, r21, r111, r112, r110.A83(), null);     // Catch: RX -> L21
        return r110;
    L19:
        r112 = r30.A04.length;     // Catch: RX -> L21
    L64:
        AnonymousClass89 r22 = this.A00;
        long r113 = System.currentTimeMillis() - r1;
        if (r30.A04 != null) goto L69;
        long r23 = 0;
    L67:
        long r24 = r1;
        r22.A9t(r24, r113, 0, r23, 0, new TimeoutException(A07(82, 35, 27)));
        return null;
    L69:
        r23 = r30.A04.length;
    L6:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"Z3ZBH3trhaxMswGoeO0i3WMhBsCqcWgs", "P814sFImmOC", "INcscN3Z5kcfIuBeknVxelrdNm8ANoXs", "RvJjsajerkLdUat3TDI8NPR3DDSWtO", "ZLSXhw", "wxtWSqUF9a7Aw2d1StIocmcoa4QX", "58xAXbC3p", "Zj1UZNXOzFX"};
        A0A();
        A09 = RK.class.getSimpleName();
    }

    public C3391Jh(RP r3, AnonymousClass89 r4, Executor r5) {
        this.A04 = new C3402Js();
        A0B();
        this.A03 = r3;
        final JN r1 = new JN(r3.A04());
        this.A06 = r1;
        this.A05 = new AnonymousClass76(this, r1);
        this.A01 = r5;
        this.A00 = r4;
    }

    private final int A00(HttpURLConnection r3, byte[] r4) throws Exception {
        OutputStream r1 = null;
        r1 = this.A05.ADq(r3);     // Catch: Throwable -> L10
        if (r1 == null) goto L6;
        this.A05.AHG(r1, r4);     // Catch: Throwable -> L10
    L6:
        int r0 = r3.getResponseCode();     // Catch: Throwable -> L10
        if (r1 != null) goto L20;
    L9:
        return r0;
    L20:
        r1.close();     // Catch: Exception -> L14
    L10:
        th = move-exception;
        if (r1 != null) goto L16;
    L13:
        throw th;
    L16:
        r1.close();     // Catch: Exception -> L15
        goto L13
    }

    private final RJ A02(RW r5) {
        if (this.A03.A04() == false) goto L5;
        A0C(r5);
    L5:
        RJ r3 = null;
        r3 = A01(r5);     // Catch: RX -> L7 Exception -> L9
    L14:
        return r3;
    L7:
        hre = move-exception;
        this.A05.ABU(hre);
        return r3;
    L9:
        e = move-exception;
        this.A05.ABU(new RX(e, r3));
        return r3;
    }

    private final RJ A03(String r2, RY r3, RS r4) {
        return A02(new C3398Jo(r2, r3, r4));
    }

    private final RJ A04(String r7, String r8, byte[] r9, RS r10) {
        return A02(new C3397Jn(r7, null, r8, r9, r10));
    }

    private final C3396Jm A05(HttpURLConnection r6) throws Exception {
        InputStream r4 = null;
        byte[] responseBody = null;
        r4 = r6.getErrorStream();     // Catch: Throwable -> L10
        if (r4 == null) goto L6;
        responseBody = this.A05.AEO(r4);     // Catch: Throwable -> L10
    L6:
        C3396Jm r0 = new C3396Jm(r6, responseBody);     // Catch: Throwable -> L10
        if (r4 != null) goto L23;
    L9:
        return r0;
    L23:
        r4.close();     // Catch: Exception -> L19
    L10:
        th = move-exception;
        if (A08[5].length() != 28) goto L14;
        A08[4] = "eS";
        if (r4 != null) goto L21;
    L18:
        throw th;
    L21:
        r4.close();     // Catch: Exception -> L20
        goto L18
    L14:
        throw new RuntimeException();
    }

    private final C3396Jm A06(HttpURLConnection r4) throws Exception {
        InputStream r2 = null;
        byte[] responseBody = null;
        r2 = this.A05.ADp(r4);     // Catch: Throwable -> L10
        if (r2 == null) goto L6;
        responseBody = this.A05.AEO(r2);     // Catch: Throwable -> L10
    L6:
        C3396Jm r0 = new C3396Jm(r4, responseBody);     // Catch: Throwable -> L10
        if (r2 != null) goto L16;
    L9:
        return r0;
    L16:
        r2.close();     // Catch: Exception -> L14
    L10:
        th = move-exception;
        if (r2 != null) goto L20;
    L13:
        throw th;
    L20:
        r2.close();     // Catch: Exception -> L15
        goto L13
    }

    private final HttpURLConnection A08(String r6, Proxy r7) throws IOException {
        new URL(r6);     // Catch: MalformedURLException -> L5
        TrafficStats.setThreadStatsTag(61453);
        return this.A05.ADo(r6, r7);
    L5:
        e = move-exception;
        throw new IllegalArgumentException(r6 + A07(18, 19, 115), e);
    }

    public static Proxy A09() {
        Proxy r3 = Proxy.NO_PROXY;
        String r5 = System.getProperty(A07(192, 14, 45));
        String r0 = System.getProperty(A07(206, 14, 74));
        int r4 = -1;
        if (r0 != null) goto L17;
    L6:
        boolean r6 = TextUtils.isEmpty(r5);
        String[] r2 = A08;
        String proxyAddress = r2[0];
        String portStr = r2[2];
        if (proxyAddress.charAt(28) == portStr.charAt(28)) goto L16;
        String[] r7 = A08;
        r7[3] = "UW2PAxLqNCWQ7bdKo0A7Pw4nSyNkIv";
        r7[6] = "26yRDH09B";
        if (r6 == true) goto L19;
        if (r4 > 0) goto L12;
        return r3;
    L12:
        if (r4 <= 65535) goto L14;
        return r3;
    L14:
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(r5, r4));
    L19:
        return r3;
    L16:
        throw new RuntimeException();
    L17:
        r4 = Integer.parseInt(r0);     // Catch: NumberFormatException -> L5
    L5:
        return r3;
    }

    public static synchronized void A0B() {
        monitor-enter(C3391Jh.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (CookieHandler.getDefault() != null) goto L7;
        CookieHandler.setDefault(new CookieManager());     // Catch: Throwable -> L9
    L7:
        monitor-exit(C3391Jh.class);
    }

    private void A0C(RW r8) {
        StringBuilder r4 = new StringBuilder(A07(182, 10, 17));
        boolean r5 = r8.A03().equals(RV.A06);
        String r3 = A07(41, 1, 33);
        if (r5 == true) goto L5;
    L7:
        Map<String, String> r6 = r8.A02().A06();
        String[] r2 = A08;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L10;
        String[] r7 = A08;
        r7[3] = "s0c02ga9sXqOOqZgqzjFkG4II3gfLx";
        r7[6] = "iECV1gT3x";
        Iterator<Map.Entry<String, String>> r9 = r6.entrySet().iterator();
    L13:
        if (r9.hasNext() == false) goto L15;
        Map.Entry<String, String> r10 = r9.next();
        r4.append(A07(2, 5, 74));
        r4.append(r10.getKey());
        r4.append(A07(66, 1, 118));
        r4.append(r10.getValue());
        r4.append(r3);
        goto L13
    L15:
        r4.append(A07(0, 2, 109));
        r4.append(r8.A05());
        r4.append(r3);
        String r11 = r4.toString();
        A0E(r11, 1, (r11.length() / 4000) + 1);
        return;
    L10:
        throw new RuntimeException();
    L5:
        if (r8.A06() == null) goto L7;
        r4.append(A07(7, 5, 55));
        r4.append(new String(r8.A06(), Charset.forName(A07(130, 5, 42))));
        r4.append(r3);
        goto L7
    }

    private void A0D(RW r3, RL r4) {
        this.A04.A63(this, r4, this.A01).A04(r3);
        if (this.A03.A04() == false) goto L6;
        A0C(r3);
        return;
    }

    private void A0E(String r5, int r6, int r7) {
        String r0 = A09 + A07(12, 6, 114) + r6 + A07(65, 1, 35) + r7;
        if (r5.length() <= 4000) goto L6;
        r5.substring(0, 4000);
        A0E(r5.substring(4000), r6 + 1, r7);
        return;
    }

    private void A0F(String r7, String r8, byte[] r9, RL r10, RS r11) {
        C3397Jn req = new C3397Jn(r7, null, r8, r9, r11);
        A0D(req, r10);
    }

    private void A0G(HttpURLConnection r6, RW r7) {
        Map<String, String> r4 = r7.A02().A06();
        RI r3 = r7.A02().A05();
        Iterator<String> r2 = r4.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r1 = r2.next();
        r6.setRequestProperty(r1, r4.get(r1));
        goto L4
    L6:
        if (r3 == null) goto L11;
        Map<String, String> r5 = r3.A5o(this.A03.A03());
        Iterator<String> r8 = r5.keySet().iterator();
    L9:
        if (r8.hasNext() == false) goto L14;
        String r9 = r8.next();
        r6.setRequestProperty(r9, r5.get(r9));
        goto L9
    L14:
        return;
    }

    private final void A0H(HttpURLConnection r4, RW r5) throws IOException {
        RS r1 = r5.A02();
        r4.setConnectTimeout(r1.A00());
        r4.setReadTimeout(r1.A02());
        this.A05.AE6(r4, r5.A03(), r5.A04());
    }

    private final boolean A0I(Throwable r9, long r10, RW r12) {
        RS r6 = r12.A02();
        long elapsedTime = (System.currentTimeMillis() - r10) + 10;
        if (this.A06.A98() == false) goto L6;
        String r0 = A07(67, 15, 35) + elapsedTime + A07(42, 7, 23) + r6.A00() + A07(49, 7, 109) + r6.A02();
    L6:
        if (this.A02 == true) goto L8;
        long r4 = r6.A00();
        if (A08[5].length() != 28) goto L14;
        String[] r7 = A08;
        r7[3] = "UT6xnSlzbr9JaeC9T1uoRQiwoDXC3Y";
        r7[6] = "g5URFCrsk";
        if (elapsedTime < r4) goto L18;
        return true;
    L18:
        return false;
    L14:
        throw new RuntimeException();
    L8:
        if (elapsedTime < r6.A02()) goto L10;
        return true;
    L10:
        return false;
    }

    public final RP A0K() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.RK
    @Deprecated
    public final RJ ADy(String r3, Map<String, String> parameters) {
        return A03(r3, new RY(parameters), this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.RK
    @Deprecated
    public final RJ ADz(String r5, byte[] r6) {
        RS r3 = this.A03.A00();
        return A04(r5, A07(135, 47, 70), r6, r3);
    }

    @Override // com.facebook.ads.redexgen.X.RK
    public final void AE0(String r7, byte[] r8, RL r9) {
        A0F(r7, A07(135, 47, 70), r8, r9, this.A03.A00());
    }
}
