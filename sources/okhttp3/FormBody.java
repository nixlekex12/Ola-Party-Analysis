package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class FormBody extends RequestBody {

    @NotNull
    private static final MediaType CONTENT_TYPE = null;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final List<String> encodedNames;

    @NotNull
    private final List<String> encodedValues;

    @Metadata
    public static final class Builder {

        @Nullable
        private final Charset charset;

        @NotNull
        private final List<String> names;

        @NotNull
        private final List<String> values;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public Builder(@Nullable Charset r1) {
            this.charset = r1;
            this.names = new ArrayList();
            this.values = new ArrayList();
        }

        public /* synthetic */ Builder(Charset r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        @NotNull
        public final Builder add(@NotNull String r17, @NotNull String r18) {
            Intrinsics.checkNotNullParameter(r17, "name");
            Intrinsics.checkNotNullParameter(r18, "value");
            List<String> r1 = this.names;
            HttpUrl.Companion r15 = HttpUrl.Companion;
            r1.add(HttpUrl.Companion.canonicalize$okhttp$default(r15, r17, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.charset, 91, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(r15, r18, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.charset, 91, null));
            return this;
        }

        @NotNull
        public final Builder addEncoded(@NotNull String r17, @NotNull String r18) {
            Intrinsics.checkNotNullParameter(r17, "name");
            Intrinsics.checkNotNullParameter(r18, "value");
            List<String> r1 = this.names;
            HttpUrl.Companion r15 = HttpUrl.Companion;
            r1.add(HttpUrl.Companion.canonicalize$okhttp$default(r15, r17, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.charset, 83, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(r15, r18, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.charset, 83, null));
            return this;
        }

        @NotNull
        public final FormBody build() {
            return new FormBody(this.names, this.values);
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
        CONTENT_TYPE = MediaType.Companion.get("application/x-www-form-urlencoded");
    }

    public FormBody(@NotNull List<String> r2, @NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "encodedNames");
        Intrinsics.checkNotNullParameter(r3, "encodedValues");
        this.encodedNames = Util.toImmutableList(r2);
        this.encodedValues = Util.toImmutableList(r3);
    }

    private final long writeOrCountBytes(BufferedSink r5, boolean r6) {
        if (r6 == false) goto L4;
        Buffer r7 = new Buffer();
    L5:
        int r0 = 0;
        int r1 = this.encodedNames.size();
    L6:
        if (r0 >= r1) goto L11;
        int r2 = r0 + 1;
        if (r0 <= 0) goto L10;
        r7.writeByte(38);
    L10:
        r7.writeUtf8(this.encodedNames.get(r0));
        r7.writeByte(61);
        r7.writeUtf8(this.encodedValues.get(r0));
        r0 = r2;
        goto L6
    L11:
        if (r6 == false) goto L13;
        long r3 = r7.size();
        r7.clear();
        return r3;
    L13:
        return 0;
    L4:
        Intrinsics.e(r5);
        r7 = r5.getBuffer();
        goto L5
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m881deprecated_size() {
        return size();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return writeOrCountBytes(null, true);
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public MediaType contentType() {
        return CONTENT_TYPE;
    }

    @NotNull
    public final String encodedName(int r2) {
        return this.encodedNames.get(r2);
    }

    @NotNull
    public final String encodedValue(int r2) {
        return this.encodedValues.get(r2);
    }

    @NotNull
    public final String name(int r8) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedName(r8), 0, 0, true, 3, null);
    }

    @JvmName
    public final int size() {
        return this.encodedNames.size();
    }

    @NotNull
    public final String value(int r8) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedValue(r8), 0, 0, true, 3, null);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull BufferedSink r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "sink");
        writeOrCountBytes(r2, false);
    }
}
