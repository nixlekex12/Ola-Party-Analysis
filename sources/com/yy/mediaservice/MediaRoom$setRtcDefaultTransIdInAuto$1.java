package com.yy.mediaservice;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoom$setRtcDefaultTransIdInAuto$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $defaultTransIdInAuto;
    final /* synthetic */ MediaRoom this$0;

    MediaRoom$setRtcDefaultTransIdInAuto$1(MediaRoom r1, int r2) {
        this.this$0 = r1;
        this.$defaultTransIdInAuto = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (this.this$0.n1() == false) goto L5;
        return;
    L5:
        com.yy.mediaservice.rtccomponent.e r0 = MediaRoom.L0(this.this$0);
        if (r0 == null) goto L8;
        Integer r1 = r0.setRtcDefaultTransIdInAuto(this.$defaultTransIdInAuto);
    L9:
        com.yy.base.logger.m.l(MediaRoom.P0(this.this$0), "setRtcDefaultTransIdInAuto " + this.$defaultTransIdInAuto + ", " + r1, new Object[0]);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
