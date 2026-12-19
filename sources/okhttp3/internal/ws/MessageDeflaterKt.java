package okhttp3.internal.ws;

import kotlin.Metadata;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MessageDeflaterKt {

    @NotNull
    private static final ByteString EMPTY_DEFLATE_BLOCK = null;

    static {
        EMPTY_DEFLATE_BLOCK = ByteString.Companion.decodeHex("000000ffff");
    }

    public static final /* synthetic */ ByteString access$getEMPTY_DEFLATE_BLOCK$p() {
        return EMPTY_DEFLATE_BLOCK;
    }
}
