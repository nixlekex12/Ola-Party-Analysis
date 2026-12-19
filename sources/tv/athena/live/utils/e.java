package tv.athena.live.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class e {
    private static final ExecutorService a = null;
    public static final e b = null;

    static {
        b = new e();
        a = com.yy.base.taskexecutor.hook.a.h("\u200btv.athena.live.utils.DownloadUtil", "tv.athena.live.utils.DownloadUtil#<clinit>");
    }

    private e() {
    }

    private final String a(String r10, String r11, String r12) {
        InputStream r2 = null;
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L50 Exception -> L52
        a.f("DownloadUtil", "startTime=" + r3 + ",downloadUrl=" + r10 + ",storagePath=" + r11);     // Catch: Throwable -> L50 Exception -> L52
        URLConnection r13 = new URL(r10).openConnection();     // Catch: Throwable -> L50 Exception -> L52
        Intrinsics.d(r13, "myURL.openConnection()");     // Catch: Throwable -> L50 Exception -> L52
        r13.connect();     // Catch: Throwable -> L50 Exception -> L52
        InputStream r5 = r13.getInputStream();     // Catch: Throwable -> L50 Exception -> L52
    L47:
        e = e;
        FileOutputStream r14 = null;
        String r15 = null;
    L49:
        r2 = r5;
    L78:
        a.d("DownloadUtil", "downloadFile", e);     // Catch: Throwable -> L66
        if (r2 != null) goto L84;
    L60:
        if (r14 != null) goto L91;
    L65:
        return r15;
    L91:
        r14.close();     // Catch: Exception -> L63
    L63:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
        goto L65
    L84:
        r2.close();     // Catch: Exception -> L58
    L58:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
    L66:
        th = th;
    L67:
        if (r2 != null) goto L80;
    L72:
        if (r14 == null) goto L102;
        r14.close();     // Catch: Exception -> L75
        throw th;
    L75:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
        throw th;
    L102:
        throw th;
    L80:
        r2.close();     // Catch: Exception -> L70
    L70:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
    L44:
        th = th;
        r14 = null;
    L46:
        r2 = r5;
        goto L67
    L5:
        if (r13.getContentLength() > 0) goto L13;
        a.c("DownloadUtil", "无法获知文件大小 ");     // Catch: Throwable -> L44 Exception -> L47
        if (r5 != null) goto L88;
    L12:
        return null;
    L88:
        r5.close();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
        goto L12
    L13:
        if (r5 != null) goto L16;
        a.c("DownloadUtil", "stream is null");     // Catch: Throwable -> L44 Exception -> L47
        return null;
    L16:
        File r16 = new File(r11);     // Catch: Throwable -> L44 Exception -> L47
        if (r16.exists() == true) goto L19;
        r16.mkdirs();     // Catch: Throwable -> L44 Exception -> L47
    L19:
        String r17 = r11 + File.separator + r12;     // Catch: Throwable -> L44 Exception -> L47
        new File(r17).createNewFile();     // Catch: Exception -> L42 Throwable -> L44
        r14 = new FileOutputStream(r17);     // Catch: Exception -> L42 Throwable -> L44
        byte[] r18 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L38 Exception -> L40
    L23:
        int r4 = r5.read(r18);     // Catch: Throwable -> L38 Exception -> L40
        if (r4 == (-1)) goto L25;
        r14.write(r18, 0, r4);     // Catch: Throwable -> L38 Exception -> L40
        goto L23
    L25:
        a.f("DownloadUtil", "download success");     // Catch: Throwable -> L38 Exception -> L40
        a.f("DownloadUtil", "totalTime=" + (System.currentTimeMillis() - r3));     // Catch: Throwable -> L38 Exception -> L40
        r5.close();     // Catch: Exception -> L28
    L95:
        r14.close();     // Catch: Exception -> L32
    L34:
        return r17;
    L32:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
    L28:
        e = move-exception;
        a.d("DownloadUtil", "downloadFile", e);
        goto L95
    L40:
        e = move-exception;
        r2 = r5;
        r15 = r17;
        e = e;
    L38:
        th = th;
    L42:
        e = move-exception;
        r15 = r17;
        e = e;
        r14 = null;
        goto L49
    L52:
        e = e;
        r14 = null;
        r15 = null;
    L50:
        th = th;
        r14 = null;
        goto L67
    }

    @Nullable
    public final String b(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.g(r2, "downloadUrl");
        Intrinsics.g(r3, "storageDir");
        Intrinsics.g(r4, "filename");
        return a(r2, r3, r4);
    }

    public final void c(@NotNull Runnable r2) {
        Intrinsics.g(r2, "task");
        a.submit(r2);
    }
}
