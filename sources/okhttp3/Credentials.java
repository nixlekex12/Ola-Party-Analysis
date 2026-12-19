package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Credentials {

    @NotNull
    public static final Credentials INSTANCE = null;

    static {
        INSTANCE = new Credentials();
    }

    private Credentials() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String basic(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "username");
        Intrinsics.checkNotNullParameter(r3, "password");
        return basic$default(r2, r3, null, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String basic(@NotNull String r1, @NotNull String r2, @NotNull Charset r3) {
        Intrinsics.checkNotNullParameter(r1, "username");
        Intrinsics.checkNotNullParameter(r2, "password");
        Intrinsics.checkNotNullParameter(r3, "charset");
        return Intrinsics.o("Basic ", ByteString.Companion.encodeString(r1 + ':' + r2, r3).base64());
    }

    public static /* synthetic */ String basic$default(String r0, String r1, Charset r2, int r3, Object r4) {
        if ((r3 & 4) == 0) goto L6;
        r2 = StandardCharsets.ISO_8859_1;
        Intrinsics.checkNotNullExpressionValue(r2, "ISO_8859_1");
    L6:
        return basic(r0, r1, r2);
    }
}
