package com.yy.hiyo.bbs.home.header;

import android.view.View;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class FollowHeaderView$registerViewType$1$onBindViewHolder$1 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ com.yy.hiyo.bbs.home.bean.b $item;
    final /* synthetic */ d this$0;

    FollowHeaderView$registerViewType$1$onBindViewHolder$1(com.yy.hiyo.bbs.home.bean.b r1, d r2) {
        this.$item = r1;
        this.this$0 = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        e.a.d(this.$item);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_module_click"));
        com.yy.hiyo.bbs.base.a.a.p(this.$item.b().c(), d.r(this.this$0));
    }
}
