package com.yy.hiyo.channel.component.setting.controller;

import android.content.ClipData;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.i1;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagData;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.k1;
import com.yy.hiyo.channel.base.service.l1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import com.yy.hiyo.channel.component.setting.page.ChannelProfilePage;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelProfileWindow;
import com.yy.hiyo.channel.component.theme.ThemeResManager;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import common.Result;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.DisbandRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelSettingController extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.k, com.yy.hiyo.channel.component.setting.callback.g {

    @NotNull
    public static final a G = null;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h A;

    @NotNull
    private final k B;
    private com.yy.hiyo.channel.component.setting.manager.redpoint.b C;
    private com.yy.hiyo.channel.component.setting.manager.redpoint.d D;
    private com.yy.hiyo.channel.component.setting.manager.redpoint.e E;
    private com.yy.hiyo.channel.component.setting.manager.redpoint.c F;
    private final long a;

    @Nullable
    private ChannelProfileWindow b;

    @Nullable
    private GroupSettingViewModel c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j d;

    @Nullable
    private ChannelReportManager f;

    @NotNull
    private final com.yy.hiyo.channel.module.main.tag.b g;

    @Nullable
    private com.yy.hiyo.channel.base.service.y.b h;

    @Nullable
    private d1.m i;

    @Nullable
    private Bundle j;
    private int k;
    private boolean l;
    private boolean m;

    @NotNull
    private String n;
    private int o;

    @NotNull
    private String p;
    private int q;
    private int r;
    private boolean s;

    @Nullable
    private ChannelDetailInfo t;

    @NotNull
    private String u;

    @Nullable
    private com.yy.hiyo.channel.plugins.family.base.c v;
    private int w;

    @NotNull
    private final List<IGroupItem<?>> x;

    @NotNull
    private final List<IGroupItem<?>> y;

    @NotNull
    private final com.yy.base.event.kvo.helper.a z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class a0 implements com.yy.hiyo.channel.base.service.h0 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.g0 a;
        final /* synthetic */ ChannelDetailInfo b;
        final /* synthetic */ ChannelSettingController c;

        public static final class a implements com.yy.hiyo.channel.base.service.i0 {
            final /* synthetic */ com.yy.hiyo.channel.base.service.g0 a;
            final /* synthetic */ ChannelSettingController b;
            final /* synthetic */ List<FamilyLvConf> c;

            a(com.yy.hiyo.channel.base.service.g0 r1, ChannelSettingController r2, List<FamilyLvConf> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.channel.base.service.a
            public void a(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "errorMsg");
                com.yy.base.logger.m.d("ChannelSettingController", "fetchFamilyProfileInfo code : " + r3 + " ,error:" + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.i0
            public void c(@NotNull com.yy.hiyo.channel.base.bean.a0 r3) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
                if (this.a.k0().getFuncScore() == false) goto L13;
                com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
                if ((r0 instanceof q2) == false) goto L13;
                if (p1.G(((q2) r0).a().H) == false) goto L13;
                ChannelProfileWindow r1 = ChannelSettingController.MO(this.b);
                if (r1 == null) goto L13;
                ChannelProfilePage r2 = r1.getSettingPage();
                if (r2 == null) goto L13;
                r2.nf(r3, this.c);
            L13:
                ChannelProfileWindow r4 = ChannelSettingController.MO(this.b);
                if (r4 == null) goto L19;
                ChannelProfilePage r5 = r4.getSettingPage();
                if (r5 == null) goto L20;
                r5.jf();
                return;
            L20:
                return;
            }
        }

        a0(com.yy.hiyo.channel.base.service.g0 r1, ChannelDetailInfo r2, ChannelSettingController r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.a
        public void a(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "errorMsg");
            com.yy.base.logger.m.d("ChannelSettingController", "fetchFamilyConfig error:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.h0
        public void b(@NotNull List<FamilyLvConf> r6) {
            Intrinsics.checkNotNullParameter(r6, "configList");
            com.yy.hiyo.channel.base.service.g0 r0 = this.a;
            String r1 = this.b.baseInfo.getChannelId();
            Intrinsics.checkNotNullExpressionValue(r1, "channelInfo.baseInfo.channelId");
            r0.gd(r1, new a(this.a, this.c, r6));
        }
    }

    public static final class b implements com.yy.hiyo.channel.module.main.enter.upgard.b {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ChannelSettingController c;

        public static final class a implements com.yy.hiyo.channel.base.service.y.c {
            final /* synthetic */ ChannelSettingController a;
            final /* synthetic */ List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> b;

            a(ChannelSettingController r1, List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.c
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            }

            @Override // com.yy.hiyo.channel.base.service.y.c
            public void b(@Nullable String r6, @Nullable ChannelDetailInfo r7) {
                ChannelSettingController.aP(this.a, r7);
                boolean r8 = false;
                if (r7 == null) goto L9;
                ChannelInfo r0 = r7.baseInfo;
                if (r0 == null) goto L9;
                if (r0.ownerUid != com.yy.appbase.account.b.n()) goto L9;
                r8 = true;
            L9:
                if (r8 == false) goto L16;
                RoomTrack.INSTANCE.reportMoveEnterShow();
                ChannelProfileWindow r9 = ChannelSettingController.MO(this.a);
                if (r9 == null) goto L17;
                ChannelProfilePage r10 = r9.getSettingPage();
                if (r10 == null) goto L18;
                r10.Ue(r7, this.b);
                return;
            L18:
                return;
            L17:
                return;
            }
        }

        b(com.yy.hiyo.channel.base.service.j r1, boolean r2, ChannelSettingController r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.b
        public void a(boolean r3, @NotNull List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r4) {
            Intrinsics.checkNotNullParameter(r4, "mutableList");
            if (r4.size() <= 0) goto L9;
            com.yy.hiyo.channel.base.service.j r5 = this.a;
            if (r5 != null) goto L7;
            return;
        L7:
            r5.x().U5(new a(this.c, r4));
            return;
        L9:
            if (this.b == false) goto L20;
            RoomTrack.INSTANCE.reportMoveSuccDocShow();
            ChannelProfileWindow r6 = ChannelSettingController.MO(this.c);
            if (r6 == null) goto L15;
            ChannelProfilePage r7 = r6.getSettingPage();
            if (r7 == null) goto L15;
            r7.setMemberMigrateVisible(true);
        L15:
            com.yy.hiyo.channel.base.service.j r8 = this.a;
            if (r8 == null) goto L20;
            d1 r9 = r8.t3();
            if (r9 == null) goto L20;
            r9.f7();
        L20:
            com.yy.base.utils.d1.u(com.yy.appbase.i.i(this.a.e()), false);
        }

        @Override // com.yy.hiyo.channel.module.main.enter.upgard.b
        public void b(long r1, @Nullable String r3) {
        }
    }

    public static final class c extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ ChannelSettingController a;
        final /* synthetic */ Function1<com.yy.hiyo.channel.plugins.family.base.c, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        c(ChannelSettingController r1, Function1<? super com.yy.hiyo.channel.plugins.family.base.c, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            ChannelSettingController.cP(this.a, r2);
            Function1<com.yy.hiyo.channel.plugins.family.base.c, Unit> r4 = this.b;
            if (r4 == null) goto L6;
            com.yy.hiyo.channel.plugins.family.base.c r5 = ChannelSettingController.LO(this.a);
            Intrinsics.e(r5);
            r4.invoke(r5);
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ ChannelSettingController a;

        d(ChannelSettingController r1) {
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
        public void g5(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            if (ChannelSettingController.MO(this.a) != null) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("onDataUpdate cid: ");
            r0.append(r5);
            r0.append(" info: ");
            ChannelInfo r1 = null;
            if (r6 == null) goto L8;
            ChannelInfo r2 = r6.baseInfo;
        L10:
            if (r2 != null) goto L12;
            boolean r3 = true;
        L13:
            r0.append(r3);
            com.yy.base.logger.m.l("ChannelSettingController", r0.toString(), new Object[0]);
            if (Intrinsics.c(r5, ChannelSettingController.BO(this.a)) == false) goto L26;
            if (r6 == null) goto L17;
            r1 = r6.baseInfo;
        L17:
            if (r1 == null) goto L27;
            ChannelProfileWindow r7 = ChannelSettingController.MO(this.a);
            if (r7 == null) goto L28;
            ChannelProfilePage r8 = r7.getSettingPage();
            if (r8 == null) goto L29;
            ChannelSettingController r4 = this.a;
            ChannelInfo r9 = r6.baseInfo;
            if (r9 == null) goto L30;
            Intrinsics.checkNotNullExpressionValue(r9, "baseInfo");
            ChannelSettingController.RO(r4, r9.avatar, r9.version);
            String r10 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r10, "it.name");
            r8.ef(r10);
            String r11 = r9.announcement;
            Intrinsics.checkNotNullExpressionValue(r11, "it.announcement");
            r8.uf(r11);
            r8.hf(r6);
            r8.Ye(r9.chatBg);
            r8.m759if(r9.isPrivate);
            ChannelSettingController.dP(r4, r9.enterMode);
            return;
        L30:
            return;
        L29:
            return;
        L28:
            return;
        L27:
            return;
        L26:
            return;
        L12:
            r3 = false;
            goto L13
        L8:
            r2 = null;
            goto L10
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class e implements d1.m {
        final /* synthetic */ ChannelSettingController a;

        e(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onMemberListChanged(@NotNull String r4, @Nullable ArrayList<ChannelUser> r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
            if (ChannelSettingController.MO(this.a) != null) goto L6;
            return;
        L6:
            if (Intrinsics.c(r4, ChannelSettingController.BO(this.a)) == false) goto L16;
            com.yy.base.logger.m.l("ChannelSettingController", "mRoleMemberListener cid: " + r4, new Object[0]);
            if (r5 == null) goto L17;
            ChannelSettingController r6 = this.a;
            ChannelProfileWindow r0 = ChannelSettingController.MO(r6);
            if (r0 == null) goto L14;
            ChannelProfilePage r1 = r0.getSettingPage();
            if (r1 == null) goto L14;
            r1.setAllChannelMemberCount(r5.size());
        L14:
            ChannelSettingController.YO(r6, ChannelSettingController.OO(r6));
            return;
        L17:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMyRoleChanged(String r1, int r2) {
            f1.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onRoleChanged(String r1, long r2, int r4) {
            f1.c(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
            f1.d(this, r1, r3);
        }
    }

    public static final class f implements com.yy.hiyo.channel.base.service.n {
        final /* synthetic */ ChannelSettingController a;

        f(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void a(@NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r4, "user");
            ChannelSettingController r0 = this.a;
            String r1 = r4.remark;
            Intrinsics.checkNotNullExpressionValue(r1, "user.remark");
            ChannelSettingController.bP(r0, r1);
            ChannelProfileWindow r2 = ChannelSettingController.MO(this.a);
            if (r2 == null) goto L8;
            ChannelProfilePage r3 = r2.getSettingPage();
            if (r3 == null) goto L9;
            String r5 = r4.remark;
            Intrinsics.checkNotNullExpressionValue(r5, "user.remark");
            r3.ff(r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void b(long r1, @Nullable String r3) {
        }
    }

    public static final class g implements d1.f {
        final /* synthetic */ ChannelSettingController a;

        g(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ChannelProfileWindow r5 = ChannelSettingController.MO(this.a);
            if (r5 == null) goto L7;
            ChannelProfilePage r6 = r5.getSettingPage();
            if (r6 == null) goto L7;
            r6.Se();
        L7:
            com.yy.base.logger.m.l("ChannelSettingController", "get my roleType failed, cid: " + r1 + "  errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("ChannelSettingController", "my roleType: " + r4, new Object[0]);
            ChannelSettingController.fP(this.a, r4);
            ChannelSettingController r5 = this.a;
            ChannelSettingController.YO(r5, ChannelSettingController.OO(r5));
            ChannelProfileWindow r6 = ChannelSettingController.MO(this.a);
            if (r6 == null) goto L7;
            ChannelProfilePage r7 = r6.getSettingPage();
            if (r7 == null) goto L7;
            r7.Ef(r4, ChannelSettingController.CO(this.a));
            r7.hideLoading();
        L7:
            ChannelSettingController r8 = this.a;
            ChannelSettingController.VO(r8, ChannelSettingController.OO(r8));
            ChannelSettingController.XO(this.a);
            ChannelSettingController.WO(this.a);
        }
    }

    public static final class h implements v0.f {
        final /* synthetic */ ChannelSettingController a;

        h(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.f
        public void d(@Nullable String r1, long r2, boolean r4) {
            ChannelProfileWindow r3 = ChannelSettingController.MO(this.a);
            if (r3 == null) goto L8;
            ChannelProfilePage r5 = r3.getSettingPage();
            if (r5 == null) goto L9;
            r5.Xe(r4);
            return;
        L9:
            return;
        }
    }

    public static final class i implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ChannelSettingController a;

        i(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            i1.a r5 = i1.b;
            String r0 = ChannelSettingController.BO(this.a);
            com.yy.hiyo.channel.component.setting.manager.redpoint.d r1 = null;
            if (r4 == null) goto L7;
            ChannelInfo r6 = r4.baseInfo;
            if (r6 == null) goto L7;
            String r7 = r6.cvid;
        L8:
            if (r7 != null) goto L10;
            r7 = "";
        L10:
            r5.c(r0, r7);
            ChannelProfileWindow r8 = ChannelSettingController.MO(this.a);
            if (r8 == null) goto L15;
            ChannelProfilePage r9 = r8.getSettingPage();
            if (r9 == null) goto L15;
            Boolean r10 = Boolean.valueOf(r9.ue());
        L17:
            if (com.yy.appbase.extension.a.a(r10) == false) goto L29;
            ChannelProfileWindow r11 = ChannelSettingController.MO(this.a);
            if (r11 == null) goto L23;
            ChannelProfilePage r12 = r11.getSettingPage();
            if (r12 == null) goto L23;
            r12.Pe(false);
        L23:
            com.yy.hiyo.channel.component.setting.manager.redpoint.d r13 = ChannelSettingController.DO(this.a);
            if (r13 != null) goto L26;
            Intrinsics.x("dashboardRedPointHandler");
        L27:
            r1.c(false);
            return;
        L26:
            r1 = r13;
            goto L27
        L29:
            return;
        L15:
            r10 = null;
        L7:
            r7 = null;
            goto L8
        }
    }

    public static final class j implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ChannelSettingController a;

        j(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            i1.a r5 = i1.b;
            String r0 = ChannelSettingController.BO(this.a);
            com.yy.hiyo.channel.component.setting.manager.redpoint.e r1 = null;
            if (r4 == null) goto L7;
            ChannelInfo r6 = r4.baseInfo;
            if (r6 == null) goto L7;
            String r7 = r6.cvid;
        L8:
            if (r7 != null) goto L10;
            r7 = "";
        L10:
            r5.d(r0, r7);
            ChannelProfileWindow r8 = ChannelSettingController.MO(this.a);
            if (r8 == null) goto L15;
            ChannelProfilePage r9 = r8.getSettingPage();
            if (r9 == null) goto L15;
            Boolean r10 = Boolean.valueOf(r9.we());
        L17:
            if (com.yy.appbase.extension.a.a(r10) == false) goto L29;
            ChannelProfileWindow r11 = ChannelSettingController.MO(this.a);
            if (r11 == null) goto L23;
            ChannelProfilePage r12 = r11.getSettingPage();
            if (r12 == null) goto L23;
            r12.Re(false);
        L23:
            com.yy.hiyo.channel.component.setting.manager.redpoint.e r13 = ChannelSettingController.EO(this.a);
            if (r13 != null) goto L26;
            Intrinsics.x("levelRedPointHandler");
        L27:
            r1.c(false);
            return;
        L26:
            r1 = r13;
            goto L27
        L29:
            return;
        L15:
            r10 = null;
        L7:
            r7 = null;
            goto L8
        }
    }

    public static final class k implements com.yy.hiyo.channel.base.service.q {
        final /* synthetic */ ChannelSettingController a;

        k(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.q
        public void a(@NotNull String r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            if (Intrinsics.c(r3, ChannelSettingController.GO(this.a)) == false) goto L10;
            com.yy.base.logger.m.l("ChannelSettingController", "onChange cid:%s, switch:%s", new Object[]{r3, Boolean.valueOf(r4)});
            ChannelProfileWindow r5 = ChannelSettingController.MO(this.a);
            if (r5 == null) goto L11;
            ChannelProfilePage r6 = r5.getSettingPage();
            if (r6 == null) goto L12;
            r6.vf(r4);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class l implements v0.g {
        final /* synthetic */ ChannelSettingController a;

        l(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSettingController", "onAvoidMsgSwitch, channelId: " + r2 + " errorCode: " + r3 + ", tips: " + r4, new Object[0]);
            ToastUtils.l(ChannelSettingController.JO(this.a), R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void c(@Nullable String r1, boolean r2) {
        }
    }

    public static final class m implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ChannelSettingController a;
        final /* synthetic */ String b;

        @SourceDebugExtension
        public static final class a implements com.yy.hiyo.channel.base.service.j.b {
            final /* synthetic */ ChannelSettingController a;

            a(ChannelSettingController r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void a(@Nullable String r3) {
                ToastUtils.l(ChannelSettingController.JO(this.a), R.string.tips_top_channel_can_not_delete);
                com.yy.base.logger.m.l("ChannelSettingController", "top channel can not delete, channelId: " + r3, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void b(@Nullable String r4, @Nullable DisbandRes r5, long r6, @NotNull String r8) {
                Intrinsics.checkNotNullParameter(r8, "errorTips");
                if (r5 == null) goto L7;
                Result r7 = r5.result;
                if (r7 == null) goto L7;
                Boolean r9 = Boolean.valueOf(CommonExtensionsKt.i(r7));
            L8:
                ChannelSettingController r0 = this.a;
                if (r9 != null) goto L11;
            L12:
                ToastUtils.q(ChannelSettingController.JO(r0), x0.k(R.string.tips_channel_disband_failed), 0);
            L13:
                com.yy.base.logger.m.l("ChannelSettingController", "disband channel failed, channelId: " + r4 + " code: " + r6 + " tips:" + r8, new Object[0]);
                return;
            L11:
                if (Intrinsics.c(r9, Boolean.FALSE) == false) goto L13;
            L7:
                r9 = null;
                goto L8
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void c(@Nullable String r3) {
                ToastUtils.q(ChannelSettingController.JO(this.a), x0.k(R.string.tips_channel_can_not_disband_has_member), 0);
            }

            @Override // com.yy.hiyo.channel.base.service.j.b
            public void onSuccess(@Nullable String r4) {
                ToastUtils.q(ChannelSettingController.JO(this.a), x0.k(R.string.tips_channel_dismiss_success), 0);
                this.a.sendMessage(com.yy.appbase.a.d.g, -1, -1, r4);
            }
        }

        m(ChannelSettingController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "disband_group_click_cancel").p("room_id", ChannelSettingController.GO(this.a)));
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
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "disband_group_click_sure").p("room_id", ChannelSettingController.GO(this.a)));
            com.yy.hiyo.channel.cbase.channelhiido.a.a.r4(ChannelSettingController.BO(this.a), this.b);
            GroupSettingViewModel r0 = ChannelSettingController.QO(this.a);
            if (r0 == null) goto L5;
            r0.j(new a(this.a));
        L5:
            com.yy.hiyo.channel.service.f0.a(ChannelSettingController.BO(this.a));
        }
    }

    public static final class n extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.a> {
        final /* synthetic */ ChannelSettingController a;

        public static final class a implements com.yy.appbase.ui.dialog.h0 {
            final /* synthetic */ ChannelSettingController a;
            final /* synthetic */ String b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.controller.ChannelSettingController$n$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class C1349a implements com.yy.hiyo.channel.base.service.j.b {
                final /* synthetic */ ChannelSettingController a;

                C1349a(ChannelSettingController r1) {
                    this.a = r1;
                }

                public static /* synthetic */ void d(ChannelSettingController r0) {
                    e(r0);
                }

                private static final void e(ChannelSettingController r3) {
                    Intrinsics.checkNotNullParameter(r3, "this$0");
                    ChannelProfileWindow r0 = ChannelSettingController.MO(r3);
                    if (r0 == null) goto L5;
                    ChannelSettingController.NO(r3).p(false, r0);
                L5:
                    ChannelSettingController.NO(r3).o(true);
                }

                @Override // com.yy.hiyo.channel.base.service.j.b
                public void a(@Nullable String r3) {
                    ToastUtils.l(ChannelSettingController.JO(this.a), R.string.tips_top_channel_can_not_delete);
                    com.yy.base.logger.m.l("ChannelSettingController", "family top channel can not delete, channelId: " + r3, new Object[0]);
                }

                @Override // com.yy.hiyo.channel.base.service.j.b
                public void b(@Nullable String r5, @Nullable DisbandRes r6, long r7, @NotNull String r9) {
                    Intrinsics.checkNotNullParameter(r9, "errorTips");
                    if (r7 != ECode.FAMILY_DISBAND_ACCEPTED.getValue()) goto L5;
                    com.yy.appbase.ui.dialog.l.c r8 = com.yy.appbase.ui.dialog.l.c().p(x0.k(R.string.tips_family_disband_request_success)).m(x0.k(R.string.btn_ok)).k(true).l(true);
                    final ChannelSettingController r0 = this.a;
                    this.a.getDialogLinkManager().x(r8.n(new d0(r0)).j());
                L15:
                    com.yy.base.logger.m.l("ChannelSettingController", "disband family failed, channelId: " + r5 + " code: " + r7 + " tips:" + r9, new Object[0]);
                    return;
                L5:
                    if (r6 == null) goto L9;
                    Result r10 = r6.result;
                    if (r10 == null) goto L9;
                    Boolean r11 = Boolean.valueOf(CommonExtensionsKt.i(r10));
                L10:
                    ChannelSettingController r1 = this.a;
                    if (r11 != null) goto L13;
                L14:
                    ToastUtils.q(ChannelSettingController.JO(r1), x0.k(R.string.tips_channel_disband_failed), 0);
                    goto L15
                L13:
                    if (Intrinsics.c(r11, Boolean.FALSE) == false) goto L15;
                L9:
                    r11 = null;
                    goto L10
                }

                @Override // com.yy.hiyo.channel.base.service.j.b
                public void c(@Nullable String r3) {
                    ToastUtils.q(ChannelSettingController.JO(this.a), x0.k(R.string.tips_channel_can_not_disband_has_member), 0);
                }

                @Override // com.yy.hiyo.channel.base.service.j.b
                public void onSuccess(@Nullable String r4) {
                    ToastUtils.q(ChannelSettingController.JO(this.a), x0.k(R.string.tips_channel_dismiss_success), 0);
                    this.a.sendMessage(com.yy.appbase.a.d.g, -1, -1, r4);
                }
            }

            a(ChannelSettingController r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onCancel() {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "disband_group_click_cancel").p("room_id", ChannelSettingController.GO(this.a)));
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
                GroupSettingViewModel r0 = ChannelSettingController.QO(this.a);
                if (r0 == null) goto L5;
                r0.j(new C1349a(this.a));
            L5:
                com.yy.hiyo.channel.service.f0.a(ChannelSettingController.BO(this.a));
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "disband_group_click_sure").p("room_id", ChannelSettingController.GO(this.a)));
                com.yy.hiyo.channel.cbase.channelhiido.a.a.r4(ChannelSettingController.BO(this.a), this.b);
            }
        }

        n(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.a) r1, r2);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.a r12, @NotNull Object... r13) {
            Intrinsics.checkNotNullParameter(r12, "config");
            Intrinsics.checkNotNullParameter(r13, "ext");
            com.yy.hiyo.channel.base.service.j r14 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            if (r14 == null) goto L9;
            com.yy.hiyo.channel.base.service.plugin.a r15 = r14.R2();
            if (r15 == null) goto L9;
            ChannelPluginData r16 = r15.yf();
            if (r16 == null) goto L9;
            String r17 = r16.getPluginId();
        L10:
            com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            r0.p4(ChannelSettingController.BO(this.a), r17);
            com.yy.appbase.ui.dialog.f0 r18 = new com.yy.appbase.ui.dialog.f0(x0.l(R.string.tips_confirm_disband_family_v2, new Object[]{String.valueOf(r12.a())}), x0.k(R.string.minor_dialog_ok), x0.k(R.string.cancel), true, true, new a(this.a, r17));
            if (ChannelSettingController.KO(this.a).m() == true) goto L13;
            ChannelSettingController.KO(this.a).x(r18);
        L13:
            r0.D1();
            return;
        L9:
            r17 = null;
            goto L10
        }
    }

    public static final class o implements d1.k {
        final /* synthetic */ ChannelSettingController a;

        o(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelSettingController", "join channel failed, cid: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
            ChannelProfileWindow r4 = ChannelSettingController.MO(this.a);
            if (r4 == null) goto L8;
            ChannelProfilePage r5 = r4.getSettingPage();
            if (r5 == null) goto L9;
            r5.setJoinVisible(false);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(@Nullable String r1, @NotNull JoinApplyRes r2) {
            Intrinsics.checkNotNullParameter(r2, "res");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r1) {
        }
    }

    public static final class p implements com.yy.appbase.callback.d {
        final /* synthetic */ ChannelSettingController a;

        public static final class a implements k1 {
            final /* synthetic */ ChannelSettingController a;

            a(ChannelSettingController r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.k1
            public void b(long r5, @NotNull String r7) {
                Intrinsics.checkNotNullParameter(r7, "errorMsg");
                if (r5 == ChannelSettingController.PO(this.a)) goto L5;
            L7:
                ToastUtils.l(ChannelSettingController.JO(this.a), R.string.check_network_and_retry);
                return;
            L5:
                if (com.yy.base.utils.r.e(r7) == true) goto L7;
                ToastUtils.q(ChannelSettingController.JO(this.a), r7, 0);
            }

            @Override // com.yy.hiyo.channel.base.service.k1
            public void onSuccess(@NotNull String r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r3, "cid");
                Intrinsics.checkNotNullParameter(r4, "nick");
                if (com.yy.base.utils.r.e(r4) == false) goto L5;
                return;
            L5:
                if (Intrinsics.c(com.yy.hiyo.channel.cbase.channelhiido.a.a.g0(), r3) == false) goto L14;
                this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_nickname_set_succ").p("room_id", ChannelSettingController.GO(this.a)).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(ChannelSettingController.GO(this.a)))).p("create_uid", String.valueOf(com.yy.appbase.account.b.n())).p("groupnickname_detail", r4));
                ChannelSettingController.bP(this.a, r4);
                ChannelProfileWindow r5 = ChannelSettingController.MO(this.a);
                if (r5 == null) goto L11;
                ChannelProfilePage r6 = r5.getSettingPage();
                if (r6 == null) goto L11;
                r6.ff(ChannelSettingController.IO(this.a));
            L11:
                ChannelSettingController r7 = this.a;
                ChannelSettingController.YO(r7, ChannelSettingController.OO(r7));
                return;
            }
        }

        p(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.d
        public void a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "text");
            GroupSettingViewModel r0 = ChannelSettingController.QO(this.a);
            if (r0 == null) goto L6;
            r0.Q(com.yy.hiyo.channel.cbase.channelhiido.a.a.g0(), r5, new a(this.a));
            return;
        }

        @Override // com.yy.appbase.callback.d
        public void b() {
            com.yy.appbase.callback.d.a.c(this);
        }

        @Override // com.yy.appbase.callback.d
        public void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            com.yy.appbase.callback.d.a.a(this, r2);
            this.a.sendMessage(com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT);
        }

        @Override // com.yy.appbase.callback.d
        public void d(@NotNull FrameLayout r1) {
            com.yy.appbase.callback.d.a.b(this, r1);
        }

        @Override // com.yy.appbase.callback.d
        @NotNull
        public String getText() {
            return ChannelSettingController.IO(this.a);
        }
    }

    public static final class q implements com.yy.hiyo.channel.base.service.p {
        final /* synthetic */ ChannelSettingController a;

        q(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.p
        public void b(long r1, @Nullable String r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.p
        public void c(@NotNull String r5, boolean r6) {
            Intrinsics.checkNotNullParameter(r5, "cid");
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_nickname_switch").p("room_id", ChannelSettingController.GO(this.a)).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(ChannelSettingController.GO(this.a)))).p("create_uid", String.valueOf(com.yy.appbase.account.b.n()));
            if (r6 == false) goto L5;
            String r0 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r7.p("group_nickname_switch", r0));
            ChannelProfileWindow r8 = ChannelSettingController.MO(this.a);
            if (r8 == null) goto L11;
            ChannelProfilePage r9 = r8.getSettingPage();
            if (r9 == null) goto L11;
            r9.vf(r6);
        L11:
            com.yy.hiyo.channel.base.l r10 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r10 == null) goto L17;
            com.yy.hiyo.channel.base.service.j r11 = r10.tm(ChannelSettingController.GO(this.a));
            if (r11 == null) goto L18;
            r11.x().g9(r6);
            return;
        L18:
            return;
        L17:
            return;
        L5:
            r0 = "2";
            goto L6
        }
    }

    public static final class r implements com.yy.appbase.callback.b<ThemeItemBean> {
        final /* synthetic */ ChannelSettingController a;

        r(ChannelSettingController r1) {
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
            if (r2 == null) goto L11;
            ChannelSettingController r4 = this.a;
            ChannelProfileWindow r0 = ChannelSettingController.MO(r4);
            if (r0 == null) goto L9;
            ChannelProfilePage r1 = r0.getSettingPage();
            if (r1 == null) goto L9;
            r1.wf(r2);
        L9:
            ChannelSettingController.eP(r4, r2.getThemeId());
            return;
        }
    }

    public static final class s implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ChannelSettingController a;
        final /* synthetic */ boolean b;

        public static final class a implements GroupSettingViewModel.b {
            final /* synthetic */ boolean a;
            final /* synthetic */ ChannelSettingController b;

            a(boolean r1, ChannelSettingController r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void b(long r1, @Nullable String r3) {
                GroupSettingViewModel.b.a.a(this, r1, r3);
            }

            @Override // com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel.b
            public void d(@Nullable String r1, long r2, boolean r4) {
                if (this.a == false) goto L5;
                com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.E0));
            L5:
                ToastUtils.l(ChannelSettingController.JO(this.b), R.string.tips_channel_quit_success);
                this.b.sendMessage(com.yy.appbase.a.d.g, -1, -1, r1);
            }
        }

        s(ChannelSettingController r1, boolean r2) {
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
            GroupSettingViewModel r1 = ChannelSettingController.QO(this.a);
            if (r1 == null) goto L5;
            Context r2 = ChannelSettingController.JO(this.a);
            Intrinsics.checkNotNullExpressionValue(r2, "mContext");
            long r3 = com.yy.appbase.account.b.n();
            String r6 = x0.k(R.string.tips_channel_quit_failed);
            Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_channel_quit_failed)");
            GroupSettingViewModel.U(r1, r2, r3, 1, r6, false, new a(this.b, this.a), null, 64, null);
        L5:
            com.yy.hiyo.channel.service.f0.e(ChannelSettingController.BO(this.a));
        }
    }

    public static final class t implements d1.f {
        final /* synthetic */ ChannelSettingController a;

        t(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            ChannelProfileWindow r5 = ChannelSettingController.MO(this.a);
            if (r5 == null) goto L7;
            ChannelProfilePage r6 = r5.getSettingPage();
            if (r6 == null) goto L7;
            r6.Se();
        L7:
            com.yy.base.logger.m.l("ChannelSettingController", "request get my roleType failed, cid: " + r1 + "  errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("ChannelSettingController", "request my roleType: " + r4, new Object[0]);
            ChannelSettingController.fP(this.a, r4);
            ChannelProfileWindow r5 = ChannelSettingController.MO(this.a);
            if (r5 == null) goto L8;
            ChannelProfilePage r6 = r5.getSettingPage();
            if (r6 == null) goto L9;
            r6.Ef(r4, ChannelSettingController.CO(this.a));
            r6.hideLoading();
            return;
        L9:
            return;
        }
    }

    public static final class u implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ChannelSettingController a;
        final /* synthetic */ Function2<Boolean, String, Unit> b;

        public static final class a implements com.yy.hiyo.bbs.base.callback.g {
            final /* synthetic */ ChannelSettingController a;
            final /* synthetic */ ChannelDetailInfo b;
            final /* synthetic */ Function2<Boolean, String, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            a(ChannelSettingController r1, ChannelDetailInfo r2, Function2<? super Boolean, ? super String, Unit> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.bbs.base.callback.g
            public void a(@NotNull TagBean r4) {
                Intrinsics.checkNotNullParameter(r4, "tagBean");
                ChannelSettingController.AO(this.a, this.b, r4, this.c);
            }

            @Override // com.yy.hiyo.bbs.base.callback.g
            public void onError() {
                com.yy.hiyo.bbs.base.callback.g.a.a(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        u(ChannelSettingController r1, Function2<? super Boolean, ? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            if (ChannelSettingController.KO(this.a) == null) goto L6;
            ChannelSettingController.KO(this.a).a();
            return;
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
            if (ChannelSettingController.KO(this.a) == null) goto L5;
            ChannelSettingController.KO(this.a).a();
        L5:
            GroupSettingViewModel r0 = ChannelSettingController.QO(this.a);
            if (r0 == null) goto L23;
            ChannelDetailInfo r1 = r0.z(null);
            if (r1 == null) goto L24;
            ChannelSettingController r2 = this.a;
            Function2<Boolean, String, Unit> r3 = this.b;
            String r4 = r1.baseInfo.tag.getFirstTag().getTagId();
            if (r4 != null) goto L12;
        L15:
            boolean r5 = true;
        L16:
            if (r5 == false) goto L18;
            ChannelSettingController.AO(r2, r1, TagBean.Companion.a().h(), r3);
            return;
        L18:
            com.yy.hiyo.bbs.base.service.j r6 = (com.yy.hiyo.bbs.base.service.j) r2.getServiceManager().U(com.yy.hiyo.bbs.base.service.j.class);
            if (r4 != null) goto L21;
            r4 = "";
        L21:
            r6.tD(r4, new a(r2, r1, r3));
            return;
        L12:
            if (r4.length() == 0) goto L15;
            r5 = false;
            goto L16
        L24:
            return;
        }
    }

    public static final class v extends com.yy.appbase.callback.a<CertificationItem> {
        final /* synthetic */ ChannelSettingController a;

        v(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((CertificationItem) r1, r2);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            ChannelProfileWindow r4 = ChannelSettingController.MO(this.a);
            if (r4 == null) goto L8;
            ChannelProfilePage r5 = r4.getSettingPage();
            if (r5 == null) goto L9;
            r5.Ie(r2.getMedalIcon());
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class w implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a<String> b;

        w(long r1, com.yy.base.callback.a<String> r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.b.onResponse("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r8) {
            Intrinsics.checkNotNullParameter(r8, "userInfo");
            long r0 = this.a;
            com.yy.base.callback.a<String> r2 = this.b;
            Iterator<T> r9 = r8.iterator();
        L4:
            if (r9.hasNext() == false) goto L12;
            UserInfoKS r3 = (UserInfoKS) r9.next();
            if (r0 != r3.uid) goto L4;
            r2.onResponse(r3.avatar);
            return;
        }
    }

    @SourceDebugExtension
    public static final class x implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelSettingController a;
        final /* synthetic */ int b;

        x(ChannelSettingController r1, int r2) {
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

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r9, long r10) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
            com.yy.hiyo.channel.base.l r11 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r11 == null) goto L9;
            com.yy.hiyo.channel.base.service.j r12 = r11.tm(ChannelSettingController.GO(this.a));
            if (r12 == null) goto L9;
            com.yy.hiyo.channel.base.service.o r13 = r12.r3();
            if (r13 == null) goto L9;
            Boolean r14 = r13.o6(ChannelSettingController.GO(this.a));
        L10:
            Iterator<T> r0 = r9.iterator();
        L12:
            if (r0.hasNext() == false) goto L19;
            com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r0.next();
            if (r14 == null) goto L12;
            ChannelUser r2 = r1.c().a();
            if (r2 == null) goto L12;
            r2.isShowChannelNick = r14.booleanValue();
            goto L12
        L19:
            ArrayList r15 = new ArrayList();
            if (this.b < 5) goto L35;
            ChannelDetailInfo r3 = ChannelSettingController.HO(this.a);
            if (r3 != null) goto L27;
            GroupSettingViewModel r4 = ChannelSettingController.QO(this.a);
            if (r4 == null) goto L26;
            r3 = r4.z(null);
            goto L27
        L26:
            r3 = null;
        L27:
            if (r3 == null) goto L31;
            ChannelInfo r5 = r3.baseInfo;
            if (r5 == null) goto L31;
            String r6 = r5.source;
        L33:
            if (Intrinsics.c(r6, "hago.game") == true) goto L35;
            r15.add(new com.yy.hiyo.channel.component.setting.data.i(new com.yy.hiyo.channel.component.setting.data.g(null, null, 0), 2, false, false, 12, null));
        L31:
            r6 = null;
        L35:
            r15.addAll(r9);
            int r16 = w0.j(ChannelSettingController.JO(this.a)) / w0.d(69.0f);
            if (r16 < r15.size()) goto L42;
            ChannelProfileWindow r17 = ChannelSettingController.MO(this.a);
            if (r17 == null) goto L55;
            ChannelProfilePage r18 = r17.getSettingPage();
            if (r18 == null) goto L56;
            r18.tf(r15);
            return;
        L56:
            return;
        L55:
            return;
        L42:
            ChannelProfileWindow r19 = ChannelSettingController.MO(this.a);
            if (r19 == null) goto L58;
            ChannelProfilePage r110 = r19.getSettingPage();
            if (r110 == null) goto L59;
            r110.tf(r15.subList(0, r16));
            return;
        L59:
            return;
        L58:
            return;
        L9:
            r14 = null;
            goto L10
        }
    }

    public static final class y implements com.yy.appbase.callback.b<GroupChatClassificationData> {
        final /* synthetic */ ChannelSettingController a;

        y(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GroupChatClassificationData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("ChannelSettingController", "request category fail", new Object[0]);
        }

        public void a(@Nullable GroupChatClassificationData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ChannelProfileWindow r4 = ChannelSettingController.MO(this.a);
            if (r4 == null) goto L8;
            ChannelProfilePage r5 = r4.getSettingPage();
            if (r5 == null) goto L9;
            r5.Ze(r2);
            return;
        L9:
            return;
        }
    }

    public static final class z implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ ChannelSettingController a;

        z(ChannelSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("ChannelSettingController", "get groupInfo failed, git: " + r1 + " errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            if (r2 == null) goto L9;
            ChannelSettingController r3 = this.a;
            ChannelSettingController.aP(r3, r2);
            ChannelProfileWindow r4 = ChannelSettingController.MO(r3);
            if (r4 == null) goto L10;
            ChannelProfilePage r5 = r4.getSettingPage();
            if (r5 == null) goto L11;
            r5.af(r2);
            return;
        L11:
            return;
        L10:
            return;
        }
    }

    static {
        G = new a(null);
    }

    public ChannelSettingController(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.a = 1307;
        this.g = new com.yy.hiyo.channel.module.main.tag.b();
        this.n = "";
        this.o = -1;
        this.p = "";
        this.q = 1;
        this.r = -1;
        this.u = "";
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new com.yy.base.event.kvo.helper.a(this);
        this.A = new com.yy.hiyo.channel.component.setting.controller.y();
        this.B = new k(this);
    }

    public static final /* synthetic */ void AO(ChannelSettingController r0, ChannelDetailInfo r1, TagBean r2, Function2 r3) {
        r0.kP(r1, r2, r3);
    }

    private final void AP() {
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).Q().a(new n(this));
    }

    public static final /* synthetic */ String BO(ChannelSettingController r0) {
        return r0.n;
    }

    private final void BP() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.C;
        r0.obj = this.n;
        sendMessage(r0);
    }

    public static final /* synthetic */ int CO(ChannelSettingController r0) {
        return r0.k;
    }

    private final void CP() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.j1;
        r0.obj = this.n;
        sendMessage(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.manager.redpoint.d DO(ChannelSettingController r0) {
        return r0.D;
    }

    private final void DP(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        ((com.yy.appbase.service.h0) r4.U(com.yy.appbase.service.h0.class)).loadUrl(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.manager.redpoint.e EO(ChannelSettingController r0) {
        return r0.E;
    }

    private final void EP(int r2) {
        if (r2 < 10) goto L8;
        GroupSettingViewModel r3 = this.c;
        if (r3 == null) goto L9;
        r3.y(new com.yy.hiyo.channel.component.setting.controller.a0(this));
        return;
    L9:
        return;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a FO(ChannelSettingController r0) {
        return r0.z;
    }

    private static final void FP(ChannelSettingController r3, MyChannelControlConfig r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("ChannelSettingController", "requestBgSwitch canUseGroupBg = " + r4.canUseGroupBg, new Object[0]);
        if (r4.canUseGroupBg == false) goto L10;
        ChannelProfileWindow r5 = r3.b;
        if (r5 == null) goto L11;
        ChannelProfilePage r6 = r5.getSettingPage();
        if (r6 == null) goto L12;
        r6.Ee();
        return;
    L12:
        return;
    L11:
        return;
    }

    public static final /* synthetic */ String GO(ChannelSettingController r0) {
        return r0.p;
    }

    private final void GP() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.n);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.certification.a r1 = r0.m3();
        if (r1 == null) goto L9;
        r1.R2(new v(this));
        return;
    L9:
        return;
    }

    public static final /* synthetic */ ChannelDetailInfo HO(ChannelSettingController r0) {
        return r0.t;
    }

    private final void HP() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.n);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.ta(new ChannelSettingController$requestChannelLevel$1(this));
        return;
    L9:
        return;
    }

    public static final /* synthetic */ String IO(ChannelSettingController r0) {
        return r0.u;
    }

    private final void IP(com.yy.base.callback.a<String> r5) {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L12;
        ChannelDetailInfo r1 = r0.z(null);
        if (r1 == null) goto L13;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L14;
        long r3 = r2.ownerUid;
        com.yy.appbase.service.g0 r4 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r4 == null) goto L15;
        r4.EB(r3, new w(r3, r5));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public static final /* synthetic */ Context JO(ChannelSettingController r0) {
        return r0.mContext;
    }

    private final void JP(int r5) {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.d;
        if (r0 == null) goto L6;
        r0.j(10, 0, new x(this, r5));
        return;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h KO(ChannelSettingController r0) {
        return r0.mDialogLinkManager;
    }

    private final void KP() {
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L7;
        ChannelProfilePage r1 = r0.getSettingPage();
        if (r1 == null) goto L7;
        r1.Ff(false);
    L7:
        ChannelProfileWindow r2 = this.b;
        if (r2 == null) goto L13;
        ChannelProfilePage r3 = r2.getSettingPage();
        if (r3 == null) goto L14;
        r3.sd(false);
        return;
    L14:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.c LO(ChannelSettingController r0) {
        return r0.v;
    }

    private final void LP() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r1 = r0.x();
        if (r1 == null) goto L11;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        Long r4 = Long.valueOf(r3.ownerUid);
    L12:
        if (r0 == null) goto L16;
        if (r4 == null) goto L17;
        com.yy.hiyo.channel.component.robot.e.g.g(com.yy.hiyo.channel.cbase.channelhiido.a.a.g0(), r4.longValue(), new com.yy.hiyo.channel.component.setting.controller.x(this));
        return;
    L17:
        return;
    L16:
        return;
    L11:
        r4 = null;
        goto L12
    }

    public static final /* synthetic */ ChannelProfileWindow MO(ChannelSettingController r0) {
        return r0.b;
    }

    private static final void MP(final ChannelSettingController r3, com.yy.hiyo.channel.component.robot.bean.a r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ChannelProfileWindow r0 = r3.b;
        Boolean r1 = null;
        if (r0 == null) goto L10;
        ChannelProfilePage r2 = r0.getSettingPage();
        if (r2 == null) goto L10;
        if (r4 == null) goto L8;
        Boolean r5 = Boolean.valueOf(r4.a);
    L9:
        r2.Le(com.yy.appbase.extension.a.a(r5));
        goto L10
    L8:
        r5 = null;
    L10:
        if (r4 == null) goto L13;
        r1 = Boolean.valueOf(r4.a);
    L13:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L16;
        com.yy.hiyo.channel.component.robot.e.g.f(com.yy.hiyo.channel.cbase.channelhiido.a.a.g0(), new c0(r3));
        return;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f NO(ChannelSettingController r0) {
        return r0.mWindowMgr;
    }

    private static final void NP(ChannelSettingController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelProfileWindow r3 = r1.b;
        if (r3 == null) goto L8;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L9;
        r4.Af(r2.size());
        return;
    L9:
        return;
    }

    public static final /* synthetic */ int OO(ChannelSettingController r0) {
        return r0.o;
    }

    private final void OP(int r3) {
        this.w = r3;
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.q(r3, new y(this));
        return;
    }

    public static final /* synthetic */ long PO(ChannelSettingController r2) {
        return r2.a;
    }

    private final void PP() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(new z(this), true);
        return;
    }

    public static final /* synthetic */ GroupSettingViewModel QO(ChannelSettingController r0) {
        return r0.c;
    }

    public static final /* synthetic */ void RO(ChannelSettingController r0, String r1, int r2) {
        r0.xP(r1, r2);
    }

    private final void RP() {
        int r1 = 8;
        if (this.s == true) goto L5;
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L26;
        ChannelProfilePage r2 = r0.getSettingPage();
        if (r2 == null) goto L27;
    L20:
        r2.setManagementPointVisibility(r1);
        return;
    L27:
        return;
    L26:
        return;
    L5:
        if (com.yy.base.utils.d1.g("key_show_channel_lbs_switch_notice", true) == false) goto L11;
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L22;
        r2 = r3.getSettingPage();
        if (r2 == null) goto L23;
        r1 = 0;
        goto L20
    L23:
        return;
    L22:
        return;
    L11:
        ChannelProfileWindow r4 = this.b;
        if (r4 == null) goto L24;
        r2 = r4.getSettingPage();
        if (r2 != null) goto L20;
        return;
    }

    public static final /* synthetic */ void SO(ChannelSettingController r0) {
        r0.BP();
    }

    private final void SP(ThemeItemBean r2) {
        if (r2 != null) goto L10;
        r2 = ThemeResManager.INSTANCE.getCurrentPartyTheme(com.yy.hiyo.channel.cbase.channelhiido.a.a.g0());
        if (r2 == null) goto L16;
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L17;
        ChannelProfilePage r1 = r0.getSettingPage();
        if (r1 == null) goto L18;
    L14:
        r1.wf(r2);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L10:
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L19;
        r1 = r3.getSettingPage();
        if (r1 != null) goto L14;
        return;
    }

    public static final /* synthetic */ void TO(ChannelSettingController r0) {
        r0.CP();
    }

    private final void TP() {
        int r0 = com.yy.hiyo.channel.component.robot.e.g.a();
        ChannelProfileWindow r1 = this.b;
        if (r1 == null) goto L8;
        ChannelProfilePage r2 = r1.getSettingPage();
        if (r2 == null) goto L9;
        r2.Af(r0);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ void UO(ChannelSettingController r0, String r1) {
        r0.DP(r1);
    }

    public static final /* synthetic */ void VO(ChannelSettingController r0, int r1) {
        r0.EP(r1);
    }

    public static final /* synthetic */ void WO(ChannelSettingController r0) {
        r0.GP();
    }

    public static final /* synthetic */ void XO(ChannelSettingController r0) {
        r0.HP();
    }

    public static final /* synthetic */ void YO(ChannelSettingController r0, int r1) {
        r0.JP(r1);
    }

    public static final /* synthetic */ void ZO(ChannelSettingController r0, String r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void aP(ChannelSettingController r0, ChannelDetailInfo r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void bP(ChannelSettingController r0, String r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void cP(ChannelSettingController r0, com.yy.hiyo.channel.plugins.family.base.c r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void dP(ChannelSettingController r0, int r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void eP(ChannelSettingController r0, int r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void fP(ChannelSettingController r0, int r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void gP(ChannelSettingController r0) {
        r0.KP();
    }

    public static final /* synthetic */ void hP(ChannelSettingController r0, int r1) {
        r0.OP(r1);
    }

    public static final /* synthetic */ void iP(ChannelSettingController r0, ThemeItemBean r1) {
        r0.SP(r1);
    }

    private final void jP(ChannelDetailInfo r6) {
        if (r6.baseInfo.isTopChannel() == true) goto L6;
        return;
    L6:
        if (r6.baseInfo.version != 0) goto L9;
        com.yy.base.logger.m.l("ChannelSettingController", "checkUpgrade version old", new Object[0]);
        return;
    L9:
        boolean r7 = com.yy.base.utils.d1.g(com.yy.appbase.i.g(this.p), false);
        boolean r2 = com.yy.base.utils.d1.g(com.yy.appbase.i.i(this.p), false);
        if (r7 == false) goto L14;
        if (r2 == true) goto L14;
        com.yy.base.logger.m.l("ChannelSettingController", "checkUpgrade cid: " + this.p + " hasManualMigrateMemberKey: " + r7 + " hasToggleAutoUpgrade: " + r2, new Object[0]);
        return;
    L14:
        com.yy.hiyo.channel.module.main.enter.upgard.f r8 = new com.yy.hiyo.channel.module.main.enter.upgard.f();
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.p);
        String r1 = r0.e();
        Intrinsics.checkNotNullExpressionValue(r1, "ichannel.channelId");
        r8.c(r1, new b(r0, r2, this));
    }

    private final void kP(final ChannelDetailInfo r10, final TagBean r11, final Function2<? super Boolean, ? super String, Unit> r12) {
        if (this.o != 15) goto L12;
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.G());
    L9:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        b1 r2 = new b1(FromType.CHANNEL_SETTING, r11.getMTopicId(), true, r11.getMId(), r10.baseInfo.getChannelId(), new ChannelSettingController$enterTagSquare$param$1(r11, r10, r12));
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.l, r2);
        return;
    L11:
        ToastUtils.l(this.mContext, R.string.tips_link_channel_only_in_text_channel);
        return;
    L7:
        r1 = null;
        goto L9
    L12:
        com.yy.framework.core.v r13 = com.yy.framework.core.v.r();
        int r14 = com.yy.appbase.a.s.l;
        String r3 = r11.getMTopicId();
        r13.e(r14, new b1(FromType.CHANNEL_SETTING, r3, false, null, null, null, 56, null));
    }

    private final void lP() {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.d;
        if (r0 == null) goto L6;
        r0.k(1, 0, new b0(this));
        return;
    }

    private static final void mP(ChannelSettingController r2, Long r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ChannelProfileWindow r4 = r2.b;
        if (r4 == null) goto L8;
        ChannelProfilePage r5 = r4.getSettingPage();
        if (r5 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r5.setAllChannelMemberCount(r3.longValue());
        return;
    L9:
        return;
    }

    private final com.yy.hiyo.channel.base.service.y.b oP() {
        com.yy.hiyo.channel.base.service.y.b r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        d r1 = new d(this);
        this.h = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private final d1.m pP() {
        d1.m r0 = this.i;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        e r1 = new e(this);
        this.i = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private final void qP(com.yy.hiyo.channel.base.service.j r2) {
        this.C = new com.yy.hiyo.channel.component.setting.manager.redpoint.b(r2);
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L11;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.component.setting.manager.redpoint.b r0 = this.C;
        if (r0 != null) goto L9;
        Intrinsics.x("mCategoryRedPointHandler");
        r0 = null;
    L9:
        r4.Fe(r0.a());
        return;
    L12:
        return;
    }

    private final void rP(com.yy.hiyo.channel.base.service.j r5) {
        com.yy.hiyo.channel.base.service.o r0 = r5.r3();
        if (r0 == null) goto L6;
        String r6 = r5.e();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.channelId");
        r0.z5(r6, com.yy.appbase.account.b.n(), new f(this));
        return;
    }

    private final void sP() {
        GroupSettingViewModel r0 = this.c;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L14;
        ChannelProfileWindow r2 = this.b;
        if (r2 == null) goto L16;
        ChannelProfilePage r3 = r2.getSettingPage();
        if (r3 == null) goto L17;
        r3.setMembersListVisibility(8);
        return;
    L17:
        return;
    L16:
        return;
    L14:
        lP();
        return;
    L5:
        if (r0.N() != true) goto L7;
        goto L7
    }

    private final void t() {
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    public static /* synthetic */ void tO(ChannelSettingController r0, List r1) {
        NP(r0, r1);
    }

    private final void tP(com.yy.hiyo.channel.base.service.j r2) {
        this.F = new com.yy.hiyo.channel.component.setting.manager.redpoint.c(r2);
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L11;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.component.setting.manager.redpoint.c r0 = this.F;
        if (r0 != null) goto L9;
        Intrinsics.x("introRedPointHandler");
        r0 = null;
    L9:
        r4.Oe(r0.a());
        return;
    L12:
        return;
    }

    public static /* synthetic */ void uO(ChannelSettingController r0, String r1) {
        yP(r0, r1);
    }

    private final void uP(com.yy.hiyo.channel.base.service.j r2) {
        this.D = new com.yy.hiyo.channel.component.setting.manager.redpoint.d(r2);
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L11;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.component.setting.manager.redpoint.d r0 = this.D;
        if (r0 != null) goto L9;
        Intrinsics.x("dashboardRedPointHandler");
        r0 = null;
    L9:
        r4.Pe(r0.a());
        return;
    L12:
        return;
    }

    public static /* synthetic */ void vO(ChannelSettingController r0, com.yy.hiyo.channel.component.robot.bean.a r1) {
        MP(r0, r1);
    }

    private final void vP(com.yy.hiyo.channel.base.service.j r2) {
        this.E = new com.yy.hiyo.channel.component.setting.manager.redpoint.e(r2);
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L11;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.component.setting.manager.redpoint.e r0 = this.E;
        if (r0 != null) goto L9;
        Intrinsics.x("levelRedPointHandler");
        r0 = null;
    L9:
        r4.Re(r0.a());
        return;
    L12:
        return;
    }

    public static /* synthetic */ void wO(String r0, com.yy.hiyo.channel.base.bean.q r1) {
        zP(r0, r1);
    }

    private final void wP() {
        sP();
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L5;
        r0.l(new ChannelSettingController$initPageInfo$1(this), true);
    L5:
        GroupSettingViewModel r1 = this.c;
        if (r1 == null) goto L8;
        r1.C(new g(this));
    L8:
        GroupSettingViewModel r2 = this.c;
        if (r2 == null) goto L11;
        r2.o(new h(this));
    L11:
        GroupSettingViewModel r3 = this.c;
        if (r3 == null) goto L14;
        r3.D(new ChannelSettingController$initPageInfo$4(this));
    L14:
        RP();
        LP();
    }

    public static /* synthetic */ void xO(ChannelSettingController r0, MyChannelControlConfig r1) {
        FP(r0, r1);
    }

    private final void xP(String r2, int r3) {
        boolean r0 = true;
        if (r3 != 1) goto L25;
        if (r2 == null) goto L10;
        if (r2.length() == 0) goto L10;
        r0 = false;
    L10:
        if (r0 == false) goto L18;
        ChannelProfileWindow r4 = this.b;
        if (r4 == null) goto L27;
        ChannelProfilePage r5 = r4.getSettingPage();
        if (r5 == null) goto L28;
        RecycleImageView r6 = r5.getChannelCoverView();
        if (r6 == null) goto L29;
        r6.setImageResource(R.drawable.ico_default_channel_cover);
        return;
    L29:
        return;
    L28:
        return;
    L27:
        return;
    L18:
        ChannelProfileWindow r1 = this.b;
        if (r1 == null) goto L31;
        ChannelProfilePage r7 = r1.getSettingPage();
        if (r7 == null) goto L32;
        RecycleImageView r8 = r7.getChannelCoverView();
        if (r8 == null) goto L33;
        com.yy.base.imageloader.g.K(r8, r2, R.drawable.ico_default_channel_cover);
        return;
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L25:
        IP(new com.yy.hiyo.channel.component.setting.controller.z(this));
    }

    public static /* synthetic */ void yO(ChannelSettingController r0, Long r1) {
        mP(r0, r1);
    }

    private static final void yP(ChannelSettingController r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelProfileWindow r3 = r1.b;
        if (r3 == null) goto L10;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L11;
        RecycleImageView r5 = r4.getChannelCoverView();
        if (r5 == null) goto L12;
        com.yy.base.imageloader.g.K(r5, r2, R.drawable.ico_default_channel_cover);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static final /* synthetic */ void zO(ChannelSettingController r0, ChannelDetailInfo r1) {
        r0.jP(r1);
    }

    private static final void zP(String r0, com.yy.hiyo.channel.base.bean.q r1) {
        int r2 = r1.b;
        int r3 = com.yy.hiyo.channel.base.bean.q.b.b;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void AK(long r7) {
        Object r1 = sendMessageSync(com.yy.hiyo.channel.b.o);
        boolean r3 = false;
        com.yy.base.logger.m.l("ChannelSettingController", "onClickMemberInfoPage openByGame:" + r1, new Object[0]);
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L7;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_can_not_click_in_game, 0);
        return;
    L7:
        if (r7 <= 0) goto L27;
        com.yy.base.logger.m.l("ChannelMemberListController", "open profile window:%s", new Object[]{"" + r7});
        ProfileReportBean r2 = new ProfileReportBean();
        r2.setUid(Long.valueOf(r7));
        r2.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        String r9 = null;
        if (r8 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r10 = r8.R2();
        if (r10 == null) goto L15;
        ChannelPluginData r11 = r10.yf();
        if (r11 == null) goto L15;
        Boolean r12 = Boolean.valueOf(r11.isVideoMode());
    L16:
        if (r12 == null) goto L18;
        r3 = r12.booleanValue();
    L18:
        r2.setVideoMode(r3);
        com.yy.hiyo.channel.base.service.j r13 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r13 == null) goto L25;
        com.yy.hiyo.channel.base.service.plugin.a r14 = r13.R2();
        if (r14 == null) goto L25;
        ChannelPluginData r15 = r14.yf();
        if (r15 == null) goto L25;
        r9 = r15.getPluginId();
    L25:
        r2.setGid(r9);
        r2.setSource(20);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r2);
        return;
    L15:
        r12 = null;
        goto L16
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Bs() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.H;
        r0.obj = this.n;
        r0.arg1 = 1;
        Bundle r1 = new Bundle();
        r1.putBoolean("show_lbs_notice", this.s);
        r0.setData(r1);
        sendMessage(r0);
        ChannelProfileWindow r2 = this.b;
        if (r2 == null) goto L7;
        ChannelProfilePage r3 = r2.getSettingPage();
        if (r3 == null) goto L7;
        r3.setManagementPointVisibility(8);
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.l1();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void C7() {
        ChannelDetailInfo r0 = this.t;
        String r1 = null;
        if (r0 != null) goto L8;
        GroupSettingViewModel r2 = this.c;
        if (r2 == null) goto L7;
        r0 = r2.z(null);
        goto L8
    L7:
        r0 = null;
    L8:
        if (r0 == null) goto L12;
        ChannelInfo r3 = r0.baseInfo;
        if (r3 == null) goto L12;
        String r4 = r3.source;
    L14:
        if (Intrinsics.c(r4, "hago.game") == false) goto L16;
        return;
    L16:
        ChannelDetailInfo r5 = this.t;
        if (r5 != null) goto L22;
        GroupSettingViewModel r6 = this.c;
        if (r6 == null) goto L21;
        r5 = r6.z(null);
        goto L22
    L21:
        r5 = null;
    L22:
        if (r5 == null) goto L27;
        ChannelInfo r7 = r5.baseInfo;
        if (r7 == null) goto L27;
        r1 = r7.source;
    L27:
        if (Intrinsics.c(r1, "hago.family") == false) goto L29;
        nP(new ChannelSettingController$onViewMemberClick$1(this));
    L30:
        com.yy.hiyo.channel.service.f0.h(this.n);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.p3();
        return;
    L29:
        BP();
    L12:
        r4 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Du() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.J4();
        sendMessage(com.yy.appbase.a.d.r, this.o, -1, this.n);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Eg() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("7");
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void FH(@NotNull Function2<? super Boolean, ? super String, Unit> r13) {
        Intrinsics.checkNotNullParameter(r13, "callback");
        if (this.c != null) goto L6;
        return;
    L6:
        if (this.mDialogLinkManager != null) goto L8;
        this.mDialogLinkManager = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
    L8:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        GroupSettingViewModel r1 = this.c;
        if (r1 == null) goto L11;
        String r2 = r1.u();
    L12:
        ChannelTagItem r3 = r0.tm(r2).w3().a().tagInfo;
        boolean r4 = false;
        if (r3 != null) goto L15;
    L18:
        GroupSettingViewModel r5 = this.c;
        if (r5 == null) goto L35;
        ChannelDetailInfo r6 = r5.z(null);
        if (r6 == null) goto L36;
        String r7 = r6.baseInfo.tag.getFirstTag().getTagId();
        if (r7 != null) goto L25;
    L26:
        r4 = true;
    L27:
        if (r4 == false) goto L29;
        kP(r6, TagBean.Companion.a().h(), r13);
        return;
    L29:
        com.yy.framework.core.v r14 = com.yy.framework.core.v.r();
        int r8 = com.yy.appbase.a.s.a;
        if (r7 != null) goto L32;
        r7 = "";
    L32:
        r14.e(r8, new com.yy.hiyo.bbs.base.bean.w0(r7, 5, false, 4, null));
        return;
    L25:
        if (r7.length() != 0) goto L27;
    L36:
        return;
    L35:
        return;
    L15:
        if (this.o != 15) goto L18;
        String r9 = '#' + r3.getName();
        kotlin.jvm.internal.d0 r10 = kotlin.jvm.internal.d0.a;
        String r11 = this.mContext.getString(R.string.title_switch_tag_tips);
        Intrinsics.checkNotNullExpressionValue(r11, "mContext.getString(R.string.title_switch_tag_tips)");
        String r12 = String.format(r11, Arrays.copyOf(new Object[]{'#' + r3.getName(), '#' + r3.getName()}, 2));
        Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
        int r15 = kotlin.text.h.h0(r12, r9, 0, false, 6, null);
        int r16 = r9.length() + r15;
        int r17 = kotlin.text.h.n0(r12, r9, 0, false, 6, null);
        int r18 = r9.length() + r17;
        SpannableString r19 = new SpannableString(r12);
        r19.setSpan(com.yy.weight.span.f.d().a(true).c(-16739841).e(17).b(), r15, r16, 17);
        r19.setSpan(com.yy.weight.span.f.d().a(true).c(-16739841).e(17).b(), r17, r18, 17);
        this.mDialogLinkManager.x(new com.yy.appbase.ui.dialog.f0(r19, true, new u(this, r13)));
        return;
    L11:
        r2 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Fb() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(new i(this), false);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void G8() {
        sendMessage(com.yy.appbase.a.d.f0, -1, -1, this.n);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void If() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.l(new j(this), false);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Jd() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.S;
        r0.obj = this.p;
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void KJ() {
        com.yy.framework.core.v.r().e(com.yy.hiyo.channel.b.j, this.p);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Mi() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.x4();
        nP(new ChannelSettingController$onFamilyVaultClick$1(this));
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Na() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.p;
        r0.obj = this.t;
        r0.getData().putString("currentGroupId", this.n);
        sendMessage(r0);
        RoomTrack.INSTANCE.onGroupBgEnterClick(this.n);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Or() {
        com.yy.framework.core.z.i().l(new com.yy.framework.core.y(com.yy.appbase.notify.a.N));
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Pg() {
        GroupSettingViewModel r0 = this.c;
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
        sendMessage(com.yy.appbase.a.d.K, r3, -1, this.n);
        return;
    L11:
        r3 = 1;
        goto L12
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void QF() {
        String r0 = UriProvider.P(this.p);
        Intrinsics.checkNotNullExpressionValue(r0, "getFamilyDisbandUrl(mChannelId)");
        DP(r0);
    }

    public final void QP(@NotNull ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "channelInfo");
        com.yy.hiyo.channel.base.service.g0 r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r3.baseInfo.getChannelId()).E3();
        r0.h5(new a0(r0, r3, this));
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Qe() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.e(new o(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.g
    public void Qm() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_nickname_set_enter_click").p("room_id", this.p).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.p))).p("create_uid", String.valueOf(com.yy.appbase.account.b.n())));
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.v0;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", com.yy.hiyo.channel.cbase.channelhiido.a.a.g0());
        r1.putBoolean("checkContentSync", true);
        r1.putString("channelNick", this.u);
        r0.setData(r1);
        r0.obj = new p(this);
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Sc(boolean r3) {
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r3 == false) goto L5;
        String r1 = "1";
    L6:
        r0.K2(r1);
        GroupSettingViewModel r2 = this.c;
        if (r2 == null) goto L10;
        r2.Z(r3, new l(this));
        return;
    L10:
        return;
    L5:
        r1 = "2";
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void UB() {
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L7;
        ChannelProfilePage r1 = r0.getSettingPage();
        if (r1 == null) goto L7;
        r1.showLoading();
    L7:
        GroupSettingViewModel r2 = this.c;
        if (r2 == null) goto L11;
        r2.C(new t(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void UE() {
        GroupSettingViewModel r0 = this.c;
        com.yy.hiyo.channel.component.setting.manager.redpoint.c r1 = null;
        if (r0 == null) goto L9;
        ChannelDetailInfo r2 = r0.z(null);
        if (r2 == null) goto L9;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L9;
        String r4 = r3.intro;
    L10:
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.c1;
        Bundle r6 = new Bundle();
        r6.putString("currentGroupId", this.n);
        r6.putString("contentData", r4);
        r5.setData(r6);
        r5.arg1 = this.o;
        sendMessage(r5);
        com.yy.hiyo.channel.component.setting.manager.redpoint.c r7 = this.F;
        if (r7 != null) goto L13;
        Intrinsics.x("introRedPointHandler");
    L14:
        r1.c(false);
        ChannelProfileWindow r8 = this.b;
        if (r8 == null) goto L19;
        ChannelProfilePage r9 = r8.getSettingPage();
        if (r9 == null) goto L19;
        r9.Oe(false);
    L19:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C4(String.valueOf(this.o));
        return;
    L13:
        r1 = r7;
    L9:
        r4 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void VM() {
        sendMessage(com.yy.appbase.a.d.a0, -1, -1, this.n);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Vq(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cvid");
        q1.g(this.mContext).setPrimaryClip(ClipData.newPlainText("", r3));
        ToastUtils.l(this.mContext, R.string.channel_setting_copy_id);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X4();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void W8() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.v4();
        String r0 = UriProvider.V(this.p);
        Intrinsics.checkNotNullExpressionValue(r0, "getFamilyRankUrl(mChannelId)");
        DP(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Wg() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        String r1 = null;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r0.R2();
        if (r2 == null) goto L9;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L9;
        String r4 = r3.getPluginId();
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r5.p4(this.n, r4);
        ChannelDetailInfo r6 = this.t;
        if (r6 != null) goto L16;
        GroupSettingViewModel r7 = this.c;
        if (r7 == null) goto L15;
        r6 = r7.z(null);
        goto L16
    L15:
        r6 = null;
    L16:
        if (r6 == null) goto L21;
        ChannelInfo r8 = r6.baseInfo;
        if (r8 == null) goto L21;
        r1 = r8.source;
    L21:
        if (Intrinsics.c(r1, "hago.game") == false) goto L24;
        ToastUtils.l(this.mContext, R.string.tip_dismiss_group_in_game);
        return;
    L24:
        com.yy.appbase.ui.dialog.f0 r9 = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.tips_confirm_dismiss_channel), x0.k(R.string.minor_dialog_ok), x0.k(R.string.cancel), true, true, new m(this, r4));
        if (this.mDialogLinkManager.m() == true) goto L27;
        this.mDialogLinkManager.x(r9);
    L27:
        r5.D1();
        return;
    L9:
        r4 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void Xb() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w4();
        String r0 = UriProvider.W();
        Intrinsics.checkNotNullExpressionValue(r0, "getFamilyRuleUrl()");
        DP(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.g
    public void YA(boolean r4) {
        if (this.o > 5) goto L6;
        ToastUtils.l(this.mContext, R.string.tips_channel_member_switch_tips);
        com.yy.base.logger.m.l("ChannelSettingController", "onOtherNickSettingClick, role low than member or is member", new Object[0]);
        return;
    L6:
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L10;
        r0.R(this.p, r4, new q(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void ZI() {
        com.yy.base.utils.d1.u("key_channel_show_debug_info_view", !com.yy.base.utils.d1.g("key_channel_show_debug_info_view", false));
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L7;
        ChannelProfilePage r1 = r0.getSettingPage();
        if (r1 == null) goto L7;
        r1.Cf();
    L7:
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.channel.cbase.d.L;
        sendMessage(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void d6() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.i0;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", this.n);
        r1.putInt("backgroundId", this.r);
        r0.setData(r1);
        r0.obj = new r(this);
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void du() {
        if (this.o < 10) goto L22;
        com.yy.hiyo.channel.component.setting.controller.d.b.b(new com.yy.hiyo.channel.component.setting.controller.d.b.a(this.w, com.yy.hiyo.channel.cbase.channelhiido.a.a.g0(), new ChannelSettingController$onCategoryClick$1(this)));
        ChannelProfileWindow r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L11;
        ChannelProfilePage r2 = r0.getSettingPage();
        if (r2 == null) goto L11;
        if (r2.getCategoryRedPointVisible() != true) goto L11;
    L12:
        if (r1 == false) goto L24;
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L18;
        ChannelProfilePage r4 = r3.getSettingPage();
        if (r4 == null) goto L18;
        r4.Fe(false);
    L18:
        com.yy.hiyo.channel.component.setting.manager.redpoint.b r5 = this.C;
        if (r5 != null) goto L21;
        Intrinsics.x("mCategoryRedPointHandler");
        r5 = null;
    L21:
        r5.c(false);
        return;
    L24:
        return;
    L11:
        r1 = false;
        goto L12
    L22:
        ToastUtils.l(this.mContext, R.string.tips_channel_no_permission);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void dw() {
        sendMessage(com.yy.appbase.a.d.L, -1, -1, this.p);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C2("7");
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    @Nullable
    public String e() {
        return this.n;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        ChannelTagData r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.what);
    L6:
        int r2 = com.yy.appbase.a.d.m;
        if (r1 != null) goto L10;
    L70:
        int r8 = com.yy.appbase.a.d.n;
        if (r1 != null) goto L74;
    L78:
        int r9 = com.yy.appbase.a.d.Y;
        if (r1 != null) goto L82;
    L84:
        int r10 = com.yy.appbase.a.d.Z;
        if (r1 != null) goto L88;
        return;
    L88:
        if (r1.intValue() != r10) goto L97;
        AP();
        return;
    L97:
        return;
    L82:
        if (r1.intValue() != r9) goto L84;
        Wg();
        return;
    L74:
        if (r1.intValue() != r8) goto L78;
        ChannelProfileWindow r11 = this.b;
        if (r11 == null) goto L94;
        this.mWindowMgr.p(false, r11);
        return;
    L94:
        return;
    L10:
        if (r1.intValue() != r2) goto L70;
        ChannelProfileWindow r3 = this.b;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        this.j = r7.getData();
        Bundle r4 = r7.getData();
        if (r4 == null) goto L17;
        String r5 = r4.getString("currentGroupId");
    L18:
        if (r5 != null) goto L20;
        r5 = "";
    L20:
        this.n = r5;
        Bundle r6 = r7.getData();
        if (r6 == null) goto L23;
        int r12 = r6.getInt("channelCurMode");
    L24:
        this.k = r12;
        Bundle r13 = r7.getData();
        if (r13 == null) goto L27;
        boolean r14 = r13.getBoolean("isRadioPk");
    L28:
        this.l = r14;
        Bundle r15 = r7.getData();
        if (r15 == null) goto L31;
        boolean r16 = r15.getBoolean("isLoopMicRoom");
    L32:
        this.m = r16;
        Bundle r17 = r7.getData();
        if (r17 == null) goto L35;
        boolean r18 = r17.getBoolean("show_lbs_notice");
    L36:
        this.s = r18;
        com.yy.base.logger.m.l("ChannelSettingController", "curGroupId: " + this.n + " channelType: " + this.k, new Object[0]);
        if (this.k == 1) goto L40;
        r7.what = com.yy.appbase.a.d.W;
        sendMessage(r7);
        return;
    L40:
        Context r19 = this.mContext;
        if ((r19 instanceof AppCompatActivity) == false) goto L43;
        AppCompatActivity r20 = (AppCompatActivity) r19;
    L44:
        if (r20 == null) goto L91;
        com.yy.hiyo.channel.base.l r21 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r21 == null) goto L92;
        ChannelProfileWindow r22 = new ChannelProfileWindow(r20, this);
        this.b = r22;
        ChannelProfilePage r23 = r22.getSettingPage();
        if (r23 == null) goto L50;
        r23.setNickSettingViewCallback(this);
    L50:
        this.c = new GroupSettingViewModel(this.n);
        this.d = new com.yy.hiyo.channel.component.setting.viewmodel.j(this.n);
        com.yy.hiyo.channel.base.service.j r24 = r21.tm(this.n);
        if (r24 == null) goto L53;
        Intrinsics.checkNotNullExpressionValue(r24, "getChannel(curGroupId)");
        this.f = new ChannelReportManager(r24);
        qP(r24);
        uP(r24);
        vP(r24);
        rP(r24);
        tP(r24);
        com.yy.base.logger.m.l("ChannelSettingController", "channelMemberService addListener", new Object[0]);
        r24.r3().i1(this.B);
    L53:
        GroupSettingViewModel r25 = this.c;
        if (r25 == null) goto L56;
        r25.b(oP());
    L56:
        GroupSettingViewModel r26 = this.c;
        if (r26 == null) goto L59;
        r26.d(pP());
    L59:
        ChannelProfileWindow r27 = this.b;
        if (r27 == null) goto L64;
        ChannelProfilePage r28 = r27.getSettingPage();
        if (r28 == null) goto L64;
        r28.showLoading();
    L64:
        wP();
        this.mWindowMgr.r(this.b, true);
        com.yy.base.event.kvo.helper.a r29 = this.z;
        com.yy.hiyo.channel.base.service.j r30 = r21.tm(this.p);
        if (r30 == null) goto L69;
        l1 r31 = r30.w3();
        if (r31 == null) goto L69;
        r0 = r31.a();
    L69:
        r29.d(r0);
        r21.Cb(this.A);
        return;
    L92:
        return;
    L91:
        return;
    L43:
        r20 = null;
        goto L44
    L35:
        r18 = false;
        goto L36
    L31:
        r16 = false;
        goto L32
    L27:
        r14 = false;
        goto L28
    L23:
        r12 = 0;
        goto L24
    L17:
        r5 = null;
        goto L18
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void j9() {
        GroupSettingViewModel r0 = this.c;
        String r1 = null;
        if (r0 == null) goto L10;
        ChannelDetailInfo r2 = r0.z(null);
        if (r2 == null) goto L10;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L10;
        r1 = r3.announcement;
    L10:
        if (this.o < 10) goto L12;
    L15:
        Message r4 = Message.obtain();
        if (this.o >= 10) goto L18;
    L20:
        int r5 = com.yy.appbase.a.d.w;
    L21:
        r4.what = r5;
        Bundle r6 = new Bundle();
        r6.putString("currentGroupId", this.n);
        r6.putString("contentData", r1);
        r4.setData(r6);
        sendMessage(r4);
        com.yy.hiyo.channel.service.f0.d(this.n);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.V2();
        return;
    L18:
        if (TextUtils.isEmpty(r1) == false) goto L20;
        r5 = com.yy.appbase.a.d.M;
        goto L21
    L12:
        if (TextUtils.isEmpty(r1) == false) goto L15;
        ToastUtils.l(this.mContext, R.string.tips_channel_empty_notice_no_permission);
    }

    public void nP(@Nullable Function1<? super com.yy.hiyo.channel.plugins.family.base.c, Unit> r4) {
        com.yy.hiyo.channel.plugins.family.base.c r0 = this.v;
        if (r0 == null) goto L6;
        if (r4 == null) goto L8;
        Intrinsics.e(r0);
        r4.invoke(r0);
        return;
    L8:
        return;
    L6:
        ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).H0(this.p, new c(this, r4));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r8) {
        super.notify(r8);
        String r0 = null;
        if (r8 == null) goto L5;
        Integer r1 = Integer.valueOf(r8.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        boolean r3 = true;
        if (r1 != null) goto L10;
    L24:
        int r9 = a1.a.d();
        if (r1 != null) goto L28;
        return;
    L28:
        if (r1.intValue() != r9) goto L45;
        ChannelDetailInfo r10 = this.t;
        if (r10 == null) goto L46;
        if (r10 == null) goto L37;
        ChannelInfo r11 = r10.baseInfo;
        if (r11 == null) goto L37;
        if (r11.ownerUid != com.yy.appbase.account.b.n()) goto L37;
    L38:
        if (r3 == true) goto L47;
        PP();
        return;
    L47:
        return;
    L37:
        r3 = false;
        goto L38
    L46:
        return;
    L45:
        return;
    L10:
        if (r1.intValue() != r2) goto L24;
        if (this.n.length() > 0) goto L15;
        r3 = false;
    L15:
        if (r3 == false) goto L41;
        Object r12 = r8.b;
        if ((r12 instanceof String) == false) goto L20;
        r0 = (String) r12;
    L20:
        if (Intrinsics.c(r0, this.n) == false) goto L42;
        ChannelProfileWindow r13 = this.b;
        if (r13 == null) goto L43;
        this.mWindowMgr.p(false, r13);
        return;
    L43:
        return;
    L42:
        return;
    L41:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void onBack() {
        t();
    }

    @KvoMethodAnnotation(name = "kvo_family_func_coffer", sourceClass = FamilyData.class)
    public final void onFamilyCofferFuncChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c((Boolean) r2.o(), Boolean.TRUE) == false) goto L8;
        GroupSettingViewModel r3 = this.c;
        if (r3 == null) goto L9;
        r3.O(new AnonymousClass1(this));
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_family_func_score", sourceClass = FamilyData.class)
    public final void onFamilyFuncChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Boolean r3 = (Boolean) r2.o();
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L11;
        ChannelProfilePage r1 = r0.getSettingPage();
        if (r1 == null) goto L12;
        if (r3 == null) goto L8;
        boolean r4 = r3.booleanValue();
    L9:
        r1.setFamilyViewVisible(r4);
        return;
    L8:
        r4 = false;
        goto L9
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "tagInfo", sourceClass = ChannelTagData.class, thread = 1)
    public final void onTagChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Boolean r1 = null;
        if ((r5 instanceof ChannelTagData) == false) goto L5;
        ChannelTagData r6 = (ChannelTagData) r5;
    L6:
        if (r6 == null) goto L25;
        ChannelTagItem r7 = r6.tagInfo;
        if (r7 == null) goto L26;
        ChannelProfileWindow r0 = this.b;
        if (r0 == null) goto L27;
        ChannelProfilePage r2 = r0.getSettingPage();
        if (r2 == null) goto L28;
        String r3 = r7.getTagId();
        if (r3 != null) goto L16;
    L20:
        boolean r8 = com.yy.appbase.extension.a.a(r1);
        String r9 = r7.getName();
        if (r9 != null) goto L23;
        r9 = "";
    L23:
        r2.Df(r8, r9);
        return;
    L16:
        if (r3.length() <= 0) goto L18;
        boolean r10 = true;
    L19:
        r1 = Boolean.valueOf(r10);
        goto L20
    L18:
        r10 = false;
        goto L19
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r7) {
        super.onWindowDetach(r7);
        com.yy.hiyo.channel.base.l r8 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r8 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r8.tm(this.n);
    L7:
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r9 = r8.tm(this.n);
        com.yy.base.logger.m.l("ChannelSettingController", "channelMemberService removeListener", new Object[0]);
        r9.r3().P1(this.B);
    L9:
        this.y.clear();
        this.x.clear();
        this.h = null;
        this.i = null;
        this.b = null;
        this.c = null;
        this.z.a();
        com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
        Intrinsics.e(r10);
        com.hgrouter.service.b r11 = r10.U(com.yy.hiyo.channel.base.l.class);
        Intrinsics.e(r11);
        ((com.yy.hiyo.channel.base.l) r11).Fl(this.A);
        this.k = 0;
        this.n = "";
        this.o = -1;
        this.p = "";
        this.v = null;
        this.q = 1;
        com.yy.framework.core.z.i().t(a1.a.d(), this);
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        super.onWindowShown(r2);
        TP();
        com.yy.framework.core.z.i().p(a1.a.d(), this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void qf() {
        ChannelDetailInfo r1 = this.t;
        if (r1 != null) goto L8;
        GroupSettingViewModel r2 = this.c;
        if (r2 == null) goto L7;
        r1 = r2.z(null);
        goto L8
    L7:
        r1 = null;
    L8:
        if (r1 == null) goto L12;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L12;
        String r4 = r3.source;
    L14:
        if (Intrinsics.c(r4, "hago.game") == false) goto L17;
        ToastUtils.l(this.mContext, R.string.tip_dismiss_group_in_game);
        return;
    L17:
        com.yy.appbase.service.c0 r5 = getServiceManager();
        if (r5 == null) goto L30;
        com.yy.hiyo.channel.base.l r6 = (com.yy.hiyo.channel.base.l) r5.U(com.yy.hiyo.channel.base.l.class);
        if (r6 == null) goto L30;
        com.yy.hiyo.channel.base.service.j r7 = r6.tm(this.p);
        if (r7 == null) goto L30;
        com.yy.hiyo.channel.base.service.y r8 = r7.x();
        if (r8 == null) goto L30;
        ChannelDetailInfo r9 = r8.U5(null);
        if (r9 == null) goto L30;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L30;
        boolean r11 = r10.isFamily();
    L31:
        if (r11 == true) goto L34;
        String r0 = x0.k(R.string.title_channel_confirm_quit);
    L50:
        com.yy.appbase.ui.dialog.f0 r12 = new com.yy.appbase.ui.dialog.f0(r0, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new s(this, r11));
        if (this.mDialogLinkManager.m() == true) goto L54;
        this.mDialogLinkManager.x(r12);
        return;
    L54:
        return;
    L34:
        com.yy.appbase.service.c0 r13 = getServiceManager();
        if (r13 == null) goto L45;
        com.yy.hiyo.channel.base.l r14 = (com.yy.hiyo.channel.base.l) r13.U(com.yy.hiyo.channel.base.l.class);
        if (r14 == null) goto L45;
        com.yy.hiyo.channel.base.service.j r15 = r14.tm(this.p);
        if (r15 == null) goto L45;
        com.yy.hiyo.channel.base.service.g0 r16 = r15.E3();
        if (r16 == null) goto L45;
        com.yy.hiyo.channel.base.bean.y r17 = r16.Qd();
        if (r17 == null) goto L45;
        int r18 = r17.a();
    L46:
        long r19 = s1.d.b(r18);
        if (r19 > 0) goto L49;
        r19 = 1;
    L49:
        r0 = x0.l(R.string.tips_quit_family, new Object[]{Long.valueOf(r19)});
    L45:
        r18 = 0;
    L30:
        r11 = false;
    L12:
        r4 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public int ql() {
        GroupSettingViewModel r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.B();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void t7() {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L11;
        ChannelDetailInfo r1 = r0.z(null);
        if (r1 == null) goto L11;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L11;
        ChannelReportManager r2 = this.f;
        if (r2 == null) goto L11;
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        ChannelReportManager.Y(r2, r4, r3, this.k, this.l, this.m, false, 32, null);
    L11:
        com.yy.hiyo.channel.service.f0.f(this.n);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.h3();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void yb() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.r;
        r0.obj = this.p;
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.W4(2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.k
    public void yg() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.u4();
        String r0 = UriProvider.T(this.p);
        Intrinsics.checkNotNullExpressionValue(r0, "getFamilyMemberUrl(mChannelId)");
        DP(r0);
    }
}
