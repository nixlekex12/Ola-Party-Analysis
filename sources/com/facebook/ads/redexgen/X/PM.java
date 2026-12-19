package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PM {
    public static byte[] A08;
    public WeakReference<PB> A00;
    public WeakReference<TD> A01;
    public boolean A02;
    public final C3780Yn A03;
    public final C3535Oy A04;
    public final String A05;
    public final String A06;
    public final WeakReference<J2> A07;

    static {
        A09();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A08 = new byte[]{44, 56, 54, 54, 42, 55, 45, 10, 11, 12, 7, 27, 18, 26, Utf8.REPLACEMENT_BYTE, 78, 71, 58, -29, -14, -21, -21, -30, -23, -36, -32, -20, -31, -30, 12, 27, 20, 20, 11, 18, 5, 19, 11, 25, 25, 7, 13, 11, -37, -22, -29, -29, -38, -31, -44, -23, -18, -27, -38, -23, -29, -9, 52, 53, 36, 46, 41, 90, 75, 95, 93, 79, 78, 44, 99, Utf8.REPLACEMENT_BYTE, 93, 79, 92, 57, 58, 39, 56, 58, 43, 42, 8, Utf8.REPLACEMENT_BYTE, 27, 57, 43, 56, 83, 84, 65, 84, 69, 48, 45, 39, 6, 32, 52, -10, -31, -20, -11, -27};
    }

    public PM(C3780Yn r3, PB r4, J2 r5, C3535Oy r6, String r7, String r8) {
        this.A03 = r3;
        this.A00 = new WeakReference(r4);
        this.A01 = new WeakReference(null);
        this.A07 = new WeakReference(r5);
        this.A04 = r6;
        this.A05 = r7;
        this.A06 = r8;
        this.A02 = false;
    }

    public static /* synthetic */ C3535Oy A00(PM r0) {
        return r0.A04;
    }

    public static /* synthetic */ String A02(PM r0) {
        return r0.A05;
    }

    public static Map<String, String> A03(JSONObject r4) {
        Iterator<String> r3 = r4.keys();
        HashMap r2 = new HashMap();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r1 = r3.next();
        r2.put(r1, r4.optString(r1));
        goto L4
    L6:
        return r2;
    }

    private void A04() {
        TD uxListener = this.A01.get();
        if (uxListener != null) goto L5;
        return;
    L5:
        uxListener.close();
    }

    private void A05() {
        TD uxListener = this.A01.get();
        if (uxListener != null) goto L5;
        return;
    L5:
        uxListener.A8X();
    }

    private void A06() {
        TD uxListener = this.A01.get();
        if (uxListener != null) goto L5;
        return;
    L5:
        uxListener.A9K();
    }

    private void A07() {
        this.A03.A0E().A5F();
        this.A02 = true;
        TD uxListener = this.A01.get();
        if (uxListener != null) goto L5;
        return;
    L5:
        uxListener.AGY();
        if (C3369Ih.A1W(this.A03) == false) goto L9;
        this.A03.A0A().ABG();
        return;
    }

    private void A08() {
        TD uxActionsJavascriptListener = this.A01.get();
        if (uxActionsJavascriptListener != null) goto L5;
        return;
    L5:
        uxActionsJavascriptListener.ABb();
    }

    private void A0A(PB r9, String r10) throws JSONException {
        JSONObject r4 = new JSONObject(r10);
        SharedPreferences r7 = KE.A00(this.A03);
        String r3 = A01(57, 5, 81);
        String r6 = A01(0, 0, 21);
        String storageValue = r4.optString(r3, r6);
        String key = r4.optString(A01(54, 3, 10), A01(7, 7, 50));
        String r0 = r7.getString(A01(14, 4, 103) + key, r6);
        if (r0 == null) goto L5;
        r6 = r0;
    L5:
        r9.A0g(storageValue, r6);
    }

    private void A0B(PB r9, String r10) throws JSONException {
        JSONObject r4 = new JSONObject(r10);
        String r5 = A01(98, 5, 12);
        String r3 = A01(0, 0, 21);
        String r7 = r4.optString(r5, r3);
        String r6 = r4.optString(A01(57, 5, 81), r3);
        KE.A00(this.A03).edit().putString(A01(14, 4, 103) + r4.optString(A01(54, 3, 10), A01(7, 7, 50)), r7).apply();
        r9.A0f(r6);
    }

    private void A0C(PK r4, String r5) throws JSONException {
        switch(PJ.A00[r4.ordinal()]) {
            case 1: goto L21;
            case 2: goto L20;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L11;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L10;
            case 12: goto L10;
            case 13: goto L10;
            case 14: goto L10;
            case 15: goto L9;
            case 16: goto L8;
            case 17: goto L7;
            default: goto L4;
        };
    L4:
        PB r2 = this.A00.get();
        if (r2 != null) goto L23;
        return;
    L23:
        switch(PJ.A00[r4.ordinal()]) {
            case 19: goto L29;
            case 20: goto L28;
            case 21: goto L27;
            case 22: goto L26;
            case 23: goto L25;
            default: goto L24;
        };
    L24:
        return;
    L25:
        r2.A0i(A03(new JSONObject(r5)));
        return;
    L26:
        A0A(r2, r5);
        return;
    L27:
        A0B(r2, r5);
        return;
    L28:
        r2.A0R();
        return;
    L29:
        r2.A0S();
        return;
    L7:
        A0M(new JSONObject(r5));
        goto L4
    L8:
        A08();
        goto L4
    L9:
        A0J(new JSONObject(r5));
        goto L4
    L10:
        A0D(r4, r5);
        goto L4
    L11:
        A05();
    L12:
        this.A03.A0E().A5R(r5);
        goto L4
    L16:
        A0L(new JSONObject(r5));
        goto L4
    L17:
        A0K(new JSONObject(r5));
        goto L4
    L18:
        A07();
        goto L4
    L19:
        A04();
        goto L4
    L20:
        A06();
        goto L4
    L21:
        A0I(new JSONObject(r5));
        goto L4
    L14:
        if (BuildConfigApi.isDebug() == false) goto L4;
        goto L4
    }

    private void A0D(PK r4, String r5) throws JSONException {
        TD r2 = this.A01.get();
        if (r2 != null) goto L6;
        return;
    L6:
        switch(PJ.A00[r4.ordinal()]) {
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L10;
            case 13: goto L9;
            case 14: goto L8;
            default: goto L7;
        };
    L7:
        return;
    L8:
        A0E(r2, r5);
        return;
    L9:
        A0F(r2, r5);
        return;
    L10:
        A0G(r2, r5);
        return;
    L11:
        r2.AD8();
        return;
    L12:
        r2.ABf();
    }

    private void A0E(TD r5, String r6) throws JSONException {
        JSONObject r3 = new JSONObject(r6);
        String STATE_KEY = A01(87, 5, 108);
        r5.ACL(r3.optBoolean(STATE_KEY, false));
    }

    private void A0F(TD r5, String r6) throws JSONException {
        JSONObject r3 = new JSONObject(r6);
        String PAUSED_BY_USER_KEY = A01(62, 12, 118);
        r5.ADc(r3.optBoolean(PAUSED_BY_USER_KEY, false));
    }

    private void A0G(TD r5, String r6) throws JSONException {
        JSONObject r3 = new JSONObject(r6);
        String STARTED_BY_USER_KEY = A01(74, 13, 82);
        r5.ADe(r3.optBoolean(STARTED_BY_USER_KEY, false));
    }

    public static /* synthetic */ void A0H(PM r0, PK r1, String r2) throws JSONException {
        r0.A0C(r1, r2);
    }

    private void A0I(JSONObject r5) {
        TD r3 = this.A01.get();
        if (r3 != null) goto L5;
        return;
    L5:
        String productUrl = r5.optString(A01(0, 7, 85));
        if (TextUtils.isEmpty(productUrl) == false) goto L9;
        r3.A8S();
        return;
    L9:
        r3.A8T(productUrl);
    }

    private void A0J(JSONObject r4) {
        TD uxListener = this.A01.get();
        if (uxListener != null) goto L5;
        return;
    L5:
        r4.optString(A01(0, 7, 85));
    }

    private void A0K(JSONObject r5) {
        J2 r3 = this.A07.get();
        if (r3 != null) goto L5;
        return;
    L5:
        String r2 = r5.optString(A01(43, 11, 1));
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return;
    L8:
        new JA(this.A06, r3).A05(r2, A03(r5));
    }

    private void A0L(JSONObject r5) {
        int r3 = r5.optInt(A01(18, 11, 9), -1);
        if (r3 != (-1)) goto L5;
        return;
    L5:
        String message = r5.optString(A01(29, 14, 50));
        if (TextUtils.isEmpty(message) == false) goto L8;
        return;
    L8:
        this.A03.A0E().A9Y(r3, message);
    }

    private void A0M(JSONObject r5) {
        TD r3 = this.A01.get();
        if (r3 != null) goto L5;
        return;
    L5:
        String r0 = r5.optString(A01(92, 6, 71));
        if (r0 != null) goto L8;
        return;
    L8:
        r3.ADr(r0);
    }

    public final void A0N(TD r2) {
        this.A01 = new WeakReference(r2);
    }

    public final boolean A0O() {
        return this.A02;
    }

    @JavascriptInterface
    public void postMessage(String r2) {
        ExecutorC3441Li.A00(new PI(this, r2));
    }
}
