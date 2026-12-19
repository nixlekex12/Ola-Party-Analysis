package com.duowan.sword.plugin;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class PluginFileManager {

    @NotNull
    public static final PluginFileManager a = null;

    @NotNull
    private static String b;

    @NotNull
    private static final kotlin.j c = null;

    static {
        a = new PluginFileManager();
        b = t.l + "_";
        c = kotlin.k.b(PluginFileManager$rootDir$2.INSTANCE);
    }

    private PluginFileManager() {
    }

    @JvmStatic
    public static final void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "relativelyDir");
        File r0 = new File(a.e(), r4);
        if (r0.exists() == true) goto L5;
        return;
    L5:
        if (r0.isDirectory() == false) goto L18;
        File[] r5 = r0.listFiles();
        if (r5 == null) goto L19;
        int r1 = 0;
        int r2 = r5.length;
    L9:
        if (r1 >= r2) goto L20;
        File r3 = r5[r1];
        if (r3.isFile() == false) goto L13;
        r3.delete();
    L13:
        r1 = r1 + 1;
        goto L9
    L20:
        return;
    L19:
        return;
    }

    @JvmStatic
    @NotNull
    public static final File b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "relativelyDir");
        File r0 = new File(a.e(), r2);
        r0.mkdirs();
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final File c(@NotNull String r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "relativelyDir");
        Intrinsics.checkNotNullParameter(r2, "fileName");
        File r3 = b(r1);
        File r0 = new File(r3, r2);
        r3.mkdirs();
        return r0;
    }

    @JvmStatic
    @NotNull
    public static final File d(@NotNull String r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "relativelyDir");
        Intrinsics.checkNotNullParameter(r2, "fileName");
        File r3 = b(r1);
        File r0 = new File(r3, r2);
        r3.mkdirs();
        return r0;
    }

    @NotNull
    public final File e() {
        return (File) c.getValue();
    }
}
