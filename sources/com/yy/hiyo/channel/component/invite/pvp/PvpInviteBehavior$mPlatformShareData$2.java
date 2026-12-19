package com.yy.hiyo.channel.component.invite.pvp;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class PvpInviteBehavior$mPlatformShareData$2 extends Lambda implements Function0<com.yy.hiyo.channel.base.bean.invite.c> {
    final /* synthetic */ PvpInviteBehavior this$0;

    PvpInviteBehavior$mPlatformShareData$2(PvpInviteBehavior r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ String a() {
        return invoke$lambda$1$lambda$0();
    }

    private static final String invoke$lambda$1$lambda$0() {
        return "voice_room_enter_invite";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.channel.base.bean.invite.c invoke() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = new com.yy.hiyo.channel.base.bean.invite.c();
        r0.f(this.this$0.k());
        r0.e(((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).r0(new j()));
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.base.bean.invite.c invoke() {
        return invoke();
    }
}
