package okio;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._ByteStringKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class ByteString implements Serializable, Comparable<ByteString> {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final ByteString EMPTY = null;
    private static final long serialVersionUID = 1;

    @NotNull
    private final byte[] data;
    private transient int hashCode;

    @Nullable
    private transient String utf8;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ ByteString encodeString$default(Companion r0, String r1, Charset r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = kotlin.text.b.b;
        L6:
            return r0.encodeString(r1, r2);
        }

        public static /* synthetic */ ByteString of$default(Companion r0, byte[] r1, int r2, int r3, int r4, Object r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = 0;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r3 = _UtilKt.getDEFAULT__ByteString_size();
        L9:
            return r0.of(r1, r2, r3);
        }

        @Deprecated
        @JvmName
        @Nullable
        /* JADX INFO: renamed from: -deprecated_decodeBase64, reason: not valid java name */
        public final ByteString m982deprecated_decodeBase64(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "string");
            return decodeBase64(r2);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_decodeHex, reason: not valid java name */
        public final ByteString m983deprecated_decodeHex(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "string");
            return decodeHex(r2);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_encodeString, reason: not valid java name */
        public final ByteString m984deprecated_encodeString(@NotNull String r2, @NotNull Charset r3) {
            Intrinsics.checkNotNullParameter(r2, "string");
            Intrinsics.checkNotNullParameter(r3, "charset");
            return encodeString(r2, r3);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_encodeUtf8, reason: not valid java name */
        public final ByteString m985deprecated_encodeUtf8(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "string");
            return encodeUtf8(r2);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m986deprecated_of(@NotNull ByteBuffer r2) {
            Intrinsics.checkNotNullParameter(r2, "buffer");
            return of(r2);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final ByteString m987deprecated_of(@NotNull byte[] r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return of(r2, r3, r4);
        }

        @Deprecated
        @JvmName
        @NotNull
        /* JADX INFO: renamed from: -deprecated_read, reason: not valid java name */
        public final ByteString m988deprecated_read(@NotNull InputStream r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "inputstream");
            return read(r2, r3);
        }

        @JvmStatic
        @Nullable
        public final ByteString decodeBase64(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            byte[] r3 = _Base64Kt.decodeBase64ToArray(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return new ByteString(r3);
        }

        @JvmStatic
        @NotNull
        public final ByteString decodeHex(@NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "<this>");
            int r1 = 0;
            if ((r7.length() % 2) != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L13;
            int r2 = r7.length() / 2;
            byte[] r3 = new byte[r2];
        L8:
            if (r1 >= r2) goto L11;
            int r4 = r1 * 2;
            r3[r1] = (byte) ((_ByteStringKt.access$decodeHexDigit(r7.charAt(r4)) << 4) + _ByteStringKt.access$decodeHexDigit(r7.charAt(r4 + 1)));
            r1 = r1 + 1;
            goto L8
        L11:
            return new ByteString(r3);
        L13:
            throw new IllegalArgumentException(("Unexpected hex string: " + r7).toString());
        L5:
            r0 = false;
            goto L6
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ByteString encodeString(@NotNull String r2, @NotNull Charset r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            Intrinsics.checkNotNullParameter(r3, "charset");
            byte[] r4 = r2.getBytes(r3);
            Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).getBytes(charset)");
            return new ByteString(r4);
        }

        @JvmStatic
        @NotNull
        public final ByteString encodeUtf8(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "<this>");
            ByteString r0 = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(r3));
            r0.setUtf8$okio(r3);
            return r0;
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ByteString of(@NotNull ByteBuffer r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            byte[] r0 = new byte[r2.remaining()];
            r2.get(r0);
            return new ByteString(r0);
        }

        @JvmStatic
        @NotNull
        public final ByteString of(@NotNull byte... r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            byte[] r4 = Arrays.copyOf(r3, r3.length);
            Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, size)");
            return new ByteString(r4);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ByteString of(@NotNull byte[] r8, int r9, int r10) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            int r11 = _UtilKt.resolveDefaultParameter(r8, r10);
            _UtilKt.checkOffsetAndCount(r8.length, r9, r11);
            return new ByteString(kotlin.collections.j.k(r8, r9, r11 + r9));
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ByteString read(@NotNull InputStream r5, int r6) throws IOException {
            Intrinsics.checkNotNullParameter(r5, "<this>");
            int r0 = 0;
            if (r6 < 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L17;
            byte[] r2 = new byte[r6];
        L8:
            if (r0 >= r6) goto L15;
            int r3 = r5.read(r2, r0, r6 - r0);
            if (r3 == (-1)) goto L13;
            r0 = r0 + r3;
            goto L8
        L13:
            throw new EOFException();
        L15:
            return new ByteString(r2);
        L17:
            throw new IllegalArgumentException(("byteCount < 0: " + r6).toString());
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
        EMPTY = new ByteString(new byte[0]);
    }

    public ByteString(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.data = r2;
    }

    public static /* synthetic */ void copyInto$default(ByteString r1, int r2, byte[] r3, int r4, int r5, int r6, Object r7) {
        if (r7 != null) goto L12;
        if ((r6 & 1) == 0) goto L7;
        r2 = 0;
    L7:
        if ((r6 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        r1.copyInto(r2, r3, r4, r5);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
    }

    @JvmStatic
    @Nullable
    public static final ByteString decodeBase64(@NotNull String r1) {
        return Companion.decodeBase64(r1);
    }

    @JvmStatic
    @NotNull
    public static final ByteString decodeHex(@NotNull String r1) {
        return Companion.decodeHex(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ByteString encodeString(@NotNull String r1, @NotNull Charset r2) {
        return Companion.encodeString(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final ByteString encodeUtf8(@NotNull String r1) {
        return Companion.encodeUtf8(r1);
    }

    public static /* synthetic */ int indexOf$default(ByteString r0, ByteString r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = 0;
    L7:
        return r0.indexOf(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    public static /* synthetic */ int indexOf$default(ByteString r0, byte[] r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = 0;
    L7:
        return r0.indexOf(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString r0, ByteString r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = _UtilKt.getDEFAULT__ByteString_size();
    L7:
        return r0.lastIndexOf(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString r0, byte[] r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = _UtilKt.getDEFAULT__ByteString_size();
    L7:
        return r0.lastIndexOf(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ByteString of(@NotNull ByteBuffer r1) {
        return Companion.of(r1);
    }

    @JvmStatic
    @NotNull
    public static final ByteString of(@NotNull byte... r1) {
        return Companion.of(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ByteString of(@NotNull byte[] r1, int r2, int r3) {
        return Companion.of(r1, r2, r3);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ByteString read(@NotNull InputStream r1, int r2) throws IOException {
        return Companion.read(r1, r2);
    }

    private final void readObject(ObjectInputStream r3) throws IOException {
        int r0 = r3.readInt();
        ByteString r4 = Companion.read(r3, r0);
        Field r1 = ByteString.class.getDeclaredField(RemoteMessageConst.DATA);
        r1.setAccessible(true);
        r1.set(this, r4.data);
    }

    public static /* synthetic */ ByteString substring$default(ByteString r0, int r1, int r2, int r3, Object r4) {
        if (r4 != null) goto L12;
        if ((r3 & 1) == 0) goto L7;
        r1 = 0;
    L7:
        if ((r3 & 2) == 0) goto L10;
        r2 = _UtilKt.getDEFAULT__ByteString_size();
    L10:
        return r0.substring(r1, r2);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
    }

    private final void writeObject(ObjectOutputStream r2) throws IOException {
        r2.writeInt(this.data.length);
        r2.write(this.data);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m980deprecated_getByte(int r1) {
        return getByte(r1);
    }

    @Deprecated
    @JvmName
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m981deprecated_size() {
        return size();
    }

    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer r0 = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(r0, "wrap(data).asReadOnlyBuffer()");
        return r0;
    }

    @NotNull
    public String base64() {
        return _Base64Kt.encodeBase64$default(getData$okio(), null, 1, null);
    }

    @NotNull
    public String base64Url() {
        return _Base64Kt.encodeBase64(getData$okio(), _Base64Kt.getBASE64_URL_SAFE());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ByteString r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NotNull ByteString r10) {
        Intrinsics.checkNotNullParameter(r10, "other");
        int r0 = size();
        int r1 = r10.size();
        int r2 = Math.min(r0, r1);
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L10;
        int r7 = getByte(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r10.getByte(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 != r8) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        if (r7 < r8) goto L13;
    L14:
        return 1;
    L13:
        return -1;
    L10:
        if (r0 == r1) goto L19;
        if (r0 >= r1) goto L14;
    L19:
        return 0;
    }

    public void copyInto(int r2, @NotNull byte[] r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "target");
        kotlin.collections.j.g(getData$okio(), r3, r4, r2, r5 + r2);
    }

    @NotNull
    public ByteString digest$okio(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "algorithm");
        MessageDigest r5 = MessageDigest.getInstance(r4);
        r5.update(this.data, 0, size());
        byte[] r6 = r5.digest();
        Intrinsics.checkNotNullExpressionValue(r6, "digestBytes");
        return new ByteString(r6);
    }

    public final boolean endsWith(@NotNull ByteString r4) {
        Intrinsics.checkNotNullParameter(r4, "suffix");
        return rangeEquals(size() - r4.size(), r4, 0, r4.size());
    }

    public final boolean endsWith(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "suffix");
        return rangeEquals(size() - r4.length, r4, 0, r4.length);
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == false) goto L12;
        ByteString r6 = (ByteString) r5;
        if (r6.size() != getData$okio().length) goto L12;
        if (r6.rangeEquals(0, getData$okio(), 0, getData$okio().length) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @JvmName
    public final byte getByte(int r1) {
        return internalGet$okio(r1);
    }

    @NotNull
    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    @Nullable
    public final String getUtf8$okio() {
        return this.utf8;
    }

    public int hashCode() {
        int r0 = getHashCode$okio();
        if (r0 != 0) goto L7;
        int r1 = Arrays.hashCode(getData$okio());
        setHashCode$okio(r1);
        return r1;
    L7:
        return r0;
    }

    @NotNull
    public String hex() {
        char[] r0 = new char[getData$okio().length * 2];
        byte[] r1 = getData$okio();
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L6;
        byte r5 = r1[r3];
        int r6 = r4 + 1;
        r0[r4] = _ByteStringKt.getHEX_DIGIT_CHARS()[(r5 >> 4) & 15];
        r4 = r6 + 1;
        r0[r6] = _ByteStringKt.getHEX_DIGIT_CHARS()[r5 & 15];
        r3 = r3 + 1;
        goto L3
    L6:
        return kotlin.text.h.r(r0);
    }

    @NotNull
    public ByteString hmac$okio(@NotNull String r3, @NotNull ByteString r4) {
        Intrinsics.checkNotNullParameter(r3, "algorithm");
        Intrinsics.checkNotNullParameter(r4, "key");
        Mac r0 = Mac.getInstance(r3);     // Catch: InvalidKeyException -> L5
        r0.init(new SecretKeySpec(r4.toByteArray(), r3));     // Catch: InvalidKeyException -> L5
        byte[] r5 = r0.doFinal(this.data);     // Catch: InvalidKeyException -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "mac.doFinal(data)");     // Catch: InvalidKeyException -> L5
        return new ByteString(r5);
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NotNull
    public ByteString hmacSha1(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac$okio("HmacSHA1", r2);
    }

    @NotNull
    public ByteString hmacSha256(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac$okio("HmacSHA256", r2);
    }

    @NotNull
    public ByteString hmacSha512(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return hmac$okio("HmacSHA512", r2);
    }

    @JvmOverloads
    public final int indexOf(@NotNull ByteString r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        return indexOf$default(this, r4, 0, 2, null);
    }

    @JvmOverloads
    public final int indexOf(@NotNull ByteString r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return indexOf(r2.internalArray$okio(), r3);
    }

    @JvmOverloads
    public final int indexOf(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        return indexOf$default(this, r4, 0, 2, null);
    }

    @JvmOverloads
    public int indexOf(@NotNull byte[] r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "other");
        int r0 = getData$okio().length - r5.length;
        int r7 = Math.max(r6, 0);
        if (r7 <= r0) goto L5;
    L9:
        return -1;
    L5:
        if (_UtilKt.arrayRangeEquals(getData$okio(), r7, r5, 0, r5.length) == true) goto L13;
        if (r7 == r0) goto L9;
        r7 = r7 + 1;
        goto L5
    L13:
        return r7;
    }

    @NotNull
    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int r2) {
        return getData$okio()[r2];
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull ByteString r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        return lastIndexOf$default(this, r4, 0, 2, null);
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull ByteString r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return lastIndexOf(r2.internalArray$okio(), r3);
    }

    @JvmOverloads
    public final int lastIndexOf(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        return lastIndexOf$default(this, r4, 0, 2, null);
    }

    @JvmOverloads
    public int lastIndexOf(@NotNull byte[] r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "other");
        int r6 = Math.min(_UtilKt.resolveDefaultParameter(this, r5), getData$okio().length - r4.length);
    L4:
        if ((-1) >= r6) goto L9;
        if (_UtilKt.arrayRangeEquals(getData$okio(), r6, r4, 0, r4.length) == true) goto L13;
        r6 = r6 - 1;
        goto L4
    L13:
        return r6;
    L9:
        return -1;
    }

    @NotNull
    public final ByteString md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int r2, @NotNull ByteString r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "other");
        return r3.rangeEquals(r4, getData$okio(), r2, r5);
    }

    public boolean rangeEquals(int r2, @NotNull byte[] r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "other");
        if (r2 >= 0) goto L5;
    L12:
        return false;
    L5:
        if (r2 > (getData$okio().length - r5)) goto L12;
        if (r4 < 0) goto L12;
        if (r4 > (r3.length - r5)) goto L12;
        if (_UtilKt.arrayRangeEquals(getData$okio(), r2, r3, r4, r5) == false) goto L12;
        return true;
    }

    public final void setHashCode$okio(int r1) {
        this.hashCode = r1;
    }

    public final void setUtf8$okio(@Nullable String r1) {
        this.utf8 = r1;
    }

    @NotNull
    public final ByteString sha1() {
        return digest$okio("SHA-1");
    }

    @NotNull
    public final ByteString sha256() {
        return digest$okio("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return digest$okio("SHA-512");
    }

    @JvmName
    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(@NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r3, "prefix");
        return rangeEquals(0, r3, 0, r3.size());
    }

    public final boolean startsWith(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "prefix");
        return rangeEquals(0, r3, 0, r3.length);
    }

    @NotNull
    public String string(@NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r3, "charset");
        return new String(this.data, r3);
    }

    @JvmOverloads
    @NotNull
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    @JvmOverloads
    @NotNull
    public final ByteString substring(int r4) {
        return substring$default(this, r4, 0, 2, null);
    }

    @JvmOverloads
    @NotNull
    public ByteString substring(int r4, int r5) {
        int r6 = _UtilKt.resolveDefaultParameter(this, r5);
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L28;
        if (r6 > getData$okio().length) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L26;
        if ((r6 - r4) >= 0) goto L16;
        r0 = false;
    L16:
        if (r0 == false) goto L24;
        if (r4 != 0) goto L22;
        if (r6 != getData$okio().length) goto L22;
        return this;
    L22:
        return new ByteString(kotlin.collections.j.k(getData$okio(), r4, r6));
    L24:
        throw new IllegalArgumentException("endIndex < beginIndex".toString());
    L26:
        throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
    L10:
        r3 = false;
        goto L11
    L28:
        throw new IllegalArgumentException("beginIndex < 0".toString());
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public ByteString toAsciiLowercase() {
        int r0 = 0;
    L4:
        if (r0 >= getData$okio().length) goto L22;
        byte r1 = getData$okio()[r0];
        byte r2 = (byte) 65;
        if (r1 < r2) goto L20;
        byte r3 = (byte) 90;
        if (r1 > r3) goto L20;
        byte[] r4 = getData$okio();
        byte[] r5 = Arrays.copyOf(r4, r4.length);
        Intrinsics.checkNotNullExpressionValue(r5, "copyOf(this, size)");
        int r6 = r0 + 1;
        r5[r0] = (byte) (r1 + 32);
    L12:
        if (r6 >= r5.length) goto L31;
        byte r7 = r5[r6];
        if (r7 < r2) goto L18;
        if (r7 > r3) goto L18;
        r5[r6] = (byte) (r7 + 32);
    L18:
        r6 = r6 + 1;
        goto L12
    L31:
        return new ByteString(r5);
    L20:
        r0 = r0 + 1;
        goto L4
    L22:
        return this;
    }

    @NotNull
    public ByteString toAsciiUppercase() {
        int r0 = 0;
    L4:
        if (r0 >= getData$okio().length) goto L22;
        byte r1 = getData$okio()[r0];
        byte r2 = (byte) 97;
        if (r1 < r2) goto L20;
        byte r3 = (byte) 122;
        if (r1 > r3) goto L20;
        byte[] r4 = getData$okio();
        byte[] r5 = Arrays.copyOf(r4, r4.length);
        Intrinsics.checkNotNullExpressionValue(r5, "copyOf(this, size)");
        int r6 = r0 + 1;
        r5[r0] = (byte) (r1 - 32);
    L12:
        if (r6 >= r5.length) goto L31;
        byte r7 = r5[r6];
        if (r7 < r2) goto L18;
        if (r7 > r3) goto L18;
        r5[r6] = (byte) (r7 - 32);
    L18:
        r6 = r6 + 1;
        goto L12
    L31:
        return new ByteString(r5);
    L20:
        r0 = r0 + 1;
        goto L4
    L22:
        return this;
    }

    @NotNull
    public byte[] toByteArray() {
        byte[] r0 = getData$okio();
        byte[] r1 = Arrays.copyOf(r0, r0.length);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(this, size)");
        return r1;
    }

    @NotNull
    public String toString() {
        boolean r1 = true;
        if (getData$okio().length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        String r2 = "[size=0]";
    L39:
        return r2;
    L9:
        int r3 = _ByteStringKt.access$codePointIndexToCharIndex(getData$okio(), 64);
        if (r3 == (-1)) goto L12;
        String r4 = utf8();
        String r8 = r4.substring(0, r3);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        String r5 = kotlin.text.h.J(kotlin.text.h.J(kotlin.text.h.J(r8, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        if (r3 >= r4.length()) goto L38;
        StringBuilder r6 = new StringBuilder();
        r6.append("[size=");
        r6.append(getData$okio().length);
        r6.append(" text=");
        r6.append(r5);
    L29:
        r6.append("…]");
    L40:
        return r6.toString();
    L38:
        r6 = new StringBuilder();
        r6.append("[text=");
        r6.append(r5);
        r6.append(']');
        goto L40
    L12:
        if (getData$okio().length > 64) goto L14;
        r2 = "[hex=" + hex() + ']';
        goto L39
    L14:
        r6 = new StringBuilder();
        r6.append("[size=");
        r6.append(getData$okio().length);
        r6.append(" hex=");
        int r7 = _UtilKt.resolveDefaultParameter(this, 64);
        if (r7 > getData$okio().length) goto L17;
        boolean r9 = true;
    L18:
        if (r9 == false) goto L34;
        if ((r7 + 0) >= 0) goto L23;
        r1 = false;
    L23:
        if (r1 == false) goto L32;
        if (r7 != getData$okio().length) goto L27;
        ByteString r10 = this;
    L28:
        r6.append(r10.hex());
        goto L29
    L27:
        r10 = new ByteString(kotlin.collections.j.k(getData$okio(), 0, r7));
        goto L28
    L32:
        throw new IllegalArgumentException("endIndex < beginIndex".toString());
    L34:
        throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
    L17:
        r9 = false;
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public String utf8() {
        String r0 = getUtf8$okio();
        if (r0 != null) goto L6;
        String r1 = _JvmPlatformKt.toUtf8String(internalArray$okio());
        setUtf8$okio(r1);
        return r1;
    L6:
        return r0;
    }

    public void write(@NotNull OutputStream r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "out");
        r2.write(this.data);
    }

    public void write$okio(@NotNull Buffer r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "buffer");
        _ByteStringKt.commonWrite(this, r2, r3, r4);
    }
}
