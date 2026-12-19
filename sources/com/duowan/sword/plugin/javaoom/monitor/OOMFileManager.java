package com.duowan.sword.plugin.javaoom.monitor;

import android.os.StatFs;
import com.duowan.sword.plugin.t;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class OOMFileManager {

    @NotNull
    public static final OOMFileManager a = null;
    private static Function1<? super String, ? extends File> b;
    private static String c;
    private static String d;

    @NotNull
    private static final j e = null;

    @NotNull
    private static final j f = null;

    @NotNull
    private static final j g = null;

    @NotNull
    private static final j h = null;

    @NotNull
    private static final j i = null;

    static {
        a = new OOMFileManager();
        e = k.b(OOMFileManager$rootDir$2.INSTANCE);
        f = k.b(OOMFileManager$hprofAnalysisDir$2.INSTANCE);
        g = k.b(OOMFileManager$manualDumpDir$2.INSTANCE);
        h = k.b(OOMFileManager$threadDumpDir$2.INSTANCE);
        i = k.b(OOMFileManager$fdDumpDir$2.INSTANCE);
    }

    private OOMFileManager() {
    }

    public static final /* synthetic */ Function1 a() {
        return b;
    }

    public static final /* synthetic */ String b() {
        return d;
    }

    @JvmStatic
    @NotNull
    public static final File c(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "dumpDir");
        File r0 = new File(r2, "dump.txt");
        r2.mkdirs();
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final File d(@NotNull Date r4) {
        Intrinsics.checkNotNullParameter(r4, "date");
        String r5 = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(r4);
        File r1 = g();
        String r2 = c;
        if (r2 != null) goto L5;
        Intrinsics.x("mPrefix");
        r2 = null;
    L5:
        File r0 = new File(r1, r2 + r5 + ".hprof");
        g().mkdirs();
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final File e(@NotNull Date r4) {
        Intrinsics.checkNotNullParameter(r4, "date");
        String r5 = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(r4);
        File r1 = g();
        String r2 = c;
        if (r2 != null) goto L5;
        Intrinsics.x("mPrefix");
        r2 = null;
    L5:
        File r0 = new File(r1, r2 + r5 + ".json");
        g().mkdirs();
        return r0;
    }

    @NotNull
    public static final File f() {
        return (File) i.getValue();
    }

    @NotNull
    public static final File g() {
        return (File) f.getValue();
    }

    @NotNull
    public static final File h() {
        return (File) g.getValue();
    }

    @NotNull
    public static final File j() {
        return (File) h.getValue();
    }

    @JvmStatic
    public static final void k(@Nullable String r1) {
        if (r1 == null) goto L4;
        d = r1;
    L4:
        c = t.l + "_";
    }

    @JvmStatic
    public static final void l(@NotNull Function1<? super String, ? extends File> r1) {
        Intrinsics.checkNotNullParameter(r1, "rootDirInvoker");
        b = r1;
        c = t.l + "_";
    }

    @JvmStatic
    public static final boolean m() {
        StatFs r0 = new StatFs(g().getCanonicalPath());
        if ((r0.getBlockSizeLong() * ((long) r0.getAvailableBlocks())) <= 1258291.2d) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final File i() {
        return (File) e.getValue();
    }
}
