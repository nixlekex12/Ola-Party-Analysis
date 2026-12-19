package com.yy.hiyo.channel.component.channellist.content.manager;

import com.yy.hiyo.channel.base.bean.AcrossRecommendInfo;
import com.yy.hiyo.channel.component.channellist.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class AcrossRecommendDrawerContentManager$3 extends Lambda implements Function1<AcrossRecommendInfo, Unit> {
    final /* synthetic */ g $drawerListener;
    final /* synthetic */ a this$0;

    AcrossRecommendDrawerContentManager$3(g r1, a r2) {
        this.$drawerListener = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AcrossRecommendInfo r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull AcrossRecommendInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        g r0 = this.$drawerListener;
        if (r0 == null) goto L5;
        r0.ka(8388613);
    L5:
        a.a(null, r3);
    }
}
