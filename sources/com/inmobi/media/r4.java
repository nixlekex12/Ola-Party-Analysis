package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class r4 {
    public static final /* synthetic */ int a = 0;

    @JvmStatic
    @NotNull
    public static final List<String> a(@NotNull Context r9) {
        Intrinsics.checkNotNullParameter(r9, "context");
        ArrayList r0 = new ArrayList();
        String[] r1 = r9.databaseList();
        if (r1 != null) goto L5;
    L27:
        return r0;
    L5:
        if (r1.length != 0) goto L7;
        boolean r2 = true;
    L9:
        if ((!r2) == false) goto L27;
        int r3 = r1.length;
        int r5 = 0;
    L11:
        if (r5 >= r3) goto L27;
        String r6 = r1[r5];
        r5 = r5 + 1;
        Intrinsics.checkNotNullExpressionValue(r6, "dbName");
        if (new Regex("com\\.im_([0-9]+\\.){3}db").matches(r6) == false) goto L11;
        int r7 = n3.a;
        if (Intrinsics.c(r6, "com.im_10.7.5.db") == true) goto L11;
        File r8 = r9.getDatabasePath(r6);
        if (r8 != null) goto L19;
    L24:
        boolean r10 = true;
    L25:
        if (r10 == true) goto L11;
        r0.add(r6);
        goto L11
    L19:
        if (r8.exists() == false) goto L24;
        if (r9.deleteDatabase(r6) == true) goto L24;
        r10 = false;
        goto L25
    L7:
        r2 = false;
        goto L9
    }

    @JvmStatic
    public static final void a(@NotNull File r7) {
        Intrinsics.checkNotNullParameter(r7, "path");
    L19:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("r4", "TAG");
        Intrinsics.o("SDK encountered unexpected error in deleting directory; ", e.getMessage());
        return;
    L4:
        if (r7.exists() == false) goto L32;
        File[] r2 = r7.listFiles();     // Catch: Exception -> L19
        if (r2 == null) goto L16;
        int r3 = 0;
        int r4 = r2.length;     // Catch: Exception -> L19
    L8:
        if (r3 >= r4) goto L16;
        File r5 = r2[r3];     // Catch: Exception -> L19
        r3 = r3 + 1;     // Catch: Exception -> L19
        if (r5.isDirectory() == true) goto L11;
        if (r5.delete() == false) goto L8;
        Intrinsics.checkNotNullExpressionValue("r4", "TAG");     // Catch: Exception -> L19
        r5.getName();     // Catch: Exception -> L19
        goto L8
    L11:
        Intrinsics.checkNotNullExpressionValue(r5, "file");     // Catch: Exception -> L19
        a(r5);     // Catch: Exception -> L19
    L16:
        if (r7.delete() == false) goto L33;
        Intrinsics.checkNotNullExpressionValue("r4", "TAG");     // Catch: Exception -> L19
        r7.getName();     // Catch: Exception -> L19
        return;
    L33:
        return;
    }
}
