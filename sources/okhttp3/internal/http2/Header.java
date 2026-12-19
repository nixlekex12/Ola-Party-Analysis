package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Header {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final ByteString PSEUDO_PREFIX = null;

    @JvmField
    @NotNull
    public static final ByteString RESPONSE_STATUS = null;

    @JvmField
    @NotNull
    public static final ByteString TARGET_AUTHORITY = null;

    @JvmField
    @NotNull
    public static final ByteString TARGET_METHOD = null;

    @JvmField
    @NotNull
    public static final ByteString TARGET_PATH = null;

    @JvmField
    @NotNull
    public static final ByteString TARGET_SCHEME = null;

    @JvmField
    public final int hpackSize;

    @JvmField
    @NotNull
    public final ByteString name;

    @JvmField
    @NotNull
    public final ByteString value;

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
        ByteString.Companion r0 = ByteString.Companion;
        PSEUDO_PREFIX = r0.encodeUtf8(":");
        RESPONSE_STATUS = r0.encodeUtf8(":status");
        TARGET_METHOD = r0.encodeUtf8(":method");
        TARGET_PATH = r0.encodeUtf8(":path");
        TARGET_SCHEME = r0.encodeUtf8(":scheme");
        TARGET_AUTHORITY = r0.encodeUtf8(":authority");
    }

    public Header(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "value");
        ByteString.Companion r0 = ByteString.Companion;
        this(r0.encodeUtf8(r2), r0.encodeUtf8(r3));
    }

    public Header(@NotNull ByteString r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "value");
        this(r2, ByteString.Companion.encodeUtf8(r3));
    }

    public Header(@NotNull ByteString r2, @NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.name = r2;
        this.value = r3;
        this.hpackSize = (r2.size() + 32) + r3.size();
    }

    public static /* synthetic */ Header copy$default(Header r0, ByteString r1, ByteString r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.name;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.value;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final ByteString component1() {
        return this.name;
    }

    @NotNull
    public final ByteString component2() {
        return this.value;
    }

    @NotNull
    public final Header copy(@NotNull ByteString r2, @NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "value");
        return new Header(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Header) == true) goto L8;
        return false;
    L8:
        Header r6 = (Header) r5;
        if (Intrinsics.c(this.name, r6.name) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.value, r6.value) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }
}
