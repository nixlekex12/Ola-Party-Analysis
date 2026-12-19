package com.yy.mediaservice;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoom$setATHRtcVideoTransConfig$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ tv.athena.live.basesdk.config.a $config;
    final /* synthetic */ MediaRoom this$0;

    MediaRoom$setATHRtcVideoTransConfig$1(MediaRoom r1, tv.athena.live.basesdk.config.a r2) {
        this.this$0 = r1;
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
        Integer r1 = null;
        if (r0 == null) goto L8;
        r1 = r0.setATHRtcVideoTransConfig(null);
    L8:
        com.yy.base.logger.m.l(MediaRoom.P0(this.this$0), "setATHRtcVideoTransConfig " + r1, new Object[0]);
    }
}
