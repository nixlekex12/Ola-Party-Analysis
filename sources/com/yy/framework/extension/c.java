package com.yy.framework.extension;

import android.content.Context;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JvmName
@SourceDebugExtension
public final class c {

    @NotNull
    private static final a a = null;

    @JvmField
    @NotNull
    public static a b;

    static {
        a r0 = new b();
        a = r0;
        b = r0;
    }

    public static /* synthetic */ void a(Context r0, Exception r1) {
        b(r0, r1);
    }

    private static final void b(Context r1, Exception r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "e");
        com.yy.base.a.c("ViewBindingUtils", "Error inflating view", new Object[]{r2});
    }
}
