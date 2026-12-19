package com.facebook.ads.redexgen.X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VT implements J1 {
    public static byte[] A0D;
    public static String[] A0E;
    public static final String A0F = null;
    public int A00;
    public long A01;
    public final long A02;
    public final long A03;
    public final ConnectivityManager A04;
    public final Handler A05;
    public final C3779Ym A06;
    public final J0 A07;
    public final RK A08;
    public final Runnable A09;
    public final Runnable A0A;
    public final ThreadPoolExecutor A0B;
    public volatile boolean A0C;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0D = new byte[]{-39, -22, -48, -44, -73, -36, -26, -29, -44, -25, -42, -37, -36, -31, -38, -109, -40, -23, -40, -31, -25, -109, -101, -45, 6, -15, -13, -2, 2, -9, -3, -4, -82, 5, -10, -9, -6, -13, -82, -14, -9, 1, -2, -17, 2, -15, -10, -9, -4, -11, -82, -13, 4, -13, -4, 2, 1, -68, -28, -10, 3, 7, -10, 3, -79, 1, 3, 0, -12, -10, 4, 4, -10, -11, -79, 1, -14, 3, 5, -6, -14, -3, -79, -13, -14, 5, -12, -7, -67, -79, -12, 0, -1, 5, -6, -1, 6, -6, -1, -8, -79, 5, 0, -79, -1, -10, 9, 5, -79, 0, -1, -10, -65, 27, 45, 58, 62, 45, 58, -24, 58, 45, 59, 56, 55, 54, 59, 45, -24, 49, 59, -24, 45, 53, 56, 60, 65, -10, -17, 1, 14, 18, 1, 14, -68, 14, 1, 16, 17, 14, 10, 1, 0, -68, -3, -68, 10, 11, 10, -55, 15, 17, -1, -1, 1, 15, 15, 2, 17, 8, -68, 15, 16, -3, 16, 17, 15, -68, -1, 11, 0, 1, -68, 11, 2, -68, -61, -43, -30, -26, -43, -30, -112, -25, -47, -29, -112, -27, -34, -47, -46, -36, -43, -112, -28, -33, -112, -32, -30, -33, -45, -43, -29, -29, -112, -47, -36, -36, -112, -43, -26, -43, -34, -28, -29, -100, -112, -28, -30, -23, -39, -34, -41, -112, -47, -41, -47, -39, -34, -98, -17, 7, 5, 12, 12, 5, 10, 3, -68, 0, 5, 15, 12, -3, 16, -1, 4, -68, 0, 17, 1, -68, 16, 11, -68, 8, -3, -1, 7, -68, 11, 2, -68, -1, 11, 10, 10, 1, -1, 16, 5, 18, 5, 16, 21, -54, -31, -12, -12, -27, -19, -16, -12, -59, -47, -48, -48, -57, -59, -42, -53, -40, -53, -42, -37, 47, 44, Utf8.REPLACEMENT_BYTE, 44, -22, -5, -22, -13, -7, -8, 36, 21, 45, 32, 35, 21, 24};
    }

    static {
        A0E = new String[]{"uc0mqsrp7zbVSSUmEXyUZJQCGufws", "8g6ahr3vPydrTtk22", "YNqtB8iJmO2uVaHpbt6P5K9KH1grqDjF", "oDfi3coiS1yTvP0yt", "tbJDZpprNJoNbXk4MBqAl5O83qYFAo", "QKETic0g2MOurTT1w7cfpFQ", "PRNEoz9kKM8OadepDD5IPPYNQZFvnMHX", "tq93tXY5KQrS9ibGckbvCktGGZhVZKfr"};
        A07();
        A0F = J1.class.getSimpleName();
    }

    public VT(C3779Ym r8, J0 r9) {
        this.A0A = new VV(this);
        this.A09 = new VU(this);
        this.A07 = r9;
        this.A06 = r8;
        this.A0B = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        this.A04 = (ConnectivityManager) r8.getSystemService(A03(293, 12, 10));
        this.A08 = C3591Rc.A01(r8);
        this.A05 = new Handler(Looper.getMainLooper());
        this.A03 = Ij.A0K(r8);
        this.A02 = Ij.A0J(r8);
    }

    public static /* synthetic */ int A00(VT r1) {
        int r0 = r1.A00 + 1;
        r1.A00 = r0;
        return r0;
    }

    public static /* synthetic */ long A01(VT r1) {
        return r1.A01;
    }

    public static /* synthetic */ Runnable A02(VT r0) {
        return r0.A0A;
    }

    public static /* synthetic */ ThreadPoolExecutor A04(VT r0) {
        return r0.A0B;
    }

    private void A05() {
        this.A06.A04().A8z();
        this.A00 = 0;
        this.A01 = 0;
        if (this.A0B.getQueue().size() != 0) goto L6;
        this.A07.AAi();
        return;
    }

    private void A06() {
        if (this.A00 < Ij.A09(this.A06)) goto L7;
        A05();
        A5B();
        return;
    L7:
        if (this.A00 != 1) goto L11;
        this.A01 = Ij.A0I(this.A06);
    L9:
        A5C();
        return;
    L11:
        this.A01 *= 2;
        goto L9
    }

    private void A08(long r3) {
        this.A05.postDelayed(this.A09, r3);
    }

    private void A09(JSONObject r4) throws JSONException {
        Map<String, String> shortEvnData = this.A06.A03().A4n();
        Iterator<Map.Entry<String, String>> r2 = shortEvnData.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry<String, String> r0 = r2.next();
        r4.put(r0.getKey(), r0.getValue());
        goto L4
    }

    public static /* synthetic */ boolean A0A(VT r0, boolean r1) {
        r0.A0C = r1;
        return r1;
    }

    public final void A0B() {
        NetworkInfo activeNetwork = this.A04.getActiveNetworkInfo();     // Catch: Exception -> L74
        if (activeNetwork == null) goto L7;
        if (activeNetwork.isConnectedOrConnecting() == false) goto L7;
        this.A06.A04().A8z();     // Catch: Exception -> L74
        JSONObject r4 = this.A07.A4a();     // Catch: Exception -> L74
        if (r4 != null) goto L15;
        this.A06.A04().A8z();     // Catch: Exception -> L74
        A05();     // Catch: Exception -> L74
        return;
    L15:
        boolean r5 = this.A06.A04().A8z();     // Catch: Exception -> L74
        String r3 = A03(309, 6, 45);
        if (r5 == true) goto L19;
    L24:
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L74
        r6.put(A03(286, 7, 40), String.valueOf(this.A00));     // Catch: Exception -> L74
        A09(r6);     // Catch: Exception -> L74
        r4.put(A03(305, 4, 115), r6);     // Catch: Exception -> L74
        RY r7 = new RY();     // Catch: Exception -> L74
        r7.A07(A03(315, 7, 92), r4.toString());     // Catch: Exception -> L74
        RJ r8 = this.A08.ADz(this.A06.A04().A73(), r7.A08());     // Catch: Exception -> L74
        if (r8 == null) goto L30;
        String r2 = r8.A69();     // Catch: Exception -> L74
    L28:
        if (TextUtils.isEmpty(r2) == true) goto L66;
        if (r8 == null) goto L66;
        if (r8.A83() == 200) goto L53;
        if (this.A06.A04().A8z() == false) goto L38;
        String responseBody = A0F;     // Catch: Exception -> L74
        Log.e(responseBody, A03(138, 48, 68) + r8.A83() + A03(3, 1, 78));     // Catch: Exception -> L74
    L38:
        int r9 = r8.A83();     // Catch: Exception -> L74
        if (A0E[4].length() == 29) goto L51;
        String[] r10 = A0E;
        r10[1] = "880m74azdbQx5kAj6";
        r10[3] = "QSHShLBOeb5hWYBY9";
        if (r9 != 413) goto L47;
        if (C3369Ih.A22(this.A06) == false) goto L47;
        this.A07.ACo();     // Catch: Exception -> L74
        A05();     // Catch: Exception -> L74
        return;
    L47:
        if (r4.has(r3) == false) goto L49;
        this.A07.ABI(r4.getJSONArray(r3));     // Catch: Exception -> L74
    L49:
        A06();     // Catch: Exception -> L74
        return;
    L51:
        throw new RuntimeException();
    L53:
        if (this.A07.ABJ(new JSONArray(r2)) == true) goto L59;
        if (this.A06.A04().A8z() == false) goto L57;
        Log.w(A0F, A03(186, 54, 24));     // Catch: Exception -> L74
    L57:
        A06();     // Catch: Exception -> L74
        return;
    L59:
        if (this.A07.A9A() == true) goto L61;
        A05();     // Catch: Exception -> L74
        return;
    L61:
        if (this.A06.A04().A8z() == false) goto L63;
        Log.i(A0F, A03(58, 55, 57));     // Catch: Exception -> L74
    L63:
        A06();     // Catch: Exception -> L74
        return;
    L66:
        if (this.A06.A04().A8z() == false) goto L69;
        Log.e(A0F, A03(113, 25, 112));     // Catch: Exception -> L74
    L69:
        if (C3369Ih.A1t(this.A06) == true) goto L71;
    L73:
        A06();     // Catch: Exception -> L74
        return;
    L71:
        if (r4.has(r3) == false) goto L73;
        this.A07.ABI(r4.getJSONArray(r3));     // Catch: Exception -> L74
        goto L73
    L30:
        r2 = null;
        goto L28
    L19:
        if (r4.has(r3) == false) goto L24;
        JSONArray r11 = r4.getJSONArray(r3);     // Catch: Exception -> L74
        int r12 = 0;
    L22:
        if (r12 >= r11.length()) goto L24;
        String r0 = A03(4, 19, 27) + r12 + A03(0, 3, 88) + r11.get(r12);     // Catch: Exception -> L74
        r12 = r12 + 1;     // Catch: Exception -> L74
    L7:
        if (this.A06.A04().A8z() == false) goto L9;
        Log.e(A0F, A03(240, 46, 68));     // Catch: Exception -> L74
    L9:
        A08(this.A02);     // Catch: Exception -> L74
        return;
    L74:
        e = move-exception;
        if (this.A06.A04().A8z() == false) goto L78;
        Log.e(A0F, A03(23, 35, 54), e);
    L78:
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.J1
    public final void A5B() {
        if (this.A0C == false) goto L5;
        return;
    L5:
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.J1
    public final void A5C() {
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A03);
    }
}
