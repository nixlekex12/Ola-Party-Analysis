package com.facebook.appevents.suggestedevents;

import android.util.Patterns;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static Map<String, String> b;
    private static Map<String, String> c;
    private static Map<String, String> d;
    private static JSONObject e;
    private static boolean f;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @Nullable
    public static final float[] a(@NotNull JSONObject r11, @NotNull String r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L23;
        return null;
    L23:
        Intrinsics.checkNotNullParameter(r11, "viewHierarchy");     // Catch: Throwable -> L17
        Intrinsics.checkNotNullParameter(r12, "appName");     // Catch: Throwable -> L17
        if (f == true) goto L8;
        return null;
    L8:
        int r1 = 0;
        float[] r4 = new float[30];     // Catch: Throwable -> L17
    L9:
        if (r1 >= 30) goto L21;
        r4[r1] = 0.0f;     // Catch: Throwable -> L17
        r1 = r1 + 1;
        goto L9
    L21:
        String r10 = r12.toLowerCase();     // Catch: JSONException -> L20 Throwable -> L17
        Intrinsics.checkNotNullExpressionValue(r10, "(this as java.lang.String).toLowerCase()");     // Catch: JSONException -> L20 Throwable -> L17
        JSONObject r13 = new JSONObject(r11.optJSONObject("view").toString());     // Catch: JSONException -> L20 Throwable -> L17
        String r8 = r11.optString("screenname");     // Catch: JSONException -> L20 Throwable -> L17
        JSONArray r7 = new JSONArray();     // Catch: JSONException -> L20 Throwable -> L17
        a r14 = a;     // Catch: JSONException -> L20 Throwable -> L17
        r14.j(r13, r7);     // Catch: JSONException -> L20 Throwable -> L17
        r14.m(r4, r14.i(r13));     // Catch: JSONException -> L20 Throwable -> L17
        JSONObject r6 = r14.b(r13);     // Catch: JSONException -> L20 Throwable -> L17
        if (r6 != null) goto L15;
        return null;
    L15:
        Intrinsics.checkNotNullExpressionValue(r8, "screenName");     // Catch: JSONException -> L20 Throwable -> L17
        String r9 = r13.toString();     // Catch: JSONException -> L20 Throwable -> L17
        Intrinsics.checkNotNullExpressionValue(r9, "viewTree.toString()");     // Catch: JSONException -> L20 Throwable -> L17
        r14.m(r4, r14.h(r6, r7, r8, r9, r10));     // Catch: JSONException -> L20 Throwable -> L17
    L16:
        return r4;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    private final JSONObject b(JSONObject r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return null;
    L23:
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        goto L21
    L6:
        if (r6.optBoolean("is_interacted") == false) goto L8;
        return r6;
    L8:
        JSONArray r7 = r6.optJSONArray("childviews");     // Catch: Throwable -> L19 JSONException -> L22
        if (r7 != null) goto L11;
        return null;
    L11:
        int r0 = 0;
        int r2 = r7.length();     // Catch: Throwable -> L19 JSONException -> L22
        if (r2 <= 0) goto L21;
    L13:
        int r3 = r0 + 1;     // Catch: Throwable -> L19 JSONException -> L22
        JSONObject r1 = r7.getJSONObject(r0);     // Catch: Throwable -> L19 JSONException -> L22
        Intrinsics.checkNotNullExpressionValue(r1, "children.getJSONObject(i)");     // Catch: Throwable -> L19 JSONException -> L22
        JSONObject r4 = b(r1);     // Catch: Throwable -> L19 JSONException -> L22
        if (r4 != null) goto L15;
        if (r3 >= r2) goto L21;
        r0 = r3;
        goto L13
    L15:
        return r4;
    L21:
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull String r3, @NotNull String r4, @NotNull String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L14;
        return null;
    L14:
        Intrinsics.checkNotNullParameter(r3, "buttonText");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r4, "activityName");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r5, "appName");     // Catch: Throwable -> L11
        String r6 = r5 + " | " + r4 + ", " + r3;     // Catch: Throwable -> L11
        if (r6 == null) goto L10;
        String r7 = r6.toLowerCase();     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L11
        return r7;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    @JvmStatic
    public static final void d(@Nullable File r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L13;
        return;
    L13:
        e = new JSONObject();     // Catch: Throwable -> L9 Exception -> L12
        FileInputStream r5 = new FileInputStream(r13);     // Catch: Throwable -> L9 Exception -> L12
        byte[] r14 = new byte[r5.available()];     // Catch: Throwable -> L9 Exception -> L12
        r5.read(r14);     // Catch: Throwable -> L9 Exception -> L12
        r5.close();     // Catch: Throwable -> L9 Exception -> L12
        e = new JSONObject(new String(r14, kotlin.text.b.b));     // Catch: Throwable -> L9 Exception -> L12
        b = j0.k(new Pair[]{o.a("ENGLISH", "1"), o.a("GERMAN", "2"), o.a("SPANISH", "3"), o.a("JAPANESE", "4")});     // Catch: Throwable -> L9
        c = j0.k(new Pair[]{o.a("VIEW_CONTENT", "0"), o.a("SEARCH", "1"), o.a("ADD_TO_CART", "2"), o.a("ADD_TO_WISHLIST", "3"), o.a("INITIATE_CHECKOUT", "4"), o.a("ADD_PAYMENT_INFO", "5"), o.a("PURCHASE", "6"), o.a("LEAD", "7"), o.a("COMPLETE_REGISTRATION", "8")});     // Catch: Throwable -> L9
        d = j0.k(new Pair[]{o.a("BUTTON_TEXT", "1"), o.a("PAGE_TITLE", "2"), o.a("RESOLVED_DOCUMENT_LINK", "3"), o.a("BUTTON_ID", "4")});     // Catch: Throwable -> L9
        f = true;     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return;
    }

    private final boolean e(JSONObject r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return false;
    L13:
        if (((r3.optInt("classtypebitmask") & 1) << 5) <= 0) goto L15;
        return true;
    L15:
        return false;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @JvmStatic
    public static final boolean f() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L10;
        return false;
    L10:
        return f;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return false;
    }

    private final boolean g(String[] r10, String[] r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return false;
    L17:
        int r0 = r10.length;     // Catch: Throwable -> L14
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L13;
        String r3 = r10[r2];     // Catch: Throwable -> L14
        r2 = r2 + 1;     // Catch: Throwable -> L14
        int r4 = r11.length;     // Catch: Throwable -> L14
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L6;
        String r6 = r11[r5];     // Catch: Throwable -> L14
        r5 = r5 + 1;     // Catch: Throwable -> L14
        if (kotlin.text.h.U(r6, r3, false, 2, null) == false) goto L8;
        return true;
    L13:
        return false;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final float[] h(JSONObject r17, JSONArray r18, String r19, String r20, String r21) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L83;
        return null;
    L83:
        float[] r10 = new float[30];     // Catch: Throwable -> L79
        int r12 = 0;
    L8:
        if (r12 >= 30) goto L10;
        r10[r12] = 0.0f;     // Catch: Throwable -> L79
        r12 = r12 + 1;     // Catch: Throwable -> L79
        goto L8
    L10:
        int r8 = r18.length();     // Catch: Throwable -> L79
        if (r8 <= 1) goto L13;
        float r9 = r8 - 1.0f;     // Catch: Throwable -> L79
    L14:
        r10[3] = r9;     // Catch: Throwable -> L79
        int r11 = r18.length();     // Catch: JSONException -> L82 Throwable -> L79
        if (r11 <= 0) goto L25;
        int r13 = 0;
    L18:
        int r14 = r13 + 1;     // Catch: JSONException -> L82 Throwable -> L79
        JSONObject r15 = r18.getJSONObject(r13);     // Catch: JSONException -> L82 Throwable -> L79
        Intrinsics.checkNotNullExpressionValue(r15, "siblings.getJSONObject(i)");     // Catch: JSONException -> L82 Throwable -> L79
        if (e(r15) == false) goto L21;
        r10[9] = r10[9] + 1.0f;     // Catch: JSONException -> L82 Throwable -> L79
    L21:
        if (r14 >= r11) goto L25;
        r13 = r14;
    L25:
        r10[13] = -1.0f;     // Catch: Throwable -> L79
        r10[14] = -1.0f;     // Catch: Throwable -> L79
        String r16 = r19 + '|' + r21;     // Catch: Throwable -> L79
        StringBuilder r22 = new StringBuilder();     // Catch: Throwable -> L79
        StringBuilder r110 = new StringBuilder();     // Catch: Throwable -> L79
        n(r17, r110, r22);     // Catch: Throwable -> L79
        String r23 = r22.toString();     // Catch: Throwable -> L79
        Intrinsics.checkNotNullExpressionValue(r23, "hintSB.toString()");     // Catch: Throwable -> L79
        String r111 = r110.toString();     // Catch: Throwable -> L79
        Intrinsics.checkNotNullExpressionValue(r111, "textSB.toString()");     // Catch: Throwable -> L79
        if (l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", r111) == false) goto L28;
        float r112 = 1.0f;
    L29:
        r10[15] = r112;     // Catch: Throwable -> L79
        if (l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", r16) == false) goto L32;
        float r113 = 1.0f;
    L33:
        r10[16] = r113;     // Catch: Throwable -> L79
        if (l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", r23) == false) goto L36;
        float r6 = 1.0f;
    L37:
        r10[17] = r6;     // Catch: Throwable -> L79
        if (kotlin.text.h.U(r20, "password", false, 2, null) == false) goto L40;
        float r24 = 1.0f;
    L41:
        r10[18] = r24;     // Catch: Throwable -> L79
        if (k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", r20) == false) goto L44;
        float r25 = 1.0f;
    L45:
        r10[19] = r25;     // Catch: Throwable -> L79
        if (k("(?i)(sign in)|login|signIn", r20) == false) goto L48;
        float r26 = 1.0f;
    L49:
        r10[20] = r26;     // Catch: Throwable -> L79
        if (k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", r20) == false) goto L52;
        float r0 = 1.0f;
    L53:
        r10[21] = r0;     // Catch: Throwable -> L79
        if (l("ENGLISH", "PURCHASE", "BUTTON_TEXT", r111) == false) goto L56;
        float r7 = 1.0f;
    L57:
        r10[22] = r7;     // Catch: Throwable -> L79
        if (l("ENGLISH", "PURCHASE", "PAGE_TITLE", r16) == false) goto L60;
        float r3 = 1.0f;
    L61:
        r10[24] = r3;     // Catch: Throwable -> L79
        if (k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", r111) == false) goto L64;
        float r4 = 1.0f;
    L65:
        r10[25] = r4;     // Catch: Throwable -> L79
        if (k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", r16) == false) goto L68;
        float r5 = 1.0f;
    L69:
        r10[27] = r5;     // Catch: Throwable -> L79
        if (l("ENGLISH", "LEAD", "BUTTON_TEXT", r111) == false) goto L72;
        float r27 = 1.0f;
    L73:
        r10[28] = r27;     // Catch: Throwable -> L79
        if (l("ENGLISH", "LEAD", "PAGE_TITLE", r16) == false) goto L76;
        float r114 = 1.0f;
    L77:
        r10[29] = r114;     // Catch: Throwable -> L79
        return r10;
    L76:
        r114 = 0.0f;
        goto L77
    L72:
        r27 = 0.0f;
        goto L73
    L68:
        r5 = 0.0f;
        goto L69
    L64:
        r4 = 0.0f;
        goto L65
    L60:
        r3 = 0.0f;
        goto L61
    L56:
        r7 = 0.0f;
        goto L57
    L52:
        r0 = 0.0f;
        goto L53
    L48:
        r26 = 0.0f;
        goto L49
    L44:
        r25 = 0.0f;
        goto L45
    L40:
        r24 = 0.0f;
        goto L41
    L36:
        r6 = 0.0f;
        goto L37
    L32:
        r113 = 0.0f;
        goto L33
    L28:
        r112 = 0.0f;
        goto L29
    L13:
        r9 = 0.0f;
    L79:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final float[] i(JSONObject r14) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L56;
        return null;
    L56:
        float[] r3 = new float[30];     // Catch: Throwable -> L50
        int r4 = 0;
        int r5 = 0;
    L7:
        if (r5 >= 30) goto L9;
        r3[r5] = 0.0f;     // Catch: Throwable -> L50
        r5 = r5 + 1;     // Catch: Throwable -> L50
        goto L7
    L9:
        String r1 = r14.optString("text");     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r1, "node.optString(TEXT_KEY)");     // Catch: Throwable -> L50
        String r2 = r1.toLowerCase();     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L50
        String r6 = r14.optString("hint");     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r6, "node.optString(HINT_KEY)");     // Catch: Throwable -> L50
        String r7 = r6.toLowerCase();     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L50
        String r8 = r14.optString("classname");     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r8, "node.optString(CLASS_NAME_KEY)");     // Catch: Throwable -> L50
        String r9 = r8.toLowerCase();     // Catch: Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L50
        int r0 = r14.optInt("inputtype", -1);     // Catch: Throwable -> L50
        String[] r10 = {r2, r7};     // Catch: Throwable -> L50
        if (g(new String[]{"$", "amount", "price", "total"}, r10) == false) goto L13;
        r3[0] = r3[0] + 1.0f;     // Catch: Throwable -> L50
    L13:
        if (g(new String[]{"password", "pwd"}, r10) == false) goto L16;
        r3[1] = r3[1] + 1.0f;     // Catch: Throwable -> L50
    L16:
        if (g(new String[]{"tel", "phone"}, r10) == false) goto L19;
        r3[2] = r3[2] + 1.0f;     // Catch: Throwable -> L50
    L19:
        if (g(new String[]{"search"}, r10) == false) goto L21;
        r3[4] = r3[4] + 1.0f;     // Catch: Throwable -> L50
    L21:
        if (r0 < 0) goto L24;
        r3[5] = r3[5] + 1.0f;     // Catch: Throwable -> L50
    L24:
        if (r0 == 3) goto L26;
        if (r0 == 2) goto L26;
    L28:
        if (r0 != 32) goto L30;
    L31:
        r3[7] = r3[7] + 1.0f;     // Catch: Throwable -> L50
    L33:
        if (kotlin.text.h.U(r9, "checkbox", false, 2, null) == false) goto L36;
        r3[8] = r3[8] + 1.0f;     // Catch: Throwable -> L50
    L36:
        if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{r2}) == false) goto L39;
        r3[10] = r3[10] + 1.0f;     // Catch: Throwable -> L50
    L39:
        if (kotlin.text.h.U(r9, "radio", false, 2, null) == true) goto L41;
    L54:
        JSONArray r15 = r14.optJSONArray("childviews");     // Catch: JSONException -> L53 Throwable -> L50
        int r11 = r15.length();     // Catch: JSONException -> L53 Throwable -> L50
        if (r11 <= 0) goto L49;
    L45:
        int r12 = r4 + 1;     // Catch: JSONException -> L53 Throwable -> L50
        JSONObject r13 = r15.getJSONObject(r4);     // Catch: JSONException -> L53 Throwable -> L50
        Intrinsics.checkNotNullExpressionValue(r13, "childViews.getJSONObject(i)");     // Catch: JSONException -> L53 Throwable -> L50
        m(r3, i(r13));     // Catch: JSONException -> L53 Throwable -> L50
        if (r12 >= r11) goto L49;
        r4 = r12;
        goto L45
    L49:
        return r3;
    L41:
        if (kotlin.text.h.U(r9, "button", false, 2, null) == false) goto L54;
        r3[12] = r3[12] + 1.0f;     // Catch: Throwable -> L50
        goto L54
    L30:
        if (Patterns.EMAIL_ADDRESS.matcher(r2).matches() == false) goto L33;
    L26:
        r3[6] = r3[6] + 1.0f;     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final boolean j(JSONObject r11, JSONArray r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L42;
        return false;
    L42:
    L38:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        goto L40
    L6:
        if (r11.optBoolean("is_interacted") == false) goto L8;
        return true;
    L8:
        JSONArray r2 = r11.optJSONArray("childviews");     // Catch: Throwable -> L38 JSONException -> L41
        int r5 = r2.length();     // Catch: Throwable -> L38 JSONException -> L41
        if (r5 <= 0) goto L17;
        int r6 = 0;
    L11:
        int r7 = r6 + 1;     // Catch: Throwable -> L38 JSONException -> L41
        if (r2.getJSONObject(r6).optBoolean("is_interacted") == true) goto L13;
        if (r7 >= r5) goto L17;
        r6 = r7;
        goto L11
    L13:
        boolean r1 = true;
        boolean r8 = true;
    L18:
        JSONArray r9 = new JSONArray();     // Catch: Throwable -> L38 JSONException -> L41
        if (r1 == false) goto L27;
        int r13 = r2.length();     // Catch: Throwable -> L38 JSONException -> L41
        if (r13 <= 0) goto L37;
        int r0 = 0;
    L23:
        int r3 = r0 + 1;     // Catch: Throwable -> L38 JSONException -> L41
        r12.put(r2.getJSONObject(r0));     // Catch: Throwable -> L38 JSONException -> L41
        if (r3 >= r13) goto L37;
        r0 = r3;
    L37:
        return r8;
    L27:
        int r4 = r2.length();     // Catch: Throwable -> L38 JSONException -> L41
        if (r4 <= 0) goto L36;
        int r10 = 0;
    L30:
        int r14 = r10 + 1;     // Catch: Throwable -> L38 JSONException -> L41
        JSONObject r15 = r2.getJSONObject(r10);     // Catch: Throwable -> L38 JSONException -> L41
        Intrinsics.checkNotNullExpressionValue(r15, "child");     // Catch: Throwable -> L38 JSONException -> L41
        if (j(r15, r12) == false) goto L33;
        r9.put(r15);     // Catch: Throwable -> L38 JSONException -> L41
        r8 = true;
    L33:
        if (r14 >= r4) goto L36;
        r10 = r14;
    L36:
        r11.put("childviews", r9);     // Catch: Throwable -> L38 JSONException -> L41
    L17:
        r1 = false;
        r8 = false;
    L40:
        return false;
    }

    private final boolean k(String r3, String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return false;
    L10:
        return Pattern.compile(r3).matcher(r4).find();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean l(String r5, String r6, String r7, String r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L44;
        return false;
    L44:
        JSONObject r0 = e;     // Catch: Throwable -> L41
        String r2 = null;
        if (r0 == null) goto L39;
        JSONObject r1 = r0.optJSONObject("rulesForLanguage");     // Catch: Throwable -> L41
        if (r1 != null) goto L10;
        JSONObject r9 = null;
    L13:
        if (r9 != null) goto L15;
    L14:
        JSONObject r10 = null;
    L21:
        if (r10 == null) goto L29;
        JSONObject r11 = r10.optJSONObject("positiveRules");     // Catch: Throwable -> L41
        if (r11 == null) goto L29;
        Map<String, String> r12 = d;     // Catch: Throwable -> L41
        if (r12 == null) goto L33;
        r2 = r11.optString(r12.get(r7));     // Catch: Throwable -> L41
        goto L29
    L33:
        Intrinsics.x("textTypeInfo");     // Catch: Throwable -> L41
        throw null;     // Catch: Throwable -> L41
    L29:
        if (r2 != null) goto L32;
        return false;
    L32:
        return k(r2, r8);
    L15:
        JSONObject r13 = r9.optJSONObject("rulesForEvent");     // Catch: Throwable -> L41
        if (r13 == null) goto L14;
        Map<String, String> r3 = c;     // Catch: Throwable -> L41
        if (r3 == null) goto L35;
        r10 = r13.optJSONObject(r3.get(r6));     // Catch: Throwable -> L41
        goto L21
    L35:
        Intrinsics.x("eventInfo");     // Catch: Throwable -> L41
        throw null;     // Catch: Throwable -> L41
    L10:
        Map<String, String> r4 = b;     // Catch: Throwable -> L41
        if (r4 == null) goto L37;
        r9 = r1.optJSONObject(r4.get(r5));     // Catch: Throwable -> L41
        goto L13
    L37:
        Intrinsics.x("languageInfo");     // Catch: Throwable -> L41
        throw null;     // Catch: Throwable -> L41
    L39:
        Intrinsics.x("rules");     // Catch: Throwable -> L41
        throw null;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final void m(float[] r6, float[] r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r6.length - 1;     // Catch: Throwable -> L13
        if (r1 < 0) goto L12;
    L8:
        int r2 = r0 + 1;     // Catch: Throwable -> L13
        r6[r0] = r6[r0] + r7[r0];     // Catch: Throwable -> L13
        if (r2 > r1) goto L19;
        r0 = r2;
        goto L8
    L19:
        return;
    L12:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void n(JSONObject r7, StringBuilder r8, StringBuilder r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L37;
        return;
    L37:
        String r2 = r7.optString("text", "");     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r2, "view.optString(TEXT_KEY, \"\")");     // Catch: Throwable -> L32
        String r3 = r2.toLowerCase();     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r3, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L32
        String r1 = r7.optString("hint", "");     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r1, "view.optString(HINT_KEY, \"\")");     // Catch: Throwable -> L32
        String r4 = r1.toLowerCase();     // Catch: Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r4, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L32
        boolean r5 = true;
        int r6 = 0;
        if (r3.length() <= 0) goto L9;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L14;
        r8.append(r3);     // Catch: Throwable -> L32
        r8.append(" ");     // Catch: Throwable -> L32
    L14:
        if (r4.length() > 0) goto L17;
        r5 = false;
    L17:
        if (r5 == false) goto L19;
        r9.append(r4);     // Catch: Throwable -> L32
        r9.append(" ");     // Catch: Throwable -> L32
    L19:
        JSONArray r10 = r7.optJSONArray("childviews");     // Catch: Throwable -> L32
        if (r10 != null) goto L22;
        return;
    L22:
        int r11 = r10.length();     // Catch: Throwable -> L32
        if (r11 <= 0) goto L31;
    L24:
        int r12 = r6 + 1;
        JSONObject r13 = r10.getJSONObject(r6);     // Catch: JSONException -> L27 Throwable -> L32
        Intrinsics.checkNotNullExpressionValue(r13, "currentChildView");     // Catch: JSONException -> L27 Throwable -> L32
        n(r13, r8, r9);     // Catch: JSONException -> L27 Throwable -> L32
    L28:
        if (r12 >= r11) goto L39;
        r6 = r12;
        goto L24
    L39:
        return;
    L31:
        return;
    L9:
        r0 = false;
    L32:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
