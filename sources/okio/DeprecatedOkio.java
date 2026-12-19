package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-DeprecatedOkio, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Metadata
public final class DeprecatedOkio {

    @NotNull
    public static final DeprecatedOkio INSTANCE = null;

    static {
        INSTANCE = new DeprecatedOkio();
    }

    private DeprecatedOkio() {
    }

    @Deprecated
    @NotNull
    public final Sink appendingSink(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        return Okio.appendingSink(r2);
    }

    @Deprecated
    @NotNull
    public final Sink blackhole() {
        return Okio.blackhole();
    }

    @Deprecated
    @NotNull
    public final BufferedSink buffer(@NotNull Sink r2) {
        Intrinsics.checkNotNullParameter(r2, "sink");
        return Okio.buffer(r2);
    }

    @Deprecated
    @NotNull
    public final BufferedSource buffer(@NotNull Source r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        return Okio.buffer(r2);
    }

    @Deprecated
    @NotNull
    public final Sink sink(@NotNull File r4) {
        Intrinsics.checkNotNullParameter(r4, "file");
        return Okio.sink$default(r4, false, 1, null);
    }

    @Deprecated
    @NotNull
    public final Sink sink(@NotNull OutputStream r2) {
        Intrinsics.checkNotNullParameter(r2, "outputStream");
        return Okio.sink(r2);
    }

    @Deprecated
    @NotNull
    public final Sink sink(@NotNull Socket r2) {
        Intrinsics.checkNotNullParameter(r2, "socket");
        return Okio.sink(r2);
    }

    @Deprecated
    @NotNull
    public final Sink sink(@NotNull java.nio.file.Path r2, @NotNull OpenOption... r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "options");
        return Okio.sink(r2, (OpenOption[]) Arrays.copyOf(r3, r3.length));
    }

    @Deprecated
    @NotNull
    public final Source source(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        return Okio.source(r2);
    }

    @Deprecated
    @NotNull
    public final Source source(@NotNull InputStream r2) {
        Intrinsics.checkNotNullParameter(r2, "inputStream");
        return Okio.source(r2);
    }

    @Deprecated
    @NotNull
    public final Source source(@NotNull Socket r2) {
        Intrinsics.checkNotNullParameter(r2, "socket");
        return Okio.source(r2);
    }

    @Deprecated
    @NotNull
    public final Source source(@NotNull java.nio.file.Path r2, @NotNull OpenOption... r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "options");
        return Okio.source(r2, (OpenOption[]) Arrays.copyOf(r3, r3.length));
    }
}
