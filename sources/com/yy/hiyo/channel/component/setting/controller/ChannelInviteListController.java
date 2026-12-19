package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.page.z3;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelInviteListWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetFamilyConditionRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelInviteListController extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.s {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private ChannelInviteListWindow b;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.h c;

    @Nullable
    private GroupSettingViewModel d;

    @NotNull
    private String f;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.i> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.e<GetFamilyConditionRes> {
        final /* synthetic */ ChannelInviteListController a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i c;

        b(ChannelInviteListController r1, int r2, com.yy.hiyo.channel.component.setting.data.i r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GetFamilyConditionRes r3) {
            if (r3 != null) goto L9;
            ChannelInviteListWindow r4 = ChannelInviteListController.uO(this.a);
            if (r4 == null) goto L8;
            z3 r5 = r4.getPage();
            if (r5 == null) goto L8;
            r5.Vc(this.b, false);
        L8:
            ToastUtils.l(ChannelInviteListController.vO(this.a), R.string.channel_get_family_condition_failed_tips);
        L16:
            ChannelInviteListController.xO(this.a, this.c);
            return;
        L9:
            Boolean r6 = r3.arrow;
            Intrinsics.checkNotNullExpressionValue(r6, "data.arrow");
            if (r6.booleanValue() == false) goto L16;
            ChannelInviteListWindow r7 = ChannelInviteListController.uO(this.a);
            if (r7 == null) goto L18;
            z3 r8 = r7.getPage();
            if (r8 == null) goto L19;
            r8.Vc(this.b, true);
            return;
        L19:
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(GetFamilyConditionRes r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelInviteListController a;

        c(ChannelInviteListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r1) {
            com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r6, long r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            ChannelInviteListWindow r8 = ChannelInviteListController.uO(this.a);
            if (r8 == null) goto L31;
            z3 r9 = r8.getPage();
            if (r9 == null) goto L32;
            ChannelInviteListController r10 = this.a;
            r9.hideLoading();
            if (r6.isEmpty() == false) goto L10;
            z3.Sc(r9, x0.k(R.string.title_invite_no_friends), 0, 2, null);
            return;
        L10:
            if (r6.size() <= 0) goto L22;
            Iterator<T> r0 = r6.iterator();
        L13:
            if (r0.hasNext() == false) goto L22;
            com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0.next();
            if (ChannelInviteListController.tO(r10).contains(r1) == false) goto L18;
            r1.l(true);
        L18:
            if (r1.c().a() == null) goto L13;
            ChannelUser r2 = r1.c().a();
            Intrinsics.e(r2);
            if (r2.roleType < 5) goto L13;
            r1.k(true);
        L22:
            r9.Bc(r6, 10);
            return;
        L32:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ ChannelInviteListController b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;

        d(UserInfoKS r1, ChannelInviteListController r2, int r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r11, @Nullable ChannelDetailInfo r12) {
            if (r12 == null) goto L8;
            ChannelInfo r13 = r12.baseInfo;
            if (r13 == null) goto L8;
            CInterregion r14 = r13.region;
            if (r14 == null) goto L8;
            String r15 = r14.region;
        L9:
            if (r15 == null) goto L16;
            UserInfoKS r16 = this.a;
            if (r16.ver <= 0) goto L16;
            if (com.yy.appbase.util.r.a(r16.region, r15) == false) goto L16;
            ToastUtils.q(ChannelInviteListController.vO(this.b), x0.k(R.string.tips_cross_region_invite_channel), 0);
            return;
        L16:
            ChannelInviteListController.IO(this.b, this.c, 5, this.d, "50", null, 16, null);
            return;
        L8:
            r15 = null;
            goto L9
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ChannelInviteListController a;
        final /* synthetic */ List<Long> b;

        e(ChannelInviteListController r1, List<Long> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ChannelInviteListController.wO(this.a).a();
            ChannelInviteListController.yO(this.a, this.b, false);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            ChannelInviteListController.wO(this.a).a();
            boolean r4 = false;
            if (r3 != null) goto L5;
        L7:
            ChannelInviteListController.yO(this.a, this.b, r4);
            return;
        L5:
            if (r3.baseInfo.joinMode != 2) goto L7;
            r4 = true;
            goto L7
        }
    }

    public static final class f implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ ChannelInviteListController b;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.data.i c;
        final /* synthetic */ int d;

        f(UserInfoKS r1, ChannelInviteListController r2, com.yy.hiyo.channel.component.setting.data.i r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r8, @Nullable ChannelDetailInfo r9) {
            if (r9 == null) goto L8;
            ChannelInfo r10 = r9.baseInfo;
            if (r10 == null) goto L8;
            CInterregion r11 = r10.region;
            if (r11 == null) goto L8;
            String r12 = r11.region;
        L10:
            if (r12 == null) goto L17;
            UserInfoKS r1 = this.a;
            if (r1.ver <= 0) goto L17;
            if (com.yy.appbase.util.r.a(r1.region, r12) == false) goto L17;
            ToastUtils.q(ChannelInviteListController.vO(this.b), x0.k(R.string.tips_cross_region_invite_channel), 0);
            com.yy.base.logger.m.l("ChannelInviteListController", "user:%s, channel:%s", new Object[]{this.a.region, r12});
            ChannelInviteListController.xO(this.b, this.c);
            return;
        L17:
            if (r8 == null) goto L22;
            UserInfoKS r13 = this.a;
            if (r13 == null) goto L22;
            this.b.BO(this.c, r8, r13, this.d);
            return;
        L22:
            ChannelInviteListWindow r14 = ChannelInviteListController.uO(this.b);
            if (r14 == null) goto L29;
            z3 r15 = r14.getPage();
            if (r15 == null) goto L30;
            r15.Vc(this.d, true);
            return;
        L30:
            return;
        L29:
            return;
        L8:
            r12 = null;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class g implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelInviteListController a;
        final /* synthetic */ String b;

        g(ChannelInviteListController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r1) {
            com.yy.hiyo.channel.component.setting.viewmodel.j.a.C1360a.a(this, r1);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r6, long r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            ChannelInviteListWindow r8 = ChannelInviteListController.uO(this.a);
            if (r8 == null) goto L34;
            z3 r9 = r8.getPage();
            if (r9 == null) goto L35;
            ChannelInviteListController r10 = this.a;
            String r0 = this.b;
            r9.hideLoading();
            List<com.yy.hiyo.channel.component.setting.data.i> r1 = r10.GO(r6, r0);
            if (r6.isEmpty() == false) goto L9;
        L25:
            r9.Oc(x0.k(R.string.no_search_result), 0);
            return;
        L9:
            if (r1.isEmpty() == true) goto L25;
            if (r1.size() <= 0) goto L24;
            Iterator<T> r11 = r1.iterator();
        L15:
            if (r11.hasNext() == false) goto L24;
            com.yy.hiyo.channel.component.setting.data.i r2 = (com.yy.hiyo.channel.component.setting.data.i) r11.next();
            if (ChannelInviteListController.tO(r10).contains(r2) == false) goto L20;
            r2.l(true);
        L20:
            if (r2.c().a() == null) goto L15;
            ChannelUser r3 = r2.c().a();
            Intrinsics.e(r3);
            if (r3.roleType < 5) goto L15;
            r2.k(true);
        L24:
            r9.Ic(r1, 10);
            r9.xc();
            return;
        L35:
            return;
        }
    }

    public static final class h implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelInviteListController a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        h(ChannelInviteListController r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r2, long r3, boolean r5) {
            ChannelInviteListWindow r4 = ChannelInviteListController.uO(this.a);
            if (r4 == null) goto L7;
            z3 r6 = r4.getPage();
            if (r6 == null) goto L7;
            r6.Kc(this.b, false);
        L7:
            Context r7 = ChannelInviteListController.vO(this.a);
            if (r5 == true) goto L10;
            String r8 = x0.l(R.string.tips_set_role_success, new Object[]{this.c});
        L11:
            ToastUtils.q(r7, r8, 0);
            return;
        L10:
            r8 = x0.k(R.string.tips_channel_invite_wait_accept);
            goto L11
        }
    }

    public static final class i implements GroupSettingViewModel.b {
        final /* synthetic */ ChannelInviteListController a;
        final /* synthetic */ boolean b;

        i(ChannelInviteListController r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void b(long r1, @Nullable String r3) {
            GroupSettingViewModel.b.a.a(this, r1, r3);
            ChannelInviteListController.wO(this.a).a();
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
        public void d(@Nullable String r1, long r2, boolean r4) {
            ChannelInviteListController.wO(this.a).a();
            if (this.b == false) goto L5;
            ChannelInviteListController.zO(this.a);
        L6:
            this.a.onBack();
            return;
        L5:
            ToastUtils.l(ChannelInviteListController.vO(this.a), R.string.tips_invite_group_success);
            goto L6
        }
    }

    static {
        h = new a(null);
    }

    public ChannelInviteListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.b(ChannelInviteListController$progressDialog$2.INSTANCE);
        this.f = "";
        this.g = new ArrayList();
    }

    private final void AO(com.yy.hiyo.channel.component.setting.data.i r3) {
        List<com.yy.hiyo.channel.component.setting.data.i> r0 = this.g;
        monitor-enter(r0);
        this.g.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final com.yy.appbase.ui.dialog.m0 CO() {
        return (com.yy.appbase.ui.dialog.m0) this.a.getValue();
    }

    private final void DO() {
        ChannelInviteListWindow r0 = this.b;
        if (r0 == null) goto L7;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L7;
        String r3 = x0.k(R.string.title_channel_add_new_member);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title_channel_add_new_member)");
        r1.setLeftTitle(r3);
        r1.showLoading();
    L7:
        ChannelInviteListWindow r2 = this.b;
        if (r2 == null) goto L12;
        z3 r4 = r2.getPage();
        if (r4 == null) goto L12;
        String r5 = x0.k(R.string.title_channel_add_new_member);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_channel_add_new_member)");
        r4.setLeftTitle(r5);
    L12:
        ChannelInviteListWindow r6 = this.b;
        if (r6 == null) goto L17;
        z3 r7 = r6.getPage();
        if (r7 == null) goto L17;
        r7.setPageMode(z3.j.a());
    L17:
        ChannelInviteListWindow r8 = this.b;
        if (r8 == null) goto L22;
        z3 r9 = r8.getPage();
        if (r9 == null) goto L22;
        String r10 = x0.k(R.string.btn_invite_group);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.btn_invite_group)");
        r9.setRightBtn(r10);
    L22:
        ChannelInviteListWindow r11 = this.b;
        if (r11 == null) goto L27;
        z3 r12 = r11.getPage();
        if (r12 == null) goto L27;
        r12.Nc(R.drawable.bg_ffc102_24dp, com.yy.base.utils.i.e("#ffffff"));
    L27:
        ChannelInviteListWindow r13 = this.b;
        if (r13 == null) goto L32;
        z3 r14 = r13.getPage();
        if (r14 == null) goto L32;
        r14.Mc(w0.d(15.0f), w0.d(5.0f), w0.d(15.0f), w0.d(5.0f));
    L32:
        ChannelInviteListWindow r15 = this.b;
        if (r15 == null) goto L37;
        z3 r16 = r15.getPage();
        if (r16 == null) goto L37;
        r16.showLoading();
    L37:
        com.yy.hiyo.channel.component.setting.manager.h r17 = this.c;
        if (r17 == null) goto L40;
        r17.h(new c(this));
    L40:
        ChannelInviteListWindow r18 = this.b;
        if (r18 == null) goto L46;
        z3 r19 = r18.getPage();
        if (r19 == null) goto L47;
        String r20 = x0.k(R.string.tips_search_friend);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.tips_search_friend)");
        r19.setSearchTip(r20);
        return;
    L47:
        return;
    }

    private final void FO(com.yy.hiyo.channel.component.setting.data.i r3) {
        List<com.yy.hiyo.channel.component.setting.data.i> r0 = this.g;
        monitor-enter(r0);
        this.g.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final void HO(int r10, int r11, long r12, String r14, String r15) {
        GroupSettingViewModel r0 = this.d;
        if (r0 == null) goto L6;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        String r5 = x0.k(R.string.tips_set_failed);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_set_failed)");
        r0.T(r1, r12, r11, r5, false, new h(this, r10, r15), r14);
        return;
    }

    static /* synthetic */ void IO(ChannelInviteListController r7, int r8, int r9, long r10, String r12, String r13, int r14, Object r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = "";
    L5:
        r7.HO(r8, r9, r10, r12, r13);
    }

    private final void JO(List<Long> r10, boolean r11) {
        this.mDialogLinkManager.x(CO());
        GroupSettingViewModel r2 = this.d;
        if (r2 == null) goto L6;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        String r6 = x0.k(R.string.tips_channel_invite_member_failed);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_…nel_invite_member_failed)");
        r2.V(r3, r10, 5, r6, new i(this, r11), "50");
        return;
    }

    private final void KO() {
        if (RoomTrack.INSTANCE.getUserRole(this.f) < 10) goto L6;
        com.yy.base.logger.m.l("ChannelInviteListController", "showApproveSuccessDialog ", new Object[0]);
        ToastUtils.l(this.mContext, R.string.tips_invite_group_success);
        return;
    L6:
        com.yy.appbase.ui.dialog.k0 r0 = new com.yy.appbase.ui.dialog.k0(x0.k(R.string.tips_channel_invite_dialog_approve_new), x0.k(R.string.tips_black_enter_ok), 0, true, null);
        r0.f(false);
        this.mDialogLinkManager.x(r0);
    }

    public static final /* synthetic */ List tO(ChannelInviteListController r0) {
        return r0.g;
    }

    public static final /* synthetic */ ChannelInviteListWindow uO(ChannelInviteListController r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context vO(ChannelInviteListController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h wO(ChannelInviteListController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ void xO(ChannelInviteListController r0, com.yy.hiyo.channel.component.setting.data.i r1) {
        r0.FO(r1);
    }

    public static final /* synthetic */ void yO(ChannelInviteListController r0, List r1, boolean r2) {
        r0.JO(r1, r2);
    }

    public static final /* synthetic */ void zO(ChannelInviteListController r0) {
        r0.KO();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void B9() {
        com.yy.hiyo.channel.component.setting.callback.s.a.l(this);
    }

    public final void BO(@NotNull com.yy.hiyo.channel.component.setting.data.i r4, @NotNull String r5, @NotNull UserInfoKS r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "memberItem");
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "userInfo");
        GroupSettingViewModel r0 = this.d;
        if (r0 == null) goto L6;
        r0.v(r5, r6.uid, new b(this, r7, r4));
        return;
    }

    public final void EO() {
        ChannelInviteListWindow r0 = this.b;
        if (r0 == null) goto L9;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L9;
        if (r1.getMode() != 1) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L12;
        this.mWindowMgr.p(true, this.b);
        return;
    L12:
        ChannelInviteListWindow r3 = this.b;
        if (r3 == null) goto L19;
        z3 r4 = r3.getPage();
        if (r4 == null) goto L20;
        r4.pc(0);
        return;
    L20:
        return;
    L19:
        return;
    L9:
        r2 = false;
        goto L10
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.i> GO(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r7, "searchKey");
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L16;
        com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r8.next();
        UserInfoKS r2 = r1.c().c();
        if (r2 == null) goto L8;
        String r3 = r2.nick;
    L9:
        boolean r4 = false;
        if (r3 != null) goto L12;
    L14:
        if (r4 == false) goto L4;
        r0.add(r1);
        goto L4
    L12:
        if (kotlin.text.h.S(r3, r7, true) != true) goto L14;
        r4 = true;
        goto L14
    L8:
        r3 = null;
        goto L9
    L16:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public boolean J() {
        return com.yy.hiyo.channel.component.setting.callback.s.a.c(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    @NotNull
    public List<com.yy.hiyo.channel.component.setting.data.i> Nw() {
        return com.yy.hiyo.channel.component.setting.callback.s.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void R(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        DO();
        return;
    L9:
        com.yy.hiyo.channel.component.setting.manager.h r1 = this.c;
        if (r1 == null) goto L13;
        r1.h(new g(this, r3));
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void X() {
        ChannelInviteListWindow r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() == null) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.c();
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void Z2(int r5, int r6, boolean r7, @Nullable com.yy.hiyo.channel.component.setting.data.i r8) {
        ChannelInviteListWindow r9 = this.b;
        if (r9 == null) goto L9;
        z3 r10 = r9.getPage();
        if (r10 == null) goto L9;
        if (r10.getMode() != 1) goto L9;
        boolean r11 = true;
    L10:
        if (r11 == false) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.d();
    L12:
        com.yy.base.logger.m.l("ChannelInviteListController", "invite onItemCallback", new Object[0]);
        if (r8 == null) goto L17;
        com.yy.hiyo.channel.component.setting.data.g r12 = r8.c();
        if (r12 == null) goto L17;
        UserInfoKS r13 = r12.c();
    L18:
        if (r13 != null) goto L20;
        return;
    L20:
        if (r7 == true) goto L22;
        FO(r8);
        ChannelInviteListWindow r14 = this.b;
        if (r14 == null) goto L36;
        z3 r15 = r14.getPage();
        if (r15 == null) goto L37;
        r15.Vc(r5, false);
        return;
    L37:
        return;
    L36:
        return;
    L22:
        if ((this.g.size() + 1) <= 9) goto L25;
        ToastUtils.l(this.mContext, R.string.tips_invite_max);
        return;
    L25:
        AO(r8);
        com.yy.appbase.service.g0 r16 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        UserInfoKS r17 = r8.c().c();
        Intrinsics.e(r17);
        UserInfoKS r18 = r16.u3(r17.uid);
        Intrinsics.checkNotNullExpressionValue(r18, "getService(IUserInfoServ….data().userInfoKS!!.uid)");
        GroupSettingViewModel r19 = this.d;
        if (r19 == null) goto L35;
        r19.z(new f(r18, this, r8, r5));
        return;
    L35:
        return;
    L17:
        r13 = null;
    L9:
        r11 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public boolean d1(@Nullable Long r1) {
        return com.yy.hiyo.channel.component.setting.callback.s.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void dc(int r1, @NotNull IGroupItem<?> r2, @NotNull View r3) {
        com.yy.hiyo.channel.component.setting.callback.s.a.j(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    /* JADX INFO: renamed from: do */
    public void mo758do(int r1, @NotNull com.yy.hiyo.channel.component.setting.data.i r2, boolean r3) {
        com.yy.hiyo.channel.component.setting.callback.s.a.e(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    @Nullable
    public DefaultWindow getCurWindow() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public int getMyRole() {
        return com.yy.hiyo.channel.component.setting.callback.s.a.b(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void h8(int r2, @NotNull IGroupItem<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        ChannelInviteListWindow r4 = this.b;
        boolean r5 = true;
        if (r4 == null) goto L9;
        z3 r6 = r4.getPage();
        if (r6 == null) goto L9;
        if (r6.getMode() != 1) goto L9;
    L10:
        if (r5 == false) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.d();
    L12:
        com.yy.base.logger.m.l("ChannelInviteListController", "invite onItemCallback", new Object[0]);
        return;
    L9:
        r5 = false;
        goto L10
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r0 = Integer.valueOf(r3.what);
    L6:
        int r1 = com.yy.appbase.a.d.L;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L16;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        this.f = (String) r4;
        ChannelInviteListWindow r5 = this.b;
        if (r5 == null) goto L14;
        this.mWindowMgr.p(false, r5);
    L14:
        this.d = new GroupSettingViewModel(this.f);
        this.c = new com.yy.hiyo.channel.component.setting.manager.h(this.f);
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.b = new ChannelInviteListWindow(r2, this);
        DO();
        this.mWindowMgr.r(this.b, true);
        return;
    L16:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void ls(long r9, int r11) {
        UserInfoKS r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r9);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        GroupSettingViewModel r0 = this.d;
        if (r0 == null) goto L5;
        r0.z(new d(r2, this, r11, r9));
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.j2();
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
        if (this.f.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.f) == false) goto L27;
        ChannelInviteListWindow r6 = this.b;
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

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void onBack() {
        EO();
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        EO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.g.clear();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void qo(boolean r1) {
        com.yy.hiyo.channel.component.setting.callback.s.a.f(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void t1() {
        ChannelInviteListWindow r0 = this.b;
        if (r0 == null) goto L8;
        z3 r1 = r0.getPage();
        if (r1 == null) goto L9;
        z3.Cc(r1, kotlin.collections.r.m(), 0, 2, null);
        r1.xc();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.s
    public void tM() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.g.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        UserInfoKS r2 = ((com.yy.hiyo.channel.component.setting.data.i) r1.next()).c().c();
        Intrinsics.e(r2);
        r0.add(Long.valueOf(r2.uid));
        goto L4
    L7:
        if (r0.size() != 0) goto L9;
        return;
    L9:
        this.mDialogLinkManager.x(CO());
        GroupSettingViewModel r3 = this.d;
        if (r3 == null) goto L14;
        r3.z(new e(this, r0));
        return;
    }
}
