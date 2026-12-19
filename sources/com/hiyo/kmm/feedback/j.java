package com.hiyo.kmm.feedback;

import android.annotation.SuppressLint;
import android.content.Context;
import com.hiyo.kmm.feedback.internal.FeedbackCore;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@SuppressLint({"StaticFieldLeak"})
public final class j {

    @NotNull
    public static final j a = null;
    public static Context b;

    static {
        a = new j();
    }

    private j() {
    }

    @JvmStatic
    public static final void b(@NotNull Context r1, @Nullable File r2, @NotNull e r3) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r3, "config");
        if (r2 != null) goto L5;
    L7:
        j r4 = a;
        Context r5 = r1.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context.applicationContext");
        r4.d(r5);
        FeedbackCore.a.s(r3);
        return;
    L5:
        if (r2.isDirectory() == false) goto L7;
        com.hiyo.kmm.feedback.internal.bridge.c.a.k(r2);
        goto L7
    }

    @JvmStatic
    public static final void c(@NotNull k r1, @Nullable d r2) {
        Intrinsics.checkNotNullParameter(r1, "params");
        FeedbackCore.a.x(r1, r2);
    }

    @NotNull
    public final Context a() {
        Context r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("appContent");
        return null;
    }

    public final void d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }
}
