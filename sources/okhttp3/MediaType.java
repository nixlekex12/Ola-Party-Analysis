package okhttp3;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.internal.c;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MediaType {

    @NotNull
    public static final Companion Companion = null;
    private static final Pattern PARAMETER = null;
    private static final Pattern TYPE_SUBTYPE = null;

    @NotNull
    private final String mediaType;

    @NotNull
    private final String[] parameterNamesAndValues;

    @NotNull
    private final String subtype;

    @NotNull
    private final String type;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final MediaType m917deprecated_get(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaType");
            return get(r2);
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
        public final MediaType m918deprecated_parse(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mediaType");
            return parse(r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final MediaType get(@NotNull String r14) {
            Intrinsics.checkNotNullParameter(r14, "<this>");
            Matcher r0 = MediaType.access$getTYPE_SUBTYPE$cp().matcher(r14);
            if (r0.lookingAt() == false) goto L32;
            String r3 = r0.group(1);
            Intrinsics.checkNotNullExpressionValue(r3, "typeSubtype.group(1)");
            Locale r4 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r4, "US");
            String r8 = r3.toLowerCase(r4);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase(locale)");
            String r7 = r0.group(2);
            Intrinsics.checkNotNullExpressionValue(r7, "typeSubtype.group(2)");
            Intrinsics.checkNotNullExpressionValue(r4, "US");
            String r9 = r7.toLowerCase(r4);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
            ArrayList r5 = new ArrayList();
            Matcher r6 = MediaType.access$getPARAMETER$cp().matcher(r14);
            int r1 = r0.end();
        L6:
            if (r1 >= r14.length()) goto L25;
            r6.region(r1, r14.length());
            if (r6.lookingAt() == false) goto L23;
            String r2 = r6.group(1);
            if (r2 == null) goto L11;
            String r10 = r6.group(2);
            if (r10 != null) goto L16;
            r10 = r6.group(3);
        L22:
            r5.add(r2);
            r5.add(r10);
            goto L11
        L16:
            if (h.P(r10, "'", false, 2, null) == false) goto L22;
            if (h.y(r10, "'", false, 2, null) == false) goto L22;
            if (r10.length() <= 2) goto L22;
            r10 = r10.substring(1, r10.length() - 1);
            Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String…ing(startIndex, endIndex)");
        L11:
            r1 = r6.end();
            goto L6
        L23:
            StringBuilder r11 = new StringBuilder();
            r11.append("Parameter is not formatted correctly: \"");
            String r12 = r14.substring(r1);
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).substring(startIndex)");
            r11.append(r12);
            r11.append("\" for: \"");
            r11.append(r14);
            r11.append('\"');
            throw new IllegalArgumentException(r11.toString().toString());
        L25:
            Object[] r13 = r5.toArray(new String[0]);
            if (r13 == null) goto L30;
            return new MediaType(r14, r8, r9, (String[]) r13, null);
        L30:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L32:
            throw new IllegalArgumentException(("No subtype found for: \"" + r14 + '\"').toString());
        }

        @JvmStatic
        @JvmName
        @Nullable
        public final MediaType parse(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return get(r2);
        L5:
            return null;
        }
    }

    static {
        Companion = new Companion(null);
        TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    private MediaType(String r1, String r2, String r3, String[] r4) {
        this.mediaType = r1;
        this.type = r2;
        this.subtype = r3;
        this.parameterNamesAndValues = r4;
    }

    public /* synthetic */ MediaType(String r1, String r2, String r3, String[] r4, DefaultConstructorMarker r5) {
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ Pattern access$getPARAMETER$cp() {
        return PARAMETER;
    }

    public static final /* synthetic */ Pattern access$getTYPE_SUBTYPE$cp() {
        return TYPE_SUBTYPE;
    }

    public static /* synthetic */ Charset charset$default(MediaType r0, Charset r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.charset(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final MediaType get(@NotNull String r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @Nullable
    public static final MediaType parse(@NotNull String r1) {
        return Companion.parse(r1);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_subtype, reason: not valid java name */
    public final String m915deprecated_subtype() {
        return this.subtype;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final String m916deprecated_type() {
        return this.type;
    }

    @JvmOverloads
    @Nullable
    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }

    @JvmOverloads
    @Nullable
    public final Charset charset(@Nullable Charset r2) {
        String r0 = parameter("charset");
        if (r0 != null) goto L8;
        return r2;
    L8:
        return Charset.forName(r0);
    L10:
        return r2;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof MediaType) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((MediaType) r2).mediaType, this.mediaType) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    @Nullable
    public final String parameter(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "name");
        int r1 = 0;
        int r0 = c.c(0, this.parameterNamesAndValues.length - 1, 2);
        if (r0 < 0) goto L11;
    L4:
        int r2 = r1 + 2;
        if (h.z(this.parameterNamesAndValues[r1], r6, true) == true) goto L7;
        if (r1 == r0) goto L15;
        r1 = r2;
        goto L4
    L15:
        return null;
    L7:
        return this.parameterNamesAndValues[r1 + 1];
    L11:
        return null;
    }

    @JvmName
    @NotNull
    public final String subtype() {
        return this.subtype;
    }

    @NotNull
    public String toString() {
        return this.mediaType;
    }

    @JvmName
    @NotNull
    public final String type() {
        return this.type;
    }
}
