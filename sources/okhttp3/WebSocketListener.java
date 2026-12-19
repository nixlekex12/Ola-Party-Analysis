package okhttp3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class WebSocketListener {
    public WebSocketListener() {
    }

    public void onClosed(@NotNull WebSocket r1, int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "reason");
    }

    public void onClosing(@NotNull WebSocket r1, int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "reason");
    }

    public void onFailure(@NotNull WebSocket r1, @NotNull Throwable r2, @Nullable Response r3) {
        Intrinsics.checkNotNullParameter(r1, "webSocket");
        Intrinsics.checkNotNullParameter(r2, "t");
    }

    public void onMessage(@NotNull WebSocket r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "text");
    }

    public void onMessage(@NotNull WebSocket r2, @NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "bytes");
    }

    public void onOpen(@NotNull WebSocket r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "response");
    }
}
