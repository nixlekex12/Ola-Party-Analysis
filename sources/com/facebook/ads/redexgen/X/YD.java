package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YD implements C8w {
    public static byte[] A03;
    public static final String A04 = null;
    public final C3779Ym A00;
    public final AnonymousClass97<C3385Iz> A01;
    public final AnonymousClass97<C3385Iz> A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 70);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A03 = new byte[]{102, 100, 43, 34, 100, 48, 61, 52, 33, 126, 100, 24, 61, 28, 47, 60, 55, 45, 10, 45, 54, 43, 56, 62, 60, 11, 60, 58, 54, 43, 61, 29, 56, 45, 56, 59, 56, 42, 60, 105, 72, 65, 72, 89, 72, 73, 13, 72, 91, 72, 67, 89, 23, 13, 15, 66, 101, 109, 104, 97, 96, 36, 112, 107, 36, 103, 104, 97, 101, 118, 36, 97, 114, 97, 106, 112, 119, 36, 119, 112, 107, 118, 101, 99, 97, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 67, 66, 84, 66, 85, 78, 70, 75, 78, 93, 66, 7, 70, 73, 7, 66, 81, 66, 73, 83, 7, 65, 85, 72, 74, 7, 67, 70, 83, 70, 69, 70, 84, 66, 7, 107, 76, 68, 65, 72, 73, 13, 89, 66, 13, 64, 66, 91, 72, 13, 72, 91, 72, 67, 89, 94, 13, 75, 95, 66, 64, 13, 68, 67, 0, 75, 65, 68, 74, 69, 89, 13, 94, 89, 66, 95, 76, 74, 72, 13, 79, 76, 78, 70, 13, 89, 66, 13, 72, 91, 72, 67, 89, 94, 13, 73, 76, 89, 76, 79, 76, 94, 72, 118, 81, 89, 92, 85, 84, 16, 68, 95, 16, 64, 81, 66, 67, 85, 16, 81, 94, 16, 85, 70, 85, 94, 68, 16, 86, 66, 95, 93, 16, 89, 94, 29, 86, 92, 89, 87, 88, 68, 16, 67, 68, 95, 66, 81, 87, 85, 123, 92, 84, 81, 88, 89, 29, 73, 82, 29, 79, 88, 92, 89, 29, 73, 85, 88, 29, 83, 72, 80, 95, 88, 79, 29, 82, 91, 29, 88, 75, 88, 83, 73, 78, 29, 91, 79, 82, 80, 29, 89, 92, 73, 92, 95, 92, 78, 88, 12, 43, 35, 38, 47, 46, 106, 62, 37, 106, 57, 47, 56, 35, 43, 38, 35, 48, 47, 106, 43, 46, 106, 47, 60, 47, 36, 62, 105, 78, 70, 76, 73, 71, 72, 84, 13, 97, 68, 101, 86, 69, 78, 84, 115, 84, 79, 82, 65, 71, 69, 114, 69, 67, 79, 82, 68, 100, 65, 84, 65, 66, 65, 83, 69, 56, 15, 9, 5, 24, 14, 74, 14, 11, 30, 11, 8, 11, 25, 15, 74, 12, 11, 3, 6, 31, 24, 15, 74, 5, 9, 9, 31, 24, 24, 15, 14, 74, 29, 2, 15, 4, 74, 24, 15, 11, 14, 3, 4, 13, 74, 15, 28, 15, 4, 30, 25, 68, 61, 40, 40, 57, 49, 44, 40, 28, 25, 12, 25, 47, 34, 95, 72, 78, 66, 95, 73, 114, 73, 76, 89, 76, 79, 76, 94, 72, 65, 87, 65, 65, 91, 93, 92, 109, 91, 86, 46, 56, 46, 46, 52, 50, 51, 2, 41, 52, 48, 56, 100, 121, 125, 117, 49, 42, 46, 32, 43, 88, 85, 92, 73, 12, 23, 18, 23, 22, 14, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final int A0B(int r13, Set<String> r14, Set<String> r15) {
        String r7 = A00(412, 7, 26);
        int r11 = 0;
        int[] r2 = new int[30];
        byte[] r1 = new byte[30000];
        LinkedList r3 = new LinkedList();
        r3.add(this.A02.A5f(r1, r2));     // Catch: C9G -> L49
        List<JSONObject> r6 = A01(new LinkedList(), r1, r2);     // Catch: C9G -> L49
    L5:
        if (((AnonymousClass96) r3.getLast()).AAK() == false) goto L7;
        Arrays.fill(r2, 0);     // Catch: C9G -> L49
        r3.add(this.A02.A5f(r1, r2));     // Catch: C9G -> L49
        r6 = A01(r6, r1, r2);     // Catch: C9G -> L49
        goto L5
    L7:
        Iterator<JSONObject> r10 = r6.iterator();     // Catch: C9G -> L49
    L8:
        if (r10.hasNext() == false) goto L39;
        JSONObject r8 = r10.next();     // Catch: C9G -> L49
        String r9 = r8.getString(A00(423, 2, 0));     // Catch: JSONException -> L32 C9G -> L49
    L51:
        e = e;
    L53:
        if (this.A00.A04().A8z() == false) goto L55;
        Log.e(A04, A00(130, 68, 107), e);
    L55:
        A05(C8A.A2L, e);
    L56:
        return r11;
    L30:
        e = e;
    L63:
    L47:
        e = e;
        goto L53
    L34:
        if (this.A00.A04().A8z() == false) goto L36;
        Log.e(A04, A00(198, 47, 118), e);     // Catch: C9G -> L47
    L36:
        A05(C8A.A2P, e);     // Catch: C9G -> L47
        goto L8
    L13:
        if (r14.contains(r9) == true) goto L14;
        if (r15.contains(r9) == false) goto L8;
        if (this.A00.A04().A8z() == false) goto L27;
        String r0 = A00(39, 16, 107) + r9 + A00(0, 11, 2) + r8.optString(A00(471, 4, 106), A00(475, 7, 63));     // Catch: JSONException -> L28 C9G -> L47
    L27:
        r10.remove();     // Catch: JSONException -> L28 C9G -> L47
    L28:
        e = e;
        goto L63
    L14:
        int r4 = r8.getInt(r7) + 1;     // Catch: JSONException -> L30 C9G -> L51
        if (r4 < r13) goto L67;
        r11 = r11 + 1;     // Catch: JSONException -> L30 C9G -> L51
    L19:
        r10.remove();     // Catch: JSONException -> L20 C9G -> L37
        goto L8
    L67:
        r8.put(r7, r4);     // Catch: JSONException -> L20 C9G -> L37
        this.A01.AGb(A09(r8));     // Catch: JSONException -> L20 C9G -> L37
    L37:
        e = e;
    L20:
        e = e;
    L32:
        e = e;
        goto L63
    L39:
        Iterator<JSONObject> r5 = r6.iterator();     // Catch: C9G -> L47
    L41:
        if (r5.hasNext() == false) goto L43;
        this.A02.AGb(A09(r5.next()));     // Catch: C9G -> L47
        goto L41
    L43:
        Iterator r12 = r3.iterator();     // Catch: C9G -> L47
    L44:
        if (r12.hasNext() == false) goto L56;
        ((AnonymousClass96) r12.next()).A52();     // Catch: C9G -> L47
    L49:
        e = e;
        goto L53
    }

    static {
        A03();
        A04 = YD.class.getSimpleName();
    }

    public YD(C3779Ym r4) throws IOException {
        this.A00 = r4;
        this.A01 = new YA(AnonymousClass94.A00(A00(11, 28, 31), r4), new YF(this));
        this.A02 = new YA(AnonymousClass94.A00(A00(322, 37, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), r4), new YE(this));
    }

    private List<JSONObject> A01(List<JSONObject> r10, byte[] r11, int[] r12) {
        int r8 = 0;
        int r7 = r12.length;
        int r6 = 0;
    L3:
        if (r6 >= r7) goto L6;
        int r5 = r12[r6];
        if (r5 == 0) goto L6;
        r10.add(A02(r11, r8, r5));     // Catch: JSONException -> L8
    L13:
        r8 = r8 + r5;
        r6 = r6 + 1;
    L8:
        jsone = move-exception;
        if (this.A00.A04().A8z() == false) goto L12;
        Log.e(A04, A00(85, 45, 97), jsone);
    L12:
        int start = C8A.A2P;
        A05(start, jsone);
    L6:
        return r10;
    }

    public static JSONObject A02(byte[] r1, int r2, int r3) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(r1, r2, r2 + r3)));
    }

    private void A04(int r6, String r7) {
        C8B r4 = new C8B(r7);
        r4.A05(1);
        this.A00.A07().A9b(A00(425, 15, 107), r6, r4);
    }

    private void A05(int r6, Throwable r7) {
        AnonymousClass89 r4 = this.A00.A07();
        C8B r3 = new C8B(r7);
        r4.A9a(A00(425, 15, 107), r6, r3);
    }

    public static /* synthetic */ void A06(YD r0, int r1, String r2) {
        r0.A04(r1, r2);
    }

    public static byte[] A07(C31087f r6, String r7, C3385Iz r8) {
        JSONObject r4 = new JSONObject();
        r4.put(A00(423, 2, 0), r7);     // Catch: JSONException -> L4
        r4.put(A00(466, 5, 3), r8.A08());     // Catch: JSONException -> L4
        r4.put(A00(471, 4, 106), r8.A06().toString());     // Catch: JSONException -> L4
        r4.put(A00(462, 4, 86), C3438Lf.A02(r8.A04()));     // Catch: JSONException -> L4
        r4.put(A00(450, 12, 27), C3438Lf.A02(r8.A03()));     // Catch: JSONException -> L4
        r4.put(A00(440, 10, 116), r8.A07());     // Catch: JSONException -> L4
        r4.put(A00(419, 4, 62), new JSONObject(r8.A09()));     // Catch: JSONException -> L4
        r4.put(A00(412, 7, 26), 0);     // Catch: JSONException -> L4
    L9:
        return r4.toString().getBytes();
    L4:
        e = move-exception;
        if (r6.A04().A8z() == false) goto L9;
        Log.e(A04, A00(294, 28, 12), e);
        goto L9
    }

    public static /* synthetic */ byte[] A08(C31087f r0, String r1, C3385Iz r2) {
        return A07(r0, r1, r2);
    }

    public static byte[] A09(JSONObject r0) {
        return r0.toString().getBytes();
    }

    public final int A0A() {
        return this.A01.A7n();
    L4:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L12;
        Log.e(A04, A00(245, 49, 123), e);
        return 0;
    L12:
        return 0;
    }

    public final List<JSONObject> A0C(int r8) {
        int totalFetched = 0;
        if (r8 != (-1)) goto L5;
        totalFetched = 1;
        r8 = 30;
    L5:
        int[] eventSizes = new int[r8];
        byte[] r4 = new byte[r8 * 1000];
        List<JSONObject> r5 = new LinkedList();
        LinkedList r3 = new LinkedList();
        AnonymousClass96 r0 = this.A01.A5f(r4, eventSizes);     // Catch: C9G -> L23
        r3.add(r0);     // Catch: C9G -> L23
        int r2 = r0.A5g();     // Catch: C9G -> L23
        r5 = A01(r5, r4, eventSizes);     // Catch: C9G -> L23
    L7:
        boolean noLimit = r0.AAK();     // Catch: C9G -> L23
        if (noLimit == false) goto L15;
        if (r2 < r8) goto L11;
        if (totalFetched == 0) goto L15;
    L11:
        if (totalFetched == 0) goto L13;
        Arrays.fill(eventSizes, 0);     // Catch: C9G -> L23
    L14:
        r0 = this.A01.A5f(r4, eventSizes);     // Catch: C9G -> L23
        r3.add(r0);     // Catch: C9G -> L23
        r5 = A01(r5, r4, eventSizes);     // Catch: C9G -> L23
        goto L7
    L13:
        eventSizes = new int[r8 - r2];     // Catch: C9G -> L23
    L15:
        Iterator<JSONObject> r6 = r5.iterator();     // Catch: C9G -> L23
    L16:
        boolean noLimit2 = r6.hasNext();     // Catch: C9G -> L23
        if (noLimit2 == false) goto L19;
        JSONObject r1 = r6.next();     // Catch: C9G -> L23
        this.A02.AGb(A09(r1));     // Catch: C9G -> L23
        goto L16
    L19:
        Iterator r7 = r3.iterator();     // Catch: C9G -> L23
    L20:
        boolean noLimit3 = r7.hasNext();     // Catch: C9G -> L23
        if (noLimit3 == false) goto L28;
        ((AnonymousClass96) r7.next()).A52();     // Catch: C9G -> L23
    L28:
        return r5;
    L23:
        e = move-exception;
        boolean noLimit4 = this.A00.A04().A8z();
        if (noLimit4 == false) goto L27;
        Log.e(A04, A00(359, 53, 44), e);
    L27:
        A05(C8A.A2M, e);
        goto L28
    }

    @Override // com.facebook.ads.redexgen.X.C8w
    public final void A4J() {
        this.A01.clear();     // Catch: C9G -> L3
        this.A02.clear();     // Catch: C9G -> L3
        return;
    L3:
        e = move-exception;
        if (this.A00.A04().A8z() == false) goto L7;
        Log.e(A04, A00(55, 30, 66), e);
    L7:
        A05(C8A.A2J, e);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8t != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C8w
    public final void AHE(final C3385Iz r5, final AbstractC31438t<String> r6) {
        Executor r3 = ExecutorC3452Lt.A07;
        final AnonymousClass97<C3385Iz> r2 = this.A01;
        final C3779Ym r0 = this.A00;
        AbstractC3449Lq.A00(r3, new AsyncTaskC31468x(r5, r6, r2, r0), new Void[0]);
    }
}
