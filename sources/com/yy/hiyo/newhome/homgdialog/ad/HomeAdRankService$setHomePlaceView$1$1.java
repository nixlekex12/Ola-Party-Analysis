package com.yy.hiyo.newhome.homgdialog.ad;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class HomeAdRankService$setHomePlaceView$1$1 extends Lambda implements Function1<RecycleImageView, Unit> {
    final /* synthetic */ HomeAdRankService this$0;

    HomeAdRankService$setHomePlaceView$1$1(HomeAdRankService r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RecycleImageView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        i0 r3 = (i0) ServiceManagerProxy.getService(i0.class);
        GetEntryAndScoreTipsRes r0 = HomeAdRankService.d(this.this$0);
        if (r0 == null) goto L5;
        String r1 = r0.url;
    L6:
        r3.nO(r1);
        HomeAdRankService.l(this.this$0, "ad_ranking_click");
        return;
    L5:
        r1 = null;
        goto L6
    }
}
