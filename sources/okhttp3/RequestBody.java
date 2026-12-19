package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.b;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class RequestBody {

    @NotNull
    public static final Companion Companion = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ RequestBody create$default(Companion r0, File r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        public static /* synthetic */ RequestBody create$default(Companion r0, String r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        public static /* synthetic */ RequestBody create$default(Companion r0, MediaType r1, byte[] r2, int r3, int r4, int r5, Object r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = 0;
        L6:
            if ((r5 & 8) == 0) goto L9;
            r4 = r2.length;
        L9:
            return r0.create(r1, r2, r3, r4);
        }

        public static /* synthetic */ RequestBody create$default(Companion r0, ByteString r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        public static /* synthetic */ RequestBody create$default(Companion r0, byte[] r1, MediaType r2, int r3, int r4, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r4 = r1.length;
        L12:
            return r0.create(r1, r2, r3, r4);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final RequestBody create(@NotNull final File r2, @Nullable final MediaType r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return new RequestBody$Companion$asRequestBody$1(r3, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final RequestBody create(@NotNull String r4, @Nullable MediaType r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            Charset r0 = b.b;
            if (r5 == null) goto L8;
            Charset r1 = MediaType.charset$default(r5, null, 1, null);
            if (r1 != null) goto L7;
            r5 = MediaType.Companion.parse(r5 + "; charset=utf-8");
            goto L8
        L7:
            r0 = r1;
        L8:
            byte[] r6 = r4.getBytes(r0);
            Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).getBytes(charset)");
            return create(r6, r5, 0, r6.length);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final RequestBody create(@Nullable MediaType r2, @NotNull File r3) {
            Intrinsics.checkNotNullParameter(r3, "file");
            return create(r3, r2);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final RequestBody create(@Nullable MediaType r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final RequestBody create(@Nullable MediaType r2, @NotNull ByteString r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2);
        }

        @JvmStatic
        @NotNull
        @Deprecated
        @JvmOverloads
        public final RequestBody create(@Nullable MediaType r9, @NotNull byte[] r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
            return create$default(this, r9, r10, 0, 0, 12, null);
        }

        @JvmStatic
        @NotNull
        @Deprecated
        @JvmOverloads
        public final RequestBody create(@Nullable MediaType r9, @NotNull byte[] r10, int r11) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
            return create$default(this, r9, r10, r11, 0, 8, null);
        }

        @JvmStatic
        @NotNull
        @Deprecated
        @JvmOverloads
        public final RequestBody create(@Nullable MediaType r2, @NotNull byte[] r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2, r4, r5);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final RequestBody create(@NotNull final ByteString r2, @Nullable final MediaType r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return new RequestBody$Companion$toRequestBody$1(r3, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final RequestBody create(@NotNull byte[] r9) {
            Intrinsics.checkNotNullParameter(r9, "<this>");
            return create$default(this, r9, null, 0, 0, 7, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final RequestBody create(@NotNull byte[] r9, @Nullable MediaType r10) {
            Intrinsics.checkNotNullParameter(r9, "<this>");
            return create$default(this, r9, r10, 0, 0, 6, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final RequestBody create(@NotNull byte[] r9, @Nullable MediaType r10, int r11) {
            Intrinsics.checkNotNullParameter(r9, "<this>");
            return create$default(this, r9, r10, r11, 0, 4, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final RequestBody create(@NotNull final byte[] r8, @Nullable final MediaType r9, final int r10, final int r11) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            Util.checkOffsetAndCount(r8.length, r10, r11);
            return new RequestBody$Companion$toRequestBody$2(r9, r11, r8, r10);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RequestBody() {
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull File r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull String r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r1, @NotNull File r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r1, @NotNull String r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r1, @NotNull ByteString r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r1, @NotNull byte[] r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r1, @NotNull byte[] r2, int r3) {
        return Companion.create(r1, r2, r3);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r1, @NotNull byte[] r2, int r3, int r4) {
        return Companion.create(r1, r2, r3, r4);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull ByteString r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r1) {
        return Companion.create(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r1, @Nullable MediaType r2, int r3) {
        return Companion.create(r1, r2, r3);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r1, @Nullable MediaType r2, int r3, int r4) {
        return Companion.create(r1, r2, r3, r4);
    }

    public long contentLength() throws IOException {
        return -1;
    }

    @Nullable
    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(@NotNull BufferedSink r1) throws IOException;
}
