package okhttp3.internal.ws;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class WebSocketProtocol {

    @NotNull
    public static final WebSocketProtocol INSTANCE = null;

    static {
        INSTANCE = new WebSocketProtocol();
    }

    private WebSocketProtocol() {
    }

    @NotNull
    public final String acceptHeader(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        return ByteString.Companion.encodeUtf8(Intrinsics.o(r3, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).sha1().base64();
    }

    @Nullable
    public final String closeCodeExceptionMessage(int r4) {
        if (r4 < 1000) goto L25;
        if (r4 >= 5000) goto L25;
        boolean r1 = true;
        if (1004 <= r4) goto L10;
    L12:
        boolean r0 = false;
    L13:
        if (r0 == true) goto L27;
        if (1015 <= r4) goto L17;
    L19:
        r1 = false;
    L20:
        if (r1 == true) goto L27;
        return null;
    L17:
        if (r4 >= 3000) goto L19;
    L27:
        return "Code " + r4 + " is reserved and may not be used.";
    L10:
        if (r4 >= 1007) goto L12;
        r0 = true;
    L25:
        return Intrinsics.o("Code must be in range [1000,5000): ", Integer.valueOf(r4));
    }

    public final void toggleMask(@NotNull Buffer.UnsafeCursor r8, @NotNull byte[] r9) {
        Intrinsics.checkNotNullParameter(r8, "cursor");
        Intrinsics.checkNotNullParameter(r9, "key");
        int r0 = r9.length;
        int r1 = 0;
    L3:
        byte[] r2 = r8.data;
        int r3 = r8.start;
        int r4 = r8.end;
        if (r2 == null) goto L8;
    L5:
        if (r3 >= r4) goto L8;
        int r5 = r1 % r0;
        r2[r3] = (byte) (r2[r3] ^ r9[r5]);
        r3 = r3 + 1;
        r1 = r5 + 1;
    L8:
        if (r8.next() != (-1)) goto L3;
    }

    public final void validateCloseCode(int r2) {
        String r3 = closeCodeExceptionMessage(r2);
        if (r3 != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        Intrinsics.e(r3);
        throw new IllegalArgumentException(r3.toString());
    L5:
        r0 = false;
        goto L6
    }
}
