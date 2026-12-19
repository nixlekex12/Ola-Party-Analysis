package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.internal.c;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.g;
import kotlin.ranges.l;
import kotlin.text.Regex;
import kotlin.text.h;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.Buffer;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HttpUrl {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final char[] HEX_DIGITS = null;

    @Nullable
    private final String fragment;

    @NotNull
    private final String host;
    private final boolean isHttps;

    @NotNull
    private final String password;

    @NotNull
    private final List<String> pathSegments;
    private final int port;

    @Nullable
    private final List<String> queryNamesAndValues;

    @NotNull
    private final String scheme;

    @NotNull
    private final String url;

    @NotNull
    private final String username;

    @Metadata
    public static final class Builder {

        @NotNull
        public static final Companion Companion = null;

        @Nullable
        private String encodedFragment;

        @NotNull
        private String encodedPassword;

        @NotNull
        private final List<String> encodedPathSegments;

        @Nullable
        private List<String> encodedQueryNamesAndValues;

        @NotNull
        private String encodedUsername;

        @Nullable
        private String host;
        private int port;

        @Nullable
        private String scheme;

        @Metadata
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public static final /* synthetic */ int access$parsePort(Companion r0, String r1, int r2, int r3) {
                return r0.parsePort(r1, r2, r3);
            }

            public static final /* synthetic */ int access$portColonOffset(Companion r0, String r1, int r2, int r3) {
                return r0.portColonOffset(r1, r2, r3);
            }

            public static final /* synthetic */ int access$schemeDelimiterOffset(Companion r0, String r1, int r2, int r3) {
                return r0.schemeDelimiterOffset(r1, r2, r3);
            }

            public static final /* synthetic */ int access$slashCount(Companion r0, String r1, int r2, int r3) {
                return r0.slashCount(r1, r2, r3);
            }

            private final int parsePort(String r14, int r15, int r16) {
                int r1 = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, r15, r16, "", false, false, false, false, null, 248, null));     // Catch: NumberFormatException -> L12
                boolean r2 = false;
                if (1 <= r1) goto L7;
            L9:
                if (r2 == true) goto L11;
                return -1;
            L11:
                return r1;
            L7:
                if (r1 >= 65536) goto L9;
                r2 = true;
            L16:
                return -1;
            }

            private final int portColonOffset(String r3, int r4, int r5) {
            L2:
                if (r4 >= r5) goto L14;
                char r0 = r3.charAt(r4);
                if (r0 != '[') goto L11;
            L5:
                r4 = r4 + 1;
                if (r4 >= r5) goto L13;
                if (r3.charAt(r4) != ']') goto L5;
            L13:
                r4 = r4 + 1;
                goto L2
            L11:
                if (r0 != ':') goto L13;
                return r4;
            L14:
                return r5;
            }

            private final int schemeDelimiterOffset(String r10, int r11, int r12) {
                if ((r12 - r11) >= 2) goto L5;
                return -1;
            L5:
                char r0 = r10.charAt(r11);
                if (Intrinsics.h(r0, 97) < 0) goto L10;
                if (Intrinsics.h(r0, 122) > 0) goto L10;
            L14:
                int r13 = r11 + 1;
            L15:
                if (r13 >= r12) goto L64;
                int r3 = r13 + 1;
                char r5 = r10.charAt(r13);
                boolean r6 = false;
                if ('a' <= r5) goto L19;
            L21:
                boolean r7 = false;
            L22:
                if (r7 == false) goto L24;
            L23:
                boolean r8 = true;
            L30:
                if (r8 == false) goto L33;
            L31:
                boolean r9 = true;
            L37:
                if (r9 == false) goto L40;
            L38:
                boolean r14 = true;
            L43:
                if (r14 == false) goto L46;
            L44:
                boolean r15 = true;
            L49:
                if (r15 == false) goto L52;
            L50:
                r6 = true;
            L54:
                if (r6 == false) goto L56;
                r13 = r3;
                goto L15
            L56:
                if (r5 == ':') goto L58;
                return -1;
            L58:
                return r13;
            L52:
                if (r5 != '.') goto L54;
            L46:
                if (r5 == '-') goto L44;
                r15 = false;
                goto L49
            L40:
                if (r5 == '+') goto L38;
                r14 = false;
                goto L43
            L33:
                if ('0' > r5) goto L36;
                if (r5 < ':') goto L31;
            L36:
                r9 = false;
                goto L37
            L24:
                if ('A' <= r5) goto L26;
            L28:
                r8 = false;
                goto L30
            L26:
                if (r5 >= '[') goto L28;
            L19:
                if (r5 >= '{') goto L21;
                r7 = true;
                goto L22
            L64:
                return -1;
            L10:
                if (Intrinsics.h(r0, 65) >= 0) goto L12;
                return -1;
            L12:
                if (Intrinsics.h(r0, 90) <= 0) goto L14;
                return -1;
            }

            private final int slashCount(String r4, int r5, int r6) {
                int r0 = 0;
            L3:
                if (r5 >= r6) goto L9;
                int r1 = r5 + 1;
                char r7 = r4.charAt(r5);
                if (r7 == '\\') goto L8;
                if (r7 != '/') goto L9;
            L8:
                r0 = r0 + 1;
                r5 = r1;
            L9:
                return r0;
            }
        }

        static {
            Companion = new Companion(null);
        }

        public Builder() {
            this.encodedUsername = "";
            this.encodedPassword = "";
            this.port = -1;
            ArrayList r1 = new ArrayList();
            this.encodedPathSegments = r1;
            r1.add("");
        }

        private final Builder addPathSegments(String r9, boolean r10) {
            int r3 = 0;
        L3:
            int r7 = Util.delimiterOffset(r9, "/\\", r3, r9.length());
            if (r7 >= r9.length()) goto L6;
            boolean r5 = true;
        L7:
            push(r9, r3, r7, r5, r10);
            r3 = r7 + 1;
            if (r3 <= r9.length()) goto L3;
            return this;
        L6:
            r5 = false;
            goto L7
        }

        private final int effectivePort() {
            int r0 = this.port;
            if (r0 != (-1)) goto L7;
            Companion r1 = HttpUrl.Companion;
            String r2 = this.scheme;
            Intrinsics.e(r2);
            return r1.defaultPort(r2);
        L7:
            return r0;
        }

        private final boolean isDot(String r3) {
            if (Intrinsics.c(r3, ".") == false) goto L5;
            return true;
        L5:
            if (h.z(r3, "%2e", true) == true) goto L10;
            return false;
        L10:
            return true;
        }

        private final boolean isDotDot(String r3) {
            if (Intrinsics.c(r3, "..") == false) goto L5;
            return true;
        L5:
            if (h.z(r3, "%2e.", true) == false) goto L7;
            return true;
        L7:
            if (h.z(r3, ".%2e", true) == false) goto L9;
            return true;
        L9:
            if (h.z(r3, "%2e%2e", true) == true) goto L16;
            return false;
        L16:
            return true;
        }

        private final void pop() {
            List<String> r0 = this.encodedPathSegments;
            if (r0.remove(r0.size() - 1).length() != 0) goto L5;
            boolean r1 = true;
        L7:
            if (r1 == true) goto L9;
        L11:
            this.encodedPathSegments.add("");
            return;
        L9:
            if ((!this.encodedPathSegments.isEmpty()) == false) goto L11;
            List<String> r2 = this.encodedPathSegments;
            r2.set(r2.size() - 1, "");
            return;
        L5:
            r1 = false;
            goto L7
        }

        private final void push(String r14, int r15, int r16, boolean r17, boolean r18) {
            String r1 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, r15, r16, " \"<>^`{}|/\\?#", r18, false, false, false, null, 240, null);
            if (isDot(r1) == false) goto L6;
            return;
        L6:
            if (isDotDot(r1) == false) goto L9;
            pop();
            return;
        L9:
            List<String> r2 = this.encodedPathSegments;
            if (r2.get(r2.size() - 1).length() != 0) goto L12;
            boolean r3 = true;
        L13:
            if (r3 == false) goto L15;
            List<String> r4 = this.encodedPathSegments;
            r4.set(r4.size() - 1, r1);
        L16:
            if (r17 == false) goto L19;
            this.encodedPathSegments.add("");
            return;
        L19:
            return;
        L15:
            this.encodedPathSegments.add(r1);
            goto L16
        L12:
            r3 = false;
            goto L13
        }

        private final void removeAllCanonicalQueryParameters(String r6) {
            List<String> r0 = this.encodedQueryNamesAndValues;
            Intrinsics.e(r0);
            int r1 = r0.size() - 2;
            int r2 = c.c(r1, 0, -2);
            if (r2 > r1) goto L13;
        L4:
            int r3 = r1 - 2;
            List<String> r4 = this.encodedQueryNamesAndValues;
            Intrinsics.e(r4);
            if (Intrinsics.c(r6, r4.get(r1)) == false) goto L10;
            List<String> r5 = this.encodedQueryNamesAndValues;
            Intrinsics.e(r5);
            r5.remove(r1 + 1);
            List<String> r7 = this.encodedQueryNamesAndValues;
            Intrinsics.e(r7);
            r7.remove(r1);
            List<String> r8 = this.encodedQueryNamesAndValues;
            Intrinsics.e(r8);
            if (r8.isEmpty() == false) goto L10;
            this.encodedQueryNamesAndValues = null;
            return;
        L10:
            if (r1 == r2) goto L16;
            r1 = r3;
            goto L4
        L16:
            return;
        }

        private final void resolvePath(String r11, int r12, int r13) {
            if (r12 != r13) goto L4;
            return;
        L4:
            char r0 = r11.charAt(r12);
            if (r0 != '/') goto L7;
        L10:
            this.encodedPathSegments.clear();
            this.encodedPathSegments.add("");
            r12 = r12 + 1;
        L11:
            int r6 = r12;
        L12:
            if (r6 >= r13) goto L20;
            r12 = Util.delimiterOffset(r11, "/\\", r6, r13);
            if (r12 >= r13) goto L16;
            boolean r1 = true;
        L17:
            push(r11, r6, r12, r1, true);
            if (r1 == false) goto L11;
            r6 = r12 + 1;
            goto L12
        L16:
            r1 = false;
            goto L17
        L20:
            return;
        L7:
            if (r0 == '\\') goto L10;
            List<String> r2 = this.encodedPathSegments;
            r2.set(r2.size() - 1, "");
            goto L11
        }

        @NotNull
        public final Builder addEncodedPathSegment(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "encodedPathSegment");
            push(r8, 0, r8.length(), false, true);
            return this;
        }

        @NotNull
        public final Builder addEncodedPathSegments(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "encodedPathSegments");
            return addPathSegments(r2, true);
        }

        @NotNull
        public final Builder addEncodedQueryParameter(@NotNull String r16, @Nullable String r17) {
            Intrinsics.checkNotNullParameter(r16, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() != null) goto L5;
            setEncodedQueryNamesAndValues$okhttp(new ArrayList());
        L5:
            List<String> r1 = getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.e(r1);
            Companion r14 = HttpUrl.Companion;
            r1.add(Companion.canonicalize$okhttp$default(r14, r16, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> r2 = getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.e(r2);
            if (r17 != null) goto L8;
            String r3 = null;
        L9:
            r2.add(r3);
            return this;
        L8:
            r3 = Companion.canonicalize$okhttp$default(r14, r17, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null);
            goto L9
        }

        @NotNull
        public final Builder addPathSegment(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "pathSegment");
            push(r8, 0, r8.length(), false, false);
            return this;
        }

        @NotNull
        public final Builder addPathSegments(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "pathSegments");
            return addPathSegments(r2, false);
        }

        @NotNull
        public final Builder addQueryParameter(@NotNull String r16, @Nullable String r17) {
            Intrinsics.checkNotNullParameter(r16, "name");
            if (getEncodedQueryNamesAndValues$okhttp() != null) goto L5;
            setEncodedQueryNamesAndValues$okhttp(new ArrayList());
        L5:
            List<String> r1 = getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.e(r1);
            Companion r14 = HttpUrl.Companion;
            r1.add(Companion.canonicalize$okhttp$default(r14, r16, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> r2 = getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.e(r2);
            if (r17 != null) goto L8;
            String r3 = null;
        L9:
            r2.add(r3);
            return this;
        L8:
            r3 = Companion.canonicalize$okhttp$default(r14, r17, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null);
            goto L9
        }

        @NotNull
        public final HttpUrl build() {
            String r2 = this.scheme;
            if (r2 == null) goto L30;
            Companion r1 = HttpUrl.Companion;
            String r10 = Companion.percentDecode$okhttp$default(r1, this.encodedUsername, 0, 0, false, 7, null);
            String r4 = Companion.percentDecode$okhttp$default(r1, this.encodedPassword, 0, 0, false, 7, null);
            String r5 = this.host;
            if (r5 == null) goto L28;
            int r6 = effectivePort();
            List<String> r3 = this.encodedPathSegments;
            ArrayList r7 = new ArrayList(r.w(r3, 10));
            Iterator<T> r8 = r3.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            r7.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) r8.next(), 0, 0, false, 7, null));
            goto L8
        L10:
            List<String> r9 = this.encodedQueryNamesAndValues;
            if (r9 != null) goto L13;
            ArrayList r11 = null;
        L21:
            String r12 = this.encodedFragment;
            if (r12 != null) goto L24;
            String r13 = null;
        L26:
            return new HttpUrl(r2, r10, r4, r5, r6, r7, r11, r13, toString());
        L24:
            r13 = Companion.percentDecode$okhttp$default(HttpUrl.Companion, r12, 0, 0, false, 7, null);
            goto L26
        L13:
            r11 = new ArrayList(r.w(r9, 10));
            Iterator<T> r14 = r9.iterator();
        L15:
            if (r14.hasNext() == false) goto L21;
            String r15 = (String) r14.next();
            if (r15 != null) goto L19;
            String r16 = null;
        L20:
            r11.add(r16);
            goto L15
        L19:
            r16 = Companion.percentDecode$okhttp$default(HttpUrl.Companion, r15, 0, 0, true, 3, null);
            goto L20
        L28:
            throw new IllegalStateException("host == null");
        L30:
            throw new IllegalStateException("scheme == null");
        }

        @NotNull
        public final Builder encodedFragment(@Nullable String r13) {
            if (r13 != null) goto L4;
            String r14 = null;
        L5:
            setEncodedFragment$okhttp(r14);
            return this;
        L4:
            r14 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r13, 0, 0, "", true, false, false, true, null, 179, null);
            goto L5
        }

        @NotNull
        public final Builder encodedPassword(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "encodedPassword");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null));
            return this;
        }

        @NotNull
        public final Builder encodedPath(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "encodedPath");
            if (h.P(r5, "/", false, 2, null) == false) goto L7;
            resolvePath(r5, 0, r5.length());
            return this;
        L7:
            throw new IllegalArgumentException(Intrinsics.o("unexpected encodedPath: ", r5).toString());
        }

        @NotNull
        public final Builder encodedQuery(@Nullable String r15) {
            List<String> r0 = null;
            if (r15 == null) goto L9;
            Companion r13 = HttpUrl.Companion;
            String r16 = Companion.canonicalize$okhttp$default(r13, r15, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
            if (r16 == null) goto L9;
            r0 = r13.toQueryNamesAndValues$okhttp(r16);
        L9:
            setEncodedQueryNamesAndValues$okhttp(r0);
            return this;
        }

        @NotNull
        public final Builder encodedUsername(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "encodedUsername");
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null));
            return this;
        }

        @NotNull
        public final Builder fragment(@Nullable String r13) {
            if (r13 != null) goto L4;
            String r14 = null;
        L5:
            setEncodedFragment$okhttp(r14);
            return this;
        L4:
            r14 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r13, 0, 0, "", false, false, false, true, null, 187, null);
            goto L5
        }

        @Nullable
        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }

        @NotNull
        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }

        @NotNull
        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }

        @Nullable
        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }

        @NotNull
        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }

        @Nullable
        public final String getHost$okhttp() {
            return this.host;
        }

        public final int getPort$okhttp() {
            return this.port;
        }

        @Nullable
        public final String getScheme$okhttp() {
            return this.scheme;
        }

        @NotNull
        public final Builder host(@NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, "host");
            String r0 = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, r9, 0, 0, false, 7, null));
            if (r0 == null) goto L7;
            setHost$okhttp(r0);
            return this;
        L7:
            throw new IllegalArgumentException(Intrinsics.o("unexpected host: ", r9));
        }

        @NotNull
        public final Builder parse$okhttp(@Nullable HttpUrl r31, @NotNull String r32) {
            String r13 = r32;
            Intrinsics.checkNotNullParameter(r13, "input");
            int r1 = Util.indexOfFirstNonAsciiWhitespace$default(r13, 0, 0, 3, null);
            int r15 = Util.indexOfLastNonAsciiWhitespace$default(r13, r1, 0, 2, null);
            Companion r2 = Companion;
            int r4 = Companion.access$schemeDelimiterOffset(r2, r13, r1, r15);
            String r12 = "this as java.lang.String…ing(startIndex, endIndex)";
            byte r11 = -1;
            if (r4 != (-1)) goto L5;
            if (r31 == null) goto L83;
            this.scheme = r31.scheme();
        L14:
            int r3 = Companion.access$slashCount(r2, r13, r1, r15);
            byte r9 = Utf8.REPLACEMENT_BYTE;
            byte r8 = 35;
            if (r3 >= 2) goto L26;
            if (r31 == null) goto L26;
            if (Intrinsics.c(r31.scheme(), this.scheme) == false) goto L26;
            this.encodedUsername = r31.encodedUsername();
            this.encodedPassword = r31.encodedPassword();
            this.host = r31.host();
            this.port = r31.port();
            this.encodedPathSegments.clear();
            this.encodedPathSegments.addAll(r31.encodedPathSegments());
            if (r1 != r15) goto L23;
        L24:
            encodedQuery(r31.encodedQuery());
        L25:
            int r20 = r15;
        L70:
            int r14 = r20;
            int r5 = Util.delimiterOffset(r13, "?#", r1, r14);
            resolvePath(r13, r1, r5);
            if (r5 < r14) goto L73;
        L75:
            if (r5 < r14) goto L77;
        L79:
            return this;
        L77:
            if (r13.charAt(r5) != '#') goto L79;
            this.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r32, r5 + 1, r14, "", true, false, false, true, null, 176, null);
            goto L79
        L73:
            if (r13.charAt(r5) != '?') goto L75;
            int r16 = Util.delimiterOffset(r13, '#', r5, r14);
            Companion r17 = HttpUrl.Companion;
            this.encodedQueryNamesAndValues = r17.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(r17, r32, r5 + 1, r16, " \"'<>#", true, false, true, false, null, 208, null));
            r5 = r16;
            goto L75
        L23:
            if (r13.charAt(r1) != '#') goto L25;
        L26:
            int r7 = r1 + r3;
            boolean r18 = false;
            boolean r19 = false;
        L27:
            int r6 = Util.delimiterOffset(r13, "@/\\?#", r7, r15);
            if (r6 == r15) goto L30;
            byte r10 = r13.charAt(r6);
        L31:
            if (r10 == r11) goto L53;
            if (r10 == r8) goto L53;
            if (r10 == 47) goto L53;
            if (r10 == 92) goto L53;
            if (r10 == r9) goto L53;
            if (r10 != 64) goto L27;
            if (r18 == true) goto L51;
            int r21 = Util.delimiterOffset(r13, ':', r7, r6);
            Companion r110 = HttpUrl.Companion;
            String r111 = r12;
            String r22 = Companion.canonicalize$okhttp$default(r110, r32, r7, r21, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
            if (r19 == false) goto L46;
            r22 = this.encodedUsername + "%40" + r22;
        L46:
            this.encodedUsername = r22;
            if (r21 == r6) goto L49;
            this.encodedPassword = Companion.canonicalize$okhttp$default(r110, r32, r21 + 1, r6, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
            boolean r112 = true;
        L50:
            r18 = r112;
            String r113 = r111;
            r19 = true;
            int r114 = r6;
        L52:
            r7 = r114 + 1;
            r12 = r113;
            r15 = r15;
            r8 = 35;
            r9 = Utf8.REPLACEMENT_BYTE;
            r11 = -1;
            goto L27
        L49:
            r112 = r18;
            goto L50
        L51:
            StringBuilder r115 = new StringBuilder();
            r115.append(this.encodedPassword);
            r115.append("%40");
            r113 = r12;
            r114 = r6;
            r115.append(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r32, r7, r6, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
            this.encodedPassword = r115.toString();
        L53:
            String r116 = r12;
            r20 = r15;
            Companion r23 = Companion;
            int r24 = Companion.access$portColonOffset(r23, r13, r7, r6);
            int r117 = r24 + 1;
            if (r117 >= r6) goto L63;
            int r118 = r7;
            this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, r32, r7, r24, false, 4, null));
            int r25 = Companion.access$parsePort(r23, r13, r117, r6);
            this.port = r25;
            if (r25 == (-1)) goto L58;
            boolean r26 = true;
        L59:
            if (r26 == true) goto L65;
            StringBuilder r27 = new StringBuilder();
            r27.append("Invalid URL port: \"");
            String r28 = r13.substring(r117, r6);
            Intrinsics.checkNotNullExpressionValue(r28, r116);
            r27.append(r28);
            r27.append('\"');
            throw new IllegalArgumentException(r27.toString().toString());
        L65:
            if (this.host == null) goto L67;
            boolean r29 = true;
        L68:
            if (r29 == false) goto L80;
            r1 = r6;
            goto L70
        L80:
            StringBuilder r30 = new StringBuilder();
            r30.append("Invalid URL host: \"");
            String r33 = r13.substring(r118, r24);
            Intrinsics.checkNotNullExpressionValue(r33, r116);
            r30.append(r33);
            r30.append('\"');
            throw new IllegalArgumentException(r30.toString().toString());
        L67:
            r29 = false;
            goto L68
        L58:
            r26 = false;
            goto L59
        L63:
            r118 = r7;
            Companion r119 = HttpUrl.Companion;
            this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(r119, r32, r118, r24, false, 4, null));
            String r34 = this.scheme;
            Intrinsics.e(r34);
            this.port = r119.defaultPort(r34);
            goto L65
        L30:
            r10 = -1;
            goto L31
        L83:
            if (r32.length() <= 6) goto L86;
            r13 = Intrinsics.o(h.s1(r13, 6), "...");
        L86:
            throw new IllegalArgumentException(Intrinsics.o("Expected URL scheme 'http' or 'https' but no scheme was found for ", r13));
        L5:
            if (h.M(r13, "https:", r1, true) == false) goto L8;
            this.scheme = "https";
            r1 = r1 + 6;
            goto L14
        L8:
            if (h.M(r13, "http:", r1, true) == false) goto L10;
            this.scheme = "http";
            r1 = r1 + 5;
            goto L14
        L10:
            StringBuilder r35 = new StringBuilder();
            r35.append("Expected URL scheme 'http' or 'https' but was '");
            String r36 = r13.substring(0, r4);
            Intrinsics.checkNotNullExpressionValue(r36, "this as java.lang.String…ing(startIndex, endIndex)");
            r35.append(r36);
            r35.append('\'');
            throw new IllegalArgumentException(r35.toString());
        }

        @NotNull
        public final Builder password(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "password");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        @NotNull
        public final Builder port(int r4) {
            boolean r0 = false;
            if (1 <= r4) goto L5;
        L7:
            if (r0 == false) goto L11;
            setPort$okhttp(r4);
            return this;
        L11:
            throw new IllegalArgumentException(Intrinsics.o("unexpected port: ", Integer.valueOf(r4)).toString());
        L5:
            if (r4 >= 65536) goto L7;
            r0 = true;
            goto L7
        }

        @NotNull
        public final Builder query(@Nullable String r15) {
            List<String> r0 = null;
            if (r15 == null) goto L9;
            Companion r13 = HttpUrl.Companion;
            String r16 = Companion.canonicalize$okhttp$default(r13, r15, 0, 0, " \"'<>#", false, false, true, false, null, 219, null);
            if (r16 == null) goto L9;
            r0 = r13.toQueryNamesAndValues$okhttp(r16);
        L9:
            setEncodedQueryNamesAndValues$okhttp(r0);
            return this;
        }

        @NotNull
        public final Builder reencodeForUri$okhttp() {
            String r1 = getHost$okhttp();
            String r2 = null;
            if (r1 != null) goto L5;
            String r3 = null;
        L6:
            setHost$okhttp(r3);
            int r4 = getEncodedPathSegments$okhttp().size();
            int r5 = 0;
            int r6 = 0;
        L7:
            if (r6 >= r4) goto L9;
            getEncodedPathSegments$okhttp().set(r6, Companion.canonicalize$okhttp$default(HttpUrl.Companion, getEncodedPathSegments$okhttp().get(r6), 0, 0, "[]", true, true, false, false, null, 227, null));
            r6 = r6 + 1;
            goto L7
        L9:
            List<String> r7 = getEncodedQueryNamesAndValues$okhttp();
            if (r7 == null) goto L18;
            int r8 = r7.size();
        L12:
            if (r5 >= r8) goto L18;
            int r9 = r5 + 1;
            String r10 = r7.get(r5);
            if (r10 != null) goto L16;
            String r11 = null;
        L17:
            r7.set(r5, r11);
            r5 = r9;
            goto L12
        L16:
            r11 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r10, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null);
        L18:
            String r12 = getEncodedFragment$okhttp();
            if (r12 == null) goto L22;
            r2 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r12, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null);
        L22:
            setEncodedFragment$okhttp(r2);
            return this;
        L5:
            r3 = new Regex("[\"<>^`{|}]").replace(r1, "");
            goto L6
        }

        @NotNull
        public final Builder removeAllEncodedQueryParameters(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() != null) goto L5;
            return this;
        L5:
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            return this;
        }

        @NotNull
        public final Builder removeAllQueryParameters(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "name");
            if (getEncodedQueryNamesAndValues$okhttp() != null) goto L5;
            return this;
        L5:
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            return this;
        }

        @NotNull
        public final Builder removePathSegment(int r2) {
            getEncodedPathSegments$okhttp().remove(r2);
            if (getEncodedPathSegments$okhttp().isEmpty() == false) goto L5;
            getEncodedPathSegments$okhttp().add("");
        L5:
            return this;
        }

        @NotNull
        public final Builder scheme(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "scheme");
            String r0 = "http";
            if (h.z(r4, "http", true) == false) goto L5;
        L4:
            setScheme$okhttp(r0);
            return this;
        L5:
            r0 = "https";
            if (h.z(r4, "https", true) == true) goto L4;
            throw new IllegalArgumentException(Intrinsics.o("unexpected scheme: ", r4));
        }

        public final void setEncodedFragment$okhttp(@Nullable String r1) {
            this.encodedFragment = r1;
        }

        public final void setEncodedPassword$okhttp(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.encodedPassword = r2;
        }

        @NotNull
        public final Builder setEncodedPathSegment(int r14, @NotNull String r15) {
            Intrinsics.checkNotNullParameter(r15, "encodedPathSegment");
            String r0 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r15, 0, 0, " \"<>^`{}|/\\?#", true, false, false, false, null, 243, null);
            getEncodedPathSegments$okhttp().set(r14, r0);
            if (isDot(r0) == false) goto L5;
        L7:
            boolean r16 = false;
        L8:
            if (r16 == false) goto L11;
            return this;
        L11:
            throw new IllegalArgumentException(Intrinsics.o("unexpected path segment: ", r15).toString());
        L5:
            if (isDotDot(r0) == true) goto L7;
            r16 = true;
            goto L8
        }

        public final void setEncodedQueryNamesAndValues$okhttp(@Nullable List<String> r1) {
            this.encodedQueryNamesAndValues = r1;
        }

        @NotNull
        public final Builder setEncodedQueryParameter(@NotNull String r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "encodedName");
            removeAllEncodedQueryParameters(r2);
            addEncodedQueryParameter(r2, r3);
            return this;
        }

        public final void setEncodedUsername$okhttp(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.encodedUsername = r2;
        }

        public final void setHost$okhttp(@Nullable String r1) {
            this.host = r1;
        }

        @NotNull
        public final Builder setPathSegment(int r14, @NotNull String r15) {
            Intrinsics.checkNotNullParameter(r15, "pathSegment");
            String r0 = Companion.canonicalize$okhttp$default(HttpUrl.Companion, r15, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, null, 251, null);
            if (isDot(r0) == false) goto L5;
        L7:
            boolean r1 = false;
        L8:
            if (r1 == false) goto L12;
            getEncodedPathSegments$okhttp().set(r14, r0);
            return this;
        L12:
            throw new IllegalArgumentException(Intrinsics.o("unexpected path segment: ", r15).toString());
        L5:
            if (isDotDot(r0) == true) goto L7;
            r1 = true;
            goto L8
        }

        public final void setPort$okhttp(int r1) {
            this.port = r1;
        }

        @NotNull
        public final Builder setQueryParameter(@NotNull String r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            removeAllQueryParameters(r2);
            addQueryParameter(r2, r3);
            return this;
        }

        public final void setScheme$okhttp(@Nullable String r1) {
            this.scheme = r1;
        }

        @NotNull
        public String toString() {
            StringBuilder r0 = new StringBuilder();
            if (getScheme$okhttp() == null) goto L5;
            r0.append(getScheme$okhttp());
            String r1 = "://";
        L6:
            r0.append(r1);
            boolean r2 = true;
            if (getEncodedUsername$okhttp().length() <= 0) goto L9;
            boolean r3 = true;
        L11:
            if (r3 == false) goto L13;
        L17:
            r0.append(getEncodedUsername$okhttp());
            if (getEncodedPassword$okhttp().length() > 0) goto L21;
            r2 = false;
        L21:
            if (r2 == false) goto L23;
            r0.append(':');
            r0.append(getEncodedPassword$okhttp());
        L23:
            r0.append('@');
        L25:
            if (getHost$okhttp() == null) goto L31;
            String r4 = getHost$okhttp();
            Intrinsics.e(r4);
            if (h.T(r4, ':', false, 2, null) == false) goto L29;
            r0.append('[');
            r0.append(getHost$okhttp());
            r0.append(']');
            goto L31
        L29:
            r0.append(getHost$okhttp());
        L31:
            if (getPort$okhttp() == (-1)) goto L33;
        L34:
            int r5 = effectivePort();
            if (getScheme$okhttp() == null) goto L38;
            Companion r6 = HttpUrl.Companion;
            String r7 = getScheme$okhttp();
            Intrinsics.e(r7);
            if (r5 != r6.defaultPort(r7)) goto L38;
        L39:
            Companion r8 = HttpUrl.Companion;
            r8.toPathString$okhttp(getEncodedPathSegments$okhttp(), r0);
            if (getEncodedQueryNamesAndValues$okhttp() == null) goto L43;
            r0.append('?');
            List<String> r9 = getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.e(r9);
            r8.toQueryString$okhttp(r9, r0);
        L43:
            if (getEncodedFragment$okhttp() == null) goto L45;
            r0.append('#');
            r0.append(getEncodedFragment$okhttp());
        L45:
            String r10 = r0.toString();
            Intrinsics.checkNotNullExpressionValue(r10, "StringBuilder().apply(builderAction).toString()");
            return r10;
        L38:
            r0.append(':');
            r0.append(r5);
            goto L39
        L33:
            if (getScheme$okhttp() == null) goto L39;
        L13:
            if (getEncodedPassword$okhttp().length() <= 0) goto L15;
            boolean r11 = true;
        L16:
            if (r11 == false) goto L25;
        L15:
            r11 = false;
            goto L16
        L9:
            r3 = false;
            goto L11
        L5:
            r1 = "//";
            goto L6
        }

        @NotNull
        public final Builder username(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "username");
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, r14, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion r13, String r14, int r15, int r16, String r17, boolean r18, boolean r19, boolean r20, boolean r21, Charset r22, int r23, Object r24) {
            if ((r23 & 1) == 0) goto L5;
            int r5 = 0;
        L7:
            if ((r23 & 2) == 0) goto L9;
            int r6 = r14.length();
        L11:
            if ((r23 & 8) == 0) goto L13;
            boolean r8 = false;
        L15:
            if ((r23 & 16) == 0) goto L17;
            boolean r9 = false;
        L19:
            if ((r23 & 32) == 0) goto L21;
            boolean r10 = false;
        L23:
            if ((r23 & 64) == 0) goto L25;
            boolean r11 = false;
        L27:
            if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L29;
            Charset r12 = null;
        L31:
            return r13.canonicalize$okhttp(r14, r5, r6, r17, r8, r9, r10, r11, r12);
        L29:
            r12 = r22;
            goto L31
        L25:
            r11 = r21;
            goto L27
        L21:
            r10 = r20;
            goto L23
        L17:
            r9 = r19;
            goto L19
        L13:
            r8 = r18;
            goto L15
        L9:
            r6 = r16;
            goto L11
        L5:
            r5 = r15;
            goto L7
        }

        private final boolean isPercentEncoded(String r4, int r5, int r6) {
            int r0 = r5 + 2;
            if (r0 < r6) goto L5;
        L11:
            return false;
        L5:
            if (r4.charAt(r5) != '%') goto L11;
            if (Util.parseHexDigit(r4.charAt(r5 + 1)) == (-1)) goto L11;
            if (Util.parseHexDigit(r4.charAt(r0)) == (-1)) goto L11;
            return true;
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion r1, String r2, int r3, int r4, boolean r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r3 = 0;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r4 = r2.length();
        L9:
            if ((r6 & 4) == 0) goto L12;
            r5 = false;
        L12:
            return r1.percentDecode$okhttp(r2, r3, r4, r5);
        }

        private final void writeCanonicalized(Buffer r15, String r16, int r17, int r18, String r19, boolean r20, boolean r21, boolean r22, boolean r23, Charset r24) {
            int r5 = r17;
            Buffer r6 = null;
        L3:
            if (r5 >= r18) goto L54;
            int r7 = r16.codePointAt(r5);
            if (r20 == false) goto L16;
            if (r7 == 9) goto L52;
            if (r7 == 10) goto L52;
            if (r7 == 12) goto L52;
            if (r7 != 13) goto L16;
        L52:
            r5 = r5 + Character.charCount(r7);
        L16:
            if (r7 != 43) goto L23;
            if (r22 == false) goto L23;
            if (r20 == false) goto L20;
            String r8 = "+";
        L21:
            r15.writeUtf8(r8);
            goto L52
        L20:
            r8 = "%2B";
        L23:
            if (r7 < 32) goto L41;
            if (r7 == 127) goto L41;
            if (r7 < 128) goto L30;
            if (r23 == false) goto L41;
        L30:
            if (h.T(r19, (char) r7, false, 2, null) == true) goto L41;
            if (r7 != 37) goto L38;
            if (r20 == false) goto L41;
            if (r21 == false) goto L38;
            if (isPercentEncoded(r16, r5, r18) == false) goto L41;
        L38:
            r15.writeUtf8CodePoint(r7);
        L41:
            if (r6 != null) goto L43;
            r6 = new Buffer();
        L43:
            if (r24 != null) goto L45;
        L48:
            r6.writeUtf8CodePoint(r7);
        L50:
            if (r6.exhausted() == true) goto L52;
            int r10 = r6.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            r15.writeByte(37);
            r15.writeByte(HttpUrl.access$getHEX_DIGITS$cp()[(r10 >> 4) & 15]);
            r15.writeByte(HttpUrl.access$getHEX_DIGITS$cp()[r10 & 15]);
            goto L50
        L45:
            if (Intrinsics.c(r24, StandardCharsets.UTF_8) == true) goto L48;
            r6.writeString(r16, r5, Character.charCount(r7) + r5, r24);
            goto L50
        }

        private final void writePercentDecoded(Buffer r6, String r7, int r8, int r9, boolean r10) {
        L2:
            if (r8 >= r9) goto L16;
            int r0 = r7.codePointAt(r8);
            if (r0 != 37) goto L12;
            int r1 = r8 + 2;
            if (r1 >= r9) goto L12;
            int r2 = Util.parseHexDigit(r7.charAt(r8 + 1));
            int r3 = Util.parseHexDigit(r7.charAt(r1));
            if (r2 == (-1)) goto L15;
            if (r3 == (-1)) goto L15;
            r6.writeByte((r2 << 4) + r3);
            r8 = Character.charCount(r0) + r1;
        L15:
            r6.writeUtf8CodePoint(r0);
            r8 = r8 + Character.charCount(r0);
        L12:
            if (r0 != 43) goto L15;
            if (r10 == false) goto L15;
            r6.writeByte(32);
            r8 = r8 + 1;
            goto L2
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m911deprecated_get(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            return get(r2);
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m912deprecated_get(@NotNull URI r2) {
            Intrinsics.checkNotNullParameter(r2, "uri");
            return get(r2);
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m913deprecated_get(@NotNull URL r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            return get(r2);
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
        public final HttpUrl m914deprecated_parse(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            return parse(r2);
        }

        @NotNull
        public final String canonicalize$okhttp(@NotNull String r14, int r15, int r16, @NotNull String r17, boolean r18, boolean r19, boolean r20, boolean r21, @Nullable Charset r22) {
            Intrinsics.checkNotNullParameter(r14, "<this>");
            Intrinsics.checkNotNullParameter(r17, "encodeSet");
            int r3 = r15;
        L3:
            if (r3 >= r16) goto L29;
            int r0 = r14.codePointAt(r3);
            if (r0 < 32) goto L27;
            if (r0 == 127) goto L27;
            if (r0 < 128) goto L12;
            if (r21 == false) goto L27;
        L12:
            if (h.T(r17, (char) r0, false, 2, null) == true) goto L27;
            if (r0 != 37) goto L22;
            if (r18 == false) goto L27;
            if (r19 == false) goto L22;
            if (isPercentEncoded(r14, r3, r16) == false) goto L27;
        L22:
            if (r0 != 43) goto L25;
            if (r20 == true) goto L27;
        L25:
            r3 = r3 + Character.charCount(r0);
        L27:
            Buffer r12 = new Buffer();
            r12.writeUtf8(r14, r15, r3);
            writeCanonicalized(r12, r14, r3, r16, r17, r18, r19, r20, r21, r22);
            return r12.readUtf8();
        L29:
            String r1 = r14.substring(r15, r16);
            Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");
            return r1;
        }

        @JvmStatic
        public final int defaultPort(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "scheme");
            if (Intrinsics.c(r2, "http") == false) goto L6;
            return 80;
        L6:
            if (Intrinsics.c(r2, "https") == false) goto L8;
            return 443;
        L8:
            return -1;
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final HttpUrl get(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "<this>");
            return new Builder().parse$okhttp(null, r3).build();
        }

        @JvmStatic
        @JvmName
        @Nullable
        public final HttpUrl get(@NotNull URI r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            String r3 = r2.toString();
            Intrinsics.checkNotNullExpressionValue(r3, "toString()");
            return parse(r3);
        }

        @JvmStatic
        @JvmName
        @Nullable
        public final HttpUrl get(@NotNull URL r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            String r3 = r2.toString();
            Intrinsics.checkNotNullExpressionValue(r3, "toString()");
            return parse(r3);
        }

        @JvmStatic
        @JvmName
        @Nullable
        public final HttpUrl parse(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return get(r2);
        L5:
            return null;
        }

        @NotNull
        public final String percentDecode$okhttp(@NotNull String r8, int r9, int r10, boolean r11) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            int r4 = r9;
        L3:
            if (r4 >= r10) goto L13;
            int r0 = r4 + 1;
            char r1 = r8.charAt(r4);
            if (r1 == '%') goto L11;
            if (r1 != '+') goto L10;
            if (r11 == true) goto L11;
        L10:
            r4 = r0;
        L11:
            Buffer r2 = new Buffer();
            r2.writeUtf8(r8, r9, r4);
            writePercentDecoded(r2, r8, r4, r10, r11);
            return r2.readUtf8();
        L13:
            String r12 = r8.substring(r9, r10);
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String…ing(startIndex, endIndex)");
            return r12;
        }

        public final void toPathString$okhttp(@NotNull List<String> r5, @NotNull StringBuilder r6) {
            Intrinsics.checkNotNullParameter(r5, "<this>");
            Intrinsics.checkNotNullParameter(r6, "out");
            int r0 = r5.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            int r2 = r1 + 1;
            r6.append('/');
            r6.append(r5.get(r1));
            r1 = r2;
            goto L3
        }

        @NotNull
        public final List<String> toQueryNamesAndValues$okhttp(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "<this>");
            ArrayList r0 = new ArrayList();
            int r1 = 0;
        L4:
            if (r1 > r11.length()) goto L15;
            int r2 = h.g0(r11, '&', r1, false, 4, null);
            if (r2 != (-1)) goto L8;
            r2 = r11.length();
        L8:
            int r9 = r2;
            int r3 = h.g0(r11, '=', r1, false, 4, null);
            if (r3 == (-1)) goto L13;
            if (r3 > r9) goto L13;
            String r4 = r11.substring(r1, r3);
            Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
            r0.add(r4);
            String r5 = r11.substring(r3 + 1, r9);
            Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        L14:
            r0.add(r5);
            r1 = r9 + 1;
        L13:
            String r6 = r11.substring(r1, r9);
            Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
            r0.add(r6);
            r5 = null;
            goto L14
        L15:
            return r0;
        }

        public final void toQueryString$okhttp(@NotNull List<String> r8, @NotNull StringBuilder r9) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            Intrinsics.checkNotNullParameter(r9, "out");
            g r0 = l.n(l.o(0, r8.size()), 2);
            int r1 = r0.d();
            int r2 = r0.e();
            int r3 = r0.f();
            if (r3 <= 0) goto L5;
            if (r1 > r2) goto L5;
        L7:
            int r4 = r1 + r3;
            String r5 = r8.get(r1);
            String r6 = r8.get(r1 + 1);
            if (r1 <= 0) goto L10;
            r9.append('&');
        L10:
            r9.append(r5);
            if (r6 == null) goto L13;
            r9.append('=');
            r9.append(r6);
        L13:
            if (r1 == r2) goto L20;
            r1 = r4;
            goto L7
        L20:
            return;
        L5:
            if (r3 >= 0) goto L16;
            if (r2 <= r1) goto L7;
            return;
        }
    }

    static {
        Companion = new Companion(null);
        HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public HttpUrl(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, @NotNull List<String> r7, @Nullable List<String> r8, @Nullable String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "scheme");
        Intrinsics.checkNotNullParameter(r3, "username");
        Intrinsics.checkNotNullParameter(r4, "password");
        Intrinsics.checkNotNullParameter(r5, "host");
        Intrinsics.checkNotNullParameter(r7, "pathSegments");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        this.scheme = r2;
        this.username = r3;
        this.password = r4;
        this.host = r5;
        this.port = r6;
        this.pathSegments = r7;
        this.queryNamesAndValues = r8;
        this.fragment = r9;
        this.url = r10;
        this.isHttps = Intrinsics.c(r2, "https");
    }

    public static final /* synthetic */ char[] access$getHEX_DIGITS$cp() {
        return HEX_DIGITS;
    }

    @JvmStatic
    public static final int defaultPort(@NotNull String r1) {
        return Companion.defaultPort(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final HttpUrl get(@NotNull String r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @Nullable
    public static final HttpUrl get(@NotNull URI r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @Nullable
    public static final HttpUrl get(@NotNull URL r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @Nullable
    public static final HttpUrl parse(@NotNull String r1) {
        return Companion.parse(r1);
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_encodedFragment, reason: not valid java name */
    public final String m892deprecated_encodedFragment() {
        return encodedFragment();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_encodedPassword, reason: not valid java name */
    public final String m893deprecated_encodedPassword() {
        return encodedPassword();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_encodedPath, reason: not valid java name */
    public final String m894deprecated_encodedPath() {
        return encodedPath();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_encodedPathSegments, reason: not valid java name */
    public final List<String> m895deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_encodedQuery, reason: not valid java name */
    public final String m896deprecated_encodedQuery() {
        return encodedQuery();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_encodedUsername, reason: not valid java name */
    public final String m897deprecated_encodedUsername() {
        return encodedUsername();
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_fragment, reason: not valid java name */
    public final String m898deprecated_fragment() {
        return this.fragment;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_host, reason: not valid java name */
    public final String m899deprecated_host() {
        return this.host;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_password, reason: not valid java name */
    public final String m900deprecated_password() {
        return this.password;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_pathSegments, reason: not valid java name */
    public final List<String> m901deprecated_pathSegments() {
        return this.pathSegments;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_pathSize, reason: not valid java name */
    public final int m902deprecated_pathSize() {
        return pathSize();
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_port, reason: not valid java name */
    public final int m903deprecated_port() {
        return this.port;
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_query, reason: not valid java name */
    public final String m904deprecated_query() {
        return query();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_queryParameterNames, reason: not valid java name */
    public final Set<String> m905deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_querySize, reason: not valid java name */
    public final int m906deprecated_querySize() {
        return querySize();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m907deprecated_scheme() {
        return this.scheme;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_uri, reason: not valid java name */
    public final URI m908deprecated_uri() {
        return uri();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final URL m909deprecated_url() {
        return url();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_username, reason: not valid java name */
    public final String m910deprecated_username() {
        return this.username;
    }

    @JvmName
    @Nullable
    public final String encodedFragment() {
        if (this.fragment != null) goto L6;
        return null;
    L6:
        int r0 = h.g0(this.url, '#', 0, false, 6, null) + 1;
        String r1 = this.url.substring(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).substring(startIndex)");
        return r1;
    }

    @JvmName
    @NotNull
    public final String encodedPassword() {
        if (this.password.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return "";
    L9:
        int r1 = h.g0(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1;
        int r2 = h.g0(this.url, '@', 0, false, 6, null);
        String r3 = this.url.substring(r1, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        return r3;
    L5:
        r0 = false;
        goto L6
    }

    @JvmName
    @NotNull
    public final String encodedPath() {
        int r0 = h.g0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String r1 = this.url;
        int r2 = Util.delimiterOffset(r1, "?#", r0, r1.length());
        String r3 = this.url.substring(r0, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        return r3;
    }

    @JvmName
    @NotNull
    public final List<String> encodedPathSegments() {
        int r0 = h.g0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String r1 = this.url;
        int r2 = Util.delimiterOffset(r1, "?#", r0, r1.length());
        ArrayList r3 = new ArrayList();
    L3:
        if (r0 >= r2) goto L5;
        int r4 = r0 + 1;
        int r5 = Util.delimiterOffset(this.url, '/', r4, r2);
        String r6 = this.url.substring(r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.add(r6);
        r0 = r5;
        goto L3
    L5:
        return r3;
    }

    @JvmName
    @Nullable
    public final String encodedQuery() {
        if (this.queryNamesAndValues != null) goto L6;
        return null;
    L6:
        int r0 = h.g0(this.url, '?', 0, false, 6, null) + 1;
        String r1 = this.url;
        int r2 = Util.delimiterOffset(r1, '#', r0, r1.length());
        String r3 = this.url.substring(r0, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        return r3;
    }

    @JvmName
    @NotNull
    public final String encodedUsername() {
        if (this.username.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return "";
    L9:
        int r1 = this.scheme.length() + 3;
        String r2 = this.url;
        int r3 = Util.delimiterOffset(r2, ":@", r1, r2.length());
        String r4 = this.url.substring(r1, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        return r4;
    L5:
        r0 = false;
        goto L6
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof HttpUrl) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((HttpUrl) r2).url, this.url) == false) goto L7;
        return true;
    }

    @JvmName
    @Nullable
    public final String fragment() {
        return this.fragment;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @JvmName
    @NotNull
    public final String host() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder r0 = new Builder();
        r0.setScheme$okhttp(this.scheme);
        r0.setEncodedUsername$okhttp(encodedUsername());
        r0.setEncodedPassword$okhttp(encodedPassword());
        r0.setHost$okhttp(this.host);
        if (this.port == Companion.defaultPort(this.scheme)) goto L5;
        int r1 = this.port;
    L6:
        r0.setPort$okhttp(r1);
        r0.getEncodedPathSegments$okhttp().clear();
        r0.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        r0.encodedQuery(encodedQuery());
        r0.setEncodedFragment$okhttp(encodedFragment());
        return r0;
    L5:
        r1 = -1;
        goto L6
    }

    @Nullable
    public final Builder newBuilder(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "link");
        return new Builder().parse$okhttp(this, r2);
    L5:
        return null;
    }

    @JvmName
    @NotNull
    public final String password() {
        return this.password;
    }

    @JvmName
    @NotNull
    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    @JvmName
    public final int pathSize() {
        return this.pathSegments.size();
    }

    @JvmName
    public final int port() {
        return this.port;
    }

    @JvmName
    @Nullable
    public final String query() {
        if (this.queryNamesAndValues != null) goto L6;
        return null;
    L6:
        StringBuilder r0 = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, r0);
        return r0.toString();
    }

    @Nullable
    public final String queryParameter(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "name");
        List<String> r0 = this.queryNamesAndValues;
        if (r0 != null) goto L5;
        return null;
    L5:
        g r1 = l.n(l.o(0, r0.size()), 2);
        int r2 = r1.d();
        int r3 = r1.e();
        int r4 = r1.f();
        if (r4 <= 0) goto L8;
        if (r2 > r3) goto L8;
    L10:
        int r5 = r2 + r4;
        if (Intrinsics.c(r7, this.queryNamesAndValues.get(r2)) == true) goto L13;
        if (r2 == r3) goto L17;
        r2 = r5;
    L17:
        return null;
    L13:
        return this.queryNamesAndValues.get(r2 + 1);
    L8:
        if (r4 >= 0) goto L17;
        if (r3 > r2) goto L17;
        goto L17
    }

    @NotNull
    public final String queryParameterName(int r2) {
        List<String> r0 = this.queryNamesAndValues;
        if (r0 == null) goto L7;
        String r3 = r0.get(r2 * 2);
        Intrinsics.e(r3);
        return r3;
    L7:
        throw new IndexOutOfBoundsException();
    }

    @JvmName
    @NotNull
    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) goto L5;
        LinkedHashSet r0 = new LinkedHashSet();
        g r1 = l.n(l.o(0, this.queryNamesAndValues.size()), 2);
        int r2 = r1.d();
        int r3 = r1.e();
        int r4 = r1.f();
        if (r4 <= 0) goto L9;
        if (r2 > r3) goto L9;
    L11:
        int r5 = r2 + r4;
        String r6 = this.queryNamesAndValues.get(r2);
        Intrinsics.e(r6);
        r0.add(r6);
        if (r2 == r3) goto L15;
        r2 = r5;
    L15:
        Set<String> r7 = Collections.unmodifiableSet(r0);
        Intrinsics.checkNotNullExpressionValue(r7, "unmodifiableSet(result)");
        return r7;
    L9:
        if (r4 >= 0) goto L15;
        if (r3 > r2) goto L15;
    L5:
        return s0.d();
    }

    @Nullable
    public final String queryParameterValue(int r2) {
        List<String> r0 = this.queryNamesAndValues;
        if (r0 == null) goto L7;
        return r0.get((r2 * 2) + 1);
    L7:
        throw new IndexOutOfBoundsException();
    }

    @NotNull
    public final List<String> queryParameterValues(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "name");
        if (this.queryNamesAndValues == null) goto L5;
        ArrayList r0 = new ArrayList();
        g r1 = l.n(l.o(0, this.queryNamesAndValues.size()), 2);
        int r2 = r1.d();
        int r3 = r1.e();
        int r4 = r1.f();
        if (r4 <= 0) goto L9;
        if (r2 > r3) goto L9;
    L11:
        int r5 = r2 + r4;
        if (Intrinsics.c(r8, this.queryNamesAndValues.get(r2)) == false) goto L14;
        r0.add(this.queryNamesAndValues.get(r2 + 1));
    L14:
        if (r2 == r3) goto L17;
        r2 = r5;
    L17:
        List<String> r9 = Collections.unmodifiableList(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "unmodifiableList(result)");
        return r9;
    L9:
        if (r4 >= 0) goto L17;
        if (r3 > r2) goto L17;
    L5:
        return r.m();
    }

    @JvmName
    public final int querySize() {
        List<String> r0 = this.queryNamesAndValues;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size() / 2;
    }

    @NotNull
    public final String redact() {
        Builder r0 = newBuilder("/...");
        Intrinsics.e(r0);
        return r0.username("").password("").build().toString();
    }

    @Nullable
    public final HttpUrl resolve(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "link");
        Builder r3 = newBuilder(r2);
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.build();
    }

    @JvmName
    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.url;
    }

    @Nullable
    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host) == false) goto L6;
        return null;
    L6:
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    @JvmName
    @NotNull
    public final URI uri() {
        String r0 = newBuilder().reencodeForUri$okhttp().toString();
        return new URI(r0);
    L5:
        e = move-exception;
        URI r1 = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(r0, ""));     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r1, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
        return r1;
    L10:
        throw new RuntimeException(e);
    }

    @JvmName
    @NotNull
    public final URL url() {
        return new URL(this.url);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @JvmName
    @NotNull
    public final String username() {
        return this.username;
    }
}
