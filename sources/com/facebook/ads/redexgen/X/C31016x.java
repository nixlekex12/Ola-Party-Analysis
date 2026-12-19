package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import com.google.android.gms.location.LocationRequest;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31016x implements InterfaceC3345Hj, InterfaceC3603Ro {
    public static byte[] A0A;
    public static String[] A0B;
    public final C31087f A00;
    public final InterfaceC31207w A01;
    public final RK A02;
    public final InterfaceC3604Rp A03;
    public final C3612Rx A04;
    public final InterfaceC3613Ry A05;
    public final String A06;
    public final List<S2> A07;
    public final Map<EnumC3599Rk, AnonymousClass74> A08;
    public final Map<EnumC3599Rk, C3358Hw> A09;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 17);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A04() throws Throwable {
        HashMap r9 = new HashMap();
        HashMap r6 = new HashMap();
        HashMap r5 = new HashMap();
        HashMap r2 = new HashMap();
        monitor-enter(this);
        Iterator<C3358Hw> r3 = this.A09.values().iterator();     // Catch: Throwable -> L45
    L6:
        if (r3.hasNext() == false) goto L11;
        C3358Hw r1 = r3.next();     // Catch: Throwable -> L45
        if (r1.A9C() == true) goto L9;
        r9.put(r1, S5.A03);     // Catch: Throwable -> L45
        goto L6
    L9:
        r9.put(r1, S5.A04);     // Catch: Throwable -> L45
        goto L6
    L11:
        new AtomicReference();     // Catch: Throwable -> L45
        new AtomicReference();     // Catch: Throwable -> L45
        Iterator<AnonymousClass74> r4 = this.A08.values().iterator();     // Catch: Throwable -> L45
    L13:
        if (r4.hasNext() == false) goto L18;
        r4.next();     // Catch: Throwable -> L45
        InterfaceC3598Rj r0 = null;
        if (r0.A9C() == false) goto L13;
        throw new NullPointerException(A01(349, 20, 91));     // Catch: Throwable -> L45
    L18:
        Iterator<S2> r7 = this.A07.iterator();     // Catch: Throwable -> L45
        if (r7.hasNext() == false) goto L22;
        r7.next();     // Catch: Throwable -> L45
        throw new NullPointerException(A01(424, 22, 50));     // Catch: Throwable -> L45
    L22:
        monitor-exit(this);     // Catch: Throwable -> L45
        CountDownLatch r8 = new CountDownLatch(1);
        AtomicReference r10 = new AtomicReference();
        AtomicReference r11 = new AtomicReference();
        JSONObject r12 = A03(r9, r6, r5, r2);
        String.format(Locale.US, A01(188, 33, 55), new Object[]{this.A06, r12.toString(2)});
        this.A02.AE0(this.A06, (A01(327, 8, 88) + URLEncoder.encode(r12.toString())).getBytes(), new HY(this, r10, r11, r8));
    L25:
        if (r8.getCount() <= 0) goto L27;
        r8.await();     // Catch: InterruptedException -> L48
        goto L25
    L27:
        monitor-enter(this);
    L42:
        th = move-exception;
        throw th;
    L29:
        if (r11.get() != null) goto L41;
        Set<S1> r13 = A02((JSONObject) r10.get());     // Catch: Throwable -> L42
        HashMap r14 = new HashMap();     // Catch: Throwable -> L42
        HashMap r15 = new HashMap();     // Catch: Throwable -> L42
        Iterator<S1> r16 = r13.iterator();     // Catch: Throwable -> L42
    L32:
        if (r16.hasNext() == false) goto L34;
        r16.next().A3Z(r14, r15);     // Catch: Throwable -> L42
        goto L32
    L34:
        this.A03.A5k(A00((JSONObject) r10.get()));     // Catch: Throwable -> L42
        Iterator<S2> r17 = this.A07.iterator();     // Catch: Throwable -> L42
        if (r17.hasNext() == false) goto L38;
        r17.next();     // Catch: Throwable -> L42
        throw new NullPointerException(A01(401, 23, 80));     // Catch: Throwable -> L42
    L38:
        monitor-exit(this);     // Catch: Throwable -> L42
        return;
    L41:
        throw ((Throwable) r11.get());     // Catch: Throwable -> L42
    L45:
        th = move-exception;
        throw th;
    }

    public static void A05() {
        A0A = new byte[]{101, -82, -72, 101, -73, -86, -72, -71, -73, -82, -88, -71, -86, -87, 115, 101, -104, -80, -82, -75, -75, -82, -77, -84, 101, -72, -66, -77, -88, -48, -1, -1, -81, -8, -3, -81, -15, -16, -14, -6, -10, 1, -2, 4, -3, -13, -67, -54, -24, -11, -11, -10, -5, -89, -22, -7, -20, -24, -5, -20, -89, -6, -20, -7, -3, -20, -7, -89, -23, -4, -11, -21, -13, -20, -89, -2, -16, -5, -17, -89, -11, -10, -11, -76, -6, -20, -7, -3, -20, -7, -89, -10, -2, -11, -20, -21, -89, -23, -4, -11, -21, -13, -20, -89, -48, -53, -85, -56, -37, -56, -121, -41, -39, -42, -54, -52, -38, -38, -48, -43, -50, -121, -42, -41, -37, -48, -42, -43, -121, -49, -12, -4, -25, -14, -17, -22, -90, -8, -21, -20, -8, -21, -7, -18, -90, -6, -17, -13, -21, -64, -90, -85, -22, -79, -56, -38, -125, -42, -56, -43, -39, -56, -43, -112, -46, -38, -47, -56, -57, -125, -59, -40, -47, -57, -49, -56, -125, -58, -43, -56, -60, -41, -56, -57, -99, -125, -120, -42, -101, -63, -74, -85, -80, -70, -73, -74, -79, -62, -87, -68, -79, -73, -74, 104, -70, -83, -71, -67, -83, -69, -68, 104, -68, -73, 104, 109, -69, -126, 82, 109, -69, -88, -50, -61, -72, -67, -57, -60, -61, -66, -49, -74, -55, -66, -60, -61, 117, -57, -70, -56, -59, -60, -61, -56, -70, -113, 95, 122, -56, 114, -104, -115, -126, -121, -111, -114, -115, -120, -103, -128, -109, -120, -114, -115, Utf8.REPLACEMENT_BYTE, -111, -108, -115, Utf8.REPLACEMENT_BYTE, -123, -128, -120, -117, -124, -125, 90, Utf8.REPLACEMENT_BYTE, -123, -114, -111, -126, -120, -115, -122, Utf8.REPLACEMENT_BYTE, -120, -115, Utf8.REPLACEMENT_BYTE, 68, -125, Utf8.REPLACEMENT_BYTE, -110, -124, -126, -114, -115, -125, -110, -103, -84, -91, -101, -93, -100, -86, -107, -95, -96, -90, -105, -86, -90, -122, -125, -106, -125, -89, -86, -81, -88, -90, -77, -79, -77, -86, -81, -75, -39, -54, -30, -43, -40, -54, -51, -90, -45, -58, -57, -45, -58, -44, -55, -40, -53, -41, -37, -53, -39, -38, -34, -47, -35, -31, -43, -34, -47, -33, -65, -27, -38, -49, -83, -38, -48, -66, -47, -33, -47, -32, -60, -73, -59, -62, -63, -64, -59, -73, -19, -33, -20, -16, -33, -20, -55, -15, -24, -33, -34, -68, -17, -24, -34, -26, -33, -67, -20, -33, -37, -18, -33, -34, -44, -38, -49, -60, -55, -45, -48, -49, -54, -37, -62, -43, -54, -48, -49, -89, -54, -49, -54, -44, -55, -58, -59, -74, -68, -79, -90, -85, -75, -78, -79, -84, -67, -92, -73, -84, -78, -79, -106, -73, -92, -75, -73, -88, -89, -53, -72, -55, -66, -68, -53, -74, -55, -68, -67, -55, -68, -54, -65, -74, -54};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private synchronized void A08(Throwable r4) {
        monitor-enter(this);
        Iterator<S2> r1 = this.A07.iterator();     // Catch: Throwable -> L9
        if (r1.hasNext() == false) goto L7;
        r1.next();     // Catch: Throwable -> L9
        new HashMap();     // Catch: Throwable -> L9
        new HashMap();     // Catch: Throwable -> L9
        throw new NullPointerException(A01(401, 23, 80));     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3345Hj
    public final synchronized InterfaceC3598Rj A4i(EnumC3599Rk r6) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (r6.A02() != EnumC3601Rm.A03) goto L18;
        if (this.A09.containsKey(r6) == false) goto L10;
        C3358Hw r0 = this.A09.get(r6);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r0;
    L10:
        C3358Hw r4 = new C3358Hw(r6);     // Catch: Throwable -> L19
        this.A09.put(r6, r4);     // Catch: Throwable -> L19
        Iterator<S2> r1 = this.A07.iterator();     // Catch: Throwable -> L19
        if (r1.hasNext() == false) goto L14;
        r1.next();     // Catch: Throwable -> L19
        throw new NullPointerException(A01(377, 24, LocationRequest.PRIORITY_NO_POWER));     // Catch: Throwable -> L19
    L14:
        String.format(Locale.US, A01(153, 35, 82), new Object[]{r6});     // Catch: Throwable -> L19
        monitor-exit(this);
        return r4;
    L18:
        throw new IllegalArgumentException(A01(47, 59, 118));     // Catch: Throwable -> L19
    }

    static {
        A0B = new String[]{"5Oiv1GLvIq7zEHzIHOTPzi3kaYzi9CKu", "OYJ8Vha7o3AKqeq5fQgjy4YAYzCEKBrH", "4fHxCa0vWIAizdOtLSYViH6HX8wZM136", "7SeobKfCaIBp1RCtBr0PVzHsRPnznuT1", "fOxTiSwrZex6", "3vZIMeafrjOpHP1eiyT8MHuy7IIJRNdQ", "XI5vdZH0G6FndxBvW8fNBqRq2FpLqBJ1", "pJZH6qXQIaEu24ksEJ9XliOUqsc1pAkZ"};
        A05();
    }

    public C31016x(C31087f r2, InterfaceC31207w r3, RK r4, String r5, InterfaceC3613Ry r6, C3612Rx r7, InterfaceC3602Rn r8) {
        this.A00 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A06 = r5;
        this.A05 = r6;
        this.A04 = r7;
        this.A09 = new HashMap();
        this.A08 = new HashMap();
        this.A07 = new ArrayList();
        this.A03 = r8.A4V(this);
    }

    public static int A00(JSONObject r4) throws JSONException {
        int r2 = r4.getJSONObject(A01(335, 7, 80)).getInt(A01(446, 16, 70));
        if (r2 <= 0) goto L6;
        return r2;
    L6:
        throw new JSONException(String.format(Locale.US, A01(129, 24, 117), new Object[]{Integer.valueOf(r2)}));
    }

    private Set<S1> A02(JSONObject r11) throws JSONException {
        HashSet r5 = new HashSet();
        JSONObject r4 = r11.getJSONObject(A01(369, 8, 65));
        JSONObject r8 = r11.getJSONObject(A01(298, 7, 38));
        Iterator<C3358Hw> r9 = this.A09.values().iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        final C3358Hw r7 = r9.next();
        S6 r0 = S6.A00(r4.getString(r7.A7A().A03()));
        switch(S0.A01[r0.ordinal()]) {
            case 1: goto L10;
            case 2: goto L9;
            default: goto L8;
        };
    L8:
        throw new AssertionError();
    L10:
        final JSONObject data = r8.getJSONObject(r7.A7A().A03()).getJSONObject(A01(312, 4, 17));
        final JSONObject responseObject = r8.getJSONObject(r7.A7A().A03()).optJSONObject(A01(316, 11, 48));
        r5.add(new AnonymousClass70(r7, data, responseObject));
        goto L4
    L9:
        r5.add(new C31036z(r7));
        goto L4
    L11:
        Iterator<AnonymousClass74> r3 = this.A08.values().iterator();
    L13:
        if (r3.hasNext() == false) goto L20;
        r3.next();
        final AnonymousClass74 r2 = null;
        EnumC3608Rt r1 = EnumC3608Rt.A00(r4.getString(r2.A7A().A03()));
        switch(S0.A00[r1.ordinal()]) {
            case 1: goto L19;
            case 2: goto L18;
            default: goto L17;
        };
    L17:
        throw new AssertionError();
    L19:
        r5.add(new AnonymousClass73(r2));
        goto L13
    L18:
        r5.add(new C31026y(r2));
        goto L13
    L20:
        return r5;
    }

    private JSONObject A03(Map<InterfaceC3598Rj, S5> r10, Map<SyncModifiableBundle, EnumC3607Rs> r11, Map<SyncModifiableBundle, JSONObject> clientBundleData, Map<SyncModifiableBundle, JSONObject> clientBundleFingerprint) throws JSONException {
        JSONObject r6 = new JSONObject();
        Iterator<Map.Entry<InterfaceC3598Rj, S5>> r3 = r10.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<InterfaceC3598Rj, S5> r2 = r3.next();
        r6.put(r2.getKey().A7A().A03(), r2.getValue().A02());
        goto L4
    L6:
        Iterator<Map.Entry<SyncModifiableBundle, EnumC3607Rs>> r4 = r11.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<SyncModifiableBundle, EnumC3607Rs> r5 = r4.next();
        r5.getKey();
        InterfaceC3598Rj r0 = null;
        r6.put(r0.A7A().A03(), r5.getValue().A02());
        goto L8
    L10:
        JSONObject r7 = new JSONObject();
        Iterator<Map.Entry<InterfaceC3598Rj, S5>> r8 = r10.entrySet().iterator();
    L11:
        boolean r9 = r8.hasNext();
        String r12 = A01(316, 11, 48);
        if (r9 == false) goto L20;
        Map.Entry<InterfaceC3598Rj, S5> r13 = r8.next();
        if (r13.getValue() != S5.A04) goto L11;
        JSONObject bundles = new JSONObject();
        InterfaceC3598Rj r14 = r13.getKey();
        r7.put(r14.A7A().A03(), bundles);
        if (r13.getKey().A7A().A04() == false) goto L19;
        JSONObject request = r14.A75();
        bundles.put(r12, request);
    L18:
        r7.put(r14.A7A().A03(), bundles);
        goto L11
    L19:
        bundles.put(r12, JSONObject.NULL);
        goto L18
    L20:
        Iterator<Map.Entry<SyncModifiableBundle, EnumC3607Rs>> r15 = r11.entrySet().iterator();
    L22:
        if (r15.hasNext() == false) goto L31;
        Map.Entry<SyncModifiableBundle, EnumC3607Rs> r1 = r15.next();
        JSONObject updateData = new JSONObject();
        InterfaceC3598Rj r16 = r1.getKey();
        JSONObject request2 = clientBundleFingerprint.get(r1.getKey());
        updateData.put(r12, request2);
        if (r1.getValue() == EnumC3607Rs.A05) goto L25;
        String r17 = r16.A7A().A03();
        String[] r18 = A0B;
        String r19 = r18[1];
        String r20 = r18[6];
        if (r19.charAt(20) == r20.charAt(20)) goto L30;
        A0B[5] = "j6hI8A69HBwx3QyEu85lNgwu8aXeWQ7U";
        r7.put(r17, updateData);
        goto L22
    L30:
        throw new RuntimeException();
    L25:
        String r21 = A01(312, 4, 17);
        JSONObject request3 = clientBundleData.get(r16);
        updateData.put(r21, request3);
        r7.put(r16.A7A().A03(), updateData);
        goto L22
    L31:
        JSONObject bundleData = new JSONObject();
        Iterator<Map.Entry<String, String>> r22 = this.A05.A6x().entrySet().iterator();
    L33:
        if (r22.hasNext() == false) goto L37;
        Map.Entry<String, String> r23 = r22.next();
        if (r23.getValue() == null) goto L33;
        bundleData.put(r23.getKey(), r23.getValue());
        goto L33
    L37:
        JSONObject r24 = new JSONObject();
        r24.put(A01(342, 7, 85), r6);
        r24.put(A01(298, 7, 38), r7);
        r24.put(A01(305, 7, 33), bundleData);
        return r24;
    }

    public static void A06(String r5, AtomicReference<JSONObject> r6, AtomicReference<Throwable> r7) {
        String.format(Locale.US, A01(221, 28, 68), new Object[]{r5});
        r6.set((JSONObject) new JSONTokener(r5).nextValue());     // Catch: Throwable -> L4 JSONException -> L6
        return;
    L4:
        e = move-exception;
        r7.set(e);
    }

    public static /* synthetic */ void A07(String r0, AtomicReference r1, AtomicReference r2) {
        A06(r0, r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3345Hj, com.facebook.ads.redexgen.X.InterfaceC31127l
    public final void A5m() {
        this.A03.A5l();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3603Ro
    public final void AFP() {
        if (this.A01.A9F() == false) goto L15;
        String r0 = A01(106, 23, 86) + this.A01.A6i().A07() + A01(0, 29, 52);
        A08(new S4());
        return;
    L15:
    L13:
        th = move-exception;
        String.format(Locale.US, A01(249, 49, 14), new Object[]{Integer.valueOf(this.A04.A01())});
        A08(th);
        this.A03.A5k(this.A04.A01());
        return;
    L7:
        if (C3369Ih.A1e(this.A00) == true) goto L9;
    L10:
        A04();     // Catch: Throwable -> L13
        return;
    L9:
        if (this.A00.A03().A94() == true) goto L10;
        throw new IllegalStateException(A01(29, 18, 126));     // Catch: Throwable -> L13
    }
}
