package com.yy.hiyo.channel.module.mini;

import android.content.DialogInterface;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k {

    @NotNull
    public static final a e = null;

    @NotNull
    private final c0 a;

    @NotNull
    private final com.yy.framework.core.m b;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ k a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.d c;

        b(k r1, com.yy.hiyo.channel.base.service.j r2, com.yy.hiyo.channel.base.callback.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            k.d(this.a, this.b, this.c);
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
            this.a.e().a();
            com.yy.hiyo.channel.base.callback.d r0 = this.c;
            if (r0 == null) goto L5;
            r0.a(true, true);
        L5:
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "out_close_room_pop_yes_click");
            com.yy.hiyo.channel.base.service.plugin.a r2 = this.b.R2();
            if (r2 == null) goto L10;
            ChannelPluginData r3 = r2.yf();
            if (r3 == null) goto L10;
            String r4 = r3.getPluginId();
        L11:
            com.yy.yylite.commonbase.hiido.i.O(r1.p("gid", r4).p("room_id", this.b.e()));
            return;
        L10:
            r4 = null;
            goto L11
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ k a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.d c;

        c(k r1, com.yy.hiyo.channel.base.service.j r2, com.yy.hiyo.channel.base.callback.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            k.d(this.a, this.b, this.c);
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
            this.a.e().a();
            com.yy.hiyo.channel.base.callback.d r0 = this.c;
            if (r0 == null) goto L5;
            r0.a(true, true);
        L5:
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "out_close_room_pop_yes_click");
            com.yy.hiyo.channel.base.service.plugin.a r2 = this.b.R2();
            if (r2 == null) goto L10;
            ChannelPluginData r3 = r2.yf();
            if (r3 == null) goto L10;
            String r4 = r3.getPluginId();
        L11:
            com.yy.yylite.commonbase.hiido.i.O(r1.p("gid", r4).p("room_id", this.b.e()));
            return;
        L10:
            r4 = null;
            goto L11
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ k a;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.d b;

        d(k r1, com.yy.hiyo.channel.base.callback.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.e().a();
            com.yy.hiyo.channel.base.callback.d r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(false, false);
            return;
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
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.p.f;
            v.r().v(r0);
            this.a.e().a();
            com.yy.hiyo.channel.base.callback.d r1 = this.b;
            if (r1 == null) goto L6;
            r1.a(true, true);
            return;
        }
    }

    static {
        e = new a(null);
    }

    public k(@NotNull c0 r2, @NotNull com.yy.framework.core.m r3, @NotNull com.yy.framework.core.ui.dialog.frame.h r4) {
        Intrinsics.checkNotNullParameter(r2, "serviceManager");
        Intrinsics.checkNotNullParameter(r3, "env");
        Intrinsics.checkNotNullParameter(r4, "dialogLinkManager");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(k r0, com.yy.hiyo.channel.base.callback.d r1, DialogInterface r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void b(k r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.callback.d r2, DialogInterface r3) {
        l(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(k r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.callback.d r2, DialogInterface r3) {
        j(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void d(k r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.callback.d r2) {
        r0.g(r1, r2);
    }

    private final boolean f(ChannelDetailInfo r8, com.yy.hiyo.channel.base.service.j r9, EnterParam r10) {
        if (r8 != null) goto L6;
        com.yy.base.logger.m.l("ChannelMiniManager", "isNotCurrentRoom detailInfo is null", new Object[0]);
        return false;
    L6:
        String r2 = null;
        if (r9 == null) goto L11;
        d1 r3 = r9.t3();
        if (r3 == null) goto L11;
        Boolean r4 = Boolean.valueOf(r3.S1());
    L12:
        if (r9 == null) goto L16;
        d1 r11 = r9.t3();
        if (r11 == null) goto L16;
        Boolean r12 = Boolean.valueOf(r11.N());
    L17:
        StringBuilder r5 = new StringBuilder();
        r5.append("isNotCurrentRoom isMeOwner: ");
        r5.append(r4);
        r5.append(", isMeAnchor: ");
        r5.append(r12);
        r5.append(", enterParam?.roomId: ");
        if (r10 == null) goto L20;
        String r6 = r10.roomId;
    L21:
        String r7 = "null";
        if (r6 != null) goto L24;
        r6 = "null";
    L24:
        r5.append(r6);
        r5.append(", detailInfo.baseInfo?.channelId: ");
        ChannelInfo r13 = r8.baseInfo;
        if (r13 == null) goto L27;
        String r14 = r13.getChannelId();
    L28:
        if (r14 == null) goto L31;
        r7 = r14;
    L31:
        r5.append(r7);
        com.yy.base.logger.m.l("ChannelMiniManager", r5.toString(), new Object[0]);
        if (r10 == null) goto L34;
        String r15 = r10.roomId;
    L35:
        ChannelInfo r16 = r8.baseInfo;
        if (r16 == null) goto L39;
        r2 = r16.getChannelId();
    L39:
        if (Intrinsics.c(r15, r2) == true) goto L48;
        Boolean r17 = Boolean.TRUE;
        if (Intrinsics.c(r4, r17) == true) goto L45;
        if (Intrinsics.c(r12, r17) == true) goto L45;
        return false;
    L45:
        if (com.yy.appbase.account.b.n() <= 0) goto L50;
        return true;
    L50:
        return false;
    L48:
        return false;
    L34:
        r15 = null;
        goto L35
    L27:
        r14 = null;
        goto L28
    L20:
        r6 = null;
    L16:
        r12 = null;
    L11:
        r4 = null;
        goto L12
    }

    private final void g(com.yy.hiyo.channel.base.service.j r3, com.yy.hiyo.channel.base.callback.d r4) {
        this.c.a();
        if (r4 == null) goto L5;
        r4.a(false, false);
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "out_close_room_pop_no_click");
        com.yy.hiyo.channel.base.service.plugin.a r0 = r3.R2();
        if (r0 == null) goto L10;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L10;
        String r2 = r1.getPluginId();
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("gid", r2).p("room_id", r3.e()));
        return;
    L10:
        r2 = null;
        goto L11
    }

    private final void i(final com.yy.hiyo.channel.base.callback.d r10, final com.yy.hiyo.channel.base.service.j r11) {
        com.yy.hiyo.channel.base.service.plugin.a r0 = r11.R2();
        String r1 = null;
        if (r0 == null) goto L7;
        ChannelPluginData r2 = r0.yf();
        if (r2 == null) goto L7;
        String r3 = r2.getPluginId();
    L9:
        if (Intrinsics.c(r3, "radio") == false) goto L14;
        int r4 = R.string.tips_radio_close;
    L11:
        String r5 = x0.k(r4);
    L48:
        f0 r6 = new f0(r5, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new b(this, r11, r10));
        r6.c(new j(this, r11, r10));
        this.c.x(r6);
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "out_close_room_pop_show");
        com.yy.hiyo.channel.base.service.plugin.a r7 = r11.R2();
        if (r7 == null) goto L53;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L53;
        r1 = r8.getPluginId();
    L53:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("gid", r1).p("room_id", r11.e()));
        return;
    L14:
        if (r11.s3().Wd().g() == false) goto L17;
        r4 = R.string.tips_confirm_exit_screen_live;
        goto L11
    L17:
        if (((com.yy.hiyo.channel.service.themeroom.e) r11.c3(com.yy.hiyo.channel.service.themeroom.e.class)).Bi() == false) goto L19;
        r4 = R.string.chat_room_theme_music_remove_tips;
        goto L11
    L19:
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L28;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r11.R2();
        if (r13 == null) goto L26;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L26;
        String r15 = r14.getPluginId();
    L27:
        GameInfo r16 = r9.getGameInfoByGid(r15);
    L29:
        Object[] r17 = new Object[1];
        if (r16 == null) goto L33;
        String r18 = r16.getGname();
        if (r18 == null) goto L33;
    L34:
        r17[0] = r18;
        x0.l(R.string.tips_other_game_close, r17);
        if (r16 != null) goto L37;
    L39:
        Object[] r19 = new Object[1];
        y r20 = r11.x();
        if (r20 == null) goto L46;
        ChannelDetailInfo r21 = r20.a1();
        if (r21 == null) goto L46;
        ChannelInfo r22 = r21.baseInfo;
        if (r22 == null) goto L46;
        String r23 = r22.name;
    L47:
        r19[0] = r23;
        r5 = x0.l(R.string.tips_exit_confirm_in_room, r19);
    L46:
        r23 = null;
        goto L47
    L37:
        if (p1.G(r16.getGname()) == false) goto L39;
        r5 = x0.l(R.string.tips_other_game_close, new Object[]{r16.getGname()});
    L33:
        r18 = x0.k(R.string.default_chat_room_name);
    L26:
        r15 = null;
        goto L27
    L28:
        r16 = null;
    L7:
        r3 = null;
        goto L9
    }

    private static final void j(k r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.callback.d r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$channel");
        r0.g(r1, r2);
    }

    private final void k(final com.yy.hiyo.channel.base.callback.d r9, final com.yy.hiyo.channel.base.service.j r10) {
        f0 r7 = new f0(x0.k(R.string.tip_team_up_card_exit_channel_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new c(this, r10, r9));
        r7.c(new i(this, r10, r9));
        this.c.x(r7);
    }

    private static final void l(k r0, com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.base.callback.d r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$channel");
        r0.g(r1, r2);
    }

    private final void n(final com.yy.hiyo.channel.base.callback.d r9) {
        f0 r0 = new f0(x0.k(R.string.tips_in_secret_call_close), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new d(this, r9));
        r0.c(new h(this, r9));
        this.c.x(r0);
    }

    private static final void o(k r0, com.yy.hiyo.channel.base.callback.d r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.a();
        if (r1 == null) goto L6;
        r1.a(false, false);
        return;
    }

    @NotNull
    public final com.yy.framework.core.ui.dialog.frame.h e() {
        return this.c;
    }

    public final void h(boolean r1) {
        this.d = r1;
    }

    public final void m(@Nullable com.yy.hiyo.channel.base.callback.d r13, @Nullable EnterParam r14, @Nullable String r15) {
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog miniCid: " + r15 + ", mIsMini: " + this.d, new Object[0]);
        String r2 = null;
        if (p1.E(r15) == true) goto L7;
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) this.a.U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r16 = r0.tm(r15);
    L8:
        StringBuilder r1 = new StringBuilder();
        r1.append("showMiniExitChannelDialog channel is null: ");
        if (r16 != null) goto L11;
        boolean r5 = true;
    L12:
        r1.append(r5);
        com.yy.base.logger.m.l("ChannelMiniManager", r1.toString(), new Object[0]);
        if (r16 == null) goto L19;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r16.R2();
        if (r3 == null) goto L19;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L19;
        String r6 = r4.getPluginId();
    L20:
        String r7 = "";
        if (r6 != null) goto L23;
        r6 = "";
    L23:
        if (r16 == null) goto L29;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r16.R2();
        if (r8 == null) goto L29;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L29;
        int r10 = r9.mode;
    L30:
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog pluginMode: " + r10 + ", pluginId: " + r6, new Object[0]);
        if (this.d == false) goto L40;
        if (r16 == null) goto L40;
        if (f(r16.x().U5(null), r16, r14) == false) goto L40;
        if (p1.E(r6) == true) goto L40;
        if (Intrinsics.c(r6, "base") == true) goto L40;
        boolean r11 = true;
    L41:
        if (r11 == false) goto L48;
        if (r14 == null) goto L44;
        Boolean r17 = (Boolean) r14.getExtra("auto_changed_live_room", Boolean.FALSE);
    L45:
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog value: " + r17, new Object[0]);
        if (com.yy.appbase.extension.a.a(r17) == false) goto L73;
        r11 = false;
    L73:
        c0 r18 = ServiceManagerProxy.d();
        if (r18 == null) goto L76;
        com.yy.hiyo.channel.secretcall.a r19 = (com.yy.hiyo.channel.secretcall.a) r18.U(com.yy.hiyo.channel.secretcall.a.class);
    L77:
        if (r19 == null) goto L79;
        Boolean r12 = Boolean.valueOf(r19.XK());
    L80:
        if (r19 == null) goto L82;
        Boolean r110 = Boolean.valueOf(r19.Jj());
    L83:
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog secretCalling: " + r12 + ", secretMini: " + r110, new Object[0]);
        Boolean r20 = Boolean.TRUE;
        if (Intrinsics.c(r12, r20) == false) goto L86;
    L89:
        boolean r111 = true;
    L90:
        if (r111 == false) goto L92;
        n(r13);
        return;
    L92:
        if (r11 == true) goto L113;
        if (r16 == null) goto L97;
        com.yy.hiyo.channel.base.service.p1 r112 = r16.s3();
        if (r112 == null) goto L97;
        Boolean r113 = Boolean.valueOf(r112.c4());
    L98:
        m1 r21 = (m1) ServiceManagerProxy.getService(m1.class);
        if (r16 == null) goto L101;
        r2 = r16.e();
    L101:
        if (r2 == null) goto L104;
        r7 = r2;
    L104:
        boolean r22 = r21.Cr(r7);
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog teamUpGroup: " + r113 + ", hasJoinTeamUpCard: " + r22, new Object[0]);
        if (Intrinsics.c(r6, "base") == true) goto L107;
    L111:
        if (r13 == null) goto L119;
        r13.a(true, false);
        return;
    L119:
        return;
    L107:
        if (com.yy.appbase.extension.a.a(r113) == false) goto L111;
        if (r22 == false) goto L111;
        if (r16 == null) goto L117;
        k(r13, r16);
        return;
    L117:
        return;
    L97:
        r113 = null;
        goto L98
    L113:
        if (r16 == null) goto L121;
        i(r13, r16);
        return;
    L121:
        return;
    L86:
        if (Intrinsics.c(r110, r20) == true) goto L89;
        r111 = false;
        goto L90
    L82:
        r110 = null;
        goto L83
    L79:
        r12 = null;
        goto L80
    L76:
        r19 = null;
        goto L77
    L44:
        r17 = null;
        goto L45
    L48:
        if (r16 == null) goto L52;
        com.yy.hiyo.channel.service.themeroom.e r23 = (com.yy.hiyo.channel.service.themeroom.e) r16.c3(com.yy.hiyo.channel.service.themeroom.e.class);
        if (r23 == null) goto L52;
        Boolean r24 = Boolean.valueOf(r23.Bi());
    L53:
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog mePlayingRoomThemeMusic: " + r24, new Object[0]);
        if (com.yy.appbase.extension.a.a(r24) == false) goto L63;
        if (r16 == null) goto L59;
        y r25 = r16.x();
        if (r25 == null) goto L59;
        ChannelDetailInfo r26 = r25.U5(null);
    L61:
        if (f(r26, r16, r14) == false) goto L73;
    L62:
        r11 = true;
    L59:
        r26 = null;
        goto L61
    L63:
        if (r16 == null) goto L67;
        com.yy.hiyo.channel.service.bocaigame.b r114 = (com.yy.hiyo.channel.service.bocaigame.b) r16.c3(com.yy.hiyo.channel.service.bocaigame.b.class);
        if (r114 == null) goto L67;
        Boolean r115 = Boolean.valueOf(r114.Wh());
    L68:
        com.yy.base.logger.m.l("ChannelMiniManager", "showMiniExitChannelDialog gamePlaying: " + r115, new Object[0]);
        if (r10 != 102) goto L73;
        if (com.yy.appbase.extension.a.a(r115) == false) goto L73;
    L67:
        r115 = null;
    L52:
        r24 = null;
    L40:
        r11 = false;
    L29:
        r10 = -1;
    L19:
        r6 = null;
        goto L20
    L11:
        r5 = false;
    L7:
        r16 = null;
        goto L8
    }
}
