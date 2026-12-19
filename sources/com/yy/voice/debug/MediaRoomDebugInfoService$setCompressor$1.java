package com.yy.voice.debug;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoomDebugInfoService$setCompressor$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<Float> $value;
    final /* synthetic */ MediaRoomDebugInfoService this$0;

    MediaRoomDebugInfoService$setCompressor$1(MediaRoomDebugInfoService r1, List<Float> r2) {
        this.this$0 = r1;
        this.$value = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MediaRoomDebugInfoService r0 = this.this$0;
        MediaRoomDebugInfoService.n(r0, MediaRoomDebugInfoService.b(r0), this.$value);
    }
}
