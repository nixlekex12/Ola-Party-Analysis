package com.yy.hiyo.camera.album.extensions;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class y {
    public static final boolean a(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.isDirectory() == true) goto L5;
    L7:
        return false;
    L5:
        if (new File(r2, ".nomedia").exists() == false) goto L7;
        return true;
    }

    public static final boolean b(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
    L4:
        if (a(r2) == true) goto L5;
        r2 = r2.getParentFile();
        if (r2 == null) goto L12;
        if (Intrinsics.c(r2.getAbsolutePath(), "/") == false) goto L4;
        return false;
    L12:
        return false;
    L5:
        return true;
    }

    public static final int c(@NotNull File r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        File[] r9 = r7.listFiles();
        if (r9 == null) goto L21;
        ArrayList r1 = new ArrayList();
        int r2 = r9.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L17;
        File r4 = r9[r3];
        boolean r5 = true;
        if (r8 == false) goto L10;
    L13:
        if (r5 == false) goto L15;
        r1.add(r4);
    L15:
        r3 = r3 + 1;
        goto L5
    L10:
        if (r4.isHidden() == false) goto L13;
        r5 = false;
        goto L13
    L17:
        return r1.size();
    L21:
        return 0;
    }

    private static final int d(File r5, boolean r6) {
        if (r5.exists() == false) goto L16;
        File[] r7 = r5.listFiles();
        if (r7 == null) goto L16;
        int r0 = r7.length;
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L22;
        File r3 = r7[r1];
        if (r3.isDirectory() == false) goto L12;
        Intrinsics.checkNotNullExpressionValue(r3, "file");
        r2 = (r2 + 1) + d(r3, r6);
    L15:
        r1 = r1 + 1;
        goto L7
    L12:
        if (r3.isHidden() == false) goto L14;
        if (r6 == false) goto L15;
    L14:
        r2 = r2 + 1;
        goto L15
    L22:
        return r2;
    L16:
        return -1;
    }

    private static final long e(File r7, boolean r8) {
        long r1 = 0;
        if (r7.exists() == false) goto L19;
        File[] r0 = r7.listFiles();
        if (r0 == null) goto L19;
        int r3 = 0;
        int r4 = r0.length;
    L7:
        if (r3 >= r4) goto L19;
        if (r0[r3].isDirectory() == false) goto L13;
        File r5 = r0[r3];
        Intrinsics.checkNotNullExpressionValue(r5, "files[i]");
        long r6 = e(r5, r8);
    L11:
        r1 = r1 + r6;
    L18:
        r3 = r3 + 1;
        goto L7
    L13:
        if (r0[r3].isHidden() == false) goto L15;
    L16:
        if (r8 == false) goto L18;
    L17:
        r6 = r0[r3].length();
        goto L11
    L15:
        if (r7.isHidden() == false) goto L17;
    L19:
        return r1;
    }

    public static final int f(@NotNull File r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isDirectory() == true) goto L7;
        return 1;
    L7:
        return d(r1, r2);
    }

    public static final long g(@NotNull File r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isDirectory() == false) goto L6;
        return e(r1, r2);
    L6:
        return r1.length();
    }

    public static final boolean h(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        String r0 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r0, "absolutePath");
        if (c0.y(r0) == true) goto L14;
        String r1 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r1, "absolutePath");
        if (c0.G(r1) == true) goto L14;
        String r3 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r3, "absolutePath");
        if (c0.x(r3) == true) goto L14;
        String r4 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r4, "absolutePath");
        if (c0.C(r4) == true) goto L14;
        String r5 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "absolutePath");
        if (c0.D(r5) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public static final com.yy.hiyo.camera.album.models.b i(@NotNull File r10) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        String r2 = r10.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "absolutePath");
        String r3 = r10.getName();
        Intrinsics.checkNotNullExpressionValue(r3, "name");
        return new com.yy.hiyo.camera.album.models.b(r2, r3, new File(r10.getAbsolutePath()).isDirectory(), 0, r10.length(), r10.lastModified());
    }
}
