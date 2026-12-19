package com.yy.hiyo.channel.plugins.party3d.guide.pretendshop;

import com.yy.appbase.popmanager.c;
import com.yy.base.utils.d1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class Party3dBottomBtnGuideHepler$Companion$show$2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ int $key;

    Party3dBottomBtnGuideHepler$Companion$show$2(int r1) {
        this.$key = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r3) {
        if (this.$key != c.a.b()) goto L5;
        String r4 = "key_3d_mic_guide_s";
    L6:
        d1.u(r4, true);
        return;
    L5:
        r4 = "key_3d_pretend_shop_guide_s";
        goto L6
    }
}
