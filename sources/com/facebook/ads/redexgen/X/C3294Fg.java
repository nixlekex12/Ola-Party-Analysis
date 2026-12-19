package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3294Fg extends AbstractC3913bZ {
    public static byte[] A04;
    public static String[] A05;
    public static final String A06 = null;
    public OG A00;
    public final Uri A01;
    public final C1U A02;
    public final Map<String, String> A03;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 27;
        String[] r2 = A05;
        if (r2[6].charAt(23) == r2[0].charAt(23)) goto L9;
        A05[3] = "uqLwDcTKX4SWJds2FMBMp5QNw2MnWtU";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final List<Intent> A06() {
        List<C29420m> r0 = A05();
        ArrayList r2 = new ArrayList();
        if (r0 == null) goto L10;
        Iterator<C29420m> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Intent r3 = A00(r1.next());
        if (r3 == null) goto L6;
        r2.add(r3);
    L10:
        return r2;
    }

    public static void A07() {
        A04 = new byte[]{106, -105, -105, -108, -105, 69, -107, -122, -105, -104, -114, -109, -116, 69, -122, -107, -107, -104, -114, -103, -118, -124, -119, -122, -103, -122, -124, -97, -89, -86, -93, -94, 94, -78, -83, 94, -83, -82, -93, -84, 94, -85, -97, -80, -87, -93, -78, 94, -77, -80, -86, 120, 94, -29, -27, -5, 8, -2, 12, 9, 3, -2, -108, -95, -105, -91, -94, -100, -105, 97, -100, -95, -89, -104, -95, -89, 97, -108, -106, -89, -100, -94, -95, 97, 119, 124, 116, 127, -94, -81, -91, -77, -80, -86, -91, 111, -86, -81, -75, -90, -81, -75, 111, -94, -92, -75, -86, -80, -81, 111, -105, -118, -122, -104, -8, 7, 7, 10, 0, 11, -4, -10, -5, -8, 11, -8, -3, -15, 2, -5, -11, 4, -54, -65, -65, -12, -11, 4, -15, -7, -4, 3, -49, -7, -12, -51, -75, 3, -26, -25, -36, -27, -36, -37, -42, -37, -36, -36, -25, -29, -32, -27, -30, -108, -107, -118, -109, -118, -119, -124, -104, -103, -108, -105, -118, -124, -117, -122, -111, -111, -121, -122, -120, -112, -124, -102, -105, -111, -38, -37, -48, -39, -48, -49, -54, -34, -33, -38, -35, -48, -54, -32, -35, -41, -70, -85, -68, -67, -77, -72, -79, -51, -50, -55, -52, -65, -71, -61, -66, -10, -9, -14, -11, -24, -30, -8, -11, -17, -96, -95, -100, -97, -110, -116, -94, -97, -103, -116, -92, -110, -113, -116, -109, -114, -103, -103, -113, -114, -112, -104, -90, -105, -98, 108, -72, -87, -80, -76, -74, -77, -79, -76, -72, 126, -61, -63, -77, -64, -83, -80, -61, -76, -76, -77, -64, -77, -78, -83, -60, -73, -78, -77, -67, -83, -79, -70, -73, -79, -71};
    }

    static {
        A05 = new String[]{"eZwrQOnpnpQE2xbRo0zNjy7tlobdqdqH", "SFt7WwZUn", "NjRPf9lXQVcUlHZaPZ2tHyzwDKEOZm5m", "vsw9aGbGyLBdbL44W3z8tEYPUFR7w9", "bZApvv", "GYK1wV", "jBSwIULngy0dc0IzE6SbgF9ev3BAFzHy", "9HFC3JFq8"};
        A07();
        A06 = C3294Fg.class.getSimpleName();
    }

    public C3294Fg(C3780Yn r7, J2 r8, String r9, Uri r10, Map<String, String> extraData, C29430o r12, boolean r13, C1U r14) {
        super(r7, r8, r9, r12, r13);
        this.A01 = r10;
        this.A03 = extraData;
        this.A02 = r14;
    }

    private Intent A00(C29420m r10) {
        if (TextUtils.isEmpty(r10.A05()) == false) goto L5;
        return null;
    L5:
        String r4 = r10.A03();
        C3780Yn r1 = this.A00;
        String appLinkUri = r10.A05();
        if (LM.A04(r1, appLinkUri) == true) goto L11;
        if (A09(this.A00, r4) == true) goto L11;
        return null;
    L11:
        if (TextUtils.isEmpty(r4) == true) goto L18;
        String appLinkUri2 = A04(250, 4, 23);
        if (r4.startsWith(appLinkUri2) == true) goto L17;
        String appLinkUri3 = A04(254, 10, 41);
        if (r4.startsWith(appLinkUri3) == false) goto L18;
    L17:
        return new Intent(A04(62, 26, 24), AbstractC3431Ky.A00(r4));
    L18:
        PackageManager r2 = this.A00.getPackageManager();
        if (r2 != null) goto L21;
        return null;
    L21:
        String appLinkUri4 = r10.A04();
        if (TextUtils.isEmpty(appLinkUri4) == true) goto L24;
    L27:
        Intent unresolvedAppIntent = A01(r10);
        List<ResolveInfo> r7 = r2.queryIntentActivities(unresolvedAppIntent, 65536);
        if (unresolvedAppIntent.getComponent() != null) goto L40;
        Iterator<ResolveInfo> r6 = r7.iterator();
    L30:
        boolean r5 = r6.hasNext();
        String[] r3 = A05;
        String r8 = r3[5];
        String appLinkUri5 = r3[4];
        if (r8.length() != appLinkUri5.length()) goto L33;
        String[] r9 = A05;
        r9[7] = "mdy3DwQER";
        r9[1] = "z4eGZXaiq";
        if (r5 == false) goto L40;
        ResolveInfo r11 = r6.next();
        String r12 = r11.activityInfo.packageName;
        String appLinkUri6 = r10.A05();
        if (r12.equals(appLinkUri6) == false) goto L30;
        unresolvedAppIntent.setComponent(new ComponentName(r11.activityInfo.packageName, r11.activityInfo.name));
        goto L40
    L33:
        throw new RuntimeException();
    L40:
        if (r7.isEmpty() == true) goto L44;
        if (unresolvedAppIntent.getComponent() == null) goto L44;
    L51:
        return unresolvedAppIntent;
    L44:
        if (A09(this.A00, r4) == true) goto L46;
        return null;
    L46:
        String r13 = r10.A05();
        String[] r14 = A05;
        String r15 = r14[5];
        String appLinkUri7 = r14[4];
        if (r15.length() != appLinkUri7.length()) goto L49;
        A05[2] = "8xekkGfEbM0UNtDVsVek4v0mq2iI8UOu";
        unresolvedAppIntent.setPackage(r13);
        goto L51
    L49:
        throw new RuntimeException();
    L24:
        if (TextUtils.isEmpty(r4) == false) goto L27;
        String appLinkUri8 = r10.A05();
        return r2.getLaunchIntentForPackage(appLinkUri8);
    }

    private Intent A01(C29420m r5) {
        Intent r3 = new Intent(A04(88, 26, 38));
        r3.addFlags(268435456);
        if (TextUtils.isEmpty(r5.A05()) == true) goto L8;
        if (TextUtils.isEmpty(r5.A04()) == true) goto L8;
        r3.setComponent(new ComponentName(r5.A05(), r5.A04()));
    L8:
        if (TextUtils.isEmpty(r5.A03()) == true) goto L10;
        r3.setData(AbstractC3431Ky.A00(r5.A03()));
    L10:
        return r3;
    }

    private final Uri A02() {
        String r1 = this.A01.getQueryParameter(A04(219, 9, LocationRequest.PRIORITY_LOW_POWER));
        if (TextUtils.isEmpty(r1) == false) goto L5;
        Uri r3 = this.A01;
        String storeUrl = A04(211, 8, 63);
        String storeId = r3.getQueryParameter(storeUrl);
        Locale r4 = Locale.US;
        Object[] r5 = {storeId};
        String storeUrl2 = A04(126, 22, 117);
        return AbstractC3431Ky.A00(String.format(r4, storeUrl2, r5));
    L5:
        return AbstractC3431Ky.A00(r1);
    }

    private EnumC29360g A03() throws C3416Kh {
        C3428Kv r4 = new C3428Kv();
        return C3428Kv.A05(r4, this.A00, A02(), this.A02, this.A03);
    L5:
        String r0 = A04(26, 27, 35) + this.A01.toString();
        String r1 = this.A01.getQueryParameter(A04(228, 22, 18));
        if (r1 == null) goto L11;
        if (r1.length() <= 0) goto L11;
        C3428Kv.A0D(r4, this.A00, AbstractC3431Ky.A00(r1), this.A02);
    L11:
        return EnumC29360g.A08;
    }

    private List<C29420m> A05() {
        String r4 = this.A01.getQueryParameter(A04(114, 12, 124));
        if (TextUtils.isEmpty(r4) == true) goto L6;
        String appsiteDataString = A04(53, 2, 109);
        if (appsiteDataString.equals(r4) == true) goto L26;
        ArrayList r6 = new ArrayList();
        JSONObject r3 = new JSONObject(r4);     // Catch: JSONException -> L18
        String appsiteDataString2 = A04(55, 7, 127);     // Catch: JSONException -> L18
        JSONArray r2 = r3.optJSONArray(appsiteDataString2);     // Catch: JSONException -> L18
        if (r2 == null) goto L20;
        int r1 = 0;
    L12:
        if (r1 >= r2.length()) goto L20;
        C29420m r0 = C29420m.A00(r2.optJSONObject(r1));     // Catch: JSONException -> L18
        if (r0 == null) goto L17;
        r6.add(r0);     // Catch: JSONException -> L18
    L17:
        r1 = r1 + 1;     // Catch: JSONException -> L18
    L20:
        return r6;
    L18:
        e = move-exception;
        AnonymousClass89 r5 = this.A00.A07();
        int i = C8A.A24;
        C8B r7 = new C8B(e);
        String appsiteDataString3 = A04(MaxErrorCodes.NO_FILL, 7, 47);
        r5.A9a(appsiteDataString3, i, r7);
        String r8 = A06;
        String appsiteDataString4 = A04(0, 26, 10);
        Log.w(r8, appsiteDataString4, e);
        goto L20
    L26:
        return null;
    L6:
        return null;
    }

    private boolean A08() {
        List<Intent> appLaunchIntents = A06();
        if (appLaunchIntents != null) goto L5;
        return false;
    L5:
        Iterator<Intent> r2 = appLaunchIntents.iterator();
    L7:
        if (r2.hasNext() == false) goto L13;
        Intent r1 = r2.next();
        if (C3418Kj.A0C(this.A00, r1) == false) goto L7;
        return true;
    L13:
        return false;
    }

    public static boolean A09(C3780Yn r2, String r3) {
        if (Build.VERSION.SDK_INT < 30) goto L11;
        if (r3 == null) goto L11;
        boolean r4 = C3369Ih.A1g(r2);
        if (A05[3].length() == 13) goto L13;
        String[] r5 = A05;
        r5[7] = "1LqNNd92i";
        r5[1] = "QkgxMECyk";
        if (r4 == false) goto L11;
        return true;
    L13:
        throw new RuntimeException();
    L11:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3913bZ
    public final EnumC29360g A0D() {
        EnumC29360g r5 = EnumC29360g.A08;
        if (this.A02 == false) goto L18;
        r5 = A0G();
    L6:
        if (AbstractC3447Lo.A0e(this.A00, r5, this.A03) == true) goto L9;
        A0E(this.A03, r5);
        C1U.A06(this.A02, this.A00);
    L8:
        return r5;
    L9:
        EnumC29360g r3 = EnumC29360g.A07;
        if (A05[2].charAt(11) != 'U') goto L12;
        String[] r2 = A05;
        r2[7] = "cFM2nXNzq";
        r2[1] = "5qRqyCpR9";
        if (r5 == r3) goto L8;
        OG r6 = this.A00;
        if (r6 == null) goto L8;
        C1U r4 = this.A02;
        String r7 = this.A02;
        r6.A0B(A04(264, 25, 51), r4, r7);
        goto L8
    L12:
        throw new RuntimeException();
    L18:
        Map<String, String> r8 = this.A03;
        String r9 = String.valueOf(true);
        r8.put(A04(188, 16, 80), r9);
        goto L6
    }

    public final EnumC29360g A0G() {
        EnumC29360g r4 = EnumC29360g.A08;
        String r0 = A04(148, 15, 92);
        boolean r1 = A0F(this.A01);
        if (r1 == true) goto L5;
        r1 = A08();
    L5:
        if (r1 == false) goto L14;
    L11:
        Map<String, String> r2 = this.A03;
        String redirectionAction = String.valueOf(true);
        r2.put(r0, redirectionAction);
        return r4;
    L14:
        r4 = A03();     // Catch: Exception -> L10
        if (r4 == EnumC29360g.A08) goto L9;
        r0 = A04(188, 16, 80);     // Catch: Exception -> L10
    L13:
        goto L11
    L9:
        r0 = A04(163, 25, 10);     // Catch: Exception -> L10
    L10:
        r4 = EnumC29360g.A03;
        goto L11
    }

    public final void A0H(OG r1) {
        this.A00 = r1;
    }
}
