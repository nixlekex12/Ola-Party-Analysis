package okhttp3.internal.platform.android;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidLogKt {
    public static final /* synthetic */ int access$getAndroidLevel(LogRecord r0) {
        return getAndroidLevel(r0);
    }

    private static final int getAndroidLevel(LogRecord r2) {
        if (r2.getLevel().intValue() <= Level.INFO.intValue()) goto L6;
        return 5;
    L6:
        if (r2.getLevel().intValue() != Level.INFO.intValue()) goto L8;
        return 4;
    L8:
        return 3;
    }
}
