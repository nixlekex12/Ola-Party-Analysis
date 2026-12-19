package okhttp3.internal.platform.android;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidLogHandler extends Handler {

    @NotNull
    public static final AndroidLogHandler INSTANCE = null;

    static {
        INSTANCE = new AndroidLogHandler();
    }

    private AndroidLogHandler() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(@NotNull LogRecord r6) {
        Intrinsics.checkNotNullParameter(r6, "record");
        AndroidLog r0 = AndroidLog.INSTANCE;
        String r1 = r6.getLoggerName();
        Intrinsics.checkNotNullExpressionValue(r1, "record.loggerName");
        int r2 = AndroidLogKt.access$getAndroidLevel(r6);
        String r3 = r6.getMessage();
        Intrinsics.checkNotNullExpressionValue(r3, "record.message");
        r0.androidLog$okhttp(r1, r2, r3, r6.getThrown());
    }
}
