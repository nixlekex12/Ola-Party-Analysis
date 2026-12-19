package tv.athena.klog.hide.util;

import android.annotation.SuppressLint;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c {

    @NotNull
    private static final Regex a = null;
    private static ScheduledExecutorService b;
    public static final c c = null;

    @Metadata
    static final class a implements ThreadFactory {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(Runnable r5) {
            return new f(r5, "logkit", "\u200btv.athena.klog.hide.util.LogManager$clearService$1", "tv.athena.klog.hide.util.LogManager$clearService$1#newThread");
        }
    }

    @Metadata
    static final class b implements Runnable {
        public static final b a = null;

        static {
            a = new b();
        }

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.c, tv.athena.klog.hide.impl.a.l.c());
        }
    }

    static {
        c = new c();
        a = new Regex("_.*_(19|20)\\d{2}_[0-2]{2}_[0-9]{2}_[0-9]{2}_[0-9]{2}");
        ScheduledExecutorService r0 = com.yy.base.taskexecutor.hook.a.g(1, a.a, "\u200btv.athena.klog.hide.util.LogManager", "tv.athena.klog.hide.util.LogManager#<clinit>");
        Intrinsics.d(r0, "Executors.newScheduledTh…Thread(r, \"logkit\")\n    }");
        b = r0;
    }

    private c() {
    }

    public static final /* synthetic */ void a(c r0, String r1) {
        r0.e(r1);
    }

    @SuppressLint({"SimpleDateFormat"})
    private final void b(File r7) {
        String r0 = r7.getName();
        Intrinsics.d(r0, "name");
        if (h.y(r0, ".txt", false, 2, null) == false) goto L13;
        String r1 = r7.getName();
        Intrinsics.d(r1, "name");
        String r2 = new SimpleDateFormat("yyyy_MM_dd_HH_mm").format(new Date());
        Intrinsics.d(r2, "SimpleDateFormat(LOG_DAT…          .format(Date())");
        if (h.U(r1, r2, false, 2, null) == true) goto L14;
        tv.athena.klog.hide.util.b.a.a(r7);     // Catch: Exception -> L8
        r7.delete();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        KLog.w("LogManager", "LogCompress", new Object[]{e});
        return;
    L14:
        return;
    }

    private final boolean c(File r8) {
        if ((System.currentTimeMillis() - r8.lastModified()) > 604800000) goto L12;
        String r0 = r8.getName();
        Intrinsics.d(r0, "file.name");
        if (h.y(r0, ".zip", false, 2, null) == true) goto L8;
        String r1 = r8.getName();
        Intrinsics.d(r1, "file.name");
        if (h.y(r1, ".txt", false, 2, null) == false) goto L12;
    L8:
        String r2 = r8.getName();
        Intrinsics.d(r2, "file.name");
        if (h.y(r2, ".zip", false, 2, null) == true) goto L11;
        return false;
    L11:
        if (r8.length() < CrashConfig.DEFAULT_MAX_NO_OF_LINES) goto L12;
        return false;
    L12:
        return true;
    }

    private final void d(String r11) {
        if (r11 == null) goto L14;
        File r0 = new File(r11);
        if (r0.exists() == true) goto L7;
        return;
    L7:
        File[] r12 = r0.listFiles();
        Arrays.sort(r12, new d());
        int r1 = r12.length;
        int r2 = 0;
        long r3 = 0;
    L8:
        if (r2 >= r1) goto L18;
        File r4 = r12[r2];
        if ((r4.length() + r3) <= tv.athena.klog.hide.impl.a.l.a()) goto L12;
        r4.delete();
        KLog.i("LogManager", "delete more 100M zip");
    L13:
        r2 = r2 + 1;
        goto L8
    L12:
        r3 = r3 + r4.length();
        goto L13
    L18:
        return;
    }

    private final void e(String r9) {
        if (r9 == null) goto L41;
        File r0 = new File(r9);
        if (r0.exists() == true) goto L7;
        return;
    L7:
        File[] r1 = r0.listFiles();
        if (r1 == null) goto L26;
        List r2 = j.E(r1);
        if (r2 == null) goto L26;
        ArrayList r3 = new ArrayList();
        Iterator r4 = r2.iterator();
    L13:
        if (r4.hasNext() == false) goto L17;
        Object r5 = r4.next();
        if (((File) r5).isFile() == false) goto L13;
        r3.add(r5);
        goto L13
    L17:
        Iterator r6 = r3.iterator();
    L19:
        if (r6.hasNext() == false) goto L26;
        File r7 = (File) r6.next();
        c r8 = c;
        if (r8.c(r7) == true) goto L22;
        if ((System.currentTimeMillis() - r7.lastModified()) <= 120000) goto L19;
        r8.b(r7);
        goto L19
    L22:
        r7.delete();
        KLog.i("LogManager", "delete more 7Day and invaild file");
    L26:
        d(r9);
        return;
    }

    public final void f() {
        KLog.INSTANCE.setMLogImpl(new tv.athena.klog.hide.impl.b());
        b.scheduleAtFixedRate(b.a, 2, 2, TimeUnit.MINUTES);
    }
}
