package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC3593Re extends AsyncTask<String, Void, C3594Rf> {
    public static byte[] A05;
    public static String[] A06;
    public static final String A07 = null;
    public static final Set<String> A08 = null;
    public C31087f A00;
    public RJ A01;
    public InterfaceC3592Rd A02;
    public Map<String, String> A03;
    public Map<String, String> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C3594Rf A00(String... r7) {
        if (KL.A02(this) == false) goto L32;
        return null;
    L32:
        String r1 = r7[0];     // Catch: Throwable -> L29
        if (TextUtils.isEmpty(r1) == false) goto L9;
    L28:
        return null;
    L9:
        if (A08.contains(r1) == true) goto L28;
        String r4 = A02(r1);     // Catch: Throwable -> L29
        Map<String, String> r0 = this.A03;     // Catch: Throwable -> L29
        if (r0 != null) goto L14;
    L19:
        int r2 = 1;
    L20:
        int r3 = r2 + 1;     // Catch: Throwable -> L29
        if (r2 > 2) goto L27;
        if (A06(r4) == true) goto L24;
        r2 = r3;
        goto L20
    L24:
        return new C3594Rf(this.A01);
    L27:
        return null;
    L14:
        if (r0.isEmpty() == true) goto L19;
        Iterator<Map.Entry<String, String>> r5 = this.A03.entrySet().iterator();     // Catch: Throwable -> L29
    L17:
        if (r5.hasNext() == false) goto L19;
        Map.Entry<String, String> r6 = r5.next();     // Catch: Throwable -> L29
        r4 = A03(r4, r6.getKey(), r6.getValue());     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 90);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A05 = new byte[]{48, 0, 3, 57, 33, 22, 22, 11, 22, 68, 11, 20, 1, 10, 13, 10, 3, 68, 17, 22, 8, 94, 68, 122, 117, 122, 119, 116, 124, 44, 55, 46, 46};
    }

    static {
        A06 = new String[]{"iMGBqiSHm2uYyOurEO", "JHkNge3qKUrOixxb", "Efd0ZU7p6XsOViiGEn9FTnCEMV0phXsZ", "Qqux8MYyckh5CceEy", "ksejtLtP", "6qwv67", "yXEFufBpuo", "JuPO8KFa"};
        A04();
        A07 = AsyncTaskC3593Re.class.getSimpleName();
        HashSet r3 = new HashSet();
        A08 = r3;
        r3.add(A01(0, 1, 73));
        r3.add(A01(29, 4, 24));
    }

    public AsyncTaskC3593Re(C31087f r2) {
        this(r2, null, null);
    }

    public AsyncTaskC3593Re(C31087f r2, Map<String, String> extraData) {
        this(r2, extraData, null);
    }

    public AsyncTaskC3593Re(C31087f r3, Map<String, String> extraData, Map<String, String> postData) {
        this.A00 = r3;
        HashMap r1 = null;
        if (extraData == null) goto L10;
        HashMap r0 = new HashMap(extraData);
    L5:
        this.A03 = r0;
        if (postData == null) goto L8;
        r1 = new HashMap(postData);
    L8:
        this.A04 = r1;
        return;
    L10:
        r0 = null;
        goto L5
    }

    private String A02(String r5) {
        Map<String, String> r3 = this.A00.A03().A61();     // Catch: Exception -> L4
        return A03(r5, A01(23, 6, 65), LJ.A01(r3));
    L4:
        return r5;
    }

    private String A03(String r5, String r6, String r7) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L8:
        return r5;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L8;
        if (TextUtils.isEmpty(r7) == true) goto L8;
        String r1 = A01(3, 1, 92);
        if (r5.contains(r1) == false) goto L12;
        r1 = A01(1, 1, 124);
    L12:
        StringBuilder r3 = new StringBuilder().append(r5).append(r1).append(r6);
        String prepend = A01(2, 1, 100);
        StringBuilder r2 = r3.append(prepend);
        String prepend2 = URLEncoder.encode(r7);
        return r2.append(prepend2).toString();
    }

    private final void A05(C3594Rf response) {
        if (KL.A02(this) == false) goto L13;
        return;
    L13:
        InterfaceC3592Rd r0 = this.A02;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        r0.AEC(response);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        KL.A00(th, this);
    }

    private boolean A06(String r7) {
        RK r2 = C3591Rc.A00(this.A00);
        Map<String, String> r0 = this.A04;     // Catch: Exception -> L10
        if (r0 != null) goto L6;
    L7:
        RJ r1 = r2.ADy(r7, new RY());     // Catch: Exception -> L10
    L8:
        this.A01 = r1;     // Catch: Exception -> L10
    L12:
        RJ r3 = this.A01;
        String[] r4 = A06;
        if (r4[4].length() != r4[7].length()) goto L15;
        A06[2] = "iiLT70HajwBiOF9fGWlLisdNhF1wiwwV";
        if (r3 != null) goto L19;
    L22:
        return false;
    L19:
        if (r3.A83() != 200) goto L22;
        return true;
    L15:
        throw new RuntimeException();
    L6:
        if (r0.size() == 0) goto L7;
        RY params = new RY();     // Catch: Exception -> L10
        params.A05(this.A04);     // Catch: Exception -> L10
        r1 = r2.ADz(r7, params.A08());     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Log.e(A07, A01(4, 19, 62) + r7, e);
        goto L12
    }

    public final void A07(InterfaceC3592Rd r1) {
        this.A02 = r1;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ C3594Rf doInBackground(String[] r4) {
        if (KL.A02(this) == false) goto L11;
        return null;
    L11:
        return A00(r4);
    L8:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        InterfaceC3592Rd r0 = this.A02;
        if (r0 == null) goto L6;
        r0.AEA();
        return;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(C3594Rf r6) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        A05(r6);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        if (A06[3].length() != 17) goto L12;
        A06[2] = "KahWFkeddZk466vYoInqTxrEqXEaISmf";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
