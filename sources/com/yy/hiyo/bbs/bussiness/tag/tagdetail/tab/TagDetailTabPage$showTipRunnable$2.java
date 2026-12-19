package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import com.yy.appbase.util.u;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.utils.d1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagDetailTabPage$showTipRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ TagDetailTabPage this$0;

    TagDetailTabPage$showTipRunnable$2(TagDetailTabPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(TagDetailTabPage r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(TagDetailTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (u.j(r2) == false) goto L5;
        return;
    L5:
        MarqueeTextView r0 = TagDetailTabPage.t3(r2).d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tipTv");
        com.yy.weight.extensions.k.Y(r0);
        TagDetailTabPage.t3(r2).d.setSelected(true);
        TagDetailTabPage.t3(r2).d.requestFocus();
        d1.u("key_tag_tip", false);
        com.yy.base.taskexecutor.u.X(TagDetailTabPage.y3(r2), 1000);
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
        return new i(r0);
    }
}
