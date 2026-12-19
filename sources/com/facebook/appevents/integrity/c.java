package com.facebook.appevents.integrity;

import android.os.Build;
import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;
    private static boolean b;

    @Nullable
    private static JSONArray c;

    @NotNull
    private static String[] d;

    static {
        a = new c();
        d = new String[]{"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};
    }

    private c() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L12;
        return;
    L12:
        a.g();     // Catch: Throwable -> L9
        if (c == null) goto L14;
        b = true;     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    @JvmStatic
    public static final void b(@NotNull Bundle r6, @NotNull String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L33;
        return;
    L33:
        Intrinsics.checkNotNullParameter(r6, "params");     // Catch: Throwable -> L30
        Intrinsics.checkNotNullParameter(r7, "event");     // Catch: Throwable -> L30
        r6.putString("event", r7);     // Catch: Throwable -> L30
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L30
        z0 r3 = z0.a;     // Catch: Throwable -> L30
        Locale r4 = r3.J();     // Catch: Throwable -> L30
        String r5 = "";
        if (r4 != null) goto L9;
    L8:
        String r8 = "";
    L12:
        r1.append(r8);     // Catch: Throwable -> L30
        r1.append('_');     // Catch: Throwable -> L30
        Locale r9 = r3.J();     // Catch: Throwable -> L30
        if (r9 != null) goto L15;
    L14:
        String r10 = "";
    L18:
        r1.append(r10);     // Catch: Throwable -> L30
        r6.putString("_locale", r1.toString());     // Catch: Throwable -> L30
        String r2 = r3.R();     // Catch: Throwable -> L30
        if (r2 != null) goto L21;
        r2 = "";
    L21:
        r6.putString("_appVersion", r2);     // Catch: Throwable -> L30
        r6.putString("_deviceOS", "ANDROID");     // Catch: Throwable -> L30
        r6.putString("_platform", "mobile");     // Catch: Throwable -> L30
        String r11 = Build.MODEL;     // Catch: Throwable -> L30
        if (r11 != null) goto L24;
        r11 = "";
    L24:
        r6.putString("_deviceModel", r11);     // Catch: Throwable -> L30
        r6.putString("_nativeAppID", w.m());     // Catch: Throwable -> L30
        String r12 = r3.R();     // Catch: Throwable -> L30
        if (r12 == null) goto L28;
        r5 = r12;
    L28:
        r6.putString("_nativeAppShortVersion", r5);     // Catch: Throwable -> L30
        r6.putString("_timezone", r3.E());     // Catch: Throwable -> L30
        r6.putString("_carrier", r3.z());     // Catch: Throwable -> L30
        r6.putString("_deviceOSTypeName", "ANDROID");     // Catch: Throwable -> L30
        r6.putString("_deviceOSVersion", Build.VERSION.RELEASE);     // Catch: Throwable -> L30
        r6.putLong("_remainingDiskGB", r3.x());     // Catch: Throwable -> L30
        return;
    L15:
        r10 = r9.getCountry();     // Catch: Throwable -> L30
        if (r10 != null) goto L18;
    L9:
        r8 = r4.getLanguage();     // Catch: Throwable -> L30
        if (r8 != null) goto L12;
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    @JvmStatic
    @Nullable
    public static final String c(@NotNull JSONObject r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r3, "logic");     // Catch: Throwable -> L10
        Iterator<String> r4 = r3.keys();     // Catch: Throwable -> L10
        if (r4.hasNext() == false) goto L9;
        return r4.next();
    L9:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String d(@Nullable Bundle r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L43;
        return null;
    L43:
        JSONArray r1 = c;     // Catch: Throwable -> L40
        if (r1 == null) goto L38;
        if (r1 != null) goto L9;
        Integer r2 = null;
    L10:
        if (r2 != null) goto L13;
    L15:
        JSONArray r3 = c;     // Catch: Throwable -> L40
        if (r3 == null) goto L37;
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L40
        int r5 = 0;
        int r6 = r3.length();     // Catch: Throwable -> L40
        if (r6 <= 0) goto L34;
    L19:
        int r7 = r5 + 1;     // Catch: Throwable -> L40
        String r8 = r3.optString(r5);     // Catch: Throwable -> L40
        if (r8 == null) goto L31;
        JSONObject r9 = new JSONObject(r8);     // Catch: Throwable -> L40
        long r10 = r9.optLong("id");     // Catch: Throwable -> L40
        if (r10 == 0) goto L31;
        String r11 = r9.optString("rule");     // Catch: Throwable -> L40
        if (r11 == null) goto L31;
        if (f(r11, r12) == false) goto L31;
        r4.add(Long.valueOf(r10));     // Catch: Throwable -> L40
    L31:
        if (r7 >= r6) goto L34;
        r5 = r7;
    L34:
        String r13 = new JSONArray(r4).toString();     // Catch: Throwable -> L40
        Intrinsics.checkNotNullExpressionValue(r13, "JSONArray(res).toString()");     // Catch: Throwable -> L40
        return r13;
    L37:
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");     // Catch: Throwable -> L40
    L13:
        if (r2.intValue() != 0) goto L15;
        return "[]";
    L9:
        r2 = Integer.valueOf(r1.length());     // Catch: Throwable -> L40
        goto L10
    L38:
        return "[]";
    L40:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final ArrayList<String> e(@Nullable JSONArray r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L5;
        return null;
    L5:
        if (r6 != null) goto L17;
        return null;
    L17:
        ArrayList<String> r1 = new ArrayList();     // Catch: Throwable -> L14
        int r3 = 0;
        int r4 = r6.length();     // Catch: Throwable -> L14
        if (r4 <= 0) goto L13;
    L9:
        int r5 = r3 + 1;     // Catch: Throwable -> L14
        r1.add(r6.get(r3).toString());     // Catch: Throwable -> L14
        if (r5 >= r4) goto L13;
        r3 = r5;
    L13:
        return r1;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    public static final boolean f(@Nullable String r6, @Nullable Bundle r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L5;
        return false;
    L5:
        if (r6 == null) goto L61;
        if (r7 == null) goto L61;
        JSONObject r1 = new JSONObject(r6);     // Catch: Throwable -> L59
        String r8 = c(r1);     // Catch: Throwable -> L59
        if (r8 != null) goto L11;
        return false;
    L11:
        Object r2 = r1.get(r8);     // Catch: Throwable -> L59
        int r3 = r8.hashCode();     // Catch: Throwable -> L59
        if (r3 == 3555) goto L40;
        if (r3 == 96727) goto L24;
        if (r3 == 109267) goto L19;
    L41:
        JSONObject r4 = (JSONObject) r2;     // Catch: Throwable -> L59
        if (r4 != null) goto L45;
        return false;
    L45:
        return j(r8, r4, r7);
    L19:
        if (r8.equals("not") == false) goto L41;
        return !f(r2.toString(), r7);
    L24:
        if (r8.equals("and") == false) goto L41;
        JSONArray r5 = (JSONArray) r2;     // Catch: Throwable -> L59
        if (r5 != null) goto L29;
        return false;
    L29:
        int r9 = r5.length();     // Catch: Throwable -> L59
        if (r9 <= 0) goto L38;
        int r10 = 0;
    L32:
        int r11 = r10 + 1;     // Catch: Throwable -> L59
        if (f(r5.get(r10).toString(), r7) == false) goto L34;
        if (r11 >= r9) goto L38;
        r10 = r11;
        goto L32
    L34:
        return false;
    L38:
        return true;
    L40:
        if (r8.equals("or") == false) goto L41;
        JSONArray r12 = (JSONArray) r2;     // Catch: Throwable -> L59
        if (r12 != null) goto L49;
        return false;
    L49:
        int r13 = r12.length();     // Catch: Throwable -> L59
        if (r13 <= 0) goto L58;
        int r14 = 0;
    L52:
        int r15 = r14 + 1;     // Catch: Throwable -> L59
        if (f(r12.get(r14).toString(), r7) == true) goto L54;
        if (r15 >= r13) goto L58;
        r14 = r15;
        goto L52
    L54:
        return true;
    L58:
        return false;
    L59:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    L61:
        return false;
    }

    private final void g() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        FetchedAppSettingsManager r0 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L10
        t r1 = FetchedAppSettingsManager.q(w.m(), false);     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        return;
    L8:
        c = r1.h();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void h(@Nullable Bundle r2, @NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r3, "event");     // Catch: Throwable -> L11
        if (b == false) goto L18;
        if (r2 == null) goto L19;
        b(r2, r3);     // Catch: Exception -> L14 Throwable -> L11
        r2.putString("_audiencePropertyIds", d(r2));     // Catch: Exception -> L14 Throwable -> L11
        r2.putString("cs_maca", "1");     // Catch: Exception -> L14 Throwable -> L11
        i(r2);     // Catch: Exception -> L14 Throwable -> L11
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    @JvmStatic
    public static final void i(@NotNull Bundle r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L13;
        return;
    L13:
        Intrinsics.checkNotNullParameter(r5, "params");     // Catch: Throwable -> L10
        String[] r1 = d;     // Catch: Throwable -> L10
        int r2 = 0;
        int r3 = r1.length;     // Catch: Throwable -> L10
    L6:
        if (r2 >= r3) goto L9;
        String r4 = r1[r2];     // Catch: Throwable -> L10
        r2 = r2 + 1;     // Catch: Throwable -> L10
        r5.remove(r4);     // Catch: Throwable -> L10
        goto L6
    L9:
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }

    @JvmStatic
    public static final boolean j(@NotNull String r9, @NotNull JSONObject r10, @Nullable Bundle r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L248;
        return false;
    L248:
        Intrinsics.checkNotNullParameter(r9, "variable");     // Catch: Throwable -> L245
        Intrinsics.checkNotNullParameter(r10, "values");     // Catch: Throwable -> L245
        String r1 = c(r10);     // Catch: Throwable -> L245
        if (r1 != null) goto L8;
        return false;
    L8:
        String r3 = r10.get(r1).toString();     // Catch: Throwable -> L245
        ArrayList<String> r12 = e(r10.optJSONArray(r1));     // Catch: Throwable -> L245
        Boolean r5 = null;
        if (Intrinsics.c(r1, "exists") == false) goto L16;
        if (r11 == null) goto L14;
        r5 = Boolean.valueOf(r11.containsKey(r9));     // Catch: Throwable -> L245
    L14:
        return Intrinsics.c(r5, Boolean.valueOf(Boolean.parseBoolean(r3)));
    L16:
        if (r11 != null) goto L18;
        Object r6 = null;
    L19:
        if (r6 != null) goto L27;
        if (r11 != null) goto L22;
        r6 = null;
    L23:
        if (r6 != null) goto L27;
        return false;
    L22:
        r6 = r11.get(r9);     // Catch: Throwable -> L245
    L27:
        switch(r1.hashCode()) {
            case -1729128927: goto L231;
            case -1179774633: goto L225;
            case -1039699439: goto L218;
            case -969266188: goto L214;
            case -966353971: goto L210;
            case -665609109: goto L207;
            case -567445985: goto L203;
            case -327990090: goto L189;
            case -159812115: goto L167;
            case -92753547: goto L145;
            case 60: goto L139;
            case 61: goto L135;
            case 62: goto L129;
            case 1084: goto L123;
            case 1921: goto L117;
            case 1952: goto L114;
            case 1983: goto L108;
            case 3244: goto L105;
            case 3294: goto L102;
            case 3309: goto L99;
            case 3365: goto L96;
            case 3449: goto L93;
            case 3464: goto L90;
            case 3511: goto L87;
            case 102680: goto L84;
            case 107485: goto L81;
            case 108954: goto L78;
            case 127966736: goto L66;
            case 127966857: goto L63;
            case 363990325: goto L51;
            case 1091487233: goto L48;
            case 1918401035: goto L42;
            case 1961112862: goto L30;
            default: goto L310;
        };
    L310:
        return false;
    L30:
        if (r1.equals("i_starts_with") == false) goto L244;
        String r13 = r6.toString();     // Catch: Throwable -> L245
        if (r13 == null) goto L40;
        Locale r14 = Locale.ROOT;     // Catch: Throwable -> L245
        String r15 = r13.toLowerCase(r14);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r15, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (r3 == null) goto L38;
        String r16 = r3.toLowerCase(r14);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r16, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        return h.P(r15, r16, false, 2, null);
    L38:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L40:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L244:
        return false;
    L42:
        if (r1.equals("not_contains") == true) goto L45;
        return false;
    L45:
        if (h.U(r6.toString(), r3, false, 2, null) == false) goto L285;
        return false;
    L285:
        return true;
    L48:
        if (r1.equals("i_is_not_any") == false) goto L262;
    L147:
        if (r12 != null) goto L150;
        return false;
    L150:
        if (r12.isEmpty() == true) goto L285;
        Iterator<T> r17 = r12.iterator();     // Catch: Throwable -> L245
    L154:
        if (r17.hasNext() == false) goto L285;
        String r18 = (String) r17.next();     // Catch: Throwable -> L245
        if (r18 == null) goto L165;
        Locale r19 = Locale.ROOT;     // Catch: Throwable -> L245
        String r110 = r18.toLowerCase(r19);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r110, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        String r2 = r6.toString();     // Catch: Throwable -> L245
        if (r2 == null) goto L163;
        String r111 = r2.toLowerCase(r19);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r111, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if ((!Intrinsics.c(r110, r111)) == true) goto L154;
        return false;
    L163:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L165:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L262:
        return false;
    L51:
        if (r1.equals("i_contains") == false) goto L263;
        String r20 = r6.toString();     // Catch: Throwable -> L245
        if (r20 == null) goto L61;
        Locale r112 = Locale.ROOT;     // Catch: Throwable -> L245
        String r21 = r20.toLowerCase(r112);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r21, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (r3 == null) goto L59;
        String r113 = r3.toLowerCase(r112);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r113, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        return h.U(r21, r113, false, 2, null);
    L59:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L61:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L263:
        return false;
    L63:
        if (r1.equals("i_str_in") == false) goto L265;
    L169:
        if (r12 != null) goto L172;
        return false;
    L172:
        if (r12.isEmpty() == true) goto L295;
        Iterator<T> r22 = r12.iterator();     // Catch: Throwable -> L245
    L176:
        if (r22.hasNext() == false) goto L311;
        String r114 = (String) r22.next();     // Catch: Throwable -> L245
        if (r114 == null) goto L187;
        Locale r115 = Locale.ROOT;     // Catch: Throwable -> L245
        String r116 = r114.toLowerCase(r115);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r116, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        String r4 = r6.toString();     // Catch: Throwable -> L245
        if (r4 == null) goto L185;
        String r117 = r4.toLowerCase(r115);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r117, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (Intrinsics.c(r116, r117) == false) goto L176;
    L185:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L187:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L311:
        return false;
    L295:
        return false;
    L265:
        return false;
    L66:
        if (r1.equals("i_str_eq") == false) goto L266;
        String r23 = r6.toString();     // Catch: Throwable -> L245
        if (r23 == null) goto L76;
        Locale r118 = Locale.ROOT;     // Catch: Throwable -> L245
        String r24 = r23.toLowerCase(r118);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r24, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (r3 == null) goto L74;
        String r119 = r3.toLowerCase(r118);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r119, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        return Intrinsics.c(r24, r119);
    L74:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L76:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L266:
        return false;
    L78:
        if (r1.equals("neq") == true) goto L126;
        return false;
    L126:
        if (Intrinsics.c(r6.toString(), r3) == false) goto L285;
        return false;
    L81:
        if (r1.equals("lte") == true) goto L120;
        return false;
    L120:
        if (Double.parseDouble(r6.toString()) <= Double.parseDouble(r3)) goto L285;
        return false;
    L84:
        if (r1.equals("gte") == true) goto L111;
        return false;
    L111:
        if (Double.parseDouble(r6.toString()) >= Double.parseDouble(r3)) goto L285;
        return false;
    L87:
        if (r1.equals("ne") == true) goto L126;
        return false;
    L90:
        if (r1.equals("lt") == true) goto L142;
        return false;
    L142:
        if (Double.parseDouble(r6.toString()) < Double.parseDouble(r3)) goto L285;
        return false;
    L93:
        if (r1.equals("le") == true) goto L120;
        return false;
    L96:
        if (r1.equals("in") == false) goto L274;
    L227:
        if (r12 != null) goto L229;
        return false;
    L229:
        String r25 = r6.toString();     // Catch: Throwable -> L245
    L306:
        return r12.contains(r25);
    L274:
        return false;
    L99:
        if (r1.equals("gt") == true) goto L132;
        return false;
    L132:
        if (Double.parseDouble(r6.toString()) > Double.parseDouble(r3)) goto L285;
        return false;
    L102:
        if (r1.equals("ge") == true) goto L111;
        return false;
    L105:
        if (r1.equals("eq") == true) goto L289;
        return false;
    L289:
        return Intrinsics.c(r6.toString(), r3);
    L108:
        if (r1.equals(">=") == true) goto L111;
        return false;
    L114:
        if (r1.equals("==") == true) goto L289;
        return false;
    L117:
        if (r1.equals("<=") == true) goto L120;
        return false;
    L123:
        if (r1.equals("!=") == true) goto L126;
        return false;
    L129:
        if (r1.equals(">") == true) goto L132;
        return false;
    L135:
        if (r1.equals(ContainerUtils.KEY_VALUE_DELIMITER) == true) goto L289;
        return false;
    L139:
        if (r1.equals("<") == true) goto L142;
        return false;
    L145:
        if (r1.equals("i_str_not_in") == true) goto L147;
        return false;
    L167:
        if (r1.equals("i_is_any") == true) goto L169;
        return false;
    L189:
        if (r1.equals("i_str_neq") == false) goto L296;
        String r26 = r6.toString();     // Catch: Throwable -> L245
        if (r26 == null) goto L201;
        Locale r120 = Locale.ROOT;     // Catch: Throwable -> L245
        String r27 = r26.toLowerCase(r120);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r27, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (r3 == null) goto L199;
        String r121 = r3.toLowerCase(r120);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r121, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (Intrinsics.c(r27, r121) == false) goto L285;
        return false;
    L199:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L201:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L296:
        return false;
    L203:
        if (r1.equals("contains") == true) goto L299;
        return false;
    L299:
        return h.U(r6.toString(), r3, false, 2, null);
    L207:
        if (r1.equals("is_not_any") == false) goto L300;
    L220:
        if (r12 != null) goto L222;
        return false;
    L222:
        r25 = r6.toString();     // Catch: Throwable -> L245
        goto L306
    L300:
        return false;
    L210:
        if (r1.equals("regex_match") == true) goto L302;
        return false;
    L302:
        return new Regex(r3).matches(r6.toString());
    L214:
        if (r1.equals("starts_with") == true) goto L304;
        return false;
    L304:
        return h.P(r6.toString(), r3, false, 2, null);
    L218:
        if (r1.equals("not_in") == true) goto L220;
        return false;
    L225:
        if (r1.equals("is_any") == true) goto L227;
        return false;
    L231:
        if (r1.equals("i_not_contains") == false) goto L308;
        String r28 = r6.toString();     // Catch: Throwable -> L245
        if (r28 == null) goto L243;
        Locale r122 = Locale.ROOT;     // Catch: Throwable -> L245
        String r29 = r28.toLowerCase(r122);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r29, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (r3 == null) goto L241;
        String r123 = r3.toLowerCase(r122);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r123, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        if (h.U(r29, r123, false, 2, null) == false) goto L285;
        return false;
    L241:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L243:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L245
    L308:
        return false;
    L18:
        String r7 = r9.toLowerCase(Locale.ROOT);     // Catch: Throwable -> L245
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");     // Catch: Throwable -> L245
        r6 = r11.get(r7);     // Catch: Throwable -> L245
    L245:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return false;
    }
}
