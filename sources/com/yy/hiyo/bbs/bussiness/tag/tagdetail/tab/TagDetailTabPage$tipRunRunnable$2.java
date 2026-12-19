package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import com.live.party.R;
import com.yy.appbase.util.u;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class TagDetailTabPage$tipRunRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ TagDetailTabPage this$0;

    TagDetailTabPage$tipRunRunnable$2(TagDetailTabPage r1) {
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
        if (r0.getVisibility() != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        TagDetailTabPage.t3(r2).d.setText(x0.k(R.string.tips_tag_detail_tip));
        TagDetailTabPage.t3(r2).d.requestFocus();
        return;
    L12:
        return;
    L8:
        r1 = false;
        goto L9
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
        return new j(r0);
    }
}
