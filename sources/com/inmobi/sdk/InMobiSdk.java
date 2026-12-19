package com.inmobi.sdk;

import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Size;
import androidx.annotation.UiThread;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.media.bd;
import com.inmobi.media.be;
import com.inmobi.media.cb;
import com.inmobi.media.ce;
import com.inmobi.media.ed;
import com.inmobi.media.fd;
import com.inmobi.media.fe;
import com.inmobi.media.ie;
import com.inmobi.media.l5;
import com.inmobi.media.lb;
import com.inmobi.media.m5;
import com.inmobi.media.p7;
import com.inmobi.media.s4;
import com.inmobi.media.sb;
import com.inmobi.media.t6;
import com.inmobi.media.u2;
import com.inmobi.media.u3;
import com.inmobi.media.u5;
import com.inmobi.media.vc;
import com.inmobi.media.wc;
import com.inmobi.media.wd;
import com.inmobi.media.xd;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.tradplus.ads.inmobix.BuildConfig;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiSdk {

    @NotNull
    public static final InMobiSdk INSTANCE = null;

    @Metadata
    public static final enum AgeGroup extends Enum<AgeGroup> {
        private static final /* synthetic */ AgeGroup[] $VALUES = null;
        public static final AgeGroup ABOVE_65 = null;
        public static final AgeGroup BELOW_18 = null;
        public static final AgeGroup BETWEEN_18_AND_24 = null;
        public static final AgeGroup BETWEEN_25_AND_29 = null;
        public static final AgeGroup BETWEEN_30_AND_34 = null;
        public static final AgeGroup BETWEEN_35_AND_44 = null;
        public static final AgeGroup BETWEEN_45_AND_54 = null;
        public static final AgeGroup BETWEEN_55_AND_65 = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ AgeGroup[] $values() {
            return new AgeGroup[]{BELOW_18, BETWEEN_18_AND_24, BETWEEN_25_AND_29, BETWEEN_30_AND_34, BETWEEN_35_AND_44, BETWEEN_45_AND_54, BETWEEN_55_AND_65, ABOVE_65};
        }

        static {
            BELOW_18 = new AgeGroup("BELOW_18", 0, "below18");
            BETWEEN_18_AND_24 = new AgeGroup("BETWEEN_18_AND_24", 1, "between18and24");
            BETWEEN_25_AND_29 = new AgeGroup("BETWEEN_25_AND_29", 2, "between25and29");
            BETWEEN_30_AND_34 = new AgeGroup("BETWEEN_30_AND_34", 3, "between30and34");
            BETWEEN_35_AND_44 = new AgeGroup("BETWEEN_35_AND_44", 4, "between35and44");
            BETWEEN_45_AND_54 = new AgeGroup("BETWEEN_45_AND_54", 5, "between45and54");
            BETWEEN_55_AND_65 = new AgeGroup("BETWEEN_55_AND_65", 6, "between55and65");
            ABOVE_65 = new AgeGroup("ABOVE_65", 7, "above65");
            $VALUES = $values();
        }

        private AgeGroup(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static AgeGroup valueOf(String r1) {
            return (AgeGroup) Enum.valueOf(AgeGroup.class, r1);
        }

        public static AgeGroup[] values() {
            return (AgeGroup[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    @Metadata
    public static final enum Education extends Enum<Education> {
        private static final /* synthetic */ Education[] $VALUES = null;
        public static final Education COLLEGE_OR_GRADUATE = null;
        public static final Education HIGH_SCHOOL_OR_LESS = null;
        public static final Education POST_GRADUATE_OR_ABOVE = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ Education[] $values() {
            return new Education[]{HIGH_SCHOOL_OR_LESS, COLLEGE_OR_GRADUATE, POST_GRADUATE_OR_ABOVE};
        }

        static {
            HIGH_SCHOOL_OR_LESS = new Education("HIGH_SCHOOL_OR_LESS", 0, "highschoolorless");
            COLLEGE_OR_GRADUATE = new Education("COLLEGE_OR_GRADUATE", 1, "collegeorgraduate");
            POST_GRADUATE_OR_ABOVE = new Education("POST_GRADUATE_OR_ABOVE", 2, "postgraduateorabove");
            $VALUES = $values();
        }

        private Education(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Education valueOf(String r1) {
            return (Education) Enum.valueOf(Education.class, r1);
        }

        public static Education[] values() {
            return (Education[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    @Metadata
    public static final enum Gender extends Enum<Gender> {
        private static final /* synthetic */ Gender[] $VALUES = null;
        public static final Gender FEMALE = null;
        public static final Gender MALE = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ Gender[] $values() {
            return new Gender[]{FEMALE, MALE};
        }

        static {
            FEMALE = new Gender("FEMALE", 0, "f");
            MALE = new Gender("MALE", 1, "m");
            $VALUES = $values();
        }

        private Gender(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Gender valueOf(String r1) {
            return (Gender) Enum.valueOf(Gender.class, r1);
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    @Metadata
    public static final enum LogLevel extends Enum<LogLevel> {
        private static final /* synthetic */ LogLevel[] $VALUES = null;
        public static final LogLevel DEBUG = null;
        public static final LogLevel ERROR = null;
        public static final LogLevel NONE = null;

        private static final /* synthetic */ LogLevel[] $values() {
            return new LogLevel[]{NONE, ERROR, DEBUG};
        }

        static {
            NONE = new LogLevel("NONE", 0);
            ERROR = new LogLevel("ERROR", 1);
            DEBUG = new LogLevel("DEBUG", 2);
            $VALUES = $values();
        }

        private LogLevel(String r1, int r2) {
            super(r1, r2);
        }

        public static LogLevel valueOf(String r1) {
            return (LogLevel) Enum.valueOf(LogLevel.class, r1);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LogLevel.values().length];
            r0[LogLevel.NONE.ordinal()] = 1;
            r0[LogLevel.ERROR.ordinal()] = 2;
            r0[LogLevel.DEBUG.ordinal()] = 3;
            a = r0;
        }
    }

    public static final class b implements Runnable {
        public final /* synthetic */ JSONObject a;

        public b(JSONObject r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fe.a.b() == false) goto L5;
            return;
        L5:
            u5.a(this.a);
        }
    }

    static {
        INSTANCE = new InMobiSdk();
    }

    public InMobiSdk() {
    }

    public static final void a(final Context r12, final SdkInitializationListener r13, String r14, JSONObject r15) {
        if (r12 != null) goto L7;
        INSTANCE.b(r13, SdkInitializationListener.MISSING_CONTEXT);
        return;
    L7:
        if (r14 != null) goto L10;
        INSTANCE.b(r13, "Account id cannot be empty. Please provide a valid account id.");
        return;
    L10:
        final long r7 = SystemClock.elapsedRealtime();
        bd.a.a();
        if (ie.a.c() == false) goto L14;
        INSTANCE.b(r13, "SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.");
        return;
    L14:
        int r3 = r14.length() - 1;
        boolean r5 = false;
        int r6 = 0;
        boolean r9 = false;
    L15:
        if (r6 > r3) goto L30;
        if (r9 == true) goto L18;
        int r10 = r6;
    L20:
        if (Intrinsics.h(r14.charAt(r10), 32) > 0) goto L22;
        boolean r11 = true;
    L23:
        if (r9 == false) goto L24;
        if (r11 == false) goto L30;
        r3 = r3 - 1;
        goto L15
    L24:
        if (r11 == false) goto L25;
        r6 = r6 + 1;
        goto L15
    L25:
        r9 = true;
        goto L15
    L22:
        r11 = false;
        goto L23
    L18:
        r10 = r3;
    L30:
        final String r16 = r14.subSequence(r6, r3 + 1).toString();
        s4.b(r15);     // Catch: Exception -> L52
        if (r16.length() != 0) goto L34;
        r5 = true;
    L34:
        if (r5 == false) goto L38;
        INSTANCE.b(r13, "Account id cannot be empty. Please provide a valid account id.");     // Catch: Exception -> L52
        return;
    L38:
        if (cb.a(r12, "android.permission.ACCESS_COARSE_LOCATION") == true) goto L43;
        if (cb.a(r12, "android.permission.ACCESS_FINE_LOCATION") == true) goto L43;
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");     // Catch: Exception -> L52
        p7.a((byte) 1, "InMobiSdk", "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");     // Catch: Exception -> L52
    L43:
        if (vc.q() == false) goto L47;
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");     // Catch: Exception -> L52
        INSTANCE.b(r13, null);     // Catch: Exception -> L52
        return;
    L47:
        if (vc.a.i() != 1) goto L50;
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");     // Catch: Exception -> L52
        return;
    L50:
        vc.b(r12, r16);     // Catch: Exception -> L52
        ie.a.e(r12);     // Catch: Exception -> L52
        INSTANCE.a();     // Catch: Exception -> L52
        vc.a(new com.inmobi.sdk.b(r12, r16, r13, r7));     // Catch: Exception -> L52
        return;
    L52:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        Intrinsics.o("Encountered unexpected error while initializing the SDK: ", e.getMessage());
        vc.a.s();
        INSTANCE.b(r13, "SDK could not be initialized; an unexpected error was encountered.");
    }

    public static final void a(Context r2, String r3, SdkInitializationListener r4, long r5) {
        ie r0 = ie.a;     // Catch: Exception -> L4
        r0.a(r2);     // Catch: Exception -> L4
        vc r1 = vc.a;     // Catch: Exception -> L4
        r1.a();     // Catch: Exception -> L4
        r1.b(r3);     // Catch: Exception -> L4
        r0.c(r2);     // Catch: Exception -> L4
        r1.t();     // Catch: Exception -> L4
        InMobiSdk r6 = INSTANCE;     // Catch: Exception -> L4
        r6.b(r4, null);     // Catch: Exception -> L4
        fd.a("SdkInitialized", r6.a(r5), null, 4);     // Catch: Exception -> L4
        InMobiUnifiedIdService.push(null);     // Catch: Exception -> L4
        return;
    L4:
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        vc.a.s();
        INSTANCE.b(r4, "SDK could not be initialized; an unexpected error was encountered.");
    }

    public static final void b() {
        String[] r0 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"};
        StringBuilder r1 = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
        int r2 = 0;
    L4:
        if (r2 >= 4) goto L9;
        String r3 = r0[r2];
        if (cb.a(vc.d(), r3) == false) goto L8;
        r1.append("\n");
        r1.append(r3);
    L8:
        r2 = r2 + 1;
        goto L4
    L9:
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        p7.a((byte) 2, "InMobiSdk", r1.toString());
    }

    public static final void c(SdkInitializationListener r1, String r2) {
        INSTANCE.getClass();
        if (r2 != null) goto L5;
        Error r3 = null;
    L6:
        r1.onInitializationComplete(r3);
        return;
    L5:
        r3 = new Error(r2);
        goto L6
    }

    @JvmStatic
    @Nullable
    public static final String getToken() {
        return getToken(null, null);
    }

    @JvmStatic
    @UiThread
    @Nullable
    public static final String getToken(@Nullable Map<String, String> r11, @Nullable String r12) {
        wd r0 = wd.a;
        l5 r1 = sb.a.a("getToken", "AB", false);
        long r2 = System.currentTimeMillis();
        if (r11 == null) goto L5;
        wc.a(r11.get("tp"));
        wc.b(r11.get("tp-v"));
    L5:
        r0.a();
        if (vc.q() == true) goto L12;
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        ((m5) r1).b("com.inmobi.media.wd", "InMobi SDK is not initialised. Cannot fetch a token.");
    L10:
        int r13 = 90;
    L11:
        r0.a(r13, r2, r1);
        return null;
    L12:
        u2.b r5 = u2.a;
        if (((RootConfig) r5.a("root", vc.b(), null)).isMonetizationDisabled() == false) goto L18;
        r0.a(2012, r2, r1);
        if (r1 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        ((m5) r1).b("com.inmobi.media.wd", "Monetization disabled. cannot provide token");
        return null;
    L36:
        return null;
    L18:
        xd r9 = new xd(new ce(((AdConfig) r5.a("ads", vc.b(), null)).getIncludeIdParams()), r1);
        r9.z = r11;
        r9.y = r12;
        r9.b(j0.j(new Pair[]{o.a("h-user-agent", vc.k())}));
        r9.f();
        if (r9.d == false) goto L29;
        r0.a(r2, r1);
        if (r1 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        ((m5) r1).c("com.inmobi.media.wd", "get signals success");
    L24:
        String r14 = r9.c();
        Charset r15 = kotlin.text.b.b;
        if (r14 == null) goto L28;
        byte[] r16 = r14.getBytes(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "(this as java.lang.String).getBytes(charset)");
        byte[] r17 = Base64.encode(r16, 8);
        Intrinsics.checkNotNullExpressionValue(r17, "encode(request.httpPostB…Array(), Base64.URL_SAFE)");
        return new String(r17, r15);
    L28:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    L29:
        if (r1 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue("com.inmobi.media.wd", "LOG_TAG");
        ((m5) r1).b("com.inmobi.media.wd", "get Signals failed - GDPR Compliance");
    L32:
        r13 = 2141;
        goto L11
    }

    @JvmStatic
    @NotNull
    public static final String getVersion() {
        return BuildConfig.NETWORK_VERSION;
    }

    @JvmStatic
    @UiThread
    public static final void init(@Nullable Context r1, @Size @Nullable String r2, @Nullable JSONObject r3, @Nullable SdkInitializationListener r4) {
        INSTANCE.a(r1, r2, r3, r4);
    }

    @JvmStatic
    public static final boolean isSDKInitialized() {
        return vc.q();
    }

    @JvmStatic
    public static final void setAge(int r1) {
        lb.a.a(r1);
    }

    @JvmStatic
    public static final void setAgeGroup(@NotNull AgeGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "group");
        lb r0 = lb.a;
        String r4 = r3.toString();
        Locale r1 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
        if (r4 == null) goto L11;
        String r5 = r4.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).toLowerCase(locale)");
        Context r2 = vc.d();
        if (r5 == null) goto L12;
        lb.d = r5;
        if (r2 == null) goto L13;
        t6.b.a(r2, "user_info_store").b("user_age_group", r5);
        return;
    L13:
        return;
    L12:
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @JvmStatic
    public static final void setApplicationMuted(boolean r0) {
        vc.b(r0);
    }

    @JvmStatic
    public static final void setAreaCode(@Nullable String r3) {
        lb r0 = lb.a;
        Context r1 = vc.d();
        lb.e = r3;
        if (r1 == null) goto L7;
        if (r3 == null) goto L8;
        t6.b.a(r1, "user_info_store").b("user_area_code", r3);
        return;
    L8:
        return;
    }

    @JvmStatic
    public static final void setEducation(@NotNull Education r3) {
        Intrinsics.checkNotNullParameter(r3, "education");
        lb r0 = lb.a;
        String r4 = r3.toString();
        Locale r1 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
        if (r4 == null) goto L11;
        String r5 = r4.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).toLowerCase(locale)");
        Context r2 = vc.d();
        if (r5 == null) goto L12;
        lb.l = r5;
        if (r2 == null) goto L13;
        t6.b.a(r2, "user_info_store").b("user_education", r5);
        return;
    L13:
        return;
    L12:
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @JvmStatic
    public static final void setGender(@NotNull Gender r3) {
        Intrinsics.checkNotNullParameter(r3, "gender");
        lb r0 = lb.a;
        String r4 = r3.toString();
        Locale r1 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
        if (r4 == null) goto L11;
        String r5 = r4.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).toLowerCase(locale)");
        Context r2 = vc.d();
        if (r5 == null) goto L12;
        lb.k = r5;
        if (r2 == null) goto L13;
        t6.b.a(r2, "user_info_store").b("user_gender", r5);
        return;
    L13:
        return;
    L12:
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @JvmStatic
    public static final void setInterests(@Nullable String r3) {
        lb r0 = lb.a;
        Context r1 = vc.d();
        if (r3 == null) goto L8;
        lb.n = r3;
        if (r1 == null) goto L9;
        t6.b.a(r1, "user_info_store").b("user_interest", r3);
        return;
    L9:
        return;
    }

    @JvmStatic
    public static final void setIsAgeRestricted(boolean r4) {
        lb r0 = lb.a;
        Boolean r1 = Boolean.valueOf(r4);
        Context r2 = vc.d();
        lb.c = r1;
        if (r2 == null) goto L7;
        if (r1 == null) goto L7;
        boolean r3 = r1.booleanValue();
        t6.b.a(r2, "user_info_store").b("user_age_restricted", r3);
    L7:
        be.a.f();
        if (r4 == false) goto L11;
        InMobiUnifiedIdService.reset();
        return;
    }

    @JvmStatic
    public static final void setLanguage(@Nullable String r3) {
        lb r0 = lb.a;
        Context r1 = vc.d();
        if (r3 == null) goto L8;
        lb.m = r3;
        if (r1 == null) goto L9;
        t6.b.a(r1, "user_info_store").b("user_language", r3);
        return;
    L9:
        return;
    }

    @JvmStatic
    public static final void setLocation(@Nullable Location r1) {
        lb.a.a(r1);
    }

    @JvmStatic
    public static final void setLocationWithCityStateCountry(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
        lb r0 = lb.a;
        Context r1 = vc.d();
        if (r3 == null) goto L7;
        lb.g = r3;
        if (r1 == null) goto L7;
        t6.b.a(r1, "user_info_store").b("user_city_code", r3);
    L7:
        Context r6 = vc.d();
        if (r4 == null) goto L12;
        lb.h = r4;
        if (r6 == null) goto L12;
        t6.b.a(r6, "user_info_store").b("user_state_code", r4);
    L12:
        Context r7 = vc.d();
        if (r5 == null) goto L18;
        lb.i = r5;
        if (r7 == null) goto L19;
        t6.b.a(r7, "user_info_store").b("user_country_code", r5);
        return;
    L19:
        return;
    }

    @JvmStatic
    public static final void setLogLevel(@Nullable LogLevel r2) {
        if (r2 != null) goto L4;
        int r3 = -1;
    L6:
        if (r3 != 1) goto L8;
        p7.a((byte) 0);
        return;
    L8:
        if (r3 == 2) goto L10;
        p7.a((byte) 2);
        return;
    L10:
        p7.a((byte) 1);
        return;
    L4:
        r3 = a.a[r2.ordinal()];
        goto L6
    }

    @JvmStatic
    public static final void setPartnerGDPRConsent(@Nullable JSONObject r0) {
        s4.c(r0);
    }

    @JvmStatic
    public static final void setPostalCode(@Nullable String r3) {
        lb r0 = lb.a;
        Context r1 = vc.d();
        if (r3 == null) goto L8;
        lb.f = r3;
        if (r1 == null) goto L9;
        t6.b.a(r1, "user_info_store").b("user_post_code", r3);
        return;
    L9:
        return;
    }

    @JvmStatic
    public static final void setPublisherProvidedUnifiedId(@Nullable JSONObject r2) {
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        Intrinsics.o("setPublisherProvidedUnifiedId ", r2);
        vc.a(new b(r2));
    }

    @JvmStatic
    public static final void setYearOfBirth(int r1) {
        lb.a.b(r1);
    }

    @JvmStatic
    public static final void updateGDPRConsent(@Nullable JSONObject r0) {
        s4.b(r0);
    }

    public final Map<String, Object> a(long r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r4));
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        Intrinsics.o("Start Latency ", r0.get("latency"));
        r0.put("networkType", u3.q());
        r0.put("integrationType", "InMobi");
        return r0;
    }

    public final void a() {
        vc.a(new c());
    }

    public final void a(final Context r2, @Size final String r3, final JSONObject r4, final SdkInitializationListener r5) {
        ed.a(new com.inmobi.sdk.a(r2, r5, r3, r4));
    }

    public final void a(SdkInitializationListener r2, String r3) {
        if (r3 != null) goto L4;
        Error r4 = null;
    L5:
        r2.onInitializationComplete(r4);
        return;
    L4:
        r4 = new Error(r3);
        goto L5
    }

    public final void b(final SdkInitializationListener r2, final String r3) {
        if (r2 == null) goto L4;
        ed.a(new d(r2, r3));
    L4:
        Intrinsics.checkNotNullExpressionValue("InMobiSdk", "TAG");
        if (r3 != null) goto L7;
        p7.a((byte) 2, "InMobiSdk", Intrinsics.o("InMobi SDK initialized with account id: ", vc.b()));
        return;
    L7:
        p7.a((byte) 1, "InMobiSdk", r3);
    }
}
