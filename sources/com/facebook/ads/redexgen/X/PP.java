package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PP {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 105);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        byte[] r3 = {21, 51, 53, 58, 55, -14, Utf8.REPLACEMENT_BYTE, 59, 69, 69, -14, 56, 65, 68, -14, 56, 59, 62, 55, -14, 71, 68, 62, 12, -14, -61, -31, -29, -24, -27, -96, -19, -23, -13, -13, -96, -26, -17, -14, -96, -23, -19, -31, -25, -27, -96, -11, -14, -20, -70, -96, 33, 37, 48, -46, -1, -1, -4, -1, -83, -4, -3, -14, -5, -10, -5, -12, -83, -16, -18, -16, -11, -14, -15, -83, -13, -10, -7, -14, -83, -13, -4, -1, -83, 2, -1, -7, -57, -83, -26, -30, -31, 21, 4, 9, 5, 14, 3, 5, -18, 5, 20, 23, 15, 18, 11, -61, -65, -56, -22, -25, -37, -35, -21, -21, -31, -26, -33, -104, -34, -31, -28, -35, -104, -19, -22, -28, -78, -104, -2, 32, 29, 17, 19, 33, 33, 23, 28, 21, -50, 23, 27, 15, 21, 19, -50, 35, 32, 26, -24, -50, -7, 27, 24, 12, 14, 28, 28, 18, 23, 16, -55, 31, 18, 13, 14, 24, -55, 30, 27, 21, -29, -55, 73, 88, 81, -16, -5, -6, -9, -15};
        String[] r2 = A01;
        String r1 = r2[7];
        String r4 = r2[2];
        if (r1.charAt(12) != r4.charAt(12)) goto L5;
        A01[1] = "7l6kM9ADseoG9RLfCJpKjz7J";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"qzld4Qy39Azn7KYrj1sXbPZPr2qv6GgB", "1yyYiWnNu", "Zg1voNH89a01plQdKkVOTIE3hJJ00If9", "AO", "oO", "LhD7lTYtuMCYkgD1PnemOg5ERT23PX0", "YB3LukNHUN2DaV56yaS9yy46zwl6QYin", "pfYbPlfLNAe5pcAyURRpn9lPUi7k7Z7a"};
        A04();
        A02 = PP.class.getSimpleName();
    }

    public PP() {
    }

    public static WebResourceResponse A00(C3780Yn r8, C30856c r9, WebResourceRequest r10, PN r11, boolean r12) {
        String r2 = r10.getUrl().toString();
        if (r11.A05 == false) goto L31;
        return null;
    L31:
        HashMap r3 = new HashMap();     // Catch: IOException -> L28
        String r1 = URLConnection.guessContentTypeFromName(r2);     // Catch: IOException -> L28
        if (r11.A01.contains(r2) == false) goto L18;
        StringBuilder r6 = new StringBuilder();     // Catch: IOException -> L28
        String url = A03(108, 21, 15);     // Catch: IOException -> L28
        r6.append(url).append(r2).toString();     // Catch: IOException -> L28
        File cachedFile = r9.A0O(r2);     // Catch: IOException -> L28
        if (cachedFile == null) goto L16;
        if (r12 == false) goto L15;
        String url2 = r11.A00;     // Catch: IOException -> L28
        if (r2.equals(url2) == false) goto L15;
        return A02(r3, r1, new PH(r8.A01(), new FileInputStream(cachedFile), new TC(r8, r2)));
    L15:
        return A01(r3, r1, cachedFile);
    L16:
        StringBuilder r7 = new StringBuilder();     // Catch: IOException -> L28
        String url3 = A03(0, 25, LocationRequest.PRIORITY_NO_POWER);     // Catch: IOException -> L28
        r7.append(url3).append(r2).toString();     // Catch: IOException -> L28
    L18:
        if (r11.A02.contains(r2) == false) goto L25;
        StringBuilder r13 = new StringBuilder();     // Catch: IOException -> L28
        String url4 = A03(129, 22, 69);     // Catch: IOException -> L28
        r13.append(url4).append(r2).toString();     // Catch: IOException -> L28
        File r0 = r9.A0P(r2);     // Catch: IOException -> L28
        if (r0 != null) goto L22;
        StringBuilder r14 = new StringBuilder();     // Catch: IOException -> L28
        String url5 = A03(25, 26, 23);     // Catch: IOException -> L28
        r14.append(url5).append(r2).toString();     // Catch: IOException -> L28
        goto L25
    L22:
        return A01(r3, r1, r0);
    L25:
        if (r11.A03.contains(r2) == false) goto L30;
        StringBuilder r15 = new StringBuilder();     // Catch: IOException -> L28
        String url6 = A03(151, 22, 64);     // Catch: IOException -> L28
        r15.append(url6).append(r2).toString();     // Catch: IOException -> L28
        return PE.A00(r8, r10, r10.getUrl(), r1, r3);
    L30:
        return null;
    L28:
        e = move-exception;
        StringBuilder r4 = new StringBuilder();
        String url7 = A03(54, 35, 36);
        String mimeType = r4.append(url7).append(r2).toString();
        String url8 = A03(89, 17, 55);
        Log.e(url8, mimeType, e);
        goto L30
    }

    public static WebResourceResponse A01(HashMap<String, String> responseHeaders, String r2, File r3) throws FileNotFoundException {
        return A02(responseHeaders, r2, new FileInputStream(r3));
    }

    public static WebResourceResponse A02(HashMap<String, String> responseHeaders, String r9, InputStream r10) {
        return new WebResourceResponse(r9, null, CrashConfig.DEFAULT_MAX_NO_OF_LINES, A03(106, 2, 11), responseHeaders, r10);
    }

    public static void A05(C31087f r5, String r6, String r7) {
        C8B r4 = new C8B(A03(51, 3, 116));
        r4.A05(1);
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        r3.put(A03(176, 2, 31), r6);     // Catch: JSONException -> L6
        r3.put(A03(178, 3, 28), r7);     // Catch: JSONException -> L6
        r4.A07(r3);     // Catch: JSONException -> L6
    L4:
        r5.A07().A9b(A03(173, 3, 124), C8A.A12, r4);
    }

    public static /* synthetic */ void A06(C31087f r0, String r1, String r2) {
        A05(r0, r1, r2);
    }
}
