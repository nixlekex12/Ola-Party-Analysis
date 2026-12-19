package com.yy.webservice.webpanel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class WebPanelView$hideProgressTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ WebPanelView this$0;

    WebPanelView$hideProgressTask$2(WebPanelView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(WebPanelView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(WebPanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hideProgress();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final WebPanelView r0 = this.this$0;
        return new d(r0);
    }
}
