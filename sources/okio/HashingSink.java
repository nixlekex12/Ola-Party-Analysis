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
public final class HashingSink extends ForwardingSink {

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
        public final HashingSink hmacSha1(@NotNull Sink r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSink(r3, r4, "HmacSHA1");
        }

        @JvmStatic
        @NotNull
        public final HashingSink hmacSha256(@NotNull Sink r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSink(r3, r4, "HmacSHA256");
        }

        @JvmStatic
        @NotNull
        public final HashingSink hmacSha512(@NotNull Sink r3, @NotNull ByteString r4) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            Intrinsics.checkNotNullParameter(r4, "key");
            return new HashingSink(r3, r4, "HmacSHA512");
        }

        @JvmStatic
        @NotNull
        public final HashingSink md5(@NotNull Sink r3) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            return new HashingSink(r3, "MD5");
        }

        @JvmStatic
        @NotNull
        public final HashingSink sha1(@NotNull Sink r3) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            return new HashingSink(r3, "SHA-1");
        }

        @JvmStatic
        @NotNull
        public final HashingSink sha256(@NotNull Sink r3) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            return new HashingSink(r3, "SHA-256");
        }

        @JvmStatic
        @NotNull
        public final HashingSink sha512(@NotNull Sink r3) {
            Intrinsics.checkNotNullParameter(r3, "sink");
            return new HashingSink(r3, "SHA-512");
        }
    }

    static {
        Companion = new Companion(null);
    }

    public HashingSink(@NotNull Sink r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "algorithm");
        MessageDigest r4 = MessageDigest.getInstance(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getInstance(algorithm)");
        this(r2, r4);
    }

    public HashingSink(@NotNull Sink r2, @NotNull MessageDigest r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "digest");
        super(r2);
        this.messageDigest = r3;
        this.mac = null;
    }

    public HashingSink(@NotNull Sink r2, @NotNull Mac r3) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        Intrinsics.checkNotNullParameter(r3, "mac");
        super(r2);
        this.mac = r3;
        this.messageDigest = null;
    }

    public HashingSink(@NotNull Sink r3, @NotNull ByteString r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "sink");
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
    public static final HashingSink hmacSha1(@NotNull Sink r1, @NotNull ByteString r2) {
        return Companion.hmacSha1(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink hmacSha256(@NotNull Sink r1, @NotNull ByteString r2) {
        return Companion.hmacSha256(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink hmacSha512(@NotNull Sink r1, @NotNull ByteString r2) {
        return Companion.hmacSha512(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink md5(@NotNull Sink r1) {
        return Companion.md5(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink sha1(@NotNull Sink r1) {
        return Companion.sha1(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink sha256(@NotNull Sink r1) {
        return Companion.sha256(r1);
    }

    @JvmStatic
    @NotNull
    public static final HashingSink sha512(@NotNull Sink r1) {
        return Companion.sha512(r1);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m996deprecated_hash() {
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

    @Override // okio.ForwardingSink, okio.Sink
    public void write(@NotNull Buffer r8, long r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "source");
        _UtilKt.checkOffsetAndCount(r8.size(), 0, r9);
        Segment r0 = r8.head;
        Intrinsics.e(r0);
        long r1 = 0;
    L4:
        if (r1 >= r9) goto L10;
        int r4 = (int) Math.min(r9 - r1, r0.limit - r0.pos);
        MessageDigest r3 = this.messageDigest;
        if (r3 == null) goto L8;
        r3.update(r0.data, r0.pos, r4);
    L9:
        r1 = r1 + ((long) r4);
        r0 = r0.next;
        Intrinsics.e(r0);
        goto L4
    L8:
        Mac r5 = this.mac;
        Intrinsics.e(r5);
        r5.update(r0.data, r0.pos, r4);
        goto L9
    L10:
        super.write(r8, r9);
    }
}
