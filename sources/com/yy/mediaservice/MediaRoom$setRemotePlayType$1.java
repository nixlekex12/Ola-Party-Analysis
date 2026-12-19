package com.yy.mediaservice;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoom$setRemotePlayType$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $playType;
    final /* synthetic */ MediaRoom this$0;

    MediaRoom$setRemotePlayType$1(MediaRoom r1, int r2) {
        this.this$0 = r1;
        this.$playType = r2;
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
        r0.setRemotePlayType(this.$playType);
        Unit r1 = Unit.a;
    L9:
        com.yy.base.logger.m.l(MediaRoom.P0(this.this$0), "setRemotePlayType " + this.$playType + ", " + r1, new Object[0]);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
