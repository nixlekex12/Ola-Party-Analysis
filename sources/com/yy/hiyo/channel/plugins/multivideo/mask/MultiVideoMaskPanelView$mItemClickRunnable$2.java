package com.yy.hiyo.channel.plugins.multivideo.mask;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class MultiVideoMaskPanelView$mItemClickRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ MultiVideoMaskPanelView this$0;

    MultiVideoMaskPanelView$mItemClickRunnable$2(MultiVideoMaskPanelView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(MultiVideoMaskPanelView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(MultiVideoMaskPanelView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isAttachToWindow() == true) goto L5;
        return;
    L5:
        if (MultiVideoMaskPanelView.uc(r2) != 0) goto L10;
        MultiVideoMaskPanelView.a r3 = r2.getMItemClickListener();
        if (r3 == null) goto L18;
        r3.c();
        return;
    L18:
        return;
    L10:
        if (MultiVideoMaskPanelView.uc(r2) > 0) goto L12;
        return;
    L12:
        if (MultiVideoMaskPanelView.uc(r2) >= r2.getMAdapter().s().size()) goto L21;
        MultiVideoMaskPanelView.a r0 = r2.getMItemClickListener();
        if (r0 == null) goto L22;
        Object r4 = r2.getMAdapter().s().get(MultiVideoMaskPanelView.uc(r2));
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        r0.a((com.yy.hiyo.videoeffect.orangefilter.data.b) r4);
        return;
    L22:
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final MultiVideoMaskPanelView r0 = this.this$0;
        return new f(r0);
    }
}
