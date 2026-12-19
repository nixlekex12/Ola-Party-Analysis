package tv.athena.klog.hide.impl;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.ILog;
import tv.athena.klog.api.ILogConfig;
import tv.athena.klog.api.KLog;
import tv.athena.util.f;
import tv.athena.util.g;
import tv.athena.util.h;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements ILogConfig {
    private static final String a = "LogConfig";
    private static int b;
    private static boolean c;
    private static int d;
    private static long e;
    private static String f;
    private static String g;
    private static String h;
    private static boolean i;
    private static int j;
    private static final AtomicBoolean k = null;
    public static final a l = null;

    static {
        l = new a();
        a = "LogConfig";
        c = g.d;
        e = 104857600;
        g = "";
        h = "";
        i = true;
        j = -2;
        k = new AtomicBoolean(false);
    }

    private a() {
    }

    public final long a() {
        return e;
    }

    @Override // tv.athena.klog.api.ILogConfig
    public void apply() {
        Log.i(a, "apply");
        if (k.getAndSet(true) == false) goto L5;
        return;
    L5:
        if (f != null) goto L7;
        f = new File(h.a.a(g.b()), "logs").getPath();
    L7:
        tv.athena.util.file.b.a r0 = tv.athena.util.file.b.x;
        String r2 = f;
        if (r2 != null) goto L11;
        Intrinsics.r();
    L11:
        if (r0.a(r2) == true) goto L16;
        File r1 = new File(g.b().getFilesDir(), "logs");
        if (r1.exists() == true) goto L15;
        r1.mkdirs();
    L15:
        f = r1.getAbsolutePath();
    L16:
        Log.e("LogService", "path = " + f);
        tv.athena.klog.hide.writer.a r3 = tv.athena.klog.hide.writer.a.i;
        r3.r(j);
        r3.k();
        r3.q(b);
        r3.p(d);
        r3.s(false);
        String r4 = f;
        if (r4 != null) goto L19;
        Intrinsics.r();
    L19:
        String r5 = new File(g.b().getFilesDir(), "log").getPath();
        Intrinsics.d(r5, "File(RuntimeInfo.sAppContext.filesDir, \"log\").path");
        r3.n(r4, r5, g, b, h, i);
        ILog r6 = KLog.INSTANCE.getMLogImpl();
        if (r6 == null) goto L24;
        r6.logcatVisible(c);
        return;
    }

    public final int b() {
        return b;
    }

    @Nullable
    public final String c() {
        return f;
    }

    @Override // tv.athena.klog.api.ILogConfig
    public int getPriority() {
        return j;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig isCrypt(boolean r2) {
        if (k.get() == true) goto L5;
        i = r2;
    L5:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig logCacheMaxSiz(long r1) {
        e = r1;
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig logLevel(int r2) {
        b = r2;
        if (k.get() == false) goto L5;
        tv.athena.klog.hide.writer.a.i.q(r2);
    L5:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig logPath(@Nullable String r2) {
        if (k.get() == true) goto L5;
        f = r2;
    L5:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig logcat(boolean r2) {
        c = r2;
        if (k.get() == false) goto L7;
        ILog r3 = KLog.INSTANCE.getMLogImpl();
        if (r3 == null) goto L7;
        r3.logcatVisible(c);
    L7:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig processTag(@NotNull String r14) {
        Intrinsics.g(r14, "processTag");
        if (k.get() == true) goto L13;
        String r1 = f.a.a();
        if (r1 == null) goto L11;
        String r7 = kotlin.text.h.J(r1, ".", "-", false, 4, null);
        if (r7 == null) goto L11;
        String r0 = kotlin.text.h.J(r7, ":", "-", false, 4, null);
        if (r0 == null) goto L11;
    L12:
        g = r14 + "__" + r0;
    L11:
        r0 = "";
    L13:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig publicKey(@NotNull String r2) {
        Intrinsics.g(r2, "key");
        if (k.get() == true) goto L5;
        h = r2;
    L5:
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig setPriority(int r1) {
        j = r1;
        return this;
    }

    @Override // tv.athena.klog.api.ILogConfig
    @NotNull
    public ILogConfig singleLogMaxSize(int r2) {
        d = r2;
        if (k.get() == false) goto L5;
        tv.athena.klog.hide.writer.a.i.p(r2);
    L5:
        return this;
    }
}
