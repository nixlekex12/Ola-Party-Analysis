package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.setting.page.p2;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.MiniMemberSettingWindow;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelMiniSettingController extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.t {

    @NotNull
    private final String a;

    @Nullable
    private MiniMemberSettingWindow b;
    private long c;

    @Nullable
    private GroupSettingViewModel d;

    @Nullable
    private GroupSettingViewModel f;

    @Nullable
    private ChannelReportManager g;

    @NotNull
    private String h;

    @NotNull
    private String i;
    private int j;
    private int k;
    private int l;
    private boolean m;

    @NotNull
    private String n;

    @NotNull
    private String o;
    private long p;

    public static final class a implements d1.f {
        final /* synthetic */ ChannelMiniSettingController a;

        a(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l(ChannelMiniSettingController.CO(this.a), "get user Role failed, cid: " + r2 + "  errorCode: " + r3, new Object[0]);
            ToastUtils.l(ChannelMiniSettingController.xO(this.a), R.string.tips_channel_get_my_role_failed);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r4, int r5) {
            ChannelMiniSettingController.HO(this.a, r5);
            MiniMemberSettingWindow r6 = ChannelMiniSettingController.yO(this.a);
            if (r6 == null) goto L8;
            p2 r7 = r6.getPage();
            if (r7 == null) goto L9;
            ChannelMiniSettingController r8 = this.a;
            r7.Kc(ChannelMiniSettingController.FO(r8), ChannelMiniSettingController.zO(r8), ChannelMiniSettingController.EO(r8));
            return;
        L9:
            return;
        }
    }

    public static final class b implements com.yy.appbase.common.g<Long> {
        final /* synthetic */ ChannelMiniSettingController a;

        public static final class a implements d1.f {
            final /* synthetic */ ChannelMiniSettingController a;
            final /* synthetic */ com.yy.appbase.common.c b;

            a(ChannelMiniSettingController r1, com.yy.appbase.common.c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                com.yy.base.logger.m.l(ChannelMiniSettingController.CO(this.a), "get user parent channel Role failed, cid: " + r2 + "  errorCode: " + r3, new Object[0]);
                ToastUtils.l(ChannelMiniSettingController.xO(this.a), R.string.tips_channel_get_my_role_failed);
                this.b.onFinish();
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(@Nullable String r1, int r2) {
                ChannelMiniSettingController.GO(this.a, r2);
                this.b.onFinish();
            }
        }

        b(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(Long r3, com.yy.appbase.common.c r4) {
            b(r3.longValue(), r4);
        }

        public void b(long r4, @NotNull com.yy.appbase.common.c r6) {
            Intrinsics.checkNotNullParameter(r6, "callback");
            GroupSettingViewModel r0 = ChannelMiniSettingController.AO(this.a);
            if (r0 == null) goto L6;
            r0.E(r4, new a(this.a, r6));
            return;
        }
    }

    public static final class c implements com.yy.appbase.common.g<Long> {
        final /* synthetic */ ChannelMiniSettingController a;

        public static final class a implements d1.f {
            final /* synthetic */ ChannelMiniSettingController a;
            final /* synthetic */ com.yy.appbase.common.c b;

            a(ChannelMiniSettingController r1, com.yy.appbase.common.c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                com.yy.base.logger.m.l(ChannelMiniSettingController.CO(this.a), "get user Role failed, cid: " + r2 + "  errorCode: " + r3, new Object[0]);
                ToastUtils.l(ChannelMiniSettingController.xO(this.a), R.string.tips_channel_get_my_role_failed);
                this.b.onFinish();
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(@Nullable String r1, int r2) {
                ChannelMiniSettingController.HO(this.a, r2);
                this.b.onFinish();
            }
        }

        c(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.g
        public /* bridge */ /* synthetic */ void a(Long r3, com.yy.appbase.common.c r4) {
            b(r3.longValue(), r4);
        }

        public void b(long r4, @NotNull com.yy.appbase.common.c r6) {
            Intrinsics.checkNotNullParameter(r6, "callback");
            GroupSettingViewModel r0 = ChannelMiniSettingController.BO(this.a);
            if (r0 == null) goto L6;
            r0.E(r4, new a(this.a, r6));
            return;
        }
    }

    public static final class d implements com.yy.appbase.common.c {
        final /* synthetic */ ChannelMiniSettingController a;
        final /* synthetic */ boolean b;

        d(ChannelMiniSettingController r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            MiniMemberSettingWindow r0 = ChannelMiniSettingController.yO(this.a);
            if (r0 == null) goto L8;
            p2 r1 = r0.getPage();
            if (r1 == null) goto L9;
            ChannelMiniSettingController r2 = this.a;
            boolean r7 = this.b;
            r1.Nc(ChannelMiniSettingController.FO(r2), ChannelMiniSettingController.zO(r2), ChannelMiniSettingController.EO(r2), ChannelMiniSettingController.DO(r2), r7);
            return;
        L9:
            return;
        }
    }

    public static final class e implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelMiniSettingController a;

        e(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r1, long r2, boolean r4) {
            Context r3 = ChannelMiniSettingController.xO(this.a);
            if (r4 == false) goto L5;
            int r5 = R.string.tips_channel_invite_wait_accept;
        L6:
            ToastUtils.q(r3, x0.k(r5), 0);
            return;
        L5:
            r5 = R.string.tips_channel_invite_member_success;
            goto L6
        }
    }

    public static final class f implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelMiniSettingController a;

        f(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r1, long r2, boolean r4) {
            Context r3 = ChannelMiniSettingController.xO(this.a);
            if (r4 == false) goto L5;
            int r5 = R.string.tips_channel_invite_wait_accept;
        L6:
            ToastUtils.q(r3, x0.k(r5), 0);
            return;
        L5:
            r5 = R.string.tips_channel_invite_member_success;
            goto L6
        }
    }

    public static final class g implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelMiniSettingController a;

        g(ChannelMiniSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r4, long r5, boolean r7) {
            com.yy.base.logger.m.l(ChannelMiniSettingController.CO(this.a), "set master success, channelId: " + r4 + " uid: " + r5 + " wait: " + r7, new Object[0]);
        }
    }

    public static final class h implements d1.b {
        final /* synthetic */ ChannelMiniSettingController a;
        final /* synthetic */ long b;

        h(ChannelMiniSettingController r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.l(ChannelMiniSettingController.CO(this.a), "showUnBanPopup banUserId: " + this.b + " code: " + r4 + " tips: " + r5, new Object[0]);
            ToastUtils.l(ChannelMiniSettingController.xO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1, long r2, long r4) {
            ToastUtils.q(ChannelMiniSettingController.xO(this.a), x0.k(R.string.tips_modify_success), 0);
            MiniMemberSettingWindow r3 = ChannelMiniSettingController.yO(this.a);
            if (r3 == null) goto L8;
            p2 r5 = r3.getPage();
            if (r5 == null) goto L9;
            r5.Jc(false);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void c() {
            ToastUtils.q(ChannelMiniSettingController.xO(this.a), x0.k(R.string.tips_channel_no_permission), 0);
        }
    }

    public ChannelMiniSettingController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "ChannelMiniSettingController";
        this.h = "";
        this.i = "";
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.n = "";
        this.o = "";
    }

    public static final /* synthetic */ GroupSettingViewModel AO(ChannelMiniSettingController r0) {
        return r0.f;
    }

    public static final /* synthetic */ GroupSettingViewModel BO(ChannelMiniSettingController r0) {
        return r0.d;
    }

    public static final /* synthetic */ String CO(ChannelMiniSettingController r0) {
        return r0.a;
    }

    public static final /* synthetic */ int DO(ChannelMiniSettingController r0) {
        return r0.k;
    }

    public static final /* synthetic */ int EO(ChannelMiniSettingController r0) {
        return r0.j;
    }

    public static final /* synthetic */ long FO(ChannelMiniSettingController r2) {
        return r2.c;
    }

    public static final /* synthetic */ void GO(ChannelMiniSettingController r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void HO(ChannelMiniSettingController r0, int r1) {
        r0.j = r1;
    }

    private static final void IO(ChannelMiniSettingController r1, String r2, long r3, long r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r5 <= 0) goto L7;
        MiniMemberSettingWindow r4 = r1.b;
        if (r4 == null) goto L9;
        Context r6 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "it.context");
        r1.KO(r6, r1.c);
        return;
    L9:
        return;
    L7:
        Message r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.Q;
        r7.obj = r2;
        r7.getData().putLong("ban_user_id", r1.c);
        r1.sendMessage(r7);
    }

    private final void JO(Message r7) {
        Bundle r0 = r7.getData();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getString("currentGroupId");
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.h = r2;
        Bundle r4 = r7.getData();
        if (r4 == null) goto L12;
        String r5 = r4.getString("userGroupId");
    L13:
        if (r5 != null) goto L15;
        r5 = "";
    L15:
        this.n = r5;
        Bundle r6 = r7.getData();
        if (r6 == null) goto L18;
        r1 = r6.getString("room_source");
    L18:
        if (r1 == null) goto L21;
        r3 = r1;
    L21:
        this.o = r3;
        Bundle r8 = r7.getData();
        long r9 = 0;
        if (r8 == null) goto L24;
        long r10 = r8.getLong("otherOwnerUid");
    L25:
        this.p = r10;
        Bundle r11 = r7.getData();
        if (r11 == null) goto L28;
        r9 = r11.getLong("otherUserUid");
    L28:
        this.c = r9;
        com.yy.base.logger.m.l(this.a, "current groupId: " + this.h + ", userUid: " + this.c, new Object[0]);
        if (this.c != com.yy.appbase.account.b.n()) goto L32;
        ToastUtils.q(this.mContext, x0.k(R.string.tips_room_start_game_error_state), 0);
        return;
    L32:
        MiniMemberSettingWindow r12 = this.b;
        if (r12 == null) goto L35;
        this.mWindowMgr.p(false, r12);
    L35:
        Context r13 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r13, "mContext");
        this.b = new MiniMemberSettingWindow(r13, this);
        this.d = new GroupSettingViewModel(this.h);
        com.yy.hiyo.channel.base.service.j r14 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.h);
        Intrinsics.checkNotNullExpressionValue(r14, "serviceManager.getServic…   .getChannel(channelId)");
        this.g = new ChannelReportManager(r14);
        GroupSettingViewModel r15 = this.d;
        if (r15 == null) goto L38;
        int r16 = r15.B();
    L39:
        this.l = r16;
        NO();
        return;
    L38:
        r16 = 1;
        goto L39
    L24:
        r10 = 0;
        goto L25
    L12:
        r5 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    private final void KO(Context r5, final long r6) {
        final com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r5);
        ArrayList r7 = new ArrayList();
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_channel_unbaned), new q(this, r6)));
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.str_button_cancel), new r(r0)));
        r0.v(r7, true, true);
    }

    private static final void LO(ChannelMiniSettingController r7, long r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        GroupSettingViewModel r1 = r7.d;
        if (r1 == null) goto L6;
        r1.f(r8, 0, new h(r7, r8));
        return;
    }

    private static final void MO(com.yy.framework.core.ui.dialog.frame.h r1) {
        Intrinsics.checkNotNullParameter(r1, "$dialogLinkManager");
        r1.a();
    }

    private final void NO() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.h);
        if (r2 == null) goto L14;
        d1 r3 = r2.t3();
        if (r3 == null) goto L15;
        r3.E5(this.c, new o(this));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private static final void OO(ChannelMiniSettingController r0, String r1, long r2, long r4) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        MiniMemberSettingWindow r3 = r0.b;
        if (r4 <= 0) goto L8;
        if (r3 == null) goto L14;
        p2 r5 = r3.getPage();
        if (r5 == null) goto L15;
        boolean r6 = true;
    L12:
        r5.Jc(r6);
        return;
    L15:
        return;
    L14:
        return;
    L8:
        if (r3 == null) goto L16;
        r5 = r3.getPage();
        if (r5 == null) goto L17;
        r6 = false;
        goto L12
    L17:
        return;
    }

    public static /* synthetic */ void tO(ChannelMiniSettingController r0, String r1, long r2, long r4) {
        OO(r0, r1, r2, r4);
    }

    public static /* synthetic */ void uO(ChannelMiniSettingController r0, long r1) {
        LO(r0, r1);
    }

    public static /* synthetic */ void vO(com.yy.framework.core.ui.dialog.frame.h r0) {
        MO(r0);
    }

    public static /* synthetic */ void wO(ChannelMiniSettingController r0, String r1, long r2, long r4) {
        IO(r0, r1, r2, r4);
    }

    public static final /* synthetic */ Context xO(ChannelMiniSettingController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ MiniMemberSettingWindow yO(ChannelMiniSettingController r0) {
        return r0.b;
    }

    public static final /* synthetic */ int zO(ChannelMiniSettingController r0) {
        return r0.l;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void Fa() {
        if (this.m == false) goto L7;
        GroupSettingViewModel r5 = this.f;
        if (r5 == null) goto L17;
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        long r7 = this.c;
        String r10 = x0.k(R.string.tips_channel_invite_member_failed);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_…nel_invite_member_failed)");
        r5.T(r6, r7, 5, r10, false, new e(this), "69");
        return;
    L17:
        return;
    L7:
        GroupSettingViewModel r14 = this.d;
        if (r14 == null) goto L19;
        Context r15 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r15, "mContext");
        long r4 = this.c;
        String r1 = x0.k(R.string.tips_channel_invite_member_failed);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…nel_invite_member_failed)");
        f r2 = new f(this);
        com.yy.hiyo.channel.base.x r3 = com.yy.hiyo.channel.base.x.a;
        GroupSettingViewModel r8 = this.d;
        if (r8 == null) goto L14;
        com.yy.hiyo.channel.base.service.j r9 = r8.A();
        if (r9 == null) goto L14;
        EnterParam r11 = r9.v();
    L15:
        r14.T(r15, r4, 5, r1, false, r2, r3.a(r11));
        return;
    L14:
        r11 = null;
        goto L15
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void Jc() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.h);
        if (r2 == null) goto L14;
        d1 r3 = r2.t3();
        if (r3 == null) goto L15;
        r3.E5(this.c, new p(this));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public boolean T9() {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.c);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…ava).getUserInfo(userUid)");
        GroupSettingViewModel r1 = this.d;
        String r2 = null;
        if (r1 == null) goto L11;
        ChannelDetailInfo r3 = r1.z(null);
        if (r3 == null) goto L11;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L11;
        CInterregion r5 = r4.region;
        if (r5 == null) goto L11;
        r2 = r5.region;
    L11:
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        if (r0.ver > 0) goto L16;
        return true;
    L16:
        if (com.yy.appbase.util.r.a(r0.region, r2) == false) goto L21;
        return false;
    L21:
        return true;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void Wh(boolean r13) {
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r13 == false) goto L5;
        r1.K0("1");
    L7:
        if (r13 == false) goto L9;
        int r5 = 10;
    L17:
        GroupSettingViewModel r2 = this.d;
        if (r2 == null) goto L21;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        long r4 = this.c;
        String r6 = x0.k(R.string.tips_set_failed);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_set_failed)");
        GroupSettingViewModel.U(r2, r3, r4, r5, r6, true, new g(this), null, 64, null);
        return;
    L21:
        return;
    L9:
        GroupSettingViewModel r14 = this.d;
        boolean r7 = false;
        if (r14 != null) goto L12;
    L14:
        if (r7 == false) goto L16;
        r5 = 5;
        goto L17
    L16:
        r5 = 1;
        goto L17
    L12:
        if (r14.G() != true) goto L14;
        r7 = true;
        goto L14
    L5:
        r1.L0("1");
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void dA() {
        GroupSettingViewModel r0 = this.d;
        ChannelDetailInfo r1 = null;
        if (r0 == null) goto L5;
        r1 = r0.z(null);
    L5:
        if (r1 == null) goto L12;
        ChannelInfo r6 = r1.baseInfo;
        if (r6 == null) goto L13;
        ChannelReportManager r2 = this.g;
        if (r2 == null) goto L14;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        r2.f0(r3, this.c, r6, this.n, this.p);
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.what);
    L6:
        int r2 = com.yy.appbase.a.d.E;
        if (r1 != null) goto L10;
    L15:
        int r3 = com.yy.appbase.a.d.h0;
        if (r1 != null) goto L19;
        return;
    L19:
        if (r1.intValue() != r3) goto L52;
        JO(r6);
        this.m = true;
        GroupSettingViewModel r7 = this.d;
        if (r7 == null) goto L27;
        ChannelDetailInfo r8 = r7.z(null);
        if (r8 == null) goto L27;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L27;
        String r10 = r9.pid;
    L28:
        if (r10 != null) goto L30;
        r10 = "";
    L30:
        this.i = r10;
        GroupSettingViewModel r11 = this.d;
        boolean r4 = false;
        if (r11 == null) goto L37;
        ChannelDetailInfo r12 = r11.z(null);
        if (r12 == null) goto L37;
        ChannelInfo r13 = r12.baseInfo;
        if (r13 == null) goto L37;
        boolean r14 = r13.isGroupParty();
    L39:
        if (this.i.length() <= 0) goto L41;
        r4 = true;
    L41:
        if (r4 == false) goto L44;
        this.f = new GroupSettingViewModel(this.i);
    L44:
        if (this.m == false) goto L50;
        MiniMemberSettingWindow r0 = this.b;
        if (r0 == null) goto L50;
        p2 r5 = r0.getPage();
        if (r5 == null) goto L50;
        String r15 = x0.k(R.string.title_mute_in_this_room);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.title_mute_in_this_room)");
        r5.Oc(r15);
    L50:
        DataTransformGroup.f.a(Long.valueOf(this.c)).h(new b(this)).h(new c(this)).o(new d(this, r14));
    L14:
        this.mWindowMgr.r(this.b, true);
        return;
    L37:
        r14 = false;
    L27:
        r10 = null;
        goto L28
    L52:
        return;
    L10:
        if (r1.intValue() != r2) goto L15;
        JO(r6);
        GroupSettingViewModel r16 = this.d;
        if (r16 == null) goto L14;
        r16.E(this.c, new a(this));
        goto L14
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public boolean jw() {
        return Intrinsics.c("hago.amongus-user", this.o);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.h.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.h) == false) goto L27;
        MiniMemberSettingWindow r6 = this.b;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void onBack() {
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.d = null;
        this.f = null;
        this.m = false;
        this.i = "";
        this.k = -1;
        this.j = -1;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        NO();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.t
    public void wE() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L9;
        r1.l3(this.c, new ChannelMiniSettingController$onBlockUser$1(this), new ChannelMiniSettingController$onBlockUser$2(this));
        return;
    L9:
        return;
    }
}
