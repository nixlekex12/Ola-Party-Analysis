package com.yy.voice.yyvoicemanager.yyvoicesdk;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    @Nullable
    private d a;

    public f(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        com.yy.voice.yyvoicemanager.b.f(new e(this, r2));
    }

    public static /* synthetic */ void a(f r0, Context r1) {
        b(r0, r1);
    }

    private static final void b(f r1, Context r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$context");
        r1.a = new d(r2);
    }
}
