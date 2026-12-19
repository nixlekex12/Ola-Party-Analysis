package com.yy.architecture;

import androidx.lifecycle.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DefaultRouterPageKt$viewModels$factoryPromise$1 extends Lambda implements Function0<f0.b> {
    final /* synthetic */ DefaultRouterPage $this_viewModels;

    public DefaultRouterPageKt$viewModels$factoryPromise$1(DefaultRouterPage r1) {
        this.$this_viewModels = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final f0.b invoke() {
        return this.$this_viewModels.getMDefaultFactory();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ f0.b invoke() {
        return invoke();
    }
}
