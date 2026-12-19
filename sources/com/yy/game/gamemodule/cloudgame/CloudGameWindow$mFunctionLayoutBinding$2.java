package com.yy.game.gamemodule.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import com.yy.game.databinding.q;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class CloudGameWindow$mFunctionLayoutBinding$2 extends Lambda implements Function0<q> {
    final /* synthetic */ CloudGameWindow this$0;

    CloudGameWindow$mFunctionLayoutBinding$2(CloudGameWindow r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final q invoke() {
        Context r1 = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "getContext()");
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L5
        return q.c(r4, null, false);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r2 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        return q.c(r2, null, false);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ q invoke() {
        return invoke();
    }
}
