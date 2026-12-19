package com.yy.mediaservice;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class MediaRoom$unsubscribeAllOtherRoomVoice$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ MediaRoom this$0;

    MediaRoom$unsubscribeAllOtherRoomVoice$1(MediaRoom r1) {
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
        Iterator r0 = MediaRoom.O0(this.this$0).entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L16;
        Map.Entry r1 = (Map.Entry) r0.next();
        String r2 = (String) r1.getKey();
        Iterator r3 = ((Set) r1.getValue()).iterator();
    L10:
        if (r3.hasNext() == false) goto L7;
        long r4 = ((Number) r3.next()).longValue();
        com.yy.mediaservice.rtccomponent.c r5 = MediaRoom.s0(this.this$0);
        if (r5 == null) goto L14;
        Integer r6 = r5.removeSubscribe(r2, String.valueOf(r4));
    L15:
        com.yy.base.logger.m.l(MediaRoom.P0(this.this$0), "unsubscribe " + r2 + ' ' + r4 + ' ' + r6, new Object[0]);
        goto L10
    L14:
        r6 = null;
        goto L15
    L16:
        MediaRoom.O0(this.this$0).clear();
    }
}
