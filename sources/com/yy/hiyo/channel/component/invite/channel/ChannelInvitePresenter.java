package com.yy.hiyo.channel.component.invite.channel;

import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.friend.behavior.e;
import com.yy.hiyo.channel.component.invite.online.data.f;
import com.yy.hiyo.channel.component.invite.online.data.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelInvitePresenter extends InvitePresenter {

    class a extends l.f {
        final /* synthetic */ ChannelInvitePresenter a;

        a(ChannelInvitePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r2) {
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).ni();
        }
    }

    class b extends com.yy.hiyo.channel.component.invite.online.handler.a {
        final /* synthetic */ ChannelInvitePresenter b;

        b(ChannelInvitePresenter r1) {
            this.b = r1;
        }

        public static /* synthetic */ void j(long r0) {
            k(r0);
        }

        private static /* synthetic */ void k(long r0) {
        }

        @Override // com.yy.hiyo.channel.component.invite.online.handler.a, com.yy.hiyo.channel.component.invite.online.handler.d
        public void e() {
            super.e();
            this.b.j();
            this.b.Tf(InvitePanelFrom.NONE, new com.yy.hiyo.channel.component.invite.channel.b());
        }
    }

    public ChannelInvitePresenter() {
    }

    public static /* synthetic */ void dg(ChannelInvitePresenter r0) {
        r0.eg();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h] */
    private /* synthetic */ void eg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Uf(new e(getMvpContext(), null), new a(this), InvitePanelFrom.UNKNOWN_1);
        RoomTrack.INSTANCE.channelInvitePanelShow();
    }

    private void fg(boolean r3) {
        if (r3 == false) goto L4;
        return;
    L4:
        if (B() == 1) goto L6;
        return;
    L6:
        if (getChannel().v() != null) goto L8;
        return;
    L8:
        if (getChannel().v().entry == 23) goto L10;
        return;
    L10:
        if (Ze().baseInfo.isPrivate == false) goto L12;
    L15:
        u.X(new com.yy.hiyo.channel.component.invite.channel.a(this), 500);
        return;
    L12:
        if (Ze().baseInfo.isPrivate == false) goto L14;
        return;
    L14:
        if (Ze().baseInfo.isFamily() == true) goto L15;
    }

    @Override // com.yy.hiyo.channel.component.invite.InvitePresenter
    protected f Bf() {
        if (this.k != null) goto L6;
        this.k = new i(getChannel());
    L6:
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.invite.InvitePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        fg(r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.InvitePresenter
    public void ag() {
        if (e0() == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        com.yy.hiyo.channel.component.invite.online.handler.d r0 = new com.yy.hiyo.channel.component.invite.online.handler.b();
    L10:
        bg(r0);
        return;
    L7:
        if (getChannel().T2().T9() == false) goto L9;
        r0 = new d(getChannel());
        goto L10
    }

    public void gg(boolean r3) {
        bg(new b(this));
        l r0 = this.h;
        if ((r0 instanceof com.yy.hiyo.channel.component.invite.online.l) == false) goto L6;
        ((com.yy.hiyo.channel.component.invite.online.l) r0).j0(r3);
        return;
    }
}
