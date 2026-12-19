package com.yy.architecture;

import androidx.lifecycle.h0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DefaultRouterPageKt$viewModels$1 extends Lambda implements Function0<h0> {
    final /* synthetic */ DefaultRouterPage $this_viewModels;

    public DefaultRouterPageKt$viewModels$1(DefaultRouterPage r1) {
        this.$this_viewModels = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final h0 invoke() {
        return this.$this_viewModels.getViewModelStore();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ h0 invoke() {
        return invoke();
    }
}
