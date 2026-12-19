package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.util.Base64;
import com.google.android.gms.location.LocationRequest;
import com.yy.pushsvc.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PB {
    public static byte[] A0K;
    public static final AtomicInteger A0L = null;
    public static final AtomicInteger A0M = null;
    public long A00;
    public C3439Lg A01;
    public P0 A02;
    public P9 A03;
    public PA A04;
    public RE A05;
    public boolean A06;
    public boolean A07;
    public final int A08;
    public final AbstractC3883b5 A09;
    public final C30856c A0A;
    public final C3780Yn A0B;
    public final J2 A0C;
    public final JA A0D;
    public final C3535Oy A0E;
    public final TE A0F;
    public final PM A0G;
    public final PN A0H;
    public final String A0I;
    public final LinkedList<P8> A0J;

    public static String A0A(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0K, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 2);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0K = new byte[]{37, Utf8.REPLACEMENT_BYTE, 39, 56, 62, 39, 57, 13, 34, 40, 62, 35, 37, 40, 5, 34, 56, 41, 62, 42, 45, 47, 41, 5, 0, 54, 1, 20, 11, 22, 16, 13, 10, 3, 34, 13, 10, 13, 23, 12, 1, 0, 76, 67, 65, 23, 67, 77, 95, 96, 101, 83, 100, 113, 110, 115, 117, 104, 111, 102, 82, 117, 96, 115, 117, 100, 101, 41, 38, 36, 114, 38, 40, 58, 34, 55, 55, 34, 32, 43, 38, 39, 20, 21, 13, 54, 46, 10, 9, 28, 11, 0, 13, 12, 46, 26, 9, 5, 13, 44, 9, 28, 9, 84, 66, 69, 69, 82, 89, 67, 96, 97, 121, 66, 90, 48, 36, 55, 59, 51, 37, 120, 121, 86, 116, 99, 126, 97, 126, 99, 110, 71, 118, 98, 100, 114, 115, Utf8.REPLACEMENT_BYTE, 48, 50, 100, 48, 62, 44, 36, 37, 10, 40, Utf8.REPLACEMENT_BYTE, 34, 61, 34, Utf8.REPLACEMENT_BYTE, 50, 25, 46, 56, 62, 38, 46, 47, 99, 108, 110, 56, 108, 98, 112, 83, 82, 127, 80, 83, 79, 89, 122, 73, 80, 80, 79, 95, 78, 89, 89, 82, 106, 85, 89, 75, 20, 27, 25, 79, 27, 21, 67, 66, 106, 89, 64, 64, 95, 79, 94, 73, 73, 66, 122, 69, 73, 91, 4, 11, 9, 95, 11, 5, 72, 73, 113, 70, 75, 82, 66, 117, 66, 70, 67, 15, 0, 2, 84, 0, 11, 7, 0, 2, 84, 0, 11, 7, 0, 2, 84, 0, 14, 28, 120, 121, 65, 118, 123, 98, 114, 64, 101, 126, 99, 99, 114, 121, Utf8.REPLACEMENT_BYTE, 48, 50, 100, 48, 59, 55, 48, 50, 100, 48, 62, 44, 106, 124, 122, 118, 119, 125, 70, 122, 113, 120, 119, 119, 124, 117, 20, 2, 19, 38, 18, 19, 15, 44, 2, 30, 79, 64, 66, 20, 64, 75, 64, 66, 20, 64, 78, 92, 77, 91, 74, 124, 95, 77, 91, 8, 10, 127, 77, 77, 91, 74, 77, 22, 25, 27, 77, 25, 18, 25, 27, 77, 25, 23, 2, 20, 5, 51, 16, 2, 20, 71, 69, 50, 30, 31, 23, 24, 22, 89, 86, 84, 2, 86, 93, 86, 84, 2, 86, 88, 57, 34, 57, 44, 33, 26, 27, 3, 56, 32, 38, 33, Utf8.REPLACEMENT_BYTE, 29, 2, 15, 14, 4, 46, 29, 14, 5, 31, 67, 76, 78, 24, 76, 71, 75, 76, 78, 24, 76, 71, 75, 76, 78, 24, 76, 66, 80, 14, 17, 29, 15, 42, 29, 25, 28, 1, 44, 23, 43, 16, 23, 15, 80, 95, 93, 11, 95, 81, 67};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 21
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0i(Map<String, String> r20) {
        String r4 = A0A(87, 16, 106);
        if (r20.containsKey(r4) == false) goto L21;
        if (C3369Ih.A1X(this.A0B) == false) goto L21;
        JSONArray r0 = new JSONArray(r20.get(r4));     // Catch: Exception -> L18
        ArrayList r7 = new ArrayList();     // Catch: Exception -> L18
        int r3 = 0;
    L8:
        if (r3 >= r0.length()) goto L15;
        JSONArray r1 = new JSONArray(r0.getString(r3));     // Catch: Exception -> L18
        String r10 = r1.getString(0);     // Catch: Exception -> L18
        String r9 = r1.getString(1);     // Catch: Exception -> L18
        String r8 = r1.getString(2);     // Catch: Exception -> L18
        String r2 = r1.getString(3);     // Catch: Exception -> L18
        if (r10 == null) goto L14;
        if (r9 == null) goto L14;
        if (r8 == null) goto L14;
        SZ r11 = new SZ(this.A09.A12(), Long.parseLong(r10), Long.parseLong(r9), Long.parseLong(r8));     // Catch: Exception -> L18
        r11.A06(Long.parseLong(r2));     // Catch: Exception -> L18
        r7.add(r11);     // Catch: Exception -> L18
    L14:
        r3 = r3 + 1;     // Catch: Exception -> L18
        goto L8
    L15:
        String r12 = SY.A04(r7);     // Catch: Exception -> L18
        HashMap r5 = new HashMap();     // Catch: Exception -> L18
        r5.put(A0A(115, 6, 84), r12);     // Catch: Exception -> L18
        if (r12 == null) goto L21;
        this.A0C.AA1(this.A09.A12(), r5);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        AnonymousClass89 r13 = this.A0B.A07();
        C8B r6 = new C8B(e);
        r13.A9a(A0A(274, 14, 27), BuildConfig.VERSION_CODE, r6);
    L21:
        if (r20.containsKey(r4) == false) goto L23;
        r20.remove(r4);
    L23:
        this.A0C.A9Z(this.A09.A12(), new C3493Ni(r20).A03(this.A05).A05());
    }

    static {
        A0D();
        A0M = new AtomicInteger();
        A0L = new AtomicInteger();
    }

    public PB(C3780Yn r17, AbstractC3883b5 r18, J2 r19, int r20) {
        this.A0J = new LinkedList();
        this.A01 = new C3439Lg();
        this.A07 = true;
        this.A06 = false;
        this.A00 = -1;
        this.A0B = r17;
        this.A0C = r19;
        this.A09 = r18;
        this.A08 = r20;
        this.A0F = new TE(this, r17);
        C30856c r12 = new C30856c(r17);
        this.A0A = r12;
        JA r13 = new JA(r18.A12(), r19);
        this.A0D = r13;
        C3535Oy r8 = new C3535Oy(r18.A0S(), r18.A0x().A0D().A08(), r20);
        this.A0E = r8;
        String r9 = UUID.randomUUID().toString();
        this.A0I = r9;
        this.A0H = PO.A00(r17, r18.A0V(), r12, r13, r8, A0H());
        this.A0G = new PM(r17, this, r19, r8, r9, r18.A12());
    }

    public static /* synthetic */ long A00(PB r1) {
        return r1.A00;
    }

    public static /* synthetic */ AbstractC3883b5 A01(PB r0) {
        return r0.A09;
    }

    public static /* synthetic */ C30856c A02(PB r0) {
        return r0.A0A;
    }

    public static /* synthetic */ C3780Yn A03(PB r0) {
        return r0.A0B;
    }

    public static /* synthetic */ JA A04(PB r0) {
        return r0.A0D;
    }

    public static /* synthetic */ C3535Oy A05(PB r0) {
        return r0.A0E;
    }

    public static /* synthetic */ P0 A06(PB r0) {
        return r0.A02;
    }

    public static /* synthetic */ P9 A07(PB r0) {
        return r0.A03;
    }

    public static /* synthetic */ PA A08(PB r0) {
        return r0.A04;
    }

    public static /* synthetic */ PN A09(PB r0) {
        return r0.A0H;
    }

    public static AtomicInteger A0B() {
        return A0L;
    }

    private void A0C() {
        A0F(new P8(A0A(288, 22, 101), new String[]{this.A0I, A0A(1, 6, 11)}));
        String assets = Base64.encodeToString(this.A0H.A04.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets2 = this.A0I;
        A0F(new P8(A0A(310, 26, 60), new String[]{assets, assets2}));
    }

    private synchronized void A0E() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A06 == true) goto L6;
    L12:
        monitor-exit(this);
        return;
    L6:
        if (this.A0J.isEmpty() == true) goto L12;
        P8 r4 = this.A0J.poll();     // Catch: Throwable -> L14
        if (r4 == null) goto L6;
        this.A0F.A05(String.format(Locale.US, r4.A00, r4.A02));     // Catch: Throwable -> L14
        if (r4.A01 == false) goto L6;
        this.A0D.A04(J9.A0L, null);     // Catch: Throwable -> L14
        this.A0B.A0E().A5G(r4.A00);     // Catch: Throwable -> L14
        goto L6
    }

    private synchronized void A0F(P8 r2) {
        monitor-enter(this);
        this.A0J.offer(r2);     // Catch: Throwable -> L6
        A0E();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void A0G(PB r0) {
        r0.A0E();
    }

    private boolean A0H() {
        return !A0I();
    }

    private boolean A0I() {
        return C3369Ih.A2R(this.A0B, C3585Qw.A03());
    }

    public static /* synthetic */ boolean A0J(PB r0, boolean r1) {
        r0.A06 = r1;
        return r1;
    }

    public final JA A0K() {
        return this.A0D;
    }

    public final C3439Lg A0L() {
        return this.A01;
    }

    public final C3535Oy A0M() {
        return this.A0E;
    }

    public final P0 A0N() {
        return this.A02;
    }

    public final TE A0O() {
        return this.A0F;
    }

    public final void A0P() {
        A0F(new P8(A0A(23, 26, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), new String[]{this.A0I}));
    }

    public final void A0Q() {
        A0F(new P8(A0A(49, 25, 3), new String[]{this.A0I}));
    }

    public final void A0R() {
        this.A07 = true;
    }

    public final void A0S() {
        this.A07 = false;
    }

    public final void A0T() {
        A0F(new P8(A0A(121, 23, 21), new String[]{this.A0I}));
    }

    public final void A0U() {
        A0F(new P8(A0A(168, 27, 62), new String[]{this.A0I}));
    }

    public final void A0V() {
        A0F(new P8(A0A(195, 22, 46), new String[]{this.A0I}));
    }

    public final void A0W() {
        A0F(new P8(A0A(404, 22, 122), new String[]{this.A0I}));
    }

    public final void A0X() {
        if (Build.VERSION.SDK_INT <= 16) goto L5;
        this.A0F.addJavascriptInterface(this.A0G, A0A(7, 16, 78));
    L5:
        this.A0D.A04(J9.A0O, null);
        String r4 = this.A0H.A00;
        this.A0F.loadUrl(r4);
        this.A00 = System.currentTimeMillis();
        JSONObject r3 = new JSONObject();
        String url = A0A(372, 3, 81);     // Catch: JSONException -> L9
        r3.put(url, r4);     // Catch: JSONException -> L9
        String url2 = A0A(103, 12, 53);     // Catch: JSONException -> L9
        r3.put(url2, PC.A00());     // Catch: JSONException -> L9
        String url3 = A0A(362, 10, 79);     // Catch: JSONException -> L9
        r3.put(url3, A0M.getAndIncrement());     // Catch: JSONException -> L9
        String url4 = A0A(74, 13, 65);     // Catch: JSONException -> L9
        r3.put(url4, A0L);     // Catch: JSONException -> L9
    L7:
        String r1 = r3.toString();
        this.A0B.A0E().A5M(r1);
        A0C();
    }

    public final void A0Y() {
        A0F(new P8(A0A(144, 24, 73), new String[]{this.A0I}));
    }

    public final void A0Z(C3439Lg r1) {
        this.A01 = r1;
    }

    public final void A0a(P0 r1) {
        this.A02 = r1;
    }

    public final void A0b(P9 r1) {
        this.A03 = r1;
    }

    public final void A0c(PA r1) {
        this.A04 = r1;
    }

    public final void A0d(TD r2) {
        this.A0G.A0N(r2);
    }

    public final void A0e(RE r1) {
        this.A05 = r1;
    }

    public final void A0f(String r5) {
        A0F(new P8(A0A(247, 27, 21), new String[]{this.A0I, r5}));
    }

    public final void A0g(String r5, String r6) {
        A0F(new P8(A0A(217, 30, 37), new String[]{this.A0I, r5, r6}));
    }

    public final void A0h(String r6, JSONObject r7) {
        A0F(new P8(A0A(375, 29, LocationRequest.PRIORITY_NO_POWER), new String[]{this.A0I, r6, r7.toString()}, false));
    }

    public final void A0j(JSONObject r7) {
        String r1 = Base64.encodeToString(r7.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets = this.A0I;
        A0F(new P8(A0A(336, 26, 115), new String[]{r1, assets}));
    }

    public final boolean A0k() {
        return this.A0G.A0O();
    }

    public final boolean A0l() {
        return this.A07;
    }
}
