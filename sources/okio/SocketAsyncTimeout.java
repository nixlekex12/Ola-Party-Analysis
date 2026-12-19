package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class SocketAsyncTimeout extends AsyncTimeout {

    @NotNull
    private final Socket socket;

    public SocketAsyncTimeout(@NotNull Socket r2) {
        Intrinsics.checkNotNullParameter(r2, "socket");
        this.socket = r2;
    }

    @Override // okio.AsyncTimeout
    @NotNull
    protected IOException newTimeoutException(@Nullable IOException r3) {
        SocketTimeoutException r0 = new SocketTimeoutException("timeout");
        if (r3 == null) goto L5;
        r0.initCause(r3);
    L5:
        return r0;
    }

    @Override // okio.AsyncTimeout
    protected void timedOut() {
        this.socket.close();     // Catch: AssertionError -> L5 Exception -> L10
    L16:
        return;
    L5:
        e = move-exception;
        if (Okio.isAndroidGetsocknameError(e) == false) goto L9;
        Logger r2 = Okio__JvmOkioKt.access$getLogger$p();
        Level r3 = Level.WARNING;
        StringBuilder r4 = new StringBuilder();
        Throwable r1 = e;
        Logger r5 = r2;
    L12:
        r4.append("Failed to close timed out socket ");
        r4.append(this.socket);
        r5.log(r3, r4.toString(), r1);
        return;
    L9:
        throw e;
    L10:
        e = move-exception;
        Logger r6 = Okio__JvmOkioKt.access$getLogger$p();
        r3 = Level.WARNING;
        r4 = new StringBuilder();
        r1 = e;
        r5 = r6;
        goto L12
    }
}
