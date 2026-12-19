package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class lb {

    @NotNull
    public static final lb a = null;
    public static int b = Integer.MIN_VALUE;

    @Nullable
    public static Boolean c;

    @Nullable
    public static String d;

    @Nullable
    public static String e;

    @Nullable
    public static String f;

    @Nullable
    public static String g;

    @Nullable
    public static String h;

    @Nullable
    public static String i;
    public static int j;

    @Nullable
    public static String k;

    @Nullable
    public static String l;

    @Nullable
    public static String m;

    @Nullable
    public static String n;

    @Nullable
    public static Location o;

    static {
        a = new lb();
        c = Boolean.FALSE;
        j = Integer.MIN_VALUE;
    }

    public lb() {
    }

    @NotNull
    public final HashMap<String, String> a() {
        HashMap<String, String> r0 = new HashMap();
        int r1 = b();
        if (r1 <= 0) goto L5;
        r0.put("u-age", String.valueOf(r1));
    L5:
        int r2 = n();
        if (r2 <= 0) goto L8;
        r0.put("u-yearofbirth", String.valueOf(r2));
    L8:
        String r3 = e();
        String r4 = m();
        String r5 = f();
        boolean r6 = false;
        if (r3 == null) goto L48;
        int r7 = r3.length() - 1;
        int r8 = 0;
        boolean r9 = false;
    L11:
        if (r8 > r7) goto L27;
        if (r9 == true) goto L14;
        int r10 = r8;
    L16:
        if (Intrinsics.h(r3.charAt(r10), 32) > 0) goto L18;
        boolean r11 = true;
    L19:
        if (r9 == false) goto L20;
        if (r11 == false) goto L27;
        r7 = r7 - 1;
        goto L11
    L20:
        if (r11 == false) goto L21;
        r8 = r8 + 1;
        goto L11
    L21:
        r9 = true;
        goto L11
    L18:
        r11 = false;
        goto L19
    L14:
        r10 = r7;
    L27:
        if (r3.subSequence(r8, r7 + 1).toString().length() <= 0) goto L29;
        boolean r12 = true;
    L30:
        if (r12 == false) goto L48;
        int r13 = r3.length() - 1;
        int r14 = 0;
        boolean r15 = false;
    L32:
        if (r14 > r13) goto L47;
        if (r15 == true) goto L35;
        int r16 = r14;
    L37:
        if (Intrinsics.h(r3.charAt(r16), 32) > 0) goto L39;
        boolean r17 = true;
    L40:
        if (r15 == false) goto L41;
        if (r17 == false) goto L47;
        r13 = r13 - 1;
        goto L32
    L41:
        if (r17 == false) goto L42;
        r14 = r14 + 1;
        goto L32
    L42:
        r15 = true;
        goto L32
    L39:
        r17 = false;
        goto L40
    L35:
        r16 = r13;
    L47:
        String r18 = r3.subSequence(r14, r13 + 1).toString();
    L50:
        if (r4 == null) goto L89;
        int r19 = r4.length() - 1;
        int r20 = 0;
        boolean r110 = false;
    L52:
        if (r20 > r19) goto L68;
        if (r110 == true) goto L55;
        int r111 = r20;
    L57:
        if (Intrinsics.h(r4.charAt(r111), 32) > 0) goto L59;
        boolean r112 = true;
    L60:
        if (r110 == false) goto L61;
        if (r112 == false) goto L68;
        r19 = r19 - 1;
        goto L52
    L61:
        if (r112 == false) goto L62;
        r20 = r20 + 1;
        goto L52
    L62:
        r110 = true;
        goto L52
    L59:
        r112 = false;
        goto L60
    L55:
        r111 = r19;
    L68:
        if (r4.subSequence(r20, r19 + 1).toString().length() <= 0) goto L70;
        boolean r21 = true;
    L71:
        if (r21 == false) goto L89;
        StringBuilder r22 = new StringBuilder();
        r22.append(r18);
        r22.append('-');
        int r23 = r4.length() - 1;
        int r24 = 0;
        boolean r113 = false;
    L73:
        if (r24 > r23) goto L88;
        if (r113 == true) goto L76;
        int r114 = r24;
    L78:
        if (Intrinsics.h(r4.charAt(r114), 32) > 0) goto L80;
        boolean r115 = true;
    L81:
        if (r113 == false) goto L82;
        if (r115 == false) goto L88;
        r23 = r23 - 1;
        goto L73
    L82:
        if (r115 == false) goto L83;
        r24 = r24 + 1;
        goto L73
    L83:
        r113 = true;
        goto L73
    L80:
        r115 = false;
        goto L81
    L76:
        r114 = r23;
    L88:
        r22.append(r4.subSequence(r24, r23 + 1).toString());
        r18 = r22.toString();
        goto L89
    L70:
        r21 = false;
    L89:
        if (r5 == null) goto L128;
        int r25 = r5.length() - 1;
        int r26 = 0;
        boolean r27 = false;
    L91:
        if (r26 > r25) goto L107;
        if (r27 == true) goto L94;
        int r116 = r26;
    L96:
        if (Intrinsics.h(r5.charAt(r116), 32) > 0) goto L98;
        boolean r117 = true;
    L99:
        if (r27 == false) goto L100;
        if (r117 == false) goto L107;
        r25 = r25 - 1;
        goto L91
    L100:
        if (r117 == false) goto L101;
        r26 = r26 + 1;
        goto L91
    L101:
        r27 = true;
        goto L91
    L98:
        r117 = false;
        goto L99
    L94:
        r116 = r25;
    L107:
        if (r5.subSequence(r26, r25 + 1).toString().length() <= 0) goto L109;
        boolean r28 = true;
    L110:
        if (r28 == false) goto L128;
        StringBuilder r29 = new StringBuilder();
        r29.append(r18);
        r29.append('-');
        int r30 = r5.length() - 1;
        int r31 = 0;
        boolean r32 = false;
    L112:
        if (r31 > r30) goto L127;
        if (r32 == true) goto L115;
        int r33 = r31;
    L117:
        if (Intrinsics.h(r5.charAt(r33), 32) > 0) goto L119;
        boolean r34 = true;
    L120:
        if (r32 == false) goto L121;
        if (r34 == false) goto L127;
        r30 = r30 - 1;
        goto L112
    L121:
        if (r34 == false) goto L122;
        r31 = r31 + 1;
        goto L112
    L122:
        r32 = true;
        goto L112
    L119:
        r34 = false;
        goto L120
    L115:
        r33 = r30;
    L127:
        r29.append(r5.subSequence(r31, r30 + 1).toString());
        r18 = r29.toString();
        goto L128
    L109:
        r28 = false;
    L128:
        int r35 = r18.length() - 1;
        int r36 = 0;
        boolean r37 = false;
    L129:
        if (r36 > r35) goto L145;
        if (r37 == true) goto L132;
        int r38 = r36;
    L134:
        if (Intrinsics.h(r18.charAt(r38), 32) > 0) goto L136;
        boolean r39 = true;
    L137:
        if (r37 == false) goto L138;
        if (r39 == false) goto L145;
        r35 = r35 - 1;
        goto L129
    L138:
        if (r39 == false) goto L139;
        r36 = r36 + 1;
        goto L129
    L139:
        r37 = true;
        goto L129
    L136:
        r39 = false;
        goto L137
    L132:
        r38 = r35;
    L145:
        if (r18.subSequence(r36, r35 + 1).toString().length() <= 0) goto L147;
        r6 = true;
    L147:
        if (r6 == false) goto L149;
        r0.put("u-location", r18);
    L149:
        String r40 = c();
        if (r40 == null) goto L153;
        Locale r41 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r41, "ENGLISH");
        String r42 = r40.toLowerCase(r41);
        Intrinsics.checkNotNullExpressionValue(r42, "(this as java.lang.String).toLowerCase(locale)");
        r0.put("u-agegroup", r42);
    L153:
        String r43 = d();
        if (r43 == null) goto L157;
        r0.put("u-areacode", r43);
    L157:
        String r44 = l();
        if (r44 == null) goto L161;
        r0.put("u-postalcode", r44);
    L161:
        String r45 = h();
        if (r45 == null) goto L165;
        r0.put("u-gender", r45);
    L165:
        String r46 = g();
        if (r46 == null) goto L169;
        r0.put("u-education", r46);
    L169:
        String r47 = j();
        if (r47 == null) goto L173;
        r0.put("u-language", r47);
    L173:
        String r48 = i();
        if (r48 == null) goto L177;
        r0.put("u-interests", r48);
    L177:
        Boolean r49 = o();
        if (r49 != null) goto L181;
    L185:
        return r0;
    L181:
        if (r49.booleanValue() == false) goto L183;
        String r50 = "1";
    L184:
        r0.put("u-age-restricted", r50);
        goto L185
    L183:
        r50 = "0";
        goto L184
    L29:
        r12 = false;
    L48:
        r18 = "";
        goto L50
    }

    public final void a(int r4) {
        Context r0 = vc.d();
        if (r4 == Integer.MIN_VALUE) goto L8;
        b = r4;
        if (r0 == null) goto L9;
        t6.b.a(r0, "user_info_store").b("user_age", r4);
        return;
    L9:
        return;
    }

    public final void a(@Nullable Location r6) {
        Context r0 = vc.d();
        if (r6 == null) goto L8;
        o = r6;
        if (r0 == null) goto L9;
        StringBuilder r1 = new StringBuilder();
        r1.append(r6.getLatitude());
        r1.append(',');
        r1.append(r6.getLongitude());
        r1.append(',');
        r1.append((int) r6.getAccuracy());
        r1.append(',');
        r1.append(r6.getTime());
        String r7 = r1.toString();
        t6.b.a(r0, "user_info_store").b("user_location", r7);
        return;
    L9:
        return;
    }

    public final int b() {
        int r0 = b;
        int r1 = Integer.MIN_VALUE;
        if (r0 == Integer.MIN_VALUE) goto L5;
        return r0;
    L5:
        Context r2 = vc.d();
        if (r2 == null) goto L9;
        r1 = t6.b.a(r2, "user_info_store").a("user_age", Integer.MIN_VALUE);
    L9:
        b = r1;
        return r1;
    }

    public final void b(int r4) {
        Context r0 = vc.d();
        if (r4 == Integer.MIN_VALUE) goto L8;
        j = r4;
        if (r0 == null) goto L9;
        t6.b.a(r0, "user_info_store").b("user_yob", r4);
        return;
    L9:
        return;
    }

    @Nullable
    public final String c() {
        String r0 = d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_age_group", null);
    L9:
        d = r2;
        return r2;
    }

    @Nullable
    public final String d() {
        String r0 = e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_area_code", null);
    L9:
        e = r2;
        return r2;
    }

    @Nullable
    public final String e() {
        String r0 = g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_city_code", null);
    L9:
        g = r2;
        return r2;
    }

    @Nullable
    public final String f() {
        String r0 = i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_country_code", null);
    L9:
        i = r2;
        return r2;
    }

    @Nullable
    public final String g() {
        String r0 = l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_education", null);
    L9:
        l = r2;
        return r2;
    }

    @Nullable
    public final String h() {
        String r0 = k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_gender", null);
    L9:
        k = r2;
        return r2;
    }

    @Nullable
    public final String i() {
        String r0 = n;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_interest", null);
    L9:
        n = r2;
        return r2;
    }

    @Nullable
    public final String j() {
        String r0 = m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_language", null);
    L9:
        m = r2;
        return r2;
    }

    @Nullable
    public final Location k() {
        Location r0 = o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        Location r2 = null;
        if (r1 != null) goto L8;
        return null;
    L8:
        String r3 = t6.b.a(r1, "user_info_store").a("user_location", null);
        if (r3 != null) goto L11;
        return null;
    L11:
        Location r4 = new Location("");
        Object[] r5 = new Regex(",").split(r3, 0).toArray(new String[0]);     // Catch: Throwable -> L19
        if (r5 == null) goto L16;
        String[] r6 = (String[]) r5;     // Catch: Throwable -> L19
        r4.setLatitude(Double.parseDouble(r6[0]));     // Catch: Throwable -> L19
        r4.setLongitude(Double.parseDouble(r6[1]));     // Catch: Throwable -> L19
        r4.setAccuracy(Float.parseFloat(r6[2]));     // Catch: Throwable -> L19
        r4.setTime(Long.parseLong(r6[3]));     // Catch: Throwable -> L19
        r2 = r4;
        goto L17
    L16:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L19
    L17:
        o = r2;
        return r2;
    }

    @Nullable
    public final String l() {
        String r0 = f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_post_code", null);
    L9:
        f = r2;
        return r2;
    }

    @Nullable
    public final String m() {
        String r0 = h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r1 = vc.d();
        String r2 = null;
        if (r1 == null) goto L9;
        r2 = t6.b.a(r1, "user_info_store").a("user_state_code", null);
    L9:
        h = r2;
        return r2;
    }

    public final int n() {
        int r0 = j;
        int r1 = Integer.MIN_VALUE;
        if (r0 == Integer.MIN_VALUE) goto L5;
        return r0;
    L5:
        Context r2 = vc.d();
        if (r2 == null) goto L9;
        r1 = t6.b.a(r2, "user_info_store").a("user_yob", Integer.MIN_VALUE);
    L9:
        j = r1;
        return r1;
    }

    @Nullable
    public final Boolean o() {
        Context r0 = vc.d();
        if (r0 == null) goto L6;
        c = Boolean.valueOf(t6.b.a(r0, "user_info_store").a("user_age_restricted", false));
    L6:
        return c;
    }
}
