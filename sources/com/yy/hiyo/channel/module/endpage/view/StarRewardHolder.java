package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarInfoVM;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class StarRewardHolder {

    @NotNull
    private final YYPlaceHolderView a;

    public StarRewardHolder(@NotNull YYPlaceHolderView r3, @NotNull final StarInfoVM r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        this.a = r3;
        r4.df().j(r4.mo770getLifeCycleOwner(), new c(r4, this));
    }

    public static /* synthetic */ void a(StarInfoVM r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(StarInfoVM r0, StarRewardHolder r1, com.yy.hiyo.channel.module.endpage.viewmodel.f r2) {
        c(r0, r1, r2);
    }

    private static final void c(final StarInfoVM r9, StarRewardHolder r10, com.yy.hiyo.channel.module.endpage.viewmodel.f r11) {
        Intrinsics.checkNotNullParameter(r9, "$viewModel");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (com.yy.appbase.extension.a.a(r9.ef().f()) == true) goto L6;
        return;
    L6:
        if ((!r11.a().isEmpty()) == false) goto L8;
        Context r4 = r10.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "holder.context");
        StarRewardInfoView r12 = new StarRewardInfoView(r4, null, 0, 6, null);
        r10.a.c(r12);
        r12.setViewModel(r9);
        r12.setOnClickListener(new StarRewardHolder$1$1(r9));
    L9:
        r9.m765if();
        return;
    L8:
        Context r3 = r10.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "holder.context");
        final EndRowView r0 = new EndRowView(r3, null, 0, 6, null);
        r10.a.c(r0);
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(b.a(r11.c())).q(R.drawable.ic_star_reward, com.yy.weight.span.d.a(CommonExtensionsKt.d(14).intValue(), CommonExtensionsKt.d(14).intValue()), com.yy.weight.span.c.f().d(CommonExtensionsKt.d(4).intValue()).h(CommonExtensionsKt.d(4).intValue())).q(R.drawable.ico_end_page_arrow, com.yy.weight.span.d.a(CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(10).intValue()), com.yy.weight.span.c.f()).h(new StarRewardHolder$1$2(r0));
        r0.setOnClickListener(new d(r9));
        goto L9
    }

    private static final void e(StarInfoVM r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewModel");
        com.yy.hiyo.channel.module.endpage.viewmodel.f r2 = r0.df().f();
        if (r2 == null) goto L8;
        String r3 = r2.b();
        if (r3 == null) goto L9;
        r0.Ze(r3);
        r0.hf();
        return;
    L9:
        return;
    }

    @NotNull
    public final YYPlaceHolderView d() {
        return this.a;
    }
}
