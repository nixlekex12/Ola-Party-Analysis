package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class UtilsKt$exitCurrentAndCreateRoom$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ j $curChannel;
    final /* synthetic */ GameInfo $gameInfo;
    final /* synthetic */ InviteNotify $notify;
    final /* synthetic */ WorldFightingService $this_exitCurrentAndCreateRoom;

    public static final class a implements EnterParam.d {
        final /* synthetic */ WorldFightingService a;
        final /* synthetic */ InviteNotify b;

        a(WorldFightingService r1, InviteNotify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r3, @Nullable String r4) {
            m.d("WorldFightingService", "create my room failed code: " + r3 + " , msg: " + r4, new Object[0]);
            ToastUtils.r(x0.k(R.string.tips_can_not_accept_invite_by_unknown));
            UtilsKt.k(this.a, this.b, 3);
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
            m.l("WorldFightingService", "create my room succeed.", new Object[0]);
            this.a.f().setSendAcceptInviteEvent(new c(this.b));
        }
    }

    UtilsKt$exitCurrentAndCreateRoom$1(j r1, WorldFightingService r2, GameInfo r3, InviteNotify r4) {
        this.$curChannel = r1;
        this.$this_exitCurrentAndCreateRoom = r2;
        this.$gameInfo = r3;
        this.$notify = r4;
        super(1);
    }

    public static /* synthetic */ void a(WorldFightingService r0, GameInfo r1, a r2, boolean r3) {
        invoke$lambda$0(r0, r1, r2, r3);
    }

    private static final void invoke$lambda$0(WorldFightingService r2, GameInfo r3, a r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "$this_exitCurrentAndCreateRoom");
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        Intrinsics.checkNotNullParameter(r4, "$createRoomCallback");
        m.l("WorldFightingService", "exit current room.", new Object[0]);
        UtilsKt.b(r2, r3, r4);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        m.l("WorldFightingService", "my room is unoccupied: " + r5, new Object[0]);
        if (r5 == false) goto L8;
        final a r6 = new a(this.$this_exitCurrentAndCreateRoom, this.$notify);
        if (this.$curChannel != null) goto L7;
        UtilsKt.b(this.$this_exitCurrentAndCreateRoom, this.$gameInfo, r6);
        return;
    L7:
        t r0 = (t) ServiceManagerProxy.getService(t.class);
        final WorldFightingService r1 = this.$this_exitCurrentAndCreateRoom;
        final GameInfo r2 = this.$gameInfo;
        r0.ke(new e(r1, r2, r6));
        return;
    L8:
        ToastUtils.r(x0.k(R.string.tips_can_not_accept_invite_by_unknown));
        UtilsKt.k(this.$this_exitCurrentAndCreateRoom, this.$notify, 3);
    }
}
