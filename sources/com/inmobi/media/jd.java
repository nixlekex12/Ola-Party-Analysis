package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class jd {

    @NotNull
    public static final jd a = null;

    @Nullable
    public static final t6 b = null;
    public static int c;

    @Nullable
    public static Integer d;

    static {
        a = new jd();
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        t6 r1 = null;
    L6:
        b = r1;
        c = -1;
        return;
    L5:
        r1 = t6.b.a(r0, "imtelemetrydboverflow");
        goto L6
    }

    public jd() {
    }

    @WorkerThread
    public final int a() {
        if (c != (-1)) goto L10;
        t6 r0 = b;
        int r1 = 0;
        if (r0 == null) goto L8;
        r1 = r0.a("count", 0);
    L8:
        c = r1;
    L10:
        return c;
    }
}
