package com.yy.hiyo.channel.component.setting.controller;

import android.content.ClipData;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.setting.page.s3;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.RoomProfileWindow;
import common.Result;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.DisbandRes;
import net.ihago.game.srv.result.GameInnerStatus;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RoomProfileController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.u {

    @NotNull
    public static final a t = null;

    @Nullable
    private com.yy.hiyo.channel.base.service.y.b b;

    @Nullable
    private ChannelReportManager c;

    @Nullable
    private RoomProfileWindow d;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private int h;

    @Nullable
    private GroupSettingViewModel i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;

    @NotNull
    private final kotlin.j r;
    private boolean s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ RoomProfileController a;
        final /* synthetic */ String b;

        @SourceDebugExtension
        public static final class a implements com.yy.hiyo.channel.base.service.j.b {
            final /* synthetic */ RoomProfileController a;

            a(RoomProfileController r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void a(@Nullable String r3) {
                ToastUtils.l(RoomProfileController.BO(this.a), R.string.tips_top_channel_can_not_delete);
                com.yy.base.logger.m.l("RoomProfileController", "top channel can not delete, channelId: " + r3, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void b(@Nullable String r4, @Nullable DisbandRes r5, long r6, @NotNull String r8) {
                Intrinsics.checkNotNullParameter(r8, "errorTips");
                if (r5 == null) goto L7;
                Result r7 = r5.result;
                if (r7 == null) goto L7;
                Boolean r9 = Boolean.valueOf(CommonExtensionsKt.i(r7));
            L8:
                RoomProfileController r0 = this.a;
                if (r9 != null) goto L11;
            L12:
                ToastUtils.q(RoomProfileController.BO(r0), x0.k(R.string.tips_channel_disband_failed), 0);
            L13:
                com.yy.base.logger.m.l("RoomProfileController", "disband channel failed, channelId: " + r4 + " code: " + r6 + " tips:" + r8, new Object[0]);
                return;
            L11:
                if (Intrinsics.c(r9, Boolean.FALSE) == false) goto L13;
            L7:
                r9 = null;
                goto L8
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void c(@Nullable String r3) {
                ToastUtils.q(RoomProfileController.BO(this.a), x0.k(R.string.tips_channel_can_not_disband_has_member), 0);
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void onSuccess(@Nullable String r6) {
                if (Intrinsics.c(d1.p("key_last_entry_room" + com.yy.appbase.account.b.n(), ""), r6) == false) goto L5;
                d1.t("key_last_entry_room" + com.yy.appbase.account.b.n());
            L5:
                ToastUtils.q(RoomProfileController.BO(this.a), x0.k(R.string.tips_channel_dismiss_success), 0);
                com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
                if (r0 == null) goto L8;
                com.yy.hiyo.channel.base.service.j r1 = r0.tm(r6);
            L10:
                if (r1 != null) goto L12;
            L27:
                this.a.sendMessage(com.yy.appbase.a.d.g, -1, -1, r6);
                return;
            L12:
                if (r1.v().isFromChannelParty() == false) goto L27;
                if (EnterParam.useTextChannelAndVoiceCoexistence() == false) goto L16;
            L15:
                this.a.sendMessage(com.yy.appbase.a.d.g, -1, -1, r6);
                RoomProfileController.KO(this.a, r1);
                return;
            L16:
                Integer r2 = (Integer) r1.x().G0("roombackchoice", 0);
                if (r2 == null) goto L22;
                if (r2.intValue() == 0) goto L15;
            L22:
                if (r2 == null) goto L27;
                if (r2.intValue() != 1) goto L27;
            L8:
                r1 = null;
                goto L10
            }
        }

        b(RoomProfileController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            GroupSettingViewModel r0 = RoomProfileController.JO(this.a);
            if (r0 == null) goto L5;
            r0.j(new a(this.a));
        L5:
            com.yy.hiyo.channel.service.f0.a(RoomProfileController.EO(this.a));
            com.yy.hiyo.channel.cbase.channelhiido.a.a.r4(RoomProfileController.EO(this.a), this.b);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ RoomProfileController a;

        c(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            com.yy.hiyo.channel.base.service.z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            com.yy.hiyo.channel.base.service.z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            com.yy.hiyo.channel.base.service.z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r7, @Nullable ChannelDetailInfo r8) {
            if (RoomProfileController.IO(this.a) != null) goto L6;
            return;
        L6:
            if (Intrinsics.c(r7, RoomProfileController.EO(this.a)) == true) goto L8;
            return;
        L8:
            if (r8 == null) goto L10;
            ChannelInfo r0 = r8.baseInfo;
        L11:
            if (r0 == null) goto L29;
            RoomProfileWindow r1 = RoomProfileController.IO(this.a);
            if (r1 == null) goto L30;
            s3 r2 = r1.getPage();
            if (r2 == null) goto L31;
            RoomProfileController r3 = this.a;
            ChannelInfo r9 = r8.baseInfo;
            if (r9 == null) goto L32;
            Intrinsics.checkNotNullExpressionValue(r9, "baseInfo");
            RoomProfileController.NO(r3, r9.enterMode);
            RoomProfileController.PO(r3, r9.isPrivate);
            int r4 = RoomProfileController.HO(r3);
            boolean r5 = RoomProfileController.FO(r3);
            GroupSettingViewModel r6 = RoomProfileController.JO(r3);
            boolean r10 = true;
            if (r6 != null) goto L21;
        L23:
            r10 = false;
        L24:
            r2.ge(r4, r5, r10);
            String r11 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r11, "it.name");
            r2.ee(r11);
            String r12 = r9.announcement;
            Intrinsics.checkNotNullExpressionValue(r12, "it.announcement");
            r2.Zd(r12);
            r2.Vd(r9.enterMode);
            r2.Od(r9.notAutoInviteMicro);
            r2.he(r9.sendPicSwitch);
            s3.Xd(r2, r9.noShowInPublic, false, 2, null);
            ThemeItemBean r13 = r9.theme;
            if (r13 == null) goto L33;
            Intrinsics.checkNotNullExpressionValue(r13, "theme");
            r2.Pd(r13);
            return;
        L33:
            return;
        L21:
            if (r6.J() != true) goto L23;
        L32:
            return;
        L31:
            return;
        L30:
            return;
        L29:
            return;
        L10:
            r0 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ RoomProfileController a;

        d(RoomProfileController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(RoomProfileController r0, ChannelDetailInfo r1, ChannelDetailInfo r2, String r3) {
            d(r0, r1, r2, r3);
        }

        private static final void d(RoomProfileController r5, ChannelDetailInfo r6, ChannelDetailInfo r7, String r8) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r7, "$it");
            if (TextUtils.isEmpty(r6.baseInfo.roomAvatar) == false) goto L5;
        L7:
            boolean r0 = false;
        L8:
            RoomProfileController.MO(r5, r0);
            RoomProfileWindow r1 = RoomProfileController.IO(r5);
            if (r1 == null) goto L22;
            s3 r2 = r1.getPage();
            if (r2 == null) goto L23;
            com.yy.base.logger.m.l("cpt", "get [" + r6.baseInfo.name + "] room_avatar = " + r6.baseInfo.roomAvatar + " , owner_user_avatar " + r8, new Object[0]);
            if (RoomProfileController.CO(r5) == true) goto L18;
            if (r7.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L18;
            r2.Sd();
            return;
        L18:
            if (RoomProfileController.CO(r5) == false) goto L20;
            r8 = r6.baseInfo.roomAvatar;
        L20:
            Intrinsics.checkNotNullExpressionValue(r8, "if (mCoverIsUpload) info…eInfo.roomAvatar else url");
            r2.de(r8);
            return;
        L23:
            return;
        L22:
            return;
        L5:
            if (r6.baseInfo.roomAvatar.equals(r8) == true) goto L7;
            r0 = true;
            goto L8
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("RoomProfileController", "get groupInfo failed, gid: " + r1 + " errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r8, @Nullable final ChannelDetailInfo r9) {
            if (r9 == null) goto L23;
            final RoomProfileController r10 = this.a;
            RoomProfileController.NO(r10, r9.baseInfo.enterMode);
            RoomProfileController.PO(r10, r9.baseInfo.isPrivate);
            RoomProfileController.LO(r10, r9.baseInfo.ownerUid, new s0(r10, r9, r9));
            RoomProfileWindow r0 = RoomProfileController.IO(r10);
            if (r0 == null) goto L24;
            s3 r1 = r0.getPage();
            if (r1 == null) goto L25;
            ChannelInfo r2 = r9.baseInfo;
            Intrinsics.checkNotNullExpressionValue(r2, "it.baseInfo");
            r1.bd(r2, RoomProfileController.AO(r10));
            UserInfoKS r3 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r3, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
            String r4 = r9.baseInfo.region.region;
            boolean r5 = false;
            com.yy.base.logger.m.l("RoomProfileController", "check region, channelRegion=" + r4 + ", userRegion=" + r3.region, new Object[0]);
            String r6 = r9.baseInfo.pid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.baseInfo.pid");
            if (r6.length() <= 0) goto L10;
            boolean r7 = true;
        L11:
            if (r7 == true) goto L13;
        L15:
            r1.setParentChannelVisible(false);
        L16:
            r1.hideAllStatus();
            RoomProfileController.RO(r10);
            int r11 = RoomProfileController.HO(r10);
            boolean r12 = r9.baseInfo.isPrivate;
            GroupSettingViewModel r13 = RoomProfileController.JO(r10);
            if (r13 != null) goto L19;
        L21:
            r1.ge(r11, r12, r5);
            return;
        L19:
            if (r13.J() != true) goto L21;
            r5 = true;
            goto L21
        L13:
            if (com.yy.appbase.util.r.b(r3.region, r4) == false) goto L15;
            String r14 = r9.baseInfo.pid;
            Intrinsics.checkNotNullExpressionValue(r14, "it.baseInfo.pid");
            RoomProfileController.OO(r10, r14);
            goto L16
        L10:
            r7 = false;
            goto L11
        L25:
            return;
        L24:
            return;
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.service.d1.f {
        final /* synthetic */ RoomProfileController a;

        e(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("RoomProfileController", "get my roleType failed, cid: " + r1 + "  errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r4, int r5) {
            boolean r0 = false;
            com.yy.base.logger.m.l("RoomProfileController", "my roleType: " + r5, new Object[0]);
            RoomProfileController.QO(this.a, r5);
            RoomProfileWindow r6 = RoomProfileController.IO(this.a);
            if (r6 == null) goto L17;
            s3 r7 = r6.getPage();
            if (r7 == null) goto L18;
            RoomProfileController r8 = this.a;
            GroupSettingViewModel r1 = RoomProfileController.JO(r8);
            if (r1 != null) goto L9;
        L11:
            int r2 = RoomProfileController.HO(r8);
            GroupSettingViewModel r3 = RoomProfileController.JO(r8);
            if (r3 == null) goto L14;
            Boolean r9 = Boolean.valueOf(r3.K());
        L15:
            r7.be(r2, r0, r9);
            r7.ge(RoomProfileController.HO(r8), RoomProfileController.FO(r8), r0);
            return;
        L14:
            r9 = null;
            goto L15
        L9:
            if (r1.J() != true) goto L11;
            r0 = true;
            goto L11
        L18:
            return;
        }
    }

    public static final class f implements com.yy.appbase.callback.b<ThemeItemBean> {
        final /* synthetic */ RoomProfileController a;

        f(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ThemeItemBean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable ThemeItemBean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L10;
            RoomProfileWindow r4 = RoomProfileController.IO(this.a);
            if (r4 == null) goto L11;
            s3 r5 = r4.getPage();
            if (r5 == null) goto L12;
            r5.Pd(r2);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class g implements com.yy.hiyo.channel.base.service.b {
        final /* synthetic */ RoomProfileController a;

        g(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.b
        public void b(long r1, @Nullable String r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.b
        public void c(@NotNull String r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            SeatTrack.INSTANCE.reportInviteTakeSeatSwitch(RoomProfileController.HO(this.a), RoomProfileController.EO(this.a), r4);
            RoomProfileWindow r5 = RoomProfileController.IO(this.a);
            if (r5 == null) goto L8;
            s3 r6 = r5.getPage();
            if (r6 == null) goto L9;
            r6.Od(r4);
            return;
        L9:
            return;
        }
    }

    public static final class h implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ RoomProfileController a;
        final /* synthetic */ String b;

        h(RoomProfileController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            GroupSettingViewModel r0 = RoomProfileController.JO(this.a);
            if (r0 == null) goto L5;
            r0.i();
        L5:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.q4(RoomProfileController.EO(this.a), this.b);
        }
    }

    public static final class i implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ RoomProfileController a;

        public static final class a implements GroupSettingViewModel.b {
            final /* synthetic */ RoomProfileController a;

            a(RoomProfileController r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void b(long r1, @Nullable String r3) {
                GroupSettingViewModel.b.a.a(this, r1, r3);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void d(@Nullable String r1, long r2, boolean r4) {
                ToastUtils.l(RoomProfileController.BO(this.a), R.string.tips_delete_role_success);
                RoomProfileController.GO(this.a).p(true, RoomProfileController.IO(this.a));
            }
        }

        i(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            GroupSettingViewModel r1 = RoomProfileController.JO(this.a);
            if (r1 == null) goto L5;
            Context r2 = RoomProfileController.BO(this.a);
            Intrinsics.checkNotNullExpressionValue(r2, "mContext");
            long r3 = com.yy.appbase.account.b.n();
            String r6 = x0.k(R.string.tips_delete_role_fail);
            Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_delete_role_fail)");
            GroupSettingViewModel.U(r1, r2, r3, 1, r6, false, new a(this.a), null, 64, null);
        L5:
            com.yy.hiyo.channel.service.f0.e(RoomProfileController.EO(this.a));
        }
    }

    public static final class j implements com.yy.hiyo.channel.base.service.y.n {
        final /* synthetic */ RoomProfileController a;
        final /* synthetic */ boolean b;

        j(RoomProfileController r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.n
        public void onError(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.n
        public void onSuccess() {
            RoomProfileWindow r0 = RoomProfileController.IO(this.a);
            if (r0 == null) goto L8;
            s3 r1 = r0.getPage();
            if (r1 == null) goto L9;
            s3.Xd(r1, this.b, false, 2, null);
            return;
        L9:
            return;
        }
    }

    public static final class k implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ RoomProfileController a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ RoomProfileController a;

            a(RoomProfileController r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1.booleanValue(), r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                com.yy.base.logger.m.l("setSendPicSwitch", "errCode = " + r2 + ", msg = " + r3, new Object[0]);
            }

            public void a(boolean r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                RoomProfileWindow r4 = RoomProfileController.IO(this.a);
                if (r4 == null) goto L8;
                s3 r5 = r4.getPage();
                if (r5 == null) goto L9;
                r5.he(r2);
                return;
            L9:
                return;
            }
        }

        k(RoomProfileController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            if (r6 == null) goto L7;
            RoomProfileController r7 = this.a;
            String r0 = this.b;
            boolean r8 = !r6.baseInfo.sendPicSwitch;
            com.yy.hiyo.channel.cbase.module.teamup.a.a.D(RoomProfileController.EO(r7), r0, String.valueOf(r7.getMyRole()), r8);
            GroupSettingViewModel r1 = RoomProfileController.JO(r7);
            if (r1 == null) goto L8;
            r1.o0(r8, new a(r7));
            return;
        L8:
            return;
        }
    }

    @SourceDebugExtension
    public static final class l implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a<String> b;

        l(long r1, com.yy.base.callback.a<String> r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("RoomProfileController", "loadChannelOwnerInfo onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r8) {
            Intrinsics.checkNotNullParameter(r8, "userInfo");
            long r0 = this.a;
            com.yy.base.callback.a<String> r2 = this.b;
            Iterator<T> r9 = r8.iterator();
        L4:
            if (r9.hasNext() == false) goto L8;
            UserInfoKS r3 = (UserInfoKS) r9.next();
            if (r0 != r3.uid) goto L4;
            r2.onResponse(r3.avatar);
            goto L4
        }
    }

    public static final class m implements com.yy.hiyo.channel.base.service.y.h {
        final /* synthetic */ RoomProfileController a;

        m(RoomProfileController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelEditAvatarController", "updateChannelAvatar failed, channelId: " + r2 + " , code: " + r3 + ", tips: " + r4, new Object[0]);
            RoomProfileController.DO(this.a).a();
            if (r3 == 1016) goto L6;
            ToastUtils.q(RoomProfileController.BO(this.a), x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void onSuccess(@Nullable String r2) {
            RoomProfileController.DO(this.a).a();
            if (r2 == null) goto L10;
            RoomProfileWindow r0 = RoomProfileController.IO(this.a);
            if (r0 == null) goto L11;
            s3 r1 = r0.getPage();
            if (r1 == null) goto L12;
            r1.de(r2);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        t = new a(null);
    }

    public RoomProfileController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.f = "";
        this.g = "";
        this.h = -1;
        this.n = -1;
        this.o = 1;
        this.r = kotlin.k.a(LazyThreadSafetyMode.NONE, RoomProfileController$mLoadingDialog$2.INSTANCE);
    }

    public static final /* synthetic */ int AO(RoomProfileController r0) {
        return r0.j;
    }

    public static final /* synthetic */ Context BO(RoomProfileController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ boolean CO(RoomProfileController r0) {
        return r0.s;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h DO(RoomProfileController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ String EO(RoomProfileController r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean FO(RoomProfileController r0) {
        return r0.p;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f GO(RoomProfileController r0) {
        return r0.mWindowMgr;
    }

    public static final /* synthetic */ int HO(RoomProfileController r0) {
        return r0.h;
    }

    public static final /* synthetic */ RoomProfileWindow IO(RoomProfileController r0) {
        return r0.d;
    }

    public static final /* synthetic */ GroupSettingViewModel JO(RoomProfileController r0) {
        return r0.i;
    }

    public static final /* synthetic */ void KO(RoomProfileController r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.aP(r1);
    }

    public static final /* synthetic */ void LO(RoomProfileController r0, long r1, com.yy.base.callback.a r3) {
        r0.bP(r1, r3);
    }

    public static final /* synthetic */ void MO(RoomProfileController r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void NO(RoomProfileController r0, int r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void OO(RoomProfileController r0, String r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void PO(RoomProfileController r0, boolean r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void QO(RoomProfileController r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void RO(RoomProfileController r0) {
        r0.eP();
    }

    private final void SO() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(this.f);
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r1.R2();
        if (r2 == null) goto L11;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L11;
        String r4 = r3.getId();
    L12:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_confirm_dismiss_party), x0.k(R.string.minor_dialog_ok), x0.k(R.string.btn_cancel), true, true, new b(this, r4));
        if (this.mDialogLinkManager.m() == true) goto L15;
        this.mDialogLinkManager.x(r5);
    L15:
        com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r6.D1();
        r6.p4(this.f, r4);
        return;
    L11:
        r4 = null;
        goto L12
    }

    private final com.yy.hiyo.channel.base.service.y.b TO() {
        com.yy.hiyo.channel.base.service.y.b r0 = this.b;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        c r1 = new c(this);
        this.b = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private final com.yy.appbase.ui.dialog.m0 UO() {
        return (com.yy.appbase.ui.dialog.m0) this.r.getValue();
    }

    private final void VO() {
        if (this.h == 15) goto L13;
        GroupSettingViewModel r0 = this.i;
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == false) goto L13;
        return;
    L7:
        if (r0.J() == true) goto L9;
        r1 = true;
    L13:
        if (d1.g("key_channel_setting_show_new_bg_point", false) == false) goto L20;
        d1.u("key_channel_setting_show_new_bg_point", false);
        RoomProfileWindow r2 = this.d;
        if (r2 == null) goto L21;
        s3 r3 = r2.getPage();
        if (r3 == null) goto L22;
        r3.setNewBgPointVisibility(8);
        return;
    L22:
        return;
    L21:
        return;
    }

    private final void WO() {
        RoomProfileWindow r0 = this.d;
        if (r0 == null) goto L12;
        s3 r1 = r0.getPage();
        if (r1 == null) goto L12;
        GroupSettingViewModel r2 = this.i;
        boolean r3 = false;
        if (r2 != null) goto L9;
    L11:
        r1.setMasterVisible(!r3);
        goto L12
    L9:
        if (r2.N() != true) goto L11;
        r3 = true;
    L12:
        GroupSettingViewModel r4 = this.i;
        if (r4 == null) goto L15;
        r4.k(new d(this));
    L15:
        GroupSettingViewModel r5 = this.i;
        if (r5 == null) goto L18;
        r5.C(new e(this));
    L18:
        GroupSettingViewModel r6 = this.i;
        if (r6 == null) goto L21;
        r6.D(new RoomProfileController$initRoomInfo$3(this));
    L21:
        dP();
    }

    private static final void XO(RoomProfileController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.mWindowMgr.p(false, r2.d);
    }

    private static final void YO(RoomProfileController r5, com.yy.hiyo.channel.base.bean.plugins.b r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
    L9:
        r5.SO();
        return;
    L5:
        if (r6.a() != GameInnerStatus.StatusStart.getValue()) goto L7;
    L8:
        ToastUtils.l(r5.vO().getContext(), R.string.tips_assist_game_ing_cannot_delete_room);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_cant_dismiss_news_show"));
        return;
    L7:
        if (r6.a() != GameInnerStatus.StatusGameingPing.getValue()) goto L9;
        goto L8
    }

    private static final void ZO(RoomProfileController r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        ToastUtils.q(r2.mContext, x0.k(R.string.upload_failed), 0);
        com.yy.base.logger.m.l("ChannelProfileEditController", "upload failed", new Object[0]);
        return;
    L11:
        r2.mDialogLinkManager.x(r2.UO());
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.cP(r3);
        return;
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void aP(com.yy.hiyo.channel.base.service.j r3) {
        EnterParam.openBackChannelAndParty(r3, r3.x().U5(null).baseInfo.pid, Boolean.FALSE);
    }

    private final void bP(long r3, com.yy.base.callback.a<String> r5) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L6;
        r0.EB(r3, new l(r3, r5));
        return;
    }

    private final void cP(String r3) {
        GroupSettingViewModel r0 = this.i;
        if (r0 == null) goto L6;
        r0.n0(r3, new m(this));
        return;
    }

    private final void dP() {
        int r1 = 8;
        if (this.q == true) goto L5;
        RoomProfileWindow r0 = this.d;
        if (r0 == null) goto L26;
        s3 r2 = r0.getPage();
        if (r2 == null) goto L27;
    L20:
        r2.setManagementPointVisibility(r1);
        return;
    L27:
        return;
    L26:
        return;
    L5:
        if (d1.g("key_show_channel_lbs_switch_notice", true) == false) goto L11;
        RoomProfileWindow r3 = this.d;
        if (r3 == null) goto L22;
        r2 = r3.getPage();
        if (r2 == null) goto L23;
        r1 = 0;
        goto L20
    L23:
        return;
    L22:
        return;
    L11:
        RoomProfileWindow r4 = this.d;
        if (r4 == null) goto L24;
        r2 = r4.getPage();
        if (r2 != null) goto L20;
        return;
    }

    private final void eP() {
        int r1 = 0;
        if (this.h == 15) goto L13;
        GroupSettingViewModel r0 = this.i;
        if (r0 != null) goto L7;
    L9:
        boolean r2 = false;
    L10:
        if (r2 == false) goto L13;
        return;
    L7:
        if (r0.J() == true) goto L9;
        r2 = true;
    L13:
        if (d1.g("key_channel_setting_show_new_bg_point", false) == false) goto L19;
        RoomProfileWindow r3 = this.d;
        if (r3 == null) goto L26;
        s3 r4 = r3.getPage();
        if (r4 == null) goto L27;
    L24:
        r4.setNewBgPointVisibility(r1);
        return;
    L27:
        return;
    L26:
        return;
    L19:
        RoomProfileWindow r5 = this.d;
        if (r5 == null) goto L28;
        r4 = r5.getPage();
        if (r4 == null) goto L29;
        r1 = 8;
        goto L24
    L29:
        return;
    }

    private final void resetData() {
        this.i = null;
        this.f = "";
        this.g = "";
        this.h = -1;
        this.j = 0;
        this.o = 1;
        this.p = false;
    }

    public static /* synthetic */ void xO(RoomProfileController r0, com.yy.hiyo.channel.base.bean.plugins.b r1) {
        YO(r0, r1);
    }

    public static /* synthetic */ void yO(RoomProfileController r0, String r1) {
        ZO(r0, r1);
    }

    public static /* synthetic */ void zO(RoomProfileController r0) {
        XO(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void A2() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        com.yy.hiyo.channel.base.service.plugin.a r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(this.f);
    L6:
        if (r2 == null) goto L8;
        r1 = r2.R2();
    L8:
        if (r1 != null) goto L10;
    L14:
        SO();
        return;
    L10:
        if (r2.R2().yf().mode != 300) goto L12;
    L13:
        r2.R2().Oc(new q0(this));
        return;
    L12:
        if (r2.R2().yf().mode != 102) goto L14;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Df() {
        sendMessage(com.yy.appbase.a.d.z0, 0, 0, this.f);
        RoomTrack.INSTANCE.anchorListEnterClick();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Hc() {
        GroupSettingViewModel r0 = this.i;
        String r1 = null;
        if (r0 == null) goto L9;
        ChannelDetailInfo r2 = r0.z(null);
        if (r2 == null) goto L9;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L9;
        r1 = r3.announcement;
    L9:
        boolean r4 = true;
        if (this.h >= 10) goto L22;
        GroupSettingViewModel r5 = this.i;
        if (r5 != null) goto L14;
    L16:
        boolean r6 = false;
    L17:
        if (r6 == false) goto L22;
        if (TextUtils.isEmpty(r1) == false) goto L22;
        ToastUtils.l(this.mContext, R.string.tips_channel_empty_notice_no_permission);
        return;
    L14:
        if (r5.K() == true) goto L16;
        r6 = true;
    L22:
        Message r7 = Message.obtain();
        if (this.h >= 10) goto L32;
        GroupSettingViewModel r8 = this.i;
        if (r8 != null) goto L27;
    L29:
        r4 = false;
    L30:
        if (r4 == true) goto L32;
    L34:
        int r9 = com.yy.appbase.a.d.w;
    L35:
        r7.what = r9;
        Bundle r10 = new Bundle();
        r10.putString("currentGroupId", this.f);
        r10.putString("contentData", r1);
        r7.setData(r10);
        sendMessage(r7);
        return;
    L27:
        if (r8.K() != true) goto L29;
    L32:
        if (TextUtils.isEmpty(r1) == false) goto L34;
        r9 = com.yy.appbase.a.d.M;
        goto L35
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Mo(boolean r4) {
        GroupSettingViewModel r0 = this.i;
        if (r0 == null) goto L6;
        r0.Y(this.f, r4, new g(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Np() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.H;
        r0.obj = this.f;
        int r1 = this.j;
        if (r1 > 1) goto L5;
        r1 = 10;
    L5:
        r0.arg1 = r1;
        Bundle r2 = new Bundle();
        r2.putBoolean("show_lbs_notice", this.q);
        r0.setData(r2);
        sendMessage(r0);
        RoomProfileWindow r3 = this.d;
        if (r3 == null) goto L11;
        s3 r4 = r3.getPage();
        if (r4 == null) goto L12;
        r4.setManagementPointVisibility(8);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void OG() {
        d1.u("key_channel_show_debug_info_view", !d1.g("key_channel_show_debug_info_view", false));
        RoomProfileWindow r0 = this.d;
        if (r0 == null) goto L7;
        s3 r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.ie();
    L7:
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.channel.cbase.d.L;
        sendMessage(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Vo() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(this.f);
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r1.R2();
        if (r2 == null) goto L11;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L11;
        String r4 = r3.getId();
    L12:
        com.yy.hiyo.channel.cbase.module.teamup.a.a.E(this.f, r4, String.valueOf(getMyRole()));
        return;
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Ws(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cvid");
        q1.g(this.mContext).setPrimaryClip(ClipData.newPlainText("", r3));
        ToastUtils.l(this.mContext, R.string.channel_setting_copy_id);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X4();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Wy() {
        ChannelReportManager r0 = this.c;
        if (r0 == null) goto L6;
        FragmentActivity r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.W(r1, this.f);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Z() {
        sendMessage(com.yy.appbase.a.d.x, -1, -1, this.f);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s2();
        if (this.j != 15) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.c.a.A(this.f);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void Zj(boolean r3) {
        GroupSettingViewModel r0 = this.i;
        if (r0 == null) goto L6;
        r0.i0(r3, new j(this, r3));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void a1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).vu("FTEditChannelProfileCover", new r0(this), 8);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void aH() {
        com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.N));
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void b6() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class);
        String r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(this.f);
    L6:
        if (r2 != null) goto L8;
    L13:
        if (r2 == null) goto L19;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L19;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L19;
        r1 = r4.getId();
    L19:
        com.yy.appbase.ui.dialog.f0 r5 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tip_profile_close_room), x0.k(R.string.minor_dialog_ok), x0.k(R.string.btn_cancel), true, true, new h(this, r1));
        if (this.mDialogLinkManager.m() == true) goto L22;
        this.mDialogLinkManager.x(r5);
    L22:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.n4(this.f, r1);
        return;
    L8:
        if (r2.R2().yf().mode != 102) goto L13;
        if (((com.yy.hiyo.channel.service.bocaigame.b) r2.c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh() == false) goto L13;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_assist_gameing);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void bE() {
        sendMessage(com.yy.appbase.a.d.A, this.o, -1, this.f);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void dd() {
        GroupSettingViewModel r0 = this.i;
        if (r0 == null) goto L14;
        ChannelDetailInfo r1 = r0.z(null);
        if (r1 == null) goto L15;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 != null) goto L9;
        return;
    L9:
        if (r2.isPrivate == false) goto L11;
        int r3 = 2;
    L12:
        sendMessage(com.yy.appbase.a.d.K, r3, -1, this.f);
        return;
    L11:
        r3 = 1;
        goto L12
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public int getMyRole() {
        return this.h;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        String r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.d.W;
        if (r1 != null) goto L10;
    L60:
        int r6 = com.yy.appbase.a.d.X;
        if (r1 != null) goto L64;
        return;
    L64:
        if (r1.intValue() != r6) goto L70;
        A2();
        return;
    L70:
        return;
    L10:
        if (r1.intValue() != r2) goto L60;
        RoomProfileWindow r3 = this.d;
        boolean r4 = false;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        Bundle r7 = r5.getData();
        if (r7 == null) goto L17;
        r0 = r7.getString("currentGroupId");
    L17:
        if (r0 != null) goto L19;
        r0 = "";
    L19:
        this.f = r0;
        Bundle r8 = r5.getData();
        if (r8 == null) goto L22;
        int r9 = r8.getInt("channelCurMode");
    L23:
        this.j = r9;
        Bundle r10 = r5.getData();
        if (r10 == null) goto L26;
        boolean r11 = r10.getBoolean("isRadioPk");
    L27:
        this.k = r11;
        Bundle r12 = r5.getData();
        if (r12 == null) goto L30;
        boolean r13 = r12.getBoolean("isLoopMicRoom");
    L31:
        this.l = r13;
        Bundle r14 = r5.getData();
        if (r14 == null) goto L34;
        boolean r15 = r14.getBoolean("isRadioLunMic");
    L35:
        this.m = r15;
        Bundle r16 = r5.getData();
        if (r16 == null) goto L38;
        r4 = r16.getBoolean("show_lbs_notice");
    L38:
        this.q = r4;
        Bundle r17 = r5.getData();
        if (r17 == null) goto L41;
        int r18 = r17.getInt("backgroundId");
    L42:
        this.n = r18;
        GroupSettingViewModel r19 = new GroupSettingViewModel(this.f);
        r19.b(TO());
        this.i = r19;
        com.yy.hiyo.channel.base.service.j r20 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.f);
        Intrinsics.checkNotNullExpressionValue(r20, "serviceManager.getServic…     .getChannel(mRoomId)");
        this.c = new ChannelReportManager(r20);
        FragmentActivity r21 = getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "context");
        RoomProfileWindow r22 = new RoomProfileWindow(r21, this);
        this.d = r22;
        this.mWindowMgr.r(r22, true);
        RoomProfileWindow r23 = this.d;
        if (r23 == null) goto L47;
        s3 r24 = r23.getPage();
        if (r24 == null) goto L47;
        r24.showLoading();
    L47:
        RoomProfileWindow r25 = this.d;
        if (r25 == null) goto L52;
        s3 r26 = r25.getPage();
        if (r26 == null) goto L52;
        r26.setPluginMode(this.j);
    L52:
        WO();
        Bundle r27 = r5.getData();
        if (r27 == null) goto L55;
        int r28 = r27.getInt("channelVersion");
    L56:
        if (r28 == 0) goto L58;
        return;
    L58:
        if (this.j == 1) goto L68;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D5();
        return;
    L68:
        return;
    L55:
        r28 = 1;
        goto L56
    L41:
        r18 = -1;
        goto L42
    L34:
        r15 = false;
        goto L35
    L30:
        r13 = false;
        goto L31
    L26:
        r11 = false;
        goto L27
    L22:
        r9 = 0;
        goto L23
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void nf() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.title_room_confirm_delete_role), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new i(this));
        if (this.mDialogLinkManager.m() == true) goto L6;
        this.mDialogLinkManager.x(r0);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        super.notify(r5);
        String r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.a);
    L6:
        int r2 = com.yy.appbase.notify.a.H;
        if (r1 != null) goto L10;
    L17:
        int r3 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L21;
        return;
    L21:
        if (r1.intValue() != r3) goto L31;
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L26;
        r0 = (String) r6;
    L26:
        if (Intrinsics.c(r0, this.f) == false) goto L32;
        this.mWindowMgr.p(false, this.d);
        return;
    L32:
        return;
    L31:
        return;
    L10:
        if (r1.intValue() != r2) goto L17;
        Object r7 = r5.b;
        if ((r7 instanceof String) == false) goto L15;
        r0 = (String) r7;
    L15:
        if (Intrinsics.c(r0, this.g) == false) goto L29;
        com.yy.base.taskexecutor.u.X(new p0(this), 300);
        return;
    L29:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void onBack() {
        this.mWindowMgr.p(true, this.d);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.d = null;
        resetData();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void s6() {
        int r0 = this.j;
        if (r0 != 12) goto L5;
    L38:
        ToastUtils.l(this.mContext, R.string.tips_channel_cur_mode_can_not_set_bg);
        return;
    L5:
        if (r0 == 14) goto L38;
        if (r0 == 300) goto L38;
        if (r0 == 102) goto L38;
        if (r0 == 11) goto L38;
        if (this.m == true) goto L38;
        if (r0 == 400) goto L38;
        if (r0 == 22) goto L38;
        if (r0 == 103) goto L38;
        if (r0 == 104) goto L38;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.e1;
        Bundle r2 = new Bundle();
        r2.putString("currentGroupId", this.f);
        GroupSettingViewModel r3 = this.i;
        if (r3 == null) goto L32;
        ChannelDetailInfo r4 = r3.z(null);
        if (r4 == null) goto L32;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L32;
        ThemeItemBean r6 = r5.theme;
        if (r6 == null) goto L32;
        int r7 = r6.getThemeId();
    L33:
        if (r7 > 0) goto L36;
        r7 = this.n;
    L36:
        r2.putInt("backgroundId", r7);
        r1.setData(r2);
        r1.obj = new f(this);
        sendMessage(r1);
        VO();
        return;
    L32:
        r7 = -1;
        goto L33
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void v3() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(this.f);
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r1.R2();
        if (r2 == null) goto L11;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L11;
        String r4 = r3.getId();
    L12:
        GroupSettingViewModel r5 = this.i;
        if (r5 == null) goto L16;
        r5.l(new k(this, r4), false);
        return;
    L16:
        return;
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void w0() {
        GroupSettingViewModel r0 = this.i;
        if (r0 == null) goto L30;
        ChannelDetailInfo r1 = r0.z(null);
        if (r1 == null) goto L31;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L32;
        StringBuilder r2 = new StringBuilder();
        r2.append("show report layer: ");
        r2.append(this.s);
        r2.append(' ');
        GroupSettingViewModel r4 = this.i;
        if (r4 == null) goto L11;
        boolean r5 = r4.I();
    L12:
        r2.append(r5);
        com.yy.base.logger.m.l("cpt", r2.toString(), new Object[0]);
        ChannelReportManager r6 = this.c;
        if (r6 == null) goto L33;
        Context r7 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r7, "mContext");
        int r8 = this.j;
        boolean r9 = this.k;
        boolean r10 = this.l;
        if (this.s == false) goto L27;
        GroupSettingViewModel r11 = this.i;
        if (r11 == null) goto L19;
        boolean r12 = r11.I();
    L20:
        if (r12 == true) goto L26;
        GroupSettingViewModel r13 = this.i;
        if (r13 == null) goto L24;
        boolean r14 = r13.L();
    L25:
        if (r14 == false) goto L27;
    L24:
        r14 = false;
    L26:
        boolean r15 = true;
    L28:
        r6.X(r7, r3, r8, r9, r10, r15);
        return;
    L19:
        r12 = false;
    L27:
        r15 = false;
        goto L28
    L33:
        return;
    L11:
        r5 = false;
        goto L12
    L32:
        return;
    L31:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.u
    public void yD() {
        if (this.h >= 10) goto L11;
        GroupSettingViewModel r0 = this.i;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == true) goto L11;
        return;
    L7:
        if (r0.K() != true) goto L9;
    L11:
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.F;
        Bundle r3 = new Bundle();
        r3.putString("currentGroupId", this.f);
        GroupSettingViewModel r4 = this.i;
        String r5 = null;
        if (r4 == null) goto L18;
        ChannelDetailInfo r6 = r4.z(null);
        if (r6 == null) goto L18;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L18;
        r5 = r7.name;
    L18:
        r3.putString("contentData", r5);
        r2.setData(r3);
        sendMessage(r2);
        com.yy.hiyo.channel.service.f0.c(this.f);
    }
}
