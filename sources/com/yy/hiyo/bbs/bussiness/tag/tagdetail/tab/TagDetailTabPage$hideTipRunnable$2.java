package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import com.yy.appbase.util.u;
import com.yy.appbase.widget.MarqueeTextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagDetailTabPage$hideTipRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ TagDetailTabPage this$0;

    TagDetailTabPage$hideTipRunnable$2(TagDetailTabPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(TagDetailTabPage r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(TagDetailTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (u.j(r1) == false) goto L5;
        return;
    L5:
        MarqueeTextView r2 = TagDetailTabPage.t3(r1).d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tipTv");
        com.yy.weight.extensions.k.E(r2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final TagDetailTabPage r0 = this.this$0;
        return new h(r0);
    }
}
