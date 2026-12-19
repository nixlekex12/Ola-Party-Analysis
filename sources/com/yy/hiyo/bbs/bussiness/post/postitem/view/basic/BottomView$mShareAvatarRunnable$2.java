package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import com.yy.weight.image.CircleImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class BottomView$mShareAvatarRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ BottomView this$0;

    BottomView$mShareAvatarRunnable$2(BottomView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(BottomView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(BottomView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (BottomView.L(r1) == true) goto L9;
        BottomView.P(r1);
        CircleImageView r0 = BottomView.M(r1);
        if (r0 != null) goto L7;
        Intrinsics.x("shareAvatar");
        r0 = null;
    L7:
        r0.startAnimation(BottomView.H(r1));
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
        final BottomView r0 = this.this$0;
        return new f(r0);
    }
}
