package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MultipartBody extends RequestBody {

    @JvmField
    @NotNull
    public static final MediaType ALTERNATIVE = null;

    @NotNull
    private static final byte[] COLONSPACE = null;

    @NotNull
    private static final byte[] CRLF = null;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final byte[] DASHDASH = null;

    @JvmField
    @NotNull
    public static final MediaType DIGEST = null;

    @JvmField
    @NotNull
    public static final MediaType FORM = null;

    @JvmField
    @NotNull
    public static final MediaType MIXED = null;

    @JvmField
    @NotNull
    public static final MediaType PARALLEL = null;

    @NotNull
    private final ByteString boundaryByteString;
    private long contentLength;

    @NotNull
    private final MediaType contentType;

    @NotNull
    private final List<Part> parts;

    @NotNull
    private final MediaType type;

    @Metadata
    public static final class Builder {

        @NotNull
        private final ByteString boundary;

        @NotNull
        private final List<Part> parts;

        @NotNull
        private MediaType type;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public Builder(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "boundary");
            this.boundary = ByteString.Companion.encodeUtf8(r2);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        public /* synthetic */ Builder(String r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(r1, "randomUUID().toString()");
        L5:
            this(r1);
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "value");
            addPart(Part.Companion.createFormData(r2, r3));
            return this;
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String r2, @Nullable String r3, @NotNull RequestBody r4) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r4, "body");
            addPart(Part.Companion.createFormData(r2, r3, r4));
            return this;
        }

        @NotNull
        public final Builder addPart(@Nullable Headers r2, @NotNull RequestBody r3) {
            Intrinsics.checkNotNullParameter(r3, "body");
            addPart(Part.Companion.create(r2, r3));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull Part r2) {
            Intrinsics.checkNotNullParameter(r2, "part");
            this.parts.add(r2);
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull RequestBody r2) {
            Intrinsics.checkNotNullParameter(r2, "body");
            addPart(Part.Companion.create(r2));
            return this;
        }

        @NotNull
        public final MultipartBody build() {
            if ((!this.parts.isEmpty()) == false) goto L7;
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        L7:
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        @NotNull
        public final Builder setType(@NotNull MediaType r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            if (Intrinsics.c(r3.type(), "multipart") == false) goto L7;
            this.type = r3;
            return this;
        L7:
            throw new IllegalArgumentException(Intrinsics.o("multipart != ", r3).toString());
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final void appendQuotedString$okhttp(@NotNull StringBuilder r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, "<this>");
            Intrinsics.checkNotNullParameter(r7, "key");
            r6.append('\"');
            int r1 = r7.length();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L15;
            int r3 = r2 + 1;
            char r4 = r7.charAt(r2);
            if (r4 != '\n') goto L9;
            String r5 = "%0A";
        L7:
            r6.append(r5);
        L14:
            r2 = r3;
            goto L3
        L9:
            if (r4 != '\r') goto L11;
            r5 = "%0D";
            goto L7
        L11:
            if (r4 != '\"') goto L13;
            r5 = "%22";
            goto L7
        L13:
            r6.append(r4);
            goto L14
        L15:
            r6.append('\"');
        }
    }

    @Metadata
    public static final class Part {

        @NotNull
        public static final Companion Companion = null;

        @NotNull
        private final RequestBody body;

        @Nullable
        private final Headers headers;

        @Metadata
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final Part create(@Nullable Headers r5, @NotNull RequestBody r6) {
                Intrinsics.checkNotNullParameter(r6, "body");
                DefaultConstructorMarker r0 = null;
                if (r5 != null) goto L5;
                String r1 = null;
            L6:
                boolean r2 = true;
                if (r1 != null) goto L9;
                boolean r3 = true;
            L10:
                if (r3 == false) goto L23;
                if (r5 != null) goto L13;
                String r4 = null;
            L14:
                if (r4 == null) goto L17;
                r2 = false;
            L17:
                if (r2 == false) goto L21;
                return new Part(r5, r6, r0);
            L21:
                throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
            L13:
                r4 = r5.get("Content-Length");
                goto L14
            L23:
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            L9:
                r3 = false;
                goto L10
            L5:
                r1 = r5.get("Content-Type");
                goto L6
            }

            @JvmStatic
            @NotNull
            public final Part create(@NotNull RequestBody r2) {
                Intrinsics.checkNotNullParameter(r2, "body");
                return create(null, r2);
            }

            @JvmStatic
            @NotNull
            public final Part createFormData(@NotNull String r4, @NotNull String r5) {
                Intrinsics.checkNotNullParameter(r4, "name");
                Intrinsics.checkNotNullParameter(r5, "value");
                return createFormData(r4, null, RequestBody.Companion.create$default(RequestBody.Companion, r5, null, 1, null));
            }

            @JvmStatic
            @NotNull
            public final Part createFormData(@NotNull String r3, @Nullable String r4, @NotNull RequestBody r5) {
                Intrinsics.checkNotNullParameter(r3, "name");
                Intrinsics.checkNotNullParameter(r5, "body");
                StringBuilder r0 = new StringBuilder();
                r0.append("form-data; name=");
                Companion r1 = MultipartBody.Companion;
                r1.appendQuotedString$okhttp(r0, r3);
                if (r4 == null) goto L5;
                r0.append("; filename=");
                r1.appendQuotedString$okhttp(r0, r4);
            L5:
                String r6 = r0.toString();
                Intrinsics.checkNotNullExpressionValue(r6, "StringBuilder().apply(builderAction).toString()");
                return create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", r6).build(), r5);
            }
        }

        static {
            Companion = new Companion(null);
        }

        private Part(Headers r1, RequestBody r2) {
            this.headers = r1;
            this.body = r2;
        }

        public /* synthetic */ Part(Headers r1, RequestBody r2, DefaultConstructorMarker r3) {
            this(r1, r2);
        }

        @JvmStatic
        @NotNull
        public static final Part create(@Nullable Headers r1, @NotNull RequestBody r2) {
            return Companion.create(r1, r2);
        }

        @JvmStatic
        @NotNull
        public static final Part create(@NotNull RequestBody r1) {
            return Companion.create(r1);
        }

        @JvmStatic
        @NotNull
        public static final Part createFormData(@NotNull String r1, @NotNull String r2) {
            return Companion.createFormData(r1, r2);
        }

        @JvmStatic
        @NotNull
        public static final Part createFormData(@NotNull String r1, @Nullable String r2, @NotNull RequestBody r3) {
            return Companion.createFormData(r1, r2, r3);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
        public final RequestBody m923deprecated_body() {
            return this.body;
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
        public final Headers m924deprecated_headers() {
            return this.headers;
        }

        @JvmName
        @NotNull
        public final RequestBody body() {
            return this.body;
        }

        @JvmName
        @Nullable
        public final Headers headers() {
            return this.headers;
        }
    }

    static {
        Companion = new Companion(null);
        MediaType.Companion r0 = MediaType.Companion;
        MIXED = r0.get("multipart/mixed");
        ALTERNATIVE = r0.get("multipart/alternative");
        DIGEST = r0.get("multipart/digest");
        PARALLEL = r0.get("multipart/parallel");
        FORM = r0.get("multipart/form-data");
        COLONSPACE = new byte[]{58, 32};
        CRLF = new byte[]{13, 10};
        DASHDASH = new byte[]{45, 45};
    }

    public MultipartBody(@NotNull ByteString r2, @NotNull MediaType r3, @NotNull List<Part> r4) {
        Intrinsics.checkNotNullParameter(r2, "boundaryByteString");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "parts");
        this.boundaryByteString = r2;
        this.type = r3;
        this.parts = r4;
        this.contentType = MediaType.Companion.get(r3 + "; boundary=" + boundary());
        this.contentLength = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long writeOrCountBytes(BufferedSink r14, boolean r15) throws IOException {
        if (r15 == false) goto L4;
        r14 = new Buffer();
        Buffer r0 = r14;
    L5:
        int r1 = this.parts.size();
        long r3 = 0;
        int r5 = 0;
    L6:
        if (r5 >= r1) goto L26;
        int r6 = r5 + 1;
        Part r7 = this.parts.get(r5);
        Headers r8 = r7.headers();
        RequestBody r9 = r7.body();
        Intrinsics.e(r14);
        r14.write(DASHDASH);
        r14.write(this.boundaryByteString);
        r14.write(CRLF);
        if (r8 == null) goto L12;
        int r10 = r8.size();
        int r11 = 0;
    L10:
        if (r11 >= r10) goto L12;
        int r12 = r11 + 1;
        r14.writeUtf8(r8.name(r11)).write(COLONSPACE).writeUtf8(r8.value(r11)).write(CRLF);
        r11 = r12;
    L12:
        MediaType r13 = r9.contentType();
        if (r13 == null) goto L15;
        r14.writeUtf8("Content-Type: ").writeUtf8(r13.toString()).write(CRLF);
    L15:
        long r16 = r9.contentLength();
        if (r16 == (-1)) goto L18;
        r14.writeUtf8("Content-Length: ").writeDecimalLong(r16).write(CRLF);
    L21:
        byte[] r17 = CRLF;
        r14.write(r17);
        if (r15 == false) goto L24;
        r3 = r3 + r16;
    L25:
        r14.write(r17);
        r5 = r6;
        goto L6
    L24:
        r9.writeTo(r14);
        goto L25
    L18:
        if (r15 == false) goto L21;
        Intrinsics.e(r0);
        r0.clear();
        return -1;
    L26:
        Intrinsics.e(r14);
        byte[] r2 = DASHDASH;
        r14.write(r2);
        r14.write(this.boundaryByteString);
        r14.write(r2);
        r14.write(CRLF);
        if (r15 == false) goto L35;
        Intrinsics.e(r0);
        long r4 = r3 + r0.size();
        r0.clear();
        return r4;
    L35:
        return r3;
    L4:
        r0 = 0;
        goto L5
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_boundary, reason: not valid java name */
    public final String m919deprecated_boundary() {
        return boundary();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_parts, reason: not valid java name */
    public final List<Part> m920deprecated_parts() {
        return this.parts;
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m921deprecated_size() {
        return size();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final MediaType m922deprecated_type() {
        return this.type;
    }

    @JvmName
    @NotNull
    public final String boundary() {
        return this.boundaryByteString.utf8();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long r0 = this.contentLength;
        if (r0 != (-1)) goto L6;
        long r1 = writeOrCountBytes(null, true);
        this.contentLength = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public MediaType contentType() {
        return this.contentType;
    }

    @NotNull
    public final Part part(int r2) {
        return this.parts.get(r2);
    }

    @JvmName
    @NotNull
    public final List<Part> parts() {
        return this.parts;
    }

    @JvmName
    public final int size() {
        return this.parts.size();
    }

    @JvmName
    @NotNull
    public final MediaType type() {
        return this.type;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "sink");
        writeOrCountBytes(r2, false);
    }
}
