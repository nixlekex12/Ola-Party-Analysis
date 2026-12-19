package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class CacheControl {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final CacheControl FORCE_CACHE = null;

    @JvmField
    @NotNull
    public static final CacheControl FORCE_NETWORK = null;

    @Nullable
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    @Metadata
    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds;
        private int maxStaleSeconds;
        private int minFreshSeconds;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        public Builder() {
            this.maxAgeSeconds = -1;
            this.maxStaleSeconds = -1;
            this.minFreshSeconds = -1;
        }

        private final int clampToInt(long r4) {
            if (r4 <= 2147483647L) goto L6;
            return Integer.MAX_VALUE;
        L6:
            return (int) r4;
        }

        @NotNull
        public final CacheControl build() {
            int r5 = -1;
            boolean r6 = false;
            boolean r7 = false;
            boolean r8 = false;
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, r5, r6, r7, r8, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        @NotNull
        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        @NotNull
        public final Builder maxAge(int r3, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "timeUnit");
            if (r3 < 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this.maxAgeSeconds = clampToInt(r4.toSeconds(r3));
            return this;
        L10:
            throw new IllegalArgumentException(Intrinsics.o("maxAge < 0: ", Integer.valueOf(r3)).toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final Builder maxStale(int r3, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "timeUnit");
            if (r3 < 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this.maxStaleSeconds = clampToInt(r4.toSeconds(r3));
            return this;
        L10:
            throw new IllegalArgumentException(Intrinsics.o("maxStale < 0: ", Integer.valueOf(r3)).toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final Builder minFresh(int r3, @NotNull TimeUnit r4) {
            Intrinsics.checkNotNullParameter(r4, "timeUnit");
            if (r3 < 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this.minFreshSeconds = clampToInt(r4.toSeconds(r3));
            return this;
        L10:
            throw new IllegalArgumentException(Intrinsics.o("minFresh < 0: ", Integer.valueOf(r3)).toString());
        L5:
            r0 = false;
            goto L6
        }

        @NotNull
        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        @NotNull
        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        @NotNull
        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        @NotNull
        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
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

        private final int indexOfElement(String r7, String r8, int r9) {
            int r0 = r7.length();
        L3:
            if (r9 >= r0) goto L9;
            int r1 = r9 + 1;
            if (h.T(r8, r7.charAt(r9), false, 2, null) == true) goto L6;
            r9 = r1;
            goto L3
        L6:
            return r9;
        L9:
            return r7.length();
        }

        static /* synthetic */ int indexOfElement$default(Companion r0, String r1, String r2, int r3, int r4, Object r5) {
            if ((r4 & 2) == 0) goto L6;
            r3 = 0;
        L6:
            return r0.indexOfElement(r1, r2, r3);
        }

        @JvmStatic
        @NotNull
        public final CacheControl parse(@NotNull Headers r31) {
            Headers r1 = r31;
            Intrinsics.checkNotNullParameter(r1, "headers");
            int r2 = r31.size();
            boolean r6 = true;
            int r7 = 0;
            boolean r8 = true;
            String r9 = null;
            boolean r10 = false;
            boolean r11 = false;
            int r12 = -1;
            int r13 = -1;
            boolean r14 = false;
            boolean r15 = false;
            boolean r16 = false;
            int r17 = -1;
            int r18 = -1;
            boolean r19 = false;
            boolean r20 = false;
            boolean r21 = false;
        L3:
            if (r7 >= r2) goto L67;
            int r22 = r7 + 1;
            String r3 = r1.name(r7);
            String r23 = r1.value(r7);
            if (h.z(r3, "Cache-Control", r6) == false) goto L10;
            if (r9 != null) goto L11;
            r9 = r23;
        L12:
            int r4 = 0;
        L14:
            if (r4 >= r23.length()) goto L66;
            int r5 = indexOfElement(r23, "=,;", r4);
            String r24 = r23.substring(r4, r5);
            Intrinsics.checkNotNullExpressionValue(r24, "this as java.lang.String…ing(startIndex, endIndex)");
            String r25 = h.f1(r24).toString();
            if (r5 != r23.length()) goto L18;
        L28:
            r4 = r5 + 1;
            String r26 = null;
        L29:
            r6 = true;
            if (h.z("no-cache", r25, true) == true) goto L31;
            if (h.z("no-store", r25, true) == true) goto L34;
            if (h.z("max-age", r25, true) == true) goto L37;
            if (h.z("s-maxage", r25, true) == true) goto L41;
            if (h.z("private", r25, true) == false) goto L46;
            r14 = true;
            goto L14
        L46:
            if (h.z("public", r25, true) == false) goto L49;
            r15 = true;
            goto L14
        L49:
            if (h.z("must-revalidate", r25, true) == false) goto L52;
            r16 = true;
            goto L14
        L52:
            if (h.z("max-stale", r25, true) == true) goto L53;
            if (h.z("min-fresh", r25, true) == true) goto L56;
            if (h.z("only-if-cached", r25, true) == false) goto L61;
            r19 = true;
            goto L14
        L61:
            if (h.z("no-transform", r25, true) == false) goto L64;
            r20 = true;
            goto L14
        L64:
            if (h.z("immutable", r25, true) == false) goto L14;
            r21 = true;
            goto L14
        L56:
            r18 = Util.toNonNegativeInt(r26, -1);
            goto L14
        L53:
            r17 = Util.toNonNegativeInt(r26, Integer.MAX_VALUE);
            goto L14
        L41:
            r13 = Util.toNonNegativeInt(r26, -1);
            goto L14
        L37:
            r12 = Util.toNonNegativeInt(r26, -1);
            goto L14
        L34:
            r11 = true;
            goto L14
        L31:
            r10 = true;
            goto L14
        L18:
            if (r23.charAt(r5) == ',') goto L28;
            if (r23.charAt(r5) == ';') goto L28;
            int r27 = Util.indexOfNonWhitespace(r23, r5 + 1);
            if (r27 < r23.length()) goto L25;
        L27:
            r4 = indexOfElement(r23, ",;", r27);
            String r28 = r23.substring(r27, r4);
            Intrinsics.checkNotNullExpressionValue(r28, "this as java.lang.String…ing(startIndex, endIndex)");
            r26 = h.f1(r28).toString();
            goto L29
        L25:
            if (r23.charAt(r27) != '\"') goto L27;
            int r29 = r27 + 1;
            int r30 = h.g0(r23, '\"', r29, false, 4, null);
            r26 = r23.substring(r29, r30);
            Intrinsics.checkNotNullExpressionValue(r26, "this as java.lang.String…ing(startIndex, endIndex)");
            r4 = r30 + 1;
        L66:
            r1 = r31;
            r7 = r22;
        L11:
            r8 = false;
            goto L12
        L10:
            if (h.z(r3, "Pragma", r6) == false) goto L66;
        L67:
            if (r8 == true) goto L69;
            String r210 = null;
        L71:
            return new CacheControl(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r210, null);
        L69:
            r210 = r9;
            goto L71
        }
    }

    static {
        Companion = new Companion(null);
        FORCE_NETWORK = new Builder().noCache().build();
        FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
    }

    private CacheControl(boolean r1, boolean r2, int r3, int r4, boolean r5, boolean r6, boolean r7, int r8, int r9, boolean r10, boolean r11, boolean r12, String r13) {
        this.noCache = r1;
        this.noStore = r2;
        this.maxAgeSeconds = r3;
        this.sMaxAgeSeconds = r4;
        this.isPrivate = r5;
        this.isPublic = r6;
        this.mustRevalidate = r7;
        this.maxStaleSeconds = r8;
        this.minFreshSeconds = r9;
        this.onlyIfCached = r10;
        this.noTransform = r11;
        this.immutable = r12;
        this.headerValue = r13;
    }

    public /* synthetic */ CacheControl(boolean r1, boolean r2, int r3, int r4, boolean r5, boolean r6, boolean r7, int r8, int r9, boolean r10, boolean r11, boolean r12, String r13, DefaultConstructorMarker r14) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    @JvmStatic
    @NotNull
    public static final CacheControl parse(@NotNull Headers r1) {
        return Companion.parse(r1);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m853deprecated_immutable() {
        return this.immutable;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m854deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m855deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m856deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m857deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m858deprecated_noCache() {
        return this.noCache;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m859deprecated_noStore() {
        return this.noStore;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m860deprecated_noTransform() {
        return this.noTransform;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m861deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m862deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @JvmName
    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    @JvmName
    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @JvmName
    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @JvmName
    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @JvmName
    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    @JvmName
    public final boolean noCache() {
        return this.noCache;
    }

    @JvmName
    public final boolean noStore() {
        return this.noStore;
    }

    @JvmName
    public final boolean noTransform() {
        return this.noTransform;
    }

    @JvmName
    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    @JvmName
    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @NotNull
    public String toString() {
        String r0 = this.headerValue;
        if (r0 != null) goto L49;
        StringBuilder r1 = new StringBuilder();
        if (noCache() == false) goto L8;
        r1.append("no-cache, ");
    L8:
        if (noStore() == false) goto L11;
        r1.append("no-store, ");
    L11:
        if (maxAgeSeconds() == (-1)) goto L14;
        r1.append("max-age=");
        r1.append(maxAgeSeconds());
        r1.append(", ");
    L14:
        if (sMaxAgeSeconds() == (-1)) goto L17;
        r1.append("s-maxage=");
        r1.append(sMaxAgeSeconds());
        r1.append(", ");
    L17:
        if (isPrivate() == false) goto L20;
        r1.append("private, ");
    L20:
        if (isPublic() == false) goto L23;
        r1.append("public, ");
    L23:
        if (mustRevalidate() == false) goto L26;
        r1.append("must-revalidate, ");
    L26:
        if (maxStaleSeconds() == (-1)) goto L29;
        r1.append("max-stale=");
        r1.append(maxStaleSeconds());
        r1.append(", ");
    L29:
        if (minFreshSeconds() == (-1)) goto L32;
        r1.append("min-fresh=");
        r1.append(minFreshSeconds());
        r1.append(", ");
    L32:
        if (onlyIfCached() == false) goto L35;
        r1.append("only-if-cached, ");
    L35:
        if (noTransform() == false) goto L38;
        r1.append("no-transform, ");
    L38:
        if (immutable() == false) goto L41;
        r1.append("immutable, ");
    L41:
        if (r1.length() != 0) goto L43;
        boolean r2 = true;
    L44:
        if (r2 == false) goto L47;
        return "";
    L47:
        r1.delete(r1.length() - 2, r1.length());
        String r3 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = r3;
        return r3;
    L43:
        r2 = false;
        goto L44
    L49:
        return r0;
    }
}
