package okhttp3.internal.http2;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class StreamResetException extends IOException {

    @JvmField
    @NotNull
    public final ErrorCode errorCode;

    public StreamResetException(@NotNull ErrorCode r2) {
        Intrinsics.checkNotNullParameter(r2, "errorCode");
        super(Intrinsics.o("stream was reset: ", r2));
        this.errorCode = r2;
    }
}
