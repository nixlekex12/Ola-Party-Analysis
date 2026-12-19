package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.URLUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x6 {

    @NotNull
    public static final a h = null;

    @NotNull
    public final Context a;

    @NotNull
    public final y6 b;

    @Nullable
    public final f2 c;

    @Nullable
    public final w6 d;

    @NotNull
    public final qb e;

    @Nullable
    public final c7 f;

    @Nullable
    public final l5 g;

    public static final class a {
        public a() {
        }

        @NotNull
        public final String a(@Nullable String r9, @Nullable String r10) {
            boolean r0 = false;
            if (r9 != null) goto L5;
        L8:
            boolean r2 = true;
        L10:
            if (r2 == false) goto L51;
            return "invalid";
        L51:
            Uri r3 = Uri.parse(r9);     // Catch: Exception -> L50
            String r4 = r3.getScheme();     // Catch: Exception -> L50
            if (r4 != null) goto L15;
        L18:
            boolean r5 = true;
        L20:
            if (r5 == false) goto L23;
            return "invalid";
        L23:
            if (Intrinsics.c(r3.getScheme(), "inmobinativebrowser") == false) goto L26;
            return "inmobinativebrowser";
        L26:
            if (Intrinsics.c(r3.getScheme(), "inmobideeplink") == true) goto L55;
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);     // Catch: Exception -> L50
            if (r9.length() != 0) goto L31;
            boolean r6 = true;
        L32:
            if (r6 == true) goto L41;
            Uri r11 = Uri.parse(r9);     // Catch: Exception -> L50
            if (Intrinsics.c("market", r11.getScheme()) == false) goto L37;
        L40:
            r0 = true;
            goto L41
        L37:
            if (Intrinsics.c("play.google.com", r11.getHost()) == true) goto L40;
            if (Intrinsics.c("market.android.com", r11.getHost()) == true) goto L40;
        L41:
            if (r0 == true) goto L56;
            p2 r12 = p2.a;     // Catch: Exception -> L50
            Intrinsics.checkNotNullExpressionValue(r3, "uri");     // Catch: Exception -> L50
            if (r12.a(r3) == false) goto L47;
            if (r10 != null) goto L57;
            String r13 = "DEFAULT";
        L49:
            return r13;
        L57:
            return r10;
        L47:
            r13 = "deeplink";
            goto L49
        L56:
            return "market";
        L31:
            r6 = false;
            goto L32
        L55:
            return "inmobideeplink";
        L15:
            if (r4.length() == 0) goto L18;
            r5 = false;
        L50:
            return "invalid";
        L5:
            if (r9.length() == 0) goto L8;
            r2 = false;
            goto L10
        }
    }

    public static final class b {
        public final int a;

        @Nullable
        public final Integer b;

        public b(int r1, @Nullable Integer r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ b(int r1, Integer r2, int r3) {
            this(r1, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r0 = this.a * 31;
            Integer r1 = this.b;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "OpenRequestResultData(result=" + this.a + ", errorCode=" + this.b + ')';
        }
    }

    static {
        h = new a();
    }

    public x6(@NotNull Context r2, @NotNull y6 r3, @Nullable f2 r4, @Nullable w6 r5, @NotNull qb r6, @Nullable c7 r7, @Nullable l5 r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "landingPageState");
        Intrinsics.checkNotNullParameter(r6, "redirectionValidator");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    public static /* synthetic */ b a(x6 r0, String r1, String r2, String r3, boolean r4, int r5) {
        if ((r5 & 8) == 0) goto L6;
        r4 = true;
    L6:
        return r0.a(r1, r2, r3, r4);
    }

    public static final void a(Map r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "$keyValueMap");
        Intrinsics.checkNotNullParameter(r3, "$eventType");
        r2.put("networkType", u3.q());
        fd.a(r3, r2, null, 4);
    }

    public final int a(@NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r13, "api");
        if (r12.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L15;
        l5 r14 = this.g;
        if (r14 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r14.b("x6", "processOpenEmbeddedRequest failed due to empty URL");
        return 2;
    L46:
        return 2;
    L15:
        if (z0.a.a(this.a, r12, this.e, r13, this.g) == false) goto L17;
        return 0;
    L17:
        p2 r15 = p2.a;
        Uri r1 = Uri.parse(r12);
        Intrinsics.checkNotNullExpressionValue(r1, "parse(url)");
        if (r15.a(r1) == false) goto L38;
        Intent r16 = new Intent(this.a, InMobiAdActivity.class);
        r16.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
        r16.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", r12);
        r16.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
        c7 r2 = this.f;
        if (r2 != null) goto L22;
        Long r3 = null;
    L23:
        if (r3 != null) goto L25;
        long r4 = System.currentTimeMillis();
    L26:
        r16.putExtra("clickStartTime", r4);
        l5 r5 = this.g;
        if (r5 == null) goto L30;
        String r6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r6, "randomUUID().toString()");
        InMobiAdActivity.b r7 = InMobiAdActivity.b.a;
        String r8 = r6.toString();
        Intrinsics.checkNotNullParameter(r8, "key");
        Intrinsics.checkNotNullParameter(r5, "obj");
        ((HashMap) InMobiAdActivity.b.b).put(r8, new WeakReference(r5));
        r16.putExtra("loggerCacheKey", r6);
    L30:
        w6 r9 = this.d;
        if (r9 == null) goto L34;
        r9.a(r16);
    L34:
        w6 r17 = this.d;
        if (r17 == null) goto L45;
        r17.b(null, null, r12);
        return 1;
    L45:
        return 1;
    L25:
        r4 = r3.longValue();
        goto L26
    L22:
        r3 = Long.valueOf(r2.h);
        goto L23
    L38:
        l5 r18 = this.g;
        if (r18 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r18.b("x6", Intrinsics.o("Embedded request unable to handle ", r12));
    L42:
        return 10;
    L5:
        r0 = false;
        goto L7
    }

    public final int a(String r11, String r12, String r13) {
        l5 r0 = this.g;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r0.a("x6", "inMobiDeepLinkSchemeUrlHandled - url - " + r12 + " trackingUrl " + r13);
    L7:
        if (r12 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L20;
        l5 r14 = this.g;
        if (r14 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r14.b("x6", "InMobiDeepLinkScheme url is Empty or null");
        return 2;
    L46:
        return 2;
    L20:
        int r15 = q3.a.a(this.a, r12, this.e, r11, this.g);
        if (r15 == 0) goto L25;
        if (r15 == 1) goto L25;
        boolean r16 = false;
    L26:
        if (r16 == true) goto L28;
        l5 r17 = this.g;
        if (r17 == null) goto L43;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r17.a("x6", "InMobiDeepLinkScheme scheme applink/http url handling failed");
    L43:
        return r15;
    L28:
        if (r2.a(r13) == false) goto L30;
        m2 r18 = m2.a;
        Intrinsics.e(r13);
        r18.a(r13, true, this.g);
    L34:
        l5 r19 = this.g;
        if (r19 == null) goto L45;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r19.a("x6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
        return 0;
    L45:
        return 0;
    L30:
        l5 r110 = this.g;
        if (r110 == null) goto L34;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r110.b("x6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
    L25:
        r16 = true;
        goto L26
    L9:
        if (r12.length() == 0) goto L12;
        r4 = false;
        goto L13
    }

    public final b a(String r11, String r12, String r13, b7 r14) {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r0.c("x6", "In processInMobiDeepLinkScheme");
    L6:
        Uri r1 = Uri.parse(r13);
        int r3 = a(r11, r1.getQueryParameter("primaryUrl"), r1.getQueryParameter("primaryTrackingUrl"));
        if (r3 == 0) goto L11;
        if (r3 == 1) goto L11;
        boolean r4 = false;
    L13:
        if (r4 == false) goto L22;
        l5 r2 = this.g;
        if (r2 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r2.a("x6", "InMobiDeepLinkScheme Primary Url handled successfully");
    L18:
        c(r11, r12, r13);
        if (r14.b == false) goto L50;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r14.a)}));
    L50:
        return new b(1, null);
    L22:
        int r5 = a(r11, r1.getQueryParameter("fallbackUrl"), r1.getQueryParameter("fallbackTrackingUrl"));
        if (r5 == 0) goto L27;
        if (r5 == 1) goto L27;
        boolean r6 = false;
    L28:
        if (r6 == false) goto L37;
        l5 r7 = this.g;
        if (r7 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r7.a("x6", "InMobiDeepLinkScheme Fallback Url handled successfully");
    L33:
        c(r11, r12, r13);
        if (r14.b == false) goto L51;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r14.a)}));
    L51:
        return new b(1, null);
    L37:
        w6 r15 = this.d;
        if (r15 == null) goto L41;
        r15.a(r12, "Invalid URL", r11);
    L41:
        l5 r16 = this.g;
        if (r16 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r16.a("x6", "InMobiDeepLinkScheme Fallback Url handling failed");
    L46:
        if (r14.b == false) goto L49;
        a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", Integer.valueOf(r5)), kotlin.o.a("trigger", r14.a)}));
    L49:
        return new b(2, Integer.valueOf(r5));
    L27:
        r6 = true;
    L11:
        r4 = true;
        goto L13
    }

    @NotNull
    public final b a(@NotNull String r21, @Nullable String r22, @Nullable String r23, boolean r24) {
        Intrinsics.checkNotNullParameter(r21, "api");
        l5 r1 = this.g;
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r1.a("x6", Intrinsics.o("processing URL - ", r23));
    L6:
        String r13 = h.a(r23, this.b.b);
        if (r23 != null) goto L9;
    L12:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L23;
        l5 r3 = this.g;
        if (r3 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r3.a("x6", "url is empty");
    L19:
        if (r24 == false) goto L21;
        a("landingsStartFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 2), kotlin.o.a("trigger", r13)}));
    L21:
        b(r21, r22, r23);
        return new b(3, 2);
    L23:
        Uri r4 = Uri.parse(r23);
        String r16 = r4.getScheme();
        if (r16 != null) goto L26;
    L29:
        boolean r17 = true;
    L30:
        if (r17 == false) goto L40;
        l5 r5 = this.g;
        if (r5 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r5.a("x6", "url scheme is empty");
    L36:
        if (r24 == false) goto L38;
        a("landingsStartFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 4), kotlin.o.a("trigger", r13)}));
    L38:
        b(r21, r22, r23);
        return new b(3, 4);
    L40:
        if (r24 == false) goto L42;
        a("landingsStartSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r13)}));
    L42:
        b7 r6 = new b7(r13, r24);
        if (Intrinsics.c(r4.getScheme(), "inmobinativebrowser") == false) goto L51;
        l5 r7 = this.g;
        if (r7 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r7.a("x6", "inmobi native browser scheme");
    L49:
        return b(r21, r22, r23, r6);
    L51:
        if (Intrinsics.c(r4.getScheme(), "inmobideeplink") == false) goto L58;
        l5 r8 = this.g;
        if (r8 == null) goto L57;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r8.a("x6", "inmobi deeplink scheme");
    L57:
        return a(r21, r22, r23, r6);
    L58:
        int r9 = 2;
        Integer r10 = null;
        if (z0.a.a(this.a, r23, this.e, r21, this.g) == false) goto L69;
        l5 r11 = this.g;
        if (r11 == null) goto L64;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r11.a("x6", "appstore link");
    L64:
        c(r21, r22, r23);
        int r12 = 1;
        if (r24 == false) goto L68;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r13)}));
    L68:
        return new b(r12, r10, r9);
    L69:
        p2 r14 = p2.a;
        Intrinsics.checkNotNullExpressionValue(r4, "uri");
        if (r14.a(r4) == false) goto L173;
        l5 r15 = this.g;
        if (r15 == null) goto L75;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r15.a("x6", "http link");
    L75:
        y6 r18 = this.b;
        if (r18.a == true) goto L199;
        String r19 = r18.b;
        int r20 = r19.hashCode();
        if (r20 != (-2032180703)) goto L81;
        Integer r25 = null;
        int r110 = 2;
        if (r19.equals("DEFAULT") == true) goto L148;
    L142:
        l5 r26 = this.g;
        if (r26 == null) goto L147;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        String r27 = "invalid scheme - open internal native";
    L146:
        r26.a("x6", r27);
    L147:
        int r28 = e(r21, r22, r23);
    L152:
        int r29 = 1;
        if (r28 == 0) goto L157;
        if (r28 == 1) goto L157;
        boolean r30 = false;
    L159:
        if (r30 == false) goto L169;
        if (r6.b == false) goto L200;
        if (r28 != 1) goto L164;
        boolean r31 = true;
    L165:
        if (r31 == true) goto L200;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r6.a)}));
        goto L200
    L164:
        r31 = false;
    L200:
        return new b(r29, r25, r110);
    L169:
        if (r6.b == false) goto L172;
        Pair[] r32 = new Pair[r110];
        r32[0] = kotlin.o.a("errorCode", Integer.valueOf(r28));
        r32[1] = kotlin.o.a("trigger", r6.a);
        a("landingsCompleteFailed", kotlin.collections.j0.m(r32));
    L172:
        return new b(r110, Integer.valueOf(r28));
    L157:
        r30 = true;
    L148:
        r26 = this.g;
        if (r26 == null) goto L147;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r27 = "default - internal native";
        goto L146
    L81:
        if (r20 != (-702637789)) goto L83;
        r110 = 2;
        if (r19.equals("EX_NATIVE") == true) goto L118;
        r25 = null;
        goto L142
    L118:
        l5 r33 = this.g;
        if (r33 == null) goto L122;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r33.a("x6", "open external native");
    L122:
        l5 r34 = this.g;
        if (r34 == null) goto L126;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r34.c("x6", "In processOpenExternalNativeRequest");
    L126:
        r25 = null;
        int r35 = q3.a.a(this.a, r23, this.e, r21, this.g);
        if (r35 != 0) goto L129;
    L132:
        boolean r36 = true;
    L133:
        if (r36 == false) goto L139;
        c(r21, r22, r23);
        l5 r37 = this.g;
        if (r37 == null) goto L138;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r37.a("x6", "External Native handled successfully");
    L138:
        r28 = 0;
        goto L152
    L139:
        r28 = f(r21, r22, r23);
        goto L152
    L129:
        if (r35 == 1) goto L132;
        r36 = false;
        goto L133
    L83:
        if (r20 == 112775115) goto L92;
        if (r20 == 409244785) goto L88;
    L93:
        r25 = null;
        r110 = 2;
        goto L142
    L88:
        if (r19.equals("IN_NATIVE") == false) goto L93;
        r25 = null;
        r110 = 2;
        goto L148
    L92:
        if (r19.equals("IN_CUSTOM") == false) goto L93;
        l5 r38 = this.g;
        if (r38 == null) goto L98;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r38.a("x6", "open internal custom");
    L98:
        l5 r39 = this.g;
        if (r39 == null) goto L102;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r39.c("x6", "In processOpenInternalCustomRequest");
    L102:
        r110 = 2;
        r28 = a(r23, r21);
        if (r28 != 0) goto L105;
    L108:
        boolean r40 = true;
    L109:
        if (r40 == false) goto L114;
        l5 r41 = this.g;
        if (r41 == null) goto L114;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r41.a("x6", "Internal Custom handled successfully");
    L114:
        r25 = null;
        goto L152
    L105:
        if (r28 == 1) goto L108;
        r40 = false;
        goto L109
    L199:
        return new b(0, r10, r9);
    L173:
        int r111 = 2;
        int r42 = q3.a.a(this.a, r23, this.e, r21, this.g);
        if (r42 != 0) goto L176;
    L179:
        boolean r43 = true;
    L180:
        if (r43 == false) goto L190;
        c(r21, r22, r23);
        l5 r44 = this.g;
        if (r44 == null) goto L186;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r44.a("x6", "Deeplink url handled successfully");
    L186:
        if (r6.b == false) goto L188;
        int r45 = 1;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r6.a)}));
    L201:
        return new b(r45, r10, r111);
    L188:
        r45 = 1;
        goto L201
    L190:
        l5 r46 = this.g;
        if (r46 == null) goto L194;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r46.a("x6", "In processOpenRequest else");
    L194:
        b(r21, r22, r23);
        if (r6.b == false) goto L198;
        a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", Integer.valueOf(r42)), kotlin.o.a("trigger", r6.a)}));
    L198:
        return new b(2, Integer.valueOf(r42));
    L176:
        if (r42 == 1) goto L179;
        r43 = false;
        goto L180
    L26:
        if (r16.length() == 0) goto L29;
        r17 = false;
        goto L30
    L9:
        if (r23.length() == 0) goto L12;
        r2 = false;
        goto L14
    }

    @NotNull
    public final String a(@Nullable String r3) {
        return h.a(r3, this.b.b);
    }

    public final void a(@NotNull String r12, @Nullable String r13, @NotNull String r14, @Nullable String r15) {
        Intrinsics.checkNotNullParameter(r12, "api");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.URL);
        p2.a.a(this.a, r14, this.e, r12);     // Catch: Exception -> L5 ActivityNotFoundException -> L14 URISyntaxException -> L28
        c(r12, r13, r14);     // Catch: Exception -> L5 ActivityNotFoundException -> L14 URISyntaxException -> L28
    L54:
        return;
    L14:
        e = move-exception;
        l5 r9 = this.g;
        if (r9 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r9.b("x6", Intrinsics.o("Error message in processing openExternal: ", e.getMessage()));
    L19:
        w6 r3 = this.d;
        if (r3 == null) goto L26;
        StringBuilder r4 = new StringBuilder();
        r4.append("Cannot resolve URI (");
        String r1 = URLEncoder.encode(r14, "UTF-8");     // Catch: UnsupportedEncodingException -> L43
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            URLEncoder…e(url, \"UTF-8\")\n        }");     // Catch: UnsupportedEncodingException -> L43
        r14 = r1;
    L25:
        r4.append(r14);
        r4.append(')');
        r3.a(r13, r4.toString(), r12);
    L26:
        if (r15 == null) goto L52;
    L41:
        a(r12, r13, r15, null);
        return;
    L52:
        return;
    L28:
        e = move-exception;
        l5 r10 = this.g;
        if (r10 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r10.b("x6", Intrinsics.o("Error message in processing openExternal: ", e.getMessage()));
    L33:
        w6 r5 = this.d;
        if (r5 == null) goto L40;
        StringBuilder r6 = new StringBuilder();
        r6.append("Cannot resolve URI (");
        String r2 = URLEncoder.encode(r14, "UTF-8");     // Catch: UnsupportedEncodingException -> L44
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            URLEncoder…e(url, \"UTF-8\")\n        }");     // Catch: UnsupportedEncodingException -> L44
        r14 = r2;
    L39:
        r6.append(r14);
        r6.append(')');
        r5.a(r13, r6.toString(), r12);
    L40:
        if (r15 != null) goto L41;
        return;
    L5:
        e = move-exception;
        w6 r16 = this.d;
        if (r16 == null) goto L10;
        r16.a(r13, "Unexpected error", r12);
    L10:
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        p7.a((byte) 1, "x6", "Could not open URL SDK encountered an unexpected error");
        l5 r17 = this.g;
        if (r17 == null) goto L55;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r17.b("x6", Intrinsics.o("SDK encountered unexpected error in handling openExternal() request from creative ", e.getMessage()));
        return;
    }

    public final void a(@NotNull final String r5, @NotNull final Map<String, Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "eventType");
        Intrinsics.checkNotNullParameter(r6, "keyValueMap");
        if (Intrinsics.c(r5, "clickStartCalled") == false) goto L8;
        c7 r0 = this.f;
        if (r0 == null) goto L8;
        r0.h = System.currentTimeMillis();
    L8:
        c7 r1 = this.f;
        if (r1 == null) goto L11;
        r6.put("plType", r1.b);
        r6.put("plId", Long.valueOf(this.f.a));
        r6.put("adType", this.f.c);
        r6.put("markupType", this.f.d);
        r6.put("creativeType", this.f.e);
        r6.put("metadataBlob", this.f.f);
        r6.put("isRewarded", Boolean.valueOf(this.f.g));
        r6.put("latency", Long.valueOf(System.currentTimeMillis() - this.f.h));
    L11:
        n4.a.b().submit(new jm(r6, r5));
    }

    public final b b(String r19, String r20, String r21, b7 r22) {
        l5 r1 = this.g;
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r1.a("x6", "In processInMobiNativeBrowserScheme");
    L6:
        String r3 = Uri.parse(r21).getQueryParameter(RemoteMessageConst.Notification.URL);
        if (r3 != null) goto L9;
    L12:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L28;
        w6 r4 = this.d;
        if (r4 == null) goto L19;
        r4.a(r20, "Invalid URL", r19);
    L19:
        l5 r5 = this.g;
        if (r5 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r5.a("x6", "InMobiNativeBrowserScheme url is Empty or null");
    L24:
        if (r22.b == false) goto L27;
        a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 2), kotlin.o.a("trigger", r22.a)}));
    L27:
        return new b(3, 2);
    L28:
        int r6 = q3.a.a(this.a, r3, this.e, r19, this.g);
        if (r6 == 0) goto L33;
        if (r6 == 1) goto L33;
        boolean r7 = false;
    L34:
        if (r7 == false) goto L43;
        c(r19, r20, r21);
        l5 r8 = this.g;
        if (r8 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r8.a("x6", "InmobiNativeBrowser scheme url handled successfully");
    L40:
        if (r22.b == false) goto L57;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r22.a)}));
    L57:
        return new b(1, null);
    L43:
        w6 r9 = this.d;
        if (r9 == null) goto L47;
        r9.a(r20, "Invalid URL", r19);
    L47:
        l5 r10 = this.g;
        if (r10 == null) goto L52;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r10.a("x6", "InmobiNativeBrowser scheme url handling failed");
    L52:
        if (r22.b == false) goto L54;
        int r11 = 2;
        a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", Integer.valueOf(r6)), kotlin.o.a("trigger", r22.a)}));
    L56:
        return new b(r11, Integer.valueOf(r6));
    L54:
        r11 = 2;
    L33:
        r7 = true;
        goto L34
    L9:
        if (r3.length() == 0) goto L12;
        r2 = false;
        goto L14
    }

    public final void b(String r5, String r6, String r7) {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r0.a("x6", r5 + " called with invalid url (" + r7 + ')');
    L6:
        w6 r8 = this.d;
        if (r8 == null) goto L11;
        r8.a(r6, "Invalid URL", r5);
        return;
    }

    public final void c(String r2, String r3, String r4) {
        w6 r0 = this.d;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        w6 r1 = this.d;
        if (r1 == null) goto L11;
        r1.b(r2, r3, r4);
        return;
    }

    public final int d(@NotNull String r18, @Nullable String r19, @Nullable String r20) {
        Intrinsics.checkNotNullParameter(r18, "api");
        String r10 = h.a(r20, this.b.b);
        boolean r11 = false;
        if (r20 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L14;
        b(r18, r19, r20);
        Map<String, Object> r2 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 2), kotlin.o.a("trigger", r10)});
    L12:
        a("landingsStartFailed", r2);
        return 1;
    L14:
        Uri r15 = Uri.parse(r20);
        String r3 = r15.getScheme();
        if (r3 != null) goto L17;
    L20:
        boolean r4 = true;
    L22:
        if (r4 == false) goto L24;
        b(r18, r19, r20);
        r2 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 4), kotlin.o.a("trigger", r10)});
        goto L12
    L24:
        a("landingsStartSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r10)}));
        if (Intrinsics.c(r15.getScheme(), "inmobinativebrowser") == false) goto L28;
        b(r18, r19, r20, new b7(r10, true));
        return 2;
    L28:
        if (Intrinsics.c(r15.getScheme(), "inmobideeplink") == false) goto L35;
        if (a(r18, r19, r20, new b7(r10, true)).a != 1) goto L32;
        r11 = true;
    L32:
        if (r11 == true) goto L52;
    L57:
        return 4;
    L52:
        return 2;
    L35:
        if (z0.a.a(this.a, r20, this.e, r18, this.g) == false) goto L37;
        c(r18, r19, r20);
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r10)}));
        return 2;
    L37:
        p2 r5 = p2.a;
        Intrinsics.checkNotNullExpressionValue(r15, "uri");
        if (r5.a(r15) == false) goto L40;
        return 3;
    L40:
        int r6 = q3.a.a(this.a, r20, this.e, r18, this.g);
        if (r6 == 0) goto L45;
        if (r6 == 1) goto L45;
        boolean r7 = false;
    L47:
        if (r7 == false) goto L53;
        c(r18, r19, r20);
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r10)}));
        l5 r8 = this.g;
        if (r8 == null) goto L52;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r8.a("x6", "Deeplink url handled successfully");
        goto L52
    L53:
        l5 r9 = this.g;
        if (r9 == null) goto L57;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r9.b("x6", "CustomExpand handling failed");
    L45:
        r7 = true;
        goto L47
    L17:
        if (r3.length() == 0) goto L20;
        r4 = false;
        goto L22
    L5:
        if (r20.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    public final int e(String r5, String r6, String r7) {
        l5 r0 = this.g;
        if (r0 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r0.c("x6", "In processInternalNativeRequest");
    L19:
        return f(r5, r6, r7);
    L8:
        e = move-exception;
        w6 r8 = this.d;
        if (r8 == null) goto L13;
        r8.a(r6, "Unexpected error", "open");
    L13:
        p7.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
        l5 r9 = this.g;
        if (r9 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r9.b("x6", Intrinsics.o("SDK encountered unexpected error in handling open() request from creative ", e.getMessage()));
    L17:
        return 9;
    }

    public final int f(@NotNull String r13, @Nullable String r14, @Nullable String r15) {
        Intrinsics.checkNotNullParameter(r13, "api");
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r0.a("x6", Intrinsics.o("processOpenCCTRequest - url - ", r15));
    L6:
        if (r15 == null) goto L48;
        boolean r5 = false;
        if (kotlin.text.h.P(r15, "http", false, 2, null) == true) goto L10;
    L12:
        String r1 = l3.a(this.a);
        boolean r3 = this.b.c;     // Catch: Exception -> L27
        if (r1 == null) goto L21;
        if (r3 == false) goto L21;
        new j2(r15, this.a, this.c, this.e, r13).c();     // Catch: Exception -> L27
        l5 r2 = this.g;     // Catch: Exception -> L27
        if (r2 == null) goto L60;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");     // Catch: Exception -> L27
        r2.a("x6", "Default and Internal Native handled successfully");     // Catch: Exception -> L27
        return 0;
    L60:
        return 0;
    L21:
        l5 r4 = this.g;     // Catch: Exception -> L27
        if (r4 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");     // Catch: Exception -> L27
        r4.c("x6", "ChromeCustomTab fallback to Embedded");     // Catch: Exception -> L27
    L26:
        return a(r15, r13);
    L27:
        int r6 = p2.a.a(this.a, r15, this.e, r13);     // Catch: Exception -> L41
        if (r6 == 0) goto L30;
        if (r6 == 1) goto L30;
    L31:
        if (r5 == false) goto L62;
        w6 r7 = this.d;     // Catch: Exception -> L41
        if (r7 == null) goto L36;
        r7.b(r13, r14, r15);     // Catch: Exception -> L41
    L36:
        w6 r16 = this.d;     // Catch: Exception -> L41
        if (r16 == null) goto L63;
        r16.a();     // Catch: Exception -> L41
        return r6;
    L63:
        return r6;
    L62:
        return r6;
    L30:
        r5 = true;
    L41:
        e = move-exception;
        l5 r17 = this.g;
        if (r17 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r17.a("x6", "Exception occurred while opening External ", e);
    L46:
        return 9;
    L10:
        if (URLUtil.isValidUrl(r15) == true) goto L12;
    L48:
        l5 r8 = this.g;
        if (r8 == null) goto L52;
        Intrinsics.checkNotNullExpressionValue("x6", "TAG");
        r8.a("x6", r13 + " called with invalid url (" + r15 + ')');
    L52:
        w6 r18 = this.d;
        if (r18 == null) goto L65;
        r18.a(r14, "Invalid URL", r13);
        return 3;
    L65:
        return 3;
    }
}
