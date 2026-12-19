package com.yy.hiyo.channel.module.main.exit;

import android.net.Uri;
import android.text.TextUtils;
import biz.SourceEntry;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.newchannellist.f0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private String a;
    private c b;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0) {
            r0.c();
        }

        public static /* synthetic */ Unit b(a r0, Boolean r1) {
            return r0.d(r1);
        }

        private /* synthetic */ void c() {
            f.b(this.a).a(true);
        }

        private /* synthetic */ Unit d(Boolean r2) {
            if (f.b(this.a).c() == null) goto L6;
            f.b(this.a).c().R();
        L6:
            if (f.c(this.a) == true) goto L9;
            f.d(this.a);
            f.e(this.a);
            f.f(this.a);
            f.g(this.a);
        L9:
            if (u.O() == false) goto L11;
            f.b(this.a).a(true);
            return null;
        L11:
            u.W(new e(this));
            return null;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.b(this.a).c() == null) goto L6;
            f.b(this.a).c().T(new d(this));
            return;
        }
    }

    class b implements h0 {
        final /* synthetic */ h a;
        final /* synthetic */ f b;

        b(f r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.a();
            f.b(this.b).b(f.b(this.b).e());
            f.g(this.b);
        }
    }

    public interface c {
        void a(boolean r1);

        void b(String r1);

        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> c();

        String e();

        j getChannel();

        EnterParam v();
    }

    public f(String r1, c r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(String r0, EnterParam r1, com.yy.hiyo.newhome.v5.d r2) {
        o(r0, r1, r2);
    }

    static /* synthetic */ c b(f r0) {
        return r0.b;
    }

    static /* synthetic */ boolean c(f r0) {
        return r0.i();
    }

    static /* synthetic */ void d(f r0) {
        r0.k();
    }

    static /* synthetic */ void e(f r0) {
        r0.h();
    }

    static /* synthetic */ void f(f r0) {
        r0.l();
    }

    static /* synthetic */ void g(f r0) {
        r0.n();
    }

    private void h() {
        EnterParam r0 = m();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.backToChannelList == false) goto L11;
        long r3 = ((Long) r0.getExtra("group_style4_module_id", 0L)).longValue();
        m.l(this.a, "backToChannelList! module id: " + r3, new Object[0]);
        if (r3 <= 0) goto L12;
        v.r().d(com.yy.appbase.a.d.c0, -1, -1, Long.valueOf(r3));
        r0.backToChannelList = false;
        return;
    L12:
        return;
    }

    private boolean i() {
        final EnterParam r0 = m();
        if (r0 == null) goto L16;
        String r1 = (String) r0.getExtra("back_to_module", null);
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return false;
    L7:
        if ("team_up".equals(r1) == false) goto L11;
        v.r().a(com.yy.appbase.a.r.a);
        return true;
    L11:
        if ("im_chat_module".equals(r1) == false) goto L19;
        final String r2 = (String) r0.getExtra("back_to_im_select_channel", null);
        if (TextUtils.isEmpty(r2) == true) goto L15;
        ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.channel.module.main.exit.c(r2, r0));
    L15:
        return true;
    L19:
        return false;
    L16:
        return false;
    }

    private void j() {
        EnterParam r0 = m();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.backToChannelList == true) goto L11;
        String r1 = (String) r0.getExtra("back_handle_uri", "");
        m.l("MiniHelper", "backToGivenUri: " + r1, new Object[0]);
        if (p1.G(r1) == false) goto L12;
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO(r1);
        return;
    L12:
        return;
    }

    private void k() {
        EnterParam r0 = m();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isBackToList == false) goto L34;
        m.l(this.a, "backToRoomList!", new Object[0]);
        com.yy.hiyo.channel.base.hiido.a.a.k("4");
        com.yy.hiyo.newhome.v5.d r1 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (this.b.getChannel().R2().yf().isVideoMode() == false) goto L11;
        TabType r3 = TabType.LIVE;
    L9:
        r1.m5(r3, null);
        int r2 = r0.entry;
        if (r2 == 1) goto L29;
        if (r2 == 5) goto L29;
        if (r2 == 141) goto L25;
        if (r2 == SourceEntry.SE_GAME_EXIT_POPUP_NEW_USER.getValue()) goto L25;
        if (r0.entry == SourceEntry.SE_GAME_EXIT_POPUP_OLD_USER.getValue()) goto L25;
        return;
    L25:
        if (this.b.getChannel().R2().yf().isVideoMode() == false) goto L27;
        v.r().c(com.yy.appbase.a.g.m, 1, 1);
        return;
    L27:
        v.r().c(com.yy.appbase.a.g.m, 0, 1);
        return;
    L29:
        if (this.b.getChannel().R2().yf().isVideoMode() == false) goto L31;
        v.r().b(com.yy.appbase.a.g.j, 5);
        return;
    L31:
        String r4 = this.b.getChannel().R2().yf().getId();
        v.r().e(com.yy.hiyo.channel.module.recommend.base.u.c, r4);
        return;
    L11:
        if (r0.entry != 5) goto L13;
    L13:
        r3 = TabType.HOT;
        goto L9
    }

    private void l() {
        EnterParam r0 = m();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.backToChannelList == true) goto L13;
        Uri r1 = (Uri) r0.getExtra("deep_link", null);
        if (r1 != null) goto L9;
        return;
    L9:
        if ("1".equals(r1.getQueryParameter("isBackToListOrTeamUp")) == false) goto L15;
        v.r().a(com.yy.appbase.a.r.a);
        return;
    L15:
        return;
    }

    private void n() {
        EnterParam r0 = m();
        int r3 = ((Integer) r0.getExtra("back_channel_list_while_interact", 0)).intValue();
        int r4 = ((Integer) this.b.getChannel().x().G0("back_channel_list_while_interact", 0)).intValue();
        if (r3 != 1) goto L10;
        if (r4 <= 0) goto L10;
        Object r5 = r0.getExtra("deep_link", null);
        if ((r5 instanceof Uri) == false) goto L8;
        Uri r6 = (Uri) r5;
    L9:
        r0.setExtra("back_channel_list_while_interact", 0);
        ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(null, new f0(r6));
        return;
    L8:
        r6 = null;
    L10:
        j();
    }

    private static /* synthetic */ void o(String r3, EnterParam r4, com.yy.hiyo.newhome.v5.d r5) {
        if (r5 == null) goto L8;
        com.yy.hiyo.im.session.base.service.a r0 = (com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class);
        if (r0 == null) goto L6;
        com.yy.hiyo.im.session.base.data.a r1 = new com.yy.hiyo.im.session.base.data.a(1, true);
        r1.g(r3);
        r0.a().setEnterChannelTabParam(r1);
    L6:
        r5.V4(null);
        r4.setExtra("back_to_module", "");
        r4.setExtra("back_to_im_select_channel", "");
        return;
    }

    private void q() {
        c r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c() != null) goto L7;
        return;
    L7:
        if (this.b.c().r() == null) goto L12;
        h r1 = new h(this.b.c().r().getContext());
        r1.x(new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tip_team_up_card_exit_channel_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new b(this, r1)));
        return;
    }

    EnterParam m() {
        return this.b.v();
    }

    public void p() {
        m.l(this.a, "minimize", new Object[0]);
        j r0 = this.b.getChannel();
        if (r0 != null) goto L6;
        m.l(this.a, "minimize channel null!", new Object[0]);
        return;
    L6:
        a r1 = new a(this);
        if (r0.R2().yf() != null) goto L9;
    L11:
        ChannelDetailInfo r2 = r0.x().a1();
        if (r2 == null) goto L19;
        ChannelDynamicInfo r3 = r2.dynamicInfo;
        if (r3 == null) goto L19;
        if (r3.mBgmPlaying == false) goto L19;
    L10:
        r1.run();
        return;
    L19:
        if (r0.T2().T9() == false) goto L26;
        if (r0.v() == null) goto L10;
        if (EnterParam.isGameOpenEntry(r0.v().entry) == false) goto L10;
    L26:
        if (r0.s3().c4() == true) goto L28;
    L30:
        c r4 = this.b;
        if (r4 != null) goto L33;
    L41:
        c r5 = this.b;
        r5.b(r5.e());
        n();
        return;
    L33:
        if (r4.c() == null) goto L41;
        if (this.b.getChannel() == null) goto L41;
        if (this.b.getChannel().s3().c4() == false) goto L41;
        if (((m1) ServiceManagerProxy.getService(m1.class)).Cr(this.b.getChannel().e()) == false) goto L41;
        q();
        return;
    L28:
        if (EnterParam.isGangupHallEntry(r0.v().entry) == false) goto L30;
    L9:
        if (r0.R2().yf().mode == 1) goto L11;
        goto L10
    }
}
