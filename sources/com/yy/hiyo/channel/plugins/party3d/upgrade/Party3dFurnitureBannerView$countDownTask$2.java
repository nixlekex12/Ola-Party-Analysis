package com.yy.hiyo.channel.plugins.party3d.upgrade;

import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.weight.extensions.k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class Party3dFurnitureBannerView$countDownTask$2 extends Lambda implements Function0<i> {
    final /* synthetic */ Party3dFurnitureBannerView this$0;

    Party3dFurnitureBannerView$countDownTask$2(Party3dFurnitureBannerView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(Party3dFurnitureBannerView r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Party3dFurnitureBannerView r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        YYTextView r0 = Party3dFurnitureBannerView.u3(r6).d;
        StringBuilder r1 = new StringBuilder();
        Party3dFurnitureBannerView.w3(r6, Party3dFurnitureBannerView.v3(r6) - 1);
        r1.append(Party3dFurnitureBannerView.v3(r6));
        r1.append('s');
        r0.setText(r1.toString());
        if (Party3dFurnitureBannerView.v3(r6) > 0) goto L6;
        Party3dFurnitureBannerView.y3(r6);
        k.E(r6);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final i invoke() {
        final Party3dFurnitureBannerView r0 = this.this$0;
        return u.j(new c(r0), 1000, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ i invoke() {
        return invoke();
    }
}
