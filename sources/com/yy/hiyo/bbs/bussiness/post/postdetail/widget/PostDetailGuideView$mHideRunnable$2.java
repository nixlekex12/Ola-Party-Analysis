package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class PostDetailGuideView$mHideRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ PostDetailGuideView this$0;

    PostDetailGuideView$mHideRunnable$2(PostDetailGuideView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PostDetailGuideView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(PostDetailGuideView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hide();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final PostDetailGuideView r0 = this.this$0;
        return new f(r0);
    }
}
