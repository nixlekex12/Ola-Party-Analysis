package com.yy.base.memoryrecycle.views;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Runnable {
    private final int a;

    @NotNull
    private final Object b;

    @NotNull
    private final WeakReference<View> c;

    public l(@NotNull View r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        this.a = r3;
        this.b = r4;
        this.c = new WeakReference(r2);
    }

    @Override // java.lang.Runnable
    public void run() {
        View r0 = this.c.get();     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.setTag(this.a, this.b);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.yy.base.a.d("ViewSetTagRunnable", e);
    }
}
