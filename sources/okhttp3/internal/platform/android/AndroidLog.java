package okhttp3.internal.platform.android;

import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.OkHttpClient;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressSignatureCheck
@Metadata
public final class AndroidLog {

    @NotNull
    public static final AndroidLog INSTANCE = null;

    @NotNull
    private static final CopyOnWriteArraySet<Logger> configuredLoggers = null;

    @NotNull
    private static final Map<String, String> knownLoggers = null;

    static {
        INSTANCE = new AndroidLog();
        configuredLoggers = new CopyOnWriteArraySet();
        LinkedHashMap r0 = new LinkedHashMap();
        Package r1 = OkHttpClient.class.getPackage();
        if (r1 != null) goto L5;
        String r2 = null;
    L6:
        if (r2 == null) goto L8;
        r0.put(r2, "OkHttp");
    L8:
        String r3 = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(r3, "OkHttpClient::class.java.name");
        r0.put(r3, "okhttp.OkHttpClient");
        String r4 = Http2.class.getName();
        Intrinsics.checkNotNullExpressionValue(r4, "Http2::class.java.name");
        r0.put(r4, "okhttp.Http2");
        String r5 = TaskRunner.class.getName();
        Intrinsics.checkNotNullExpressionValue(r5, "TaskRunner::class.java.name");
        r0.put(r5, "okhttp.TaskRunner");
        r0.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        knownLoggers = j0.v(r0);
        return;
    L5:
        r2 = r1.getName();
        goto L6
    }

    private AndroidLog() {
    }

    private final void enableLogging(String r2, String r3) {
        Logger r4 = Logger.getLogger(r2);
        if (configuredLoggers.add(r4) == false) goto L13;
        r4.setUseParentHandlers(false);
        if (Log.isLoggable(r3, 3) == false) goto L8;
        Level r5 = Level.FINE;
    L11:
        r4.setLevel(r5);
        r4.addHandler(AndroidLogHandler.INSTANCE);
        return;
    L8:
        if (Log.isLoggable(r3, 4) == false) goto L10;
        r5 = Level.INFO;
        goto L11
    L10:
        r5 = Level.WARNING;
        goto L11
    }

    private final String loggerTag(String r2) {
        String r0 = knownLoggers.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return h.s1(r2, 23);
    }

    public final void androidLog$okhttp(@NotNull String r7, int r8, @NotNull String r9, @Nullable Throwable r10) {
        Intrinsics.checkNotNullParameter(r7, "loggerName");
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        if (Log.isLoggable(loggerTag(r7), r8) == false) goto L15;
        if (r10 == null) goto L6;
        r9 = r9 + '\n' + Log.getStackTraceString(r10);
    L6:
        int r11 = 0;
        int r12 = r9.length();
    L7:
        if (r11 >= r12) goto L20;
        int r13 = h.g0(r9, '\n', r11, false, 4, null);
        if (r13 != (-1)) goto L12;
        r13 = r12;
    L12:
        r11 = Math.min(r13, r11 + 4000);
        if (r11 < r13) goto L12;
        r11 = r11 + 1;
        goto L7
    L20:
        return;
    }

    public final void enable() {
        Iterator<Map.Entry<String, String>> r0 = knownLoggers.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<String, String> r1 = r0.next();
        enableLogging(r1.getKey(), r1.getValue());
        goto L4
    }
}
