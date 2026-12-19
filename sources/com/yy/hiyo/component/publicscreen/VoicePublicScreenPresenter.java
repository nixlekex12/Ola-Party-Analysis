package com.yy.hiyo.component.publicscreen;

import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.biz.FollowGuideController;
import com.yy.hiyo.component.publicscreen.biz.FollowMsgController;
import com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowUserMsg;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class VoicePublicScreenPresenter extends InterceptPublicScreenPresenter {

    @NotNull
    public static final a H = null;

    @Nullable
    private com.yy.hiyo.component.publicscreen.biz.b B;

    @Nullable
    private FollowMsgController C;

    @Nullable
    private com.yy.hiyo.component.publicscreen.biz.f D;

    @Nullable
    private FollowGuideController E;

    @Nullable
    private com.yy.hiyo.component.publicscreen.chat.notify.a F;

    @NotNull
    private final b G;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.component.publicscreen.biz.e {
        final /* synthetic */ VoicePublicScreenPresenter a;

        b(VoicePublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.biz.e
        public void a(@NotNull BaseImMsg r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            this.a.b8(r2);
        }

        @Override // com.yy.hiyo.component.publicscreen.biz.e
        public void b(@NotNull BaseImMsg r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            this.a.U3(r2);
        }

        @Override // com.yy.hiyo.component.publicscreen.biz.e
        @Nullable
        public com.yy.hiyo.channel.base.service.j getChannel() {
            return this.a.getChannel();
        }
    }

    static {
        H = new a(null);
    }

    public VoicePublicScreenPresenter() {
        this.G = new b(this);
    }

    private final void ph(BaseImMsg r8) {
        if ((r8 instanceof EnterRoomMsg) == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.base.service.y r1 = r0.x();
        if (r1 == null) goto L14;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L14;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L14;
        long r4 = r3.ownerUid;
    L15:
        com.yy.hiyo.channel.base.service.e0 r5 = getChannel();
        boolean r6 = false;
        if (r5 == null) goto L26;
        com.yy.hiyo.channel.base.service.plugin.a r7 = r5.R2();
        if (r7 == null) goto L26;
        ChannelPluginData r9 = r7.yf();
        if (r9 == null) goto L26;
        if (r9.mode != 14) goto L26;
        if (r9.isVideoMode() == false) goto L26;
        r6 = true;
    L26:
        if (r6 == true) goto L28;
    L29:
        EnterRoomMsg r10 = (EnterRoomMsg) r8;
        if (r10.isNobleEntry() == true) goto L34;
        r10.setCanMerge(true);
        return;
    L34:
        return;
    L28:
        if (r4 != com.yy.appbase.account.b.n()) goto L29;
        return;
    L14:
        r4 = 0;
        goto L15
    }

    private final boolean qh() {
        if (Intrinsics.c("hago.amongus", Ze().baseInfo.source) == false) goto L5;
    L8:
        return true;
    L5:
        if (Intrinsics.c("hago.amongus-user", Ze().baseInfo.source) == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void Lg(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, "actionMsg");
        super.Lg(r3);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.channel.base.bean.a.j) goto L8;
        FollowMsgController r1 = this.C;
        if (r1 == null) goto L13;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.FollowUserMsg");
        r1.wO((FollowUserMsg) r4, this.G);
        return;
    L13:
        return;
    L8:
        if (r0 != com.yy.hiyo.channel.base.bean.a.Y) goto L15;
        FollowGuideController r2 = this.E;
        if (r2 == null) goto L16;
        Object r5 = r3.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg");
        r2.xO((FollowGuideMsg) r5, this.G);
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected void Sg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "baseImMsg");
        super.Sg(r2);
        FollowGuideController r0 = this.E;
        if (r0 == null) goto L6;
        r0.vO(r2);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void U3(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super.U3(r2);
        com.yy.hiyo.component.publicscreen.biz.f r0 = this.D;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public boolean Wf() {
        return true;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void b8(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        ph(r2);
        super.b8(r2);
        com.yy.hiyo.component.publicscreen.biz.b r0 = this.B;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    @NotNull
    protected com.yy.hiyo.component.publicscreen.bean.b hg() {
        return new com.yy.hiyo.component.publicscreen.bean.b(false, false);
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public int jg() {
        return getChannel().R2().yf().getMode();
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.component.publicscreen.biz.b r0 = this.B;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        FollowMsgController r1 = this.C;
        if (r1 == null) goto L8;
        r1.destroy();
    L8:
        com.yy.hiyo.component.publicscreen.biz.f r2 = this.D;
        if (r2 == null) goto L11;
        r2.b();
    L11:
        com.yy.hiyo.component.publicscreen.chat.notify.a r3 = this.F;
        if (r3 == null) goto L14;
        r3.d();
    L14:
        FollowGuideController r4 = this.E;
        if (r4 == null) goto L18;
        r4.destroy();
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        super.ta(r4);
        com.yy.hiyo.component.publicscreen.biz.b r5 = new com.yy.hiyo.component.publicscreen.biz.b();
        this.B = r5;
        b r0 = this.G;
        com.yy.hiyo.mvp.base.b<com.yy.hiyo.channel.base.bean.q> r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).L2();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.notifyDispatcher");
        r5.j(r0, r1);
        FollowMsgController r6 = new FollowMsgController(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv());
        this.C = r6;
        r6.yO(this.G);
        PureTextMsg r7 = j.L(getChannel().e(), B());
        if (r7 != null) goto L5;
    L7:
        this.F = new com.yy.hiyo.component.publicscreen.chat.notify.a(this);
        com.yy.hiyo.component.publicscreen.biz.f r8 = new com.yy.hiyo.component.publicscreen.biz.f(Ze());
        this.D = r8;
        r8.d(this.G);
        new com.yy.hiyo.component.publicscreen.biz.i(this.G).c();
        FollowGuideController r9 = new FollowGuideController(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv());
        this.E = r9;
        r9.BO(this.G, jg());
        return;
    L5:
        if (qh() == true) goto L7;
        ArrayList r2 = new ArrayList();
        r2.add(r7);
        Tf(r2, false);
        goto L7
    }
}
