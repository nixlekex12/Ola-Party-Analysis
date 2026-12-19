package com.yy.mediaservice;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoom$setSubscribeVideoTransId$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $subTransId;
    final /* synthetic */ String $uid;
    final /* synthetic */ MediaRoom this$0;

    MediaRoom$setSubscribeVideoTransId$1(MediaRoom r1, String r2, int r3) {
        this.this$0 = r1;
        this.$uid = r2;
        this.$subTransId = r3;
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
        Integer r1 = r0.setSubscribeVideoTransId(this.$uid, this.$subTransId);
    L9:
        com.yy.base.logger.m.l(MediaRoom.P0(this.this$0), "setSubscribeVideoTransId " + this.$uid + ", " + this.$subTransId + ", " + r1, new Object[0]);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
