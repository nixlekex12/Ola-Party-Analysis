package com.yy.hiyo.channel.component.textgroup.extmodle;

import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.k1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.d;
import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.u;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class c extends k {
    private com.yy.hiyo.channel.component.textgroup.extmodle.a a;
    private l.b b;

    class a implements l.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(a r0, BaseImMsg r1, String r2, j r3, String r4, long r5, boolean r7) {
            r0.c(r1, r2, r3, r4, r5, r7);
        }

        private /* synthetic */ void c(BaseImMsg r2, String r3, j r4, String r5, long r6, boolean r8) {
            if (r8 == false) goto L4;
            return;
        L4:
            c.tO(this.a).tO(r2, "-1");
            Object r7 = this.a.sendMessageSync(com.yy.appbase.a.d.i);
            if (r7 == null) goto L12;
            if ((r7 instanceof String) == false) goto L12;
            if (p1.k(r3, (String) r7) == false) goto L12;
            return;
        L12:
            if ((r2 instanceof SysTextMsg) == false) goto L15;
            return;
        L15:
            if (r2.getFrom() != com.yy.appbase.account.b.n()) goto L17;
            return;
        L17:
            EnterParam r9 = EnterParam.of(r4.e()).V();
            if ((r2 instanceof PureTextMsg) == false) goto L21;
            CharSequence r10 = ((PureTextMsg) r2).getMsgText();
        L25:
            if ((r2 instanceof GameInviteCancelMsg) == false) goto L28;
            return;
        L28:
            if (g.t == true) goto L30;
            return;
        L30:
            if ((r2 instanceof GameInviteMsg) == true) goto L32;
            return;
        L32:
            if (((GameInviteMsg) r2).getGameInviteState().getState() != 4) goto L34;
            return;
        L34:
            v.r().d(d.SHOW_CHANNEL_TOAST_MSG, 0, 0, new u(r9, r2, r10));
            return;
        L21:
            if ((r2 instanceof GameInviteMsg) == false) goto L23;
            r10 = k1.a(new k1.b[]{new k1.c(x0.k(R.string.im_push_game_accept_content), -16055035), new k1.c(((GameInviteMsg) r2).getGameInviteState().getGameInfo().getGname(), -46483)});
            goto L25
        L23:
            r10 = x0.k(R.string.tips_group_receive_new_msg);
            goto L25
        }

        @Override // com.yy.hiyo.channel.base.l.b
        public void a(final String r5, final BaseImMsg r6, boolean r7) {
            final j r8 = ((l) this.a.getServiceManager().U(l.class)).tm(r5);
            if (r8 != null) goto L6;
            m.l("ExtTextGroupController", "channel is null!!!", new Object[0]);
            return;
        L6:
            r8.u3().u2(com.yy.appbase.account.b.n(), new b(this, r6, r5, r8));
        }
    }

    public c(com.yy.framework.core.m r2) {
        super(r2);
        this.a = new com.yy.hiyo.channel.component.textgroup.extmodle.a(getEnvironment());
        this.b = new a(this);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.textgroup.extmodle.a tO(c r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != e.h) goto L6;
        ((l) getServiceManager().U(l.class)).Wu(this.b);
        return;
    }
}
