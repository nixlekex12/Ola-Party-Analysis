package com.yy.hiyo.channel.plugins.radio.lunmic.roomfollow;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.l7;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.follow.room.RoomFollowData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicRoomFollowPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @Nullable
    private Runnable h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ LoopMicRoomFollowPresenter a;

        b(LoopMicRoomFollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L5;
        L7:
            m.l("LoopMicRoomFollowPresenter", "getUserInfo is Empty", new Object[0]);
            return;
        L5:
            if ((!r3.isEmpty()) == false) goto L7;
            LoopMicRoomFollowPresenter r0 = this.a;
            String r4 = r3.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r4, "userInfoKSList[0].avatar");
            LoopMicRoomFollowPresenter.kf(r0, r4);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<RoomFollowData> {
        final /* synthetic */ LoopMicRoomFollowPresenter a;

        c(LoopMicRoomFollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(RoomFollowData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull RoomFollowData r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            boolean r5 = true;
            if (r3.getFollowStatus() == 1) goto L15;
            String r6 = this.a.Ze().baseInfo.roomAvatar;
            if (r6 != null) goto L7;
        L10:
            LoopMicRoomFollowPresenter r7 = this.a;
            if (r5 == false) goto L13;
            LoopMicRoomFollowPresenter.lf(r7, r7.Ze().baseInfo.ownerUid);
            return;
        L13:
            String r8 = r7.Ze().baseInfo.roomAvatar;
            Intrinsics.checkNotNullExpressionValue(r8, "channelDetailInfo.baseInfo.roomAvatar");
            LoopMicRoomFollowPresenter.kf(r7, r8);
            return;
        L7:
            if (r6.length() == 0) goto L10;
            r5 = false;
            goto L10
        }
    }

    static {
        i = new a(null);
    }

    public LoopMicRoomFollowPresenter() {
    }

    public static /* synthetic */ void jf(LoopMicRoomFollowPresenter r0, com.yy.appbase.roomfloat.c r1) {
        nf(r0, r1);
    }

    public static final /* synthetic */ void kf(LoopMicRoomFollowPresenter r0, String r1) {
        r0.mf(r1);
    }

    public static final /* synthetic */ void lf(LoopMicRoomFollowPresenter r0, long r1) {
        r0.pf(r1);
    }

    private final void mf(String r11) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOOP_MIC_FOLLOW_ROOM);
        long r2 = 60;
        if ((r0 instanceof l7) == false) goto L7;
        l7.b r1 = ((l7) r0).a();
        if (r1 == null) goto L7;
        r2 = r1.a();
    L7:
        String r5 = e();
        ChannelDetailInfo r3 = getChannel().x().a1();
        if (r3 == null) goto L12;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L12;
        int r6 = r4.carouselType;
    L13:
        final com.yy.appbase.roomfloat.c r7 = new com.yy.appbase.roomfloat.c(r5, r6, 100, x0.k(R.string.short_default_follow_room), r11);
        if (this.h != null) goto L16;
        this.h = new com.yy.hiyo.channel.plugins.radio.lunmic.roomfollow.a(this, r7);
    L16:
        u.X(this.h, r2 * ((long) 1000));
        return;
    L12:
        r6 = 0;
        goto L13
    }

    private static final void nf(LoopMicRoomFollowPresenter r1, com.yy.appbase.roomfloat.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$floatMsgInfo");
        if (r1.isDestroyed() == true) goto L6;
        ((IRevenueToolsModulePresenter) r1.getPresenter(IRevenueToolsModulePresenter.class)).kf(r2);
        return;
    }

    private final void pf(long r3) {
        ((com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new b(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == false) goto L5;
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L7;
        return;
    L7:
        ((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class)).Vb(e(), new c(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Runnable r0 = this.h;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.h = null;
    }
}
