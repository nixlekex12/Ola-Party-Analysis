package com.yy.mediaservice;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class StreamingService$setMirrorMode$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $mirror;
    final /* synthetic */ StreamingService this$0;

    StreamingService$setMirrorMode$1(boolean r1, StreamingService r2) {
        this.$mirror = r1;
        this.this$0 = r2;
        super(0);
    }

    public static /* synthetic */ void a(int r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(int r1) {
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r0 == null) goto L6;
        r0.setLocalVideoMirrorMode(r1);
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (this.$mirror == false) goto L5;
        final int r0 = 1;
    L6:
        int r3 = StreamingService.s(this.this$0);
        if (r3 == 1) goto L16;
        if (r3 != 2) goto L10;
        com.yy.mediaservice.room.a r1 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r1 == null) goto L21;
        r1.setLocalVideoMirrorMode(r0);
        return;
    L21:
        return;
    L10:
        if (r3 != 3) goto L24;
        StreamingService.d(this.this$0).add(new a1(r0));
        return;
    L24:
        return;
    L16:
        com.yy.mediaservice.rtccomponent.e r2 = StreamingService.l(this.this$0).c();
        if (r2 == null) goto L23;
        r2.setLocalVideoMirrorMode(r0);
        return;
    L23:
        return;
    L5:
        r0 = 2;
        goto L6
    }
}
