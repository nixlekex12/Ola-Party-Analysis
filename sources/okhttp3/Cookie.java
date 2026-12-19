package okhttp3;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Cookie {

    @NotNull
    public static final Companion Companion = null;
    private static final Pattern DAY_OF_MONTH_PATTERN = null;
    private static final Pattern MONTH_PATTERN = null;
    private static final Pattern TIME_PATTERN = null;
    private static final Pattern YEAR_PATTERN = null;

    @NotNull
    private final String domain;
    private final long expiresAt;
    private final boolean hostOnly;
    private final boolean httpOnly;

    @NotNull
    private final String name;

    @NotNull
    private final String path;
    private final boolean persistent;
    private final boolean secure;

    @NotNull
    private final String value;

    @Metadata
    public static final class Builder {

        @Nullable
        private String domain;
        private long expiresAt;
        private boolean hostOnly;
        private boolean httpOnly;

        @Nullable
        private String name;

        @NotNull
        private String path;
        private boolean persistent;
        private boolean secure;

        @Nullable
        private String value;

        public Builder() {
            this.expiresAt = 253402300799999L;
            this.path = "/";
        }

        private final Builder domain(String r2, boolean r3) {
            String r0 = HostnamesKt.toCanonicalHost(r2);
            if (r0 == null) goto L7;
            this.domain = r0;
            this.hostOnly = r3;
            return this;
        L7:
            throw new IllegalArgumentException(Intrinsics.o("unexpected domain: ", r2));
        }

        @NotNull
        public final Cookie build() {
            String r1 = this.name;
            if (r1 == null) goto L15;
            String r2 = this.value;
            if (r2 == null) goto L13;
            long r3 = this.expiresAt;
            String r5 = this.domain;
            if (r5 == null) goto L11;
            return new Cookie(r1, r2, r3, r5, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null);
        L11:
            throw new NullPointerException("builder.domain == null");
        L13:
            throw new NullPointerException("builder.value == null");
        L15:
            throw new NullPointerException("builder.name == null");
        }

        @NotNull
        public final Builder domain(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "domain");
            return domain(r2, false);
        }

        @NotNull
        public final Builder expiresAt(long r4) {
            if (r4 > 0) goto L6;
            r4 = Long.MIN_VALUE;
        L6:
            if (r4 <= 253402300799999L) goto L8;
            r4 = 253402300799999L;
        L8:
            this.expiresAt = r4;
            this.persistent = true;
            return this;
        }

        @NotNull
        public final Builder hostOnlyDomain(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "domain");
            return domain(r2, true);
        }

        @NotNull
        public final Builder httpOnly() {
            this.httpOnly = true;
            return this;
        }

        @NotNull
        public final Builder name(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            if (Intrinsics.c(h.f1(r2).toString(), r2) == false) goto L7;
            this.name = r2;
            return this;
        L7:
            throw new IllegalArgumentException("name is not trimmed".toString());
        }

        @NotNull
        public final Builder path(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "path");
            if (h.P(r5, "/", false, 2, null) == false) goto L7;
            this.path = r5;
            return this;
        L7:
            throw new IllegalArgumentException("path must start with '/'".toString());
        }

        @NotNull
        public final Builder secure() {
            this.secure = true;
            return this;
        }

        @NotNull
        public final Builder value(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            if (Intrinsics.c(h.f1(r2).toString(), r2) == false) goto L7;
            this.value = r2;
            return this;
        L7:
            throw new IllegalArgumentException("value is not trimmed".toString());
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean access$domainMatch(Companion r0, String r1, String r2) {
            return r0.domainMatch(r1, r2);
        }

        public static final /* synthetic */ boolean access$pathMatch(Companion r0, HttpUrl r1, String r2) {
            return r0.pathMatch(r1, r2);
        }

        private final int dateCharacterOffset(String r6, int r7, int r8, boolean r9) {
        L2:
            if (r7 >= r8) goto L37;
            int r0 = r7 + 1;
            char r1 = r6.charAt(r7);
            boolean r4 = false;
            if (r1 >= ' ') goto L8;
            if (r1 == '\t') goto L8;
        L32:
            r4 = true;
        L34:
            if (r4 == (!r9)) goto L35;
            r7 = r0;
            goto L2
        L35:
            return r7;
        L8:
            if (r1 >= 127) goto L32;
            if (r1 <= '9') goto L12;
        L14:
            boolean r2 = false;
        L15:
            if (r2 == true) goto L32;
            if (r1 <= 'z') goto L19;
        L21:
            boolean r3 = false;
        L22:
            if (r3 == true) goto L32;
            if (r1 <= 'Z') goto L26;
        L28:
            boolean r5 = false;
        L29:
            if (r5 == true) goto L32;
            if (r1 != ':') goto L34;
        L26:
            if ('A' > r1) goto L28;
            r5 = true;
            goto L29
        L19:
            if ('a' > r1) goto L21;
            r3 = true;
            goto L22
        L12:
            if ('0' > r1) goto L14;
            r2 = true;
            goto L15
        L37:
            return r8;
        }

        private final boolean domainMatch(String r5, String r6) {
            if (Intrinsics.c(r5, r6) == false) goto L6;
            return true;
        L6:
            if (h.y(r5, r6, false, 2, null) == true) goto L8;
        L12:
            return false;
        L8:
            if (r5.charAt((r5.length() - r6.length()) - 1) != '.') goto L12;
            if (Util.canParseAsIpAddress(r5) == true) goto L12;
            return true;
        }

        private final String parseDomain(String r5) {
            if ((!h.y(r5, ".", false, 2, null)) == false) goto L10;
            String r6 = HostnamesKt.toCanonicalHost(h.y0(r5, "."));
            if (r6 == null) goto L8;
            return r6;
        L8:
            throw new IllegalArgumentException();
        L10:
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        private final long parseExpires(String r23, int r24, int r25) {
            int r4 = dateCharacterOffset(r23, r24, r25, false);
            Matcher r5 = Cookie.access$getTIME_PATTERN$cp().matcher(r23);
            int r7 = -1;
            int r8 = -1;
            int r9 = -1;
            int r10 = -1;
            int r11 = -1;
            int r12 = -1;
        L4:
            if (r4 >= r25) goto L24;
            int r15 = dateCharacterOffset(r23, r4 + 1, r25, true);
            r5.region(r4, r15);
            if (r8 == (-1)) goto L8;
        L10:
            if (r9 == (-1)) goto L12;
        L14:
            if (r10 == (-1)) goto L16;
        L18:
            if (r7 != (-1)) goto L22;
            if (r5.usePattern(Cookie.access$getYEAR_PATTERN$cp()).matches() == false) goto L22;
            String r3 = r5.group(1);
            Intrinsics.checkNotNullExpressionValue(r3, "matcher.group(1)");
            r7 = Integer.parseInt(r3);
        L22:
            r4 = dateCharacterOffset(r23, r15 + 1, r25, false);
            goto L4
        L16:
            if (r5.usePattern(Cookie.access$getMONTH_PATTERN$cp()).matches() == false) goto L18;
            String r6 = r5.group(1);
            Intrinsics.checkNotNullExpressionValue(r6, "matcher.group(1)");
            Locale r13 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r13, "US");
            String r14 = r6.toLowerCase(r13);
            Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).toLowerCase(locale)");
            String r16 = Cookie.access$getMONTH_PATTERN$cp().pattern();
            Intrinsics.checkNotNullExpressionValue(r16, "MONTH_PATTERN.pattern()");
            r10 = h.h0(r16, r14, 0, false, 6, null) / 4;
            goto L22
        L12:
            if (r5.usePattern(Cookie.access$getDAY_OF_MONTH_PATTERN$cp()).matches() == false) goto L14;
            String r17 = r5.group(1);
            Intrinsics.checkNotNullExpressionValue(r17, "matcher.group(1)");
            r9 = Integer.parseInt(r17);
            goto L22
        L8:
            if (r5.usePattern(Cookie.access$getTIME_PATTERN$cp()).matches() == false) goto L10;
            String r18 = r5.group(1);
            Intrinsics.checkNotNullExpressionValue(r18, "matcher.group(1)");
            r8 = Integer.parseInt(r18);
            String r19 = r5.group(2);
            Intrinsics.checkNotNullExpressionValue(r19, "matcher.group(2)");
            r11 = Integer.parseInt(r19);
            String r20 = r5.group(3);
            Intrinsics.checkNotNullExpressionValue(r20, "matcher.group(3)");
            r12 = Integer.parseInt(r20);
            goto L22
        L24:
            if (70 <= r7) goto L26;
        L28:
            boolean r2 = false;
        L29:
            if (r2 == false) goto L31;
            r7 = r7 + 1900;
        L31:
            if (r7 < 0) goto L34;
            if (r7 >= 70) goto L34;
            boolean r1 = true;
        L35:
            if (r1 == false) goto L38;
            r7 = r7 + AdError.SERVER_ERROR_CODE;
        L38:
            if (r7 < 1601) goto L40;
            boolean r21 = true;
        L42:
            if (r21 == false) goto L83;
            if (r10 == (-1)) goto L45;
            boolean r22 = true;
        L46:
            if (r22 == false) goto L81;
            if (1 <= r9) goto L49;
        L51:
            boolean r26 = false;
        L52:
            if (r26 == false) goto L79;
            if (r8 >= 0) goto L55;
        L57:
            boolean r27 = false;
        L58:
            if (r27 == false) goto L77;
            if (r11 < 0) goto L63;
            if (r11 >= 60) goto L63;
            boolean r28 = true;
        L64:
            if (r28 == false) goto L75;
            if (r12 < 0) goto L68;
            if (r12 >= 60) goto L68;
            boolean r29 = true;
        L69:
            if (r29 == false) goto L73;
            GregorianCalendar r30 = new GregorianCalendar(Util.UTC);
            r30.setLenient(false);
            r30.set(1, r7);
            r30.set(2, r10 - 1);
            r30.set(5, r9);
            r30.set(11, r8);
            r30.set(12, r11);
            r30.set(13, r12);
            r30.set(14, 0);
            return r30.getTimeInMillis();
        L73:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L68:
            r29 = false;
            goto L69
        L75:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L63:
            r28 = false;
            goto L64
        L77:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L55:
            if (r8 >= 24) goto L57;
            r27 = true;
            goto L58
        L79:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L49:
            if (r9 >= 32) goto L51;
            r26 = true;
            goto L52
        L81:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L45:
            r22 = false;
            goto L46
        L83:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L40:
            r21 = false;
        L34:
            r1 = false;
            goto L35
        L26:
            if (r7 >= 100) goto L28;
            r2 = true;
            goto L29
        }

        private final long parseMaxAge(String r7) {
            long r2 = Long.parseLong(r7);     // Catch: NumberFormatException -> L9
            if (r2 > 0) goto L8;
            return Long.MIN_VALUE;
        L8:
            return r2;
        L9:
            e = move-exception;
            if (new Regex("-?\\d+").matches(r7) == true) goto L13;
            throw e;
        L13:
            if (h.P(r7, "-", false, 2, null) == true) goto L21;
            return Long.MAX_VALUE;
        L21:
            return Long.MIN_VALUE;
        }

        private final boolean pathMatch(HttpUrl r6, String r7) {
            String r8 = r6.encodedPath();
            if (Intrinsics.c(r8, r7) == false) goto L6;
            return true;
        L6:
            if (h.P(r8, r7, false, 2, null) == true) goto L8;
        L13:
            return false;
        L8:
            if (h.y(r7, "/", false, 2, null) == false) goto L11;
            return true;
        L11:
            if (r8.charAt(r7.length()) != '/') goto L13;
            return true;
        }

        @JvmStatic
        @Nullable
        public final Cookie parse(@NotNull HttpUrl r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r4, "setCookie");
            return parse$okhttp(System.currentTimeMillis(), r3, r4);
        }

        @Nullable
        public final Cookie parse$okhttp(long r26, @NotNull HttpUrl r28, @NotNull String r29) {
            Intrinsics.checkNotNullParameter(r28, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r29, "setCookie");
            int r9 = Util.delimiterOffset$default(r29, ';', 0, 0, 6, null);
            int r1 = Util.delimiterOffset$default(r29, '=', 0, r9, 2, null);
            if (r1 != r9) goto L5;
            return null;
        L5:
            String r11 = Util.trimSubstring$default(r29, 0, r1, 1, null);
            if (r11.length() != 0) goto L8;
            boolean r5 = true;
        L9:
            if (r5 == true) goto L87;
            if (Util.indexOfControlOrNonAscii(r11) != (-1)) goto L87;
            String r12 = Util.trimSubstring(r29, r1 + 1, r9);
            if (Util.indexOfControlOrNonAscii(r12) == (-1)) goto L16;
            return null;
        L16:
            int r10 = r9 + 1;
            int r2 = r29.length();
            String r13 = null;
            String r22 = null;
            long r15 = -1;
            boolean r17 = false;
            boolean r18 = false;
            boolean r19 = false;
            boolean r20 = true;
            long r23 = 253402300799999L;
        L17:
            if (r10 >= r2) goto L44;
            int r3 = Util.delimiterOffset(r29, ';', r10, r2);
            int r14 = Util.delimiterOffset(r29, '=', r10, r3);
            String r16 = Util.trimSubstring(r29, r10, r14);
            if (r14 >= r3) goto L21;
            String r110 = Util.trimSubstring(r29, r14 + 1, r3);
        L23:
            if (h.z(r16, "expires", true) == false) goto L27;
            r23 = parseExpires(r110, 0, r110.length());     // Catch: Throwable -> L88
        L29:
            r19 = true;
        L43:
            r10 = r3 + 1;
            goto L17
        L27:
            if (h.z(r16, "max-age", true) == false) goto L31;
            r15 = parseMaxAge(r110);
            goto L29
        L31:
            if (h.z(r16, "domain", true) == false) goto L35;
            r13 = parseDomain(r110);     // Catch: Throwable -> L88
            r20 = false;
            goto L43
        L35:
            if (h.z(r16, "path", true) == false) goto L38;
            r22 = r110;
            goto L43
        L38:
            if (h.z(r16, "secure", true) == false) goto L41;
            r17 = true;
            goto L43
        L41:
            if (h.z(r16, "httponly", true) == false) goto L43;
            r18 = true;
            goto L43
        L21:
            r110 = "";
            goto L23
        L44:
            long r4 = Long.MIN_VALUE;
            if (r15 != Long.MIN_VALUE) goto L48;
        L46:
            long r111 = r4;
        L61:
            String r6 = r28.host();
            if (r13 != null) goto L65;
            String r112 = r6;
            Cookie r7 = null;
        L70:
            if (r6.length() != r112.length()) goto L72;
        L74:
            String r8 = "/";
            String r21 = r22;
            if (r21 != null) goto L77;
        L80:
            String r24 = r28.encodedPath();
            int r25 = h.m0(r24, '/', 0, false, 6, null);
            if (r25 == 0) goto L83;
            r8 = r24.substring(0, r25);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        L83:
            String r113 = r8;
        L85:
            return new Cookie(r11, r12, r111, r112, r113, r17, r18, r19, r20, null);
        L77:
            if (h.P(r21, "/", false, 2, r7) == false) goto L80;
            r113 = r21;
            goto L85
        L72:
            if (PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(r112) != null) goto L74;
            return r7;
        L65:
            if (domainMatch(r6, r13) == true) goto L68;
            return null;
        L68:
            r7 = null;
            r112 = r13;
            goto L70
        L48:
            if (r15 != (-1)) goto L50;
            r111 = r23;
            goto L61
        L50:
            if (r15 > 9223372036854775L) goto L52;
            long r114 = r15 * ((long) 1000);
        L53:
            r4 = r26 + r114;
            if (r4 < r26) goto L58;
            long r27 = 253402300799999L;
            if (r4 <= 253402300799999L) goto L46;
        L59:
            r111 = r27;
            goto L61
        L58:
            r27 = 253402300799999L;
            goto L59
        L52:
            r114 = Long.MAX_VALUE;
        L87:
            return null;
        L8:
            r5 = false;
            goto L9
        }

        @JvmStatic
        @NotNull
        public final List<Cookie> parseAll(@NotNull HttpUrl r5, @NotNull Headers r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r6, "headers");
            List<String> r7 = r6.values("Set-Cookie");
            int r0 = r7.size();
            ArrayList r1 = null;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L10;
            int r3 = r2 + 1;
            Cookie r4 = parse(r5, r7.get(r2));
            if (r4 == null) goto L6;
            if (r1 != null) goto L9;
            r1 = new ArrayList();
        L9:
            r1.add(r4);
        L6:
            r2 = r3;
            goto L3
        L10:
            if (r1 == null) goto L13;
            List<Cookie> r8 = Collections.unmodifiableList(r1);
            Intrinsics.checkNotNullExpressionValue(r8, "{\n        Collections.un…ableList(cookies)\n      }");
            return r8;
        L13:
            return r.m();
        }
    }

    static {
        Companion = new Companion(null);
        YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");
        MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
        TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    private Cookie(String r1, String r2, long r3, String r5, String r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        this.name = r1;
        this.value = r2;
        this.expiresAt = r3;
        this.domain = r5;
        this.path = r6;
        this.secure = r7;
        this.httpOnly = r8;
        this.persistent = r9;
        this.hostOnly = r10;
    }

    public /* synthetic */ Cookie(String r1, String r2, long r3, String r5, String r6, boolean r7, boolean r8, boolean r9, boolean r10, DefaultConstructorMarker r11) {
        this(r1, r2, r3, r5, r6, r7, r8, r9, r10);
    }

    public static final /* synthetic */ Pattern access$getDAY_OF_MONTH_PATTERN$cp() {
        return DAY_OF_MONTH_PATTERN;
    }

    public static final /* synthetic */ Pattern access$getMONTH_PATTERN$cp() {
        return MONTH_PATTERN;
    }

    public static final /* synthetic */ Pattern access$getTIME_PATTERN$cp() {
        return TIME_PATTERN;
    }

    public static final /* synthetic */ Pattern access$getYEAR_PATTERN$cp() {
        return YEAR_PATTERN;
    }

    @JvmStatic
    @Nullable
    public static final Cookie parse(@NotNull HttpUrl r1, @NotNull String r2) {
        return Companion.parse(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final List<Cookie> parseAll(@NotNull HttpUrl r1, @NotNull Headers r2) {
        return Companion.parseAll(r1, r2);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_domain, reason: not valid java name */
    public final String m871deprecated_domain() {
        return this.domain;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_expiresAt, reason: not valid java name */
    public final long m872deprecated_expiresAt() {
        return this.expiresAt;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_hostOnly, reason: not valid java name */
    public final boolean m873deprecated_hostOnly() {
        return this.hostOnly;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_httpOnly, reason: not valid java name */
    public final boolean m874deprecated_httpOnly() {
        return this.httpOnly;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_name, reason: not valid java name */
    public final String m875deprecated_name() {
        return this.name;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_path, reason: not valid java name */
    public final String m876deprecated_path() {
        return this.path;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_persistent, reason: not valid java name */
    public final boolean m877deprecated_persistent() {
        return this.persistent;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_secure, reason: not valid java name */
    public final boolean m878deprecated_secure() {
        return this.secure;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_value, reason: not valid java name */
    public final String m879deprecated_value() {
        return this.value;
    }

    @JvmName
    @NotNull
    public final String domain() {
        return this.domain;
    }

    public boolean equals(@Nullable Object r6) {
        if ((r6 instanceof Cookie) == false) goto L23;
        Cookie r7 = (Cookie) r6;
        if (Intrinsics.c(r7.name, this.name) == false) goto L23;
        if (Intrinsics.c(r7.value, this.value) == false) goto L23;
        if (r7.expiresAt != this.expiresAt) goto L23;
        if (Intrinsics.c(r7.domain, this.domain) == false) goto L23;
        if (Intrinsics.c(r7.path, this.path) == false) goto L23;
        if (r7.secure != this.secure) goto L23;
        if (r7.httpOnly != this.httpOnly) goto L23;
        if (r7.persistent != this.persistent) goto L23;
        if (r7.hostOnly != this.hostOnly) goto L23;
        return true;
    L23:
        return false;
    }

    @JvmName
    public final long expiresAt() {
        return this.expiresAt;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + b.a(this.expiresAt)) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.secure)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.httpOnly)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.persistent)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.hostOnly);
    }

    @JvmName
    public final boolean hostOnly() {
        return this.hostOnly;
    }

    @JvmName
    public final boolean httpOnly() {
        return this.httpOnly;
    }

    public final boolean matches(@NotNull HttpUrl r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (this.hostOnly == false) goto L5;
        boolean r0 = Intrinsics.c(r4.host(), this.domain);
    L7:
        if (r0 == true) goto L10;
        return false;
    L10:
        if (Companion.access$pathMatch(Companion, r4, this.path) == true) goto L13;
        return false;
    L13:
        if (this.secure == true) goto L15;
    L16:
        return true;
    L15:
        if (r4.isHttps() == true) goto L16;
        return false;
    L5:
        r0 = Companion.access$domainMatch(Companion, r4.host(), this.domain);
        goto L7
    }

    @JvmName
    @NotNull
    public final String name() {
        return this.name;
    }

    @JvmName
    @NotNull
    public final String path() {
        return this.path;
    }

    @JvmName
    public final boolean persistent() {
        return this.persistent;
    }

    @JvmName
    public final boolean secure() {
        return this.secure;
    }

    @NotNull
    public String toString() {
        return toString$okhttp(false);
    }

    @NotNull
    public final String toString$okhttp(boolean r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append(name());
        r0.append('=');
        r0.append(value());
        if (persistent() == false) goto L10;
        if (expiresAt() != Long.MIN_VALUE) goto L7;
        String r1 = "; max-age=0";
    L8:
        r0.append(r1);
        goto L10
    L7:
        r0.append("; expires=");
        r1 = DatesKt.toHttpDateString(new Date(expiresAt()));
    L10:
        if (hostOnly() == true) goto L15;
        r0.append("; domain=");
        if (r7 == false) goto L14;
        r0.append(".");
    L14:
        r0.append(domain());
    L15:
        r0.append("; path=");
        r0.append(path());
        if (secure() == false) goto L19;
        r0.append("; secure");
    L19:
        if (httpOnly() == false) goto L21;
        r0.append("; httponly");
    L21:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "toString()");
        return r8;
    }

    @JvmName
    @NotNull
    public final String value() {
        return this.value;
    }
}
