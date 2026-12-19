package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class s7 {
    @WorkerThread
    public static final void a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "filePath");
        File r0 = new File(r1);
        if (r0.exists() == true) goto L5;
        return;
    L5:
        if (r0.delete() == false) goto L9;
        r0.getName();
        return;
    }

    public static final <T> void a(@NotNull List<? extends T> r1, @NotNull Function1<? super T, Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "action");
        Iterator<T> r3 = kotlin.collections.r.e0(r1).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.invoke(r3.next());
        goto L4
    }

    @WorkerThread
    public static final boolean a(@NotNull String r1, @NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "filePath");
        a(r3);     // Catch: Throwable -> L5
        File r4 = new File(r3);     // Catch: Throwable -> L5
        r4.createNewFile();     // Catch: Throwable -> L5
        FileOutputStream r5 = new FileOutputStream(r4);     // Catch: Throwable -> L5
        byte[] r6 = r2.getBytes(kotlin.text.b.b);     // Catch: Throwable -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "(this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L5
        r5.write(r6);     // Catch: Throwable -> L5
        r5.close();     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }
}
