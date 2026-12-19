package com.yy.voice.debug;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class MediaRoomDebugInfoService$addStreamInfo$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $identityId;
    final /* synthetic */ HashMap<MediaDebugInfoKey, String> $mediaDebugInfo;
    final /* synthetic */ MediaRoomDebugInfoService this$0;

    MediaRoomDebugInfoService$addStreamInfo$1(MediaRoomDebugInfoService r1, String r2, HashMap<MediaDebugInfoKey, String> r3) {
        this.this$0 = r1;
        this.$identityId = r2;
        this.$mediaDebugInfo = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String r0 = MediaRoomDebugInfoService.f(this.this$0, this.$identityId);
        Iterator<HashMap<MediaDebugInfoKey, String>> r1 = this.this$0.getData().getDebugInfoList().iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L9;
        if (Intrinsics.c(r0, r1.next().get(MediaDebugInfoKey.IDENTITY)) == true) goto L10;
        r2 = r2 + 1;
    L10:
        if (r2 < 0) goto L12;
        HashMap<MediaDebugInfoKey, String> r3 = this.this$0.getData().getDebugInfoList().get(r2);
        r3.putAll(this.$mediaDebugInfo);
        this.this$0.getData().getDebugInfoList().set(r2, r3);
        return;
    L12:
        com.yy.base.event.kvo.list.a<HashMap<MediaDebugInfoKey, String>> r4 = this.this$0.getData().getDebugInfoList();
        HashMap<MediaDebugInfoKey, String> r5 = new HashMap(this.$mediaDebugInfo);
        r5.put(MediaDebugInfoKey.IDENTITY, r0);
        r4.add(r5);
        return;
    L9:
        r2 = -1;
        goto L10
    }
}
