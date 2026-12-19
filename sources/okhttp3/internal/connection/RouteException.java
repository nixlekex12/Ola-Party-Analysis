package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RouteException extends RuntimeException {

    @NotNull
    private final IOException firstConnectException;

    @NotNull
    private IOException lastConnectException;

    public RouteException(@NotNull IOException r2) {
        Intrinsics.checkNotNullParameter(r2, "firstConnectException");
        super(r2);
        this.firstConnectException = r2;
        this.lastConnectException = r2;
    }

    public final void addConnectException(@NotNull IOException r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        e.a(this.firstConnectException, r2);
        this.lastConnectException = r2;
    }

    @NotNull
    public final IOException getFirstConnectException() {
        return this.firstConnectException;
    }

    @NotNull
    public final IOException getLastConnectException() {
        return this.lastConnectException;
    }
}
