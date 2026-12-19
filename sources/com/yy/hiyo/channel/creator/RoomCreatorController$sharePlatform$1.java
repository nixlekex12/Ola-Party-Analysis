package com.yy.hiyo.channel.creator;

import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class RoomCreatorController$sharePlatform$1 extends Lambda implements Function1<com.yy.hiyo.channel.base.bean.invite.c, Unit> {
    final /* synthetic */ com.yy.hiyo.share.base.a $data;
    final /* synthetic */ RoomCreatorController this$0;

    RoomCreatorController$sharePlatform$1(RoomCreatorController r1, com.yy.hiyo.share.base.a r2) {
        this.this$0 = r1;
        this.$data = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.channel.base.bean.invite.c r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.yy.hiyo.channel.base.bean.invite.c r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        RoomCreatorController.EO(this.this$0).g(this.$data.b(), r3);
        RoomTrack.INSTANCE.onCreateRoomShareClick(String.valueOf(this.$data.b()), String.valueOf(r3.c().r));
    }
}
