package com.yy.voice.debug;

import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoomDebugInfoService$clearStreamInfo$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ MediaRoomDebugInfoService this$0;

    MediaRoomDebugInfoService$clearStreamInfo$1(MediaRoomDebugInfoService r1) {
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
        r.H(this.this$0.getData().getDebugInfoList(), AnonymousClass1.INSTANCE);
    }
}
