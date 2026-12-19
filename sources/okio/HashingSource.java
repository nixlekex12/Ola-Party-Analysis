package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HashingSource extends ForwardingSource {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private final Mac mac;

    @Nullable
    private final MessageDigest messageDigest;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HashingSource hmacSha1(@NotNull Source r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "source");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSource(r3, r4, "HmacSHA1");
        }

        @JvmStatic
        @NotNull
        public final HashingSource hmacSha256(@NotNull Source r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "source");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSource(r3, r4, "HmacSHA256");
        }

        @JvmStatic
        @NotNull
        public final HashingSource hmacSha512(@NotNull Source r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "source");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSource(r3, r4, "HmacSHA512");
        }

        @JvmStatic
        @NotNull
        public final HashingSource md5(@NotNull Source r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new HashingSource(r3, "MD5");
        }

        @JvmStatic
        @NotNull
        public final HashingSource sha1(@NotNull Source r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new HashingSource(r3, "SHA-1");
        }

        @JvmStatic
        @NotNull
        public final HashingSource sha256(@NotNull Source r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new HashingSource(r3, "SHA-256");
        }

        @JvmStatic
        @NotNull
        public final HashingSource sha512(@NotNull Source r3) {
            Intrinsics.checkNotNullParameter(r3, "source");
            return new HashingSource(r3, "SHA-512");
        }
    }

    static {
        Companion = new Companion(null);
    }

    public HashingSource(@NotNull Source r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "algorithm");
        MessageDigest r4 = MessageDigest.getInstance(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getInstance(algorithm)");
        this(r2, r4);
    }

    public HashingSource(@NotNull Source r2, @NotNull MessageDigest r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "digest");
        super(r2);
        this.messageDigest = r3;
        this.mac = null;
    }

    public HashingSource(@NotNull Source r2, @NotNull Mac r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "mac");
        super(r2);
        this.mac = r3;
        this.messageDigest = null;
    }

    public HashingSource(@NotNull Source r3, @NotNull ByteString r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "source");
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "algorithm");
        Mac r0 = Mac.getInstance(r5);     // Catch: InvalidKeyException -> L6
        r0.init(new SecretKeySpec(r4.toByteArray(), r5));     // Catch: InvalidKeyException -> L6
        Unit r6 = Unit.a;     // Catch: InvalidKeyException -> L6
        Intrinsics.checkNotNullExpressionValue(r0, "try {\n      Mac.getInsta…rgumentException(e)\n    }");
        this(r3, r0);
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha1(@NotNull Source r1, @NotNull ByteString r2) {
        return Companion.hmacSha1(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha256(@NotNull Source r1, @NotNull ByteString r2) {
        return Companion.hmacSha256(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource hmacSha512(@NotNull Source r1, @NotNull ByteString r2) {
        return Companion.hmacSha512(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource md5(@NotNull Source r1) {
        return Companion.md5(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource sha1(@NotNull Source r1) {
        return Companion.sha1(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource sha256(@NotNull Source r1) {
        return Companion.sha256(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSource sha512(@NotNull Source r1) {
        return Companion.sha512(r1);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m997deprecated_hash() {
        return hash();
    }

    @JvmName
    @NotNull
    public final ByteString hash() {
        MessageDigest r0 = this.messageDigest;
        if (r0 == null) goto L5;
        byte[] r1 = r0.digest();
    L6:
        Intrinsics.checkNotNullExpressionValue(r1, "result");
        return new ByteString(r1);
    L5:
        Mac r2 = this.mac;
        Intrinsics.e(r2);
        r1 = r2.doFinal();
        goto L6
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(@NotNull Buffer r9, long r10) throws IOException {
        Intrinsics.checkNotNullParameter(r9, "sink");
        long r11 = super.read(r9, r10);
        if (r11 == (-1)) goto L15;
        long r0 = r9.size() - r11;
        long r2 = r9.size();
        Segment r4 = r9.head;
        Intrinsics.e(r4);
    L6:
        if (r2 <= r0) goto L9;
        r4 = r4.prev;
        Intrinsics.e(r4);
        r2 = r2 - ((long) (r4.limit - r4.pos));
    L9:
        if (r2 >= r9.size()) goto L15;
        int r1 = (int) ((((long) r4.pos) + r0) - r2);
        MessageDigest r3 = this.messageDigest;
        if (r3 == null) goto L13;
        r3.update(r4.data, r1, r4.limit - r1);
    L14:
        r2 = r2 + ((long) (r4.limit - r4.pos));
        r4 = r4.next;
        Intrinsics.e(r4);
        r0 = r2;
        goto L9
    L13:
        Mac r5 = this.mac;
        Intrinsics.e(r5);
        r5.update(r4.data, r1, r4.limit - r1);
    L15:
        return r11;
    }
}
