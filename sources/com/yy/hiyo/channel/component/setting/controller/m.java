package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import biz.CInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelManageWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigReq;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigRes;
import net.ihago.channel.srv.mgr.ModifyReq;
import net.ihago.channel.srv.mgr.ModifyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.e {

    @NotNull
    public static final a m = null;

    @Nullable
    private ChannelManageWindow a;

    @NotNull
    private String b;

    @Nullable
    private GroupSettingViewModel c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j d;

    @Nullable
    private ChannelDetailInfo f;
    private int g;

    @Nullable
    private d1.m h;

    @Nullable
    private com.yy.hiyo.channel.base.service.y.b i;
    private int j;
    private boolean k;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<ModifyRes> {
        final /* synthetic */ int g;
        final /* synthetic */ m h;

        b(int r1, m r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ModifyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("ChannelManageController", "changeManagerPlayBgmConfig onError,code:" + r4 + " reason:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ModifyRes) r1, r2, r4);
        }

        public void x(@NotNull ModifyRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("ChannelManageController", "changeManagerPlayBgmConfig to:" + this.g + " onResponse,code:" + r3, new Object[0]);
            m.DO(this.h, this.g);
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ int a;
        final /* synthetic */ m b;

        c(int r1, m r2) {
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

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r7, long r8) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            if (this.a != 10) goto L34;
            com.yy.hiyo.channel.component.setting.viewmodel.j r0 = m.xO(this.b);
            if (r0 == null) goto L8;
            r0.u(r8);
        L8:
            ArrayList r1 = new ArrayList();
            Iterator<com.yy.hiyo.channel.component.setting.data.i> r9 = r7.iterator();
        L10:
            if (r9.hasNext() == false) goto L23;
            com.yy.hiyo.channel.component.setting.data.i r2 = r9.next();
            UserInfoKS r3 = r2.c().c();
            if (r3 == null) goto L14;
            String r4 = r3.avatar;
        L15:
            if (r4 != null) goto L17;
            r4 = "";
        L17:
            UserInfoKS r5 = r2.c().c();
            if (r5 == null) goto L20;
            long r6 = r5.uid;
        L21:
            r1.add(new com.yy.hiyo.channel.component.setting.data.e(r4, r6));
            goto L10
        L20:
            r6 = 0;
            goto L21
        L14:
            r4 = null;
            goto L15
        L23:
            if (r8 <= 4) goto L25;
            r1.add(0, new com.yy.hiyo.channel.component.setting.data.f(String.valueOf(r8)));
            r1.remove(r1.size() - 1);
        L25:
            ChannelManageWindow r10 = m.wO(this.b);
            if (r10 == null) goto L35;
            com.yy.hiyo.channel.component.setting.page.t r11 = r10.getPage();
            if (r11 == null) goto L36;
            r11.setMasterPreviewData(r1);
            return;
        L36:
            return;
        L35:
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ m a;

        d(m r1) {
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
        public void g5(@Nullable String r6, @Nullable ChannelDetailInfo r7) {
            if (m.wO(this.a) != null) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("onDataUpdate cid: ");
            r0.append(r6);
            r0.append(" info: ");
            ChannelInfo r8 = null;
            if (r7 == null) goto L8;
            ChannelInfo r1 = r7.baseInfo;
        L9:
            boolean r2 = true;
            if (r1 != null) goto L12;
            boolean r3 = true;
        L13:
            r0.append(r3);
            com.yy.base.logger.m.l("ChannelSettingController", r0.toString(), new Object[0]);
            if (r7 == null) goto L16;
            r8 = r7.baseInfo;
        L16:
            if (r8 == null) goto L29;
            ChannelManageWindow r9 = m.wO(this.a);
            if (r9 == null) goto L30;
            com.yy.hiyo.channel.component.setting.page.t r10 = r9.getPage();
            if (r10 == null) goto L31;
            ChannelInfo r11 = r7.baseInfo;
            if (r11 == null) goto L32;
            Intrinsics.checkNotNullExpressionValue(r11, "baseInfo");
            r10.ed(r11.speakMode);
            r10.gd(r11.voiceEnterMode);
            if (r11.joinMode == 2) goto L27;
            r2 = false;
        L27:
            r10.Uc(r2);
            return;
        L32:
            return;
        L31:
            return;
        L30:
            return;
        L29:
            return;
        L12:
            r3 = false;
            goto L13
        L8:
            r1 = null;
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class e implements d1.m {
        final /* synthetic */ m a;

        e(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
            f1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onMyRoleChanged(String r1, int r2) {
            f1.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public void onRoleChanged(@Nullable String r1, long r2, int r4) {
            if (m.wO(this.a) != null) goto L6;
            return;
        L6:
            if (Intrinsics.c(r1, m.vO(this.a)) == true) goto L8;
            return;
        L8:
            if (m.yO(this.a) != 15) goto L12;
            m.uO(this.a, 10);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.m
        public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
            f1.d(this, r1, r3);
        }
    }

    public static final class f implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ boolean a;
        final /* synthetic */ m b;
        final /* synthetic */ boolean c;

        public static final class a implements com.yy.hiyo.channel.base.l.d {
            final /* synthetic */ m a;
            final /* synthetic */ boolean b;

            a(m r1, boolean r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.l.d
            public void a(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
                if (com.yy.base.utils.r.k(r3, "1") == false) goto L20;
                ChannelManageWindow r4 = m.wO(this.a);
                if (r4 == null) goto L10;
                com.yy.hiyo.channel.component.setting.page.t r5 = r4.getPage();
                if (r5 == null) goto L10;
                r5.ad(true);
            L10:
                if (this.b == true) goto L12;
                return;
            L12:
                if (com.yy.base.utils.d1.g("key_show_channel_lbs_switch_notice", true) == false) goto L22;
                ChannelManageWindow r6 = m.wO(this.a);
                if (r6 == null) goto L18;
                com.yy.hiyo.channel.component.setting.page.t r7 = r6.getPage();
                if (r7 == null) goto L18;
                r7.Vc(true);
            L18:
                com.yy.base.utils.d1.u("key_show_channel_lbs_switch_notice", false);
                return;
            L22:
                return;
            }

            @Override // com.yy.hiyo.channel.base.l.d
            public void b(long r1, @Nullable String r3) {
            }
        }

        f(boolean r1, m r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r11, @Nullable ChannelDetailInfo r12) {
            if (r12 == null) goto L12;
            ChannelInfo r0 = r12.baseInfo;
            if (r0 == null) goto L13;
            boolean r1 = this.a;
            m r2 = this.b;
            boolean r3 = this.c;
            if (r1 == false) goto L8;
            m.AO(r2, r12);
        L8:
            GroupSettingViewModel r4 = m.zO(r2);
            if (r4 == null) goto L14;
            Intrinsics.e(r11);
            r4.r(r11, "hago_channel_lbs", r0.ownerUid, new a(r2, r3));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public static final class g implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ m a;

        g(m r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.base.logger.m.l("ChannelManageController", "lbsSwitchClick onPermissionDenied", new Object[0]);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r10) {
            Intrinsics.checkNotNullParameter(r10, "permission");
            com.yy.location.e r11 = com.yy.location.d.f(true);
            com.yy.base.logger.m.l("ChannelManageController", "locationInfo: " + r11, new Object[0]);
            if (r11 == null) goto L6;
            m.CO(this.a, true, r11.f(), r11.e());
            return;
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetPlayBgMusicConfigRes> {
        final /* synthetic */ m g;
        final /* synthetic */ ChannelDetailInfo h;

        h(m r1, ChannelDetailInfo r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPlayBgMusicConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.BO(this.g, false);
            ChannelManageWindow r0 = m.wO(this.g);
            if (r0 == null) goto L7;
            com.yy.hiyo.channel.component.setting.page.t r1 = r0.getPage();
            if (r1 == null) goto L7;
            r1.bd(2);
        L7:
            com.yy.base.logger.m.l("ChannelManageController", "requestBgmConfig onError,[reason:" + r4 + ", code:" + r5 + "]:", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPlayBgMusicConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetPlayBgMusicConfigRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            m.BO(this.g, false);
            com.yy.base.logger.m.l("ChannelManageController", "requestBgmConfig onResponse,code:" + r4 + " playMode:" + r3.has_setting, new Object[0]);
            if (r4 != 0) goto L11;
            Boolean r5 = r3.has_setting;
            Intrinsics.checkNotNullExpressionValue(r5, "message.has_setting");
            if (r5.booleanValue() == false) goto L11;
            ChannelManageWindow r7 = m.wO(this.g);
            if (r7 == null) goto L18;
            com.yy.hiyo.channel.component.setting.page.t r8 = r7.getPage();
            if (r8 == null) goto L19;
            int r9 = this.h.baseInfo.mBgmMode;
        L16:
            r8.bd(r9);
            return;
        L19:
            return;
        L18:
            return;
        L11:
            ChannelManageWindow r10 = m.wO(this.g);
            if (r10 == null) goto L20;
            r8 = r10.getPage();
            if (r8 == null) goto L21;
            r9 = 2;
            goto L16
        L21:
            return;
        }
    }

    public static final class i implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ m a;
        final /* synthetic */ boolean b;

        i(m r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("ChannelManageController", "switchLbs fail, errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            ChannelManageWindow r3 = m.wO(this.a);
            if (r3 == null) goto L8;
            com.yy.hiyo.channel.component.setting.page.t r4 = r3.getPage();
            if (r4 == null) goto L9;
            r4.Yc(this.b);
            return;
        L9:
            return;
        }
    }

    static {
        m = new a(null);
    }

    public m(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "";
        this.g = 1;
        this.l = new l(this);
    }

    public static final /* synthetic */ void AO(m r0, ChannelDetailInfo r1) {
        r0.IO(r1);
    }

    public static final /* synthetic */ void BO(m r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void CO(m r0, boolean r1, double r2, double r4) {
        r0.JO(r1, r2, r4);
    }

    public static final /* synthetic */ void DO(m r0, int r1) {
        r0.KO(r1);
    }

    private final void EO(int r7) {
        com.yy.hiyo.channel.component.setting.viewmodel.j r0 = this.d;
        if (r0 == null) goto L6;
        r0.l(r7, 4, 0, false, new c(r7, this));
        return;
    }

    private final com.yy.hiyo.channel.base.service.y.b FO() {
        com.yy.hiyo.channel.base.service.y.b r0 = this.i;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        d r1 = new d(this);
        this.i = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private final d1.m GO() {
        d1.m r0 = this.h;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        e r1 = new e(this);
        this.h = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private static final void HO(m r1, String r2, com.yy.hiyo.channel.base.bean.q r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3.b != com.yy.hiyo.channel.base.bean.q.b.U) goto L12;
        NotifyDataDefine.a0 r4 = r3.c.B;
        if (r4 == null) goto L13;
        ChannelManageWindow r5 = r1.a;
        if (r5 == null) goto L14;
        com.yy.hiyo.channel.component.setting.page.t r6 = r5.getPage();
        if (r6 == null) goto L15;
        r6.Yc(r4.a);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void IO(ChannelDetailInfo r5) {
        if (this.k == false) goto L5;
        return;
    L5:
        this.k = true;
        long r0 = r5.baseInfo.ownerUid;
        GetPlayBgMusicConfigReq r1 = new GetPlayBgMusicConfigReq.Builder().cid(this.b).owner(Long.valueOf(r0)).build();
        com.yy.hiyo.proto.r.o().M(r1, new h(this, r5));
    }

    private final void JO(boolean r9, double r10, double r12) {
        com.yy.base.logger.m.l("ChannelManageController", "switchLbs switchOn:" + r9 + ", longitude:" + r10 + ", latitude:" + r12, new Object[0]);
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.X(this.b, r9, r10, r12, new i(this, r9));
        return;
    }

    private final void KO(int r4) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        ChannelInfo r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(this.b);
    L6:
        if (r2 == null) goto L12;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L12;
        ChannelDetailInfo r5 = r3.a1();
        if (r5 == null) goto L12;
        r1 = r5.baseInfo;
    L12:
        if (r1 == null) goto L16;
        r1.mBgmMode = r4;
        return;
    L16:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void tO(m r0, String r1, com.yy.hiyo.channel.base.bean.q r2) {
        HO(r0, r1, r2);
    }

    public static final /* synthetic */ void uO(m r0, int r1) {
        r0.EO(r1);
    }

    public static final /* synthetic */ String vO(m r0) {
        return r0.b;
    }

    public static final /* synthetic */ ChannelManageWindow wO(m r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.viewmodel.j xO(m r0) {
        return r0.d;
    }

    public static final /* synthetic */ int yO(m r0) {
        return r0.g;
    }

    public static final /* synthetic */ GroupSettingViewModel zO(m r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void A2() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Boolean r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(this.b);
    L6:
        if (r2 != null) goto L8;
    L17:
        if (r2 == null) goto L26;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L26;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L26;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L26;
        r1 = Boolean.valueOf(r5.isFamily());
    L26:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L29;
        int r6 = com.yy.appbase.a.d.Z;
    L28:
        sendMessage(r6);
        return;
    L29:
        boolean r7 = true;
        if (r2 == null) goto L38;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r2.R2();
        if (r8 == null) goto L38;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L38;
        if (r9.mode != 1) goto L38;
    L39:
        if (r7 == false) goto L41;
        r6 = com.yy.appbase.a.d.Y;
        goto L28
    L41:
        r6 = com.yy.appbase.a.d.X;
    L38:
        r7 = false;
        goto L39
    L8:
        if (r2.R2().yf().mode != 102) goto L17;
        com.yy.hiyo.channel.service.bocaigame.b r10 = (com.yy.hiyo.channel.service.bocaigame.b) r2.c3(com.yy.hiyo.channel.service.bocaigame.b.class);
        if (r10 == null) goto L12;
        Boolean r11 = Boolean.valueOf(r10.Wh());
    L14:
        if (com.yy.appbase.extension.a.a(r11) == false) goto L17;
        ToastUtils.l(com.yy.base.g.b, R.string.tips_assist_gameing);
        return;
    L12:
        r11 = null;
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void I3(boolean r11) {
        if (r11 == false) goto L9;
        Context r0 = this.mContext;
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) r0) == false) goto L8;
        com.yy.location.e r1 = com.yy.location.d.f(true);
        com.yy.base.logger.m.l("ChannelManageController", "locationInfo: " + r1, new Object[0]);
        if (r1 == null) goto L10;
        JO(true, r1.f(), r1.e());
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.a r2 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r3 = this.b;
        if (r11 == false) goto L13;
        String r12 = "1";
    L14:
        r2.w0(r3, r12, "2");
        return;
    L13:
        r12 = "2";
        goto L14
    L8:
        com.yy.appbase.permission.helper.e.H(getActivity(), new g(this), true);
        goto L10
    L9:
        JO(false, 0.0d, 0.0d);
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void RL(boolean r4) {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L9;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        if (r4 == false) goto L7;
        int r2 = 2;
    L8:
        r0.k0(r1, r2);
        goto L9
    L7:
        r2 = 1;
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r4 == false) goto L12;
        String r5 = "1";
    L13:
        r3.l2(r5);
        return;
    L12:
        r5 = "2";
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void af(boolean r5) {
        ChannelDetailInfo r0 = this.f;
        String r1 = null;
        if (r0 == null) goto L5;
        ChannelInfo r2 = r0.baseInfo;
    L6:
        if (r2 != null) goto L8;
        com.yy.base.logger.m.d("ChannelManageController", "changeManagerPlayBgmConfig failed,current channel info is empty!", new Object[0]);
    L8:
        int r6 = !r5 ? 1 : 0;
        CInfo.Builder r3 = new CInfo.Builder().master_play_bgm(1);
        ChannelInfo r4 = new ChannelInfo();
        ChannelDetailInfo r7 = this.f;
        if (r7 == null) goto L13;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L13;
        r1 = r8.gid;
    L13:
        r4.gid = r1;
        r4.mBgmMode = r6;
        com.yy.hiyo.proto.r.o().M(new ModifyReq.Builder().cinfo(com.yy.hiyo.channel.base.a.k(r4)).set_fields(r3.build()).push_bulletin(Boolean.FALSE).build(), new b(r6, this));
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void hM() {
        int r0 = com.yy.appbase.a.d.P;
        ChannelDetailInfo r1 = this.f;
        if (r1 == null) goto L7;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L7;
        int r3 = r2.voiceEnterMode;
    L8:
        sendMessage(r0, r3, -1, this.b);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.w2();
        return;
    L7:
        r3 = -1;
        goto L8
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r9) {
        super.handleMessage(r9);
        com.yy.hiyo.channel.base.service.j r0 = null;
        if (r9 == null) goto L5;
        Integer r1 = Integer.valueOf(r9.what);
    L6:
        int r2 = com.yy.appbase.a.d.H;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L84;
        Object r3 = r9.obj;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        this.b = (String) r3;
        this.j = r9.arg1;
        Bundle r10 = r9.getData();
        boolean r4 = false;
        if (r10 == null) goto L14;
        boolean r11 = r10.getBoolean("show_lbs_notice");
    L15:
        ChannelManageWindow r5 = this.a;
        if (r5 == null) goto L18;
        this.mWindowMgr.p(false, r5);
    L18:
        this.c = new GroupSettingViewModel(this.b);
        this.d = new com.yy.hiyo.channel.component.setting.viewmodel.j(this.b);
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        this.a = new ChannelManageWindow(r6, this);
        GroupSettingViewModel r7 = this.c;
        if (r7 == null) goto L21;
        r7.b(FO());
    L21:
        GroupSettingViewModel r8 = this.c;
        if (r8 == null) goto L24;
        ChannelDetailInfo r12 = r8.z(null);
    L25:
        this.f = r12;
        GroupSettingViewModel r13 = this.c;
        if (r13 == null) goto L28;
        int r14 = r13.B();
    L29:
        this.g = r14;
        ChannelDetailInfo r15 = this.f;
        if (r15 == null) goto L43;
        ChannelInfo r16 = r15.baseInfo;
        if (r16 == null) goto L43;
        ChannelManageWindow r17 = this.a;
        if (r17 == null) goto L43;
        com.yy.hiyo.channel.component.setting.page.t r18 = r17.getPage();
        if (r18 == null) goto L43;
        int r19 = this.g;
        int r20 = this.j;
        GroupSettingViewModel r21 = this.c;
        if (r21 == null) goto L40;
        boolean r22 = r21.K();
    L41:
        r18.Oc(r16, r19, r20, r22);
        goto L43
    L40:
        r22 = false;
    L43:
        if (this.g == 15) goto L45;
    L49:
        this.mWindowMgr.r(this.a, true);
        com.yy.hiyo.channel.base.l r23 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r23 == null) goto L53;
        r0 = r23.tm(this.b);
    L53:
        if (this.j != 1) goto L55;
        boolean r24 = true;
    L56:
        if (r24 == false) goto L63;
        if (r0 == null) goto L69;
        d1 r25 = r0.t3();
        if (r25 == null) goto L69;
        if (r25.S1() != true) goto L69;
    L68:
        boolean r26 = true;
    L70:
        if (r0 == null) goto L76;
        d1 r27 = r0.t3();
        if (r27 == null) goto L76;
        if (r27.J() != true) goto L76;
        r4 = true;
    L76:
        if (r4 == false) goto L78;
    L79:
        if (r0 == null) goto L86;
        com.yy.hiyo.channel.base.service.y r28 = r0.x();
        if (r28 == null) goto L87;
        r28.zb(new f(r26, this, r11));
        return;
    L87:
        return;
    L86:
        return;
    L78:
        if (this.g == 10) goto L79;
        return;
    L69:
        r26 = false;
        goto L70
    L63:
        if (r0 == null) goto L69;
        d1 r29 = r0.t3();
        if (r29 == null) goto L69;
        if (r29.J() != true) goto L69;
    L55:
        r24 = false;
        goto L56
    L45:
        if (this.j != 1) goto L49;
        EO(10);
        GroupSettingViewModel r30 = this.c;
        if (r30 == null) goto L49;
        r30.d(GO());
        goto L49
    L28:
        r14 = 1;
        goto L29
    L24:
        r12 = null;
        goto L25
    L14:
        r11 = false;
        goto L15
    L84:
        return;
    L5:
        r1 = null;
        goto L6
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
        if (this.b.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.b) == false) goto L27;
        ChannelManageWindow r6 = this.a;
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

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void nr(boolean r4) {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L9;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        if (r4 == false) goto L7;
        int r2 = 2;
    L8:
        r0.m0(r1, r2);
        goto L9
    L7:
        r2 = 1;
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r4 == false) goto L12;
        String r5 = "1";
    L13:
        r3.Q1(r5);
        return;
    L12:
        r5 = "2";
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void onBack() {
        ChannelManageWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        GroupSettingViewModel r3 = this.c;
        if (r3 == null) goto L6;
        r3.c(this.l);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        GroupSettingViewModel r3 = this.c;
        if (r3 == null) goto L5;
        r3.P(this.l);
    L5:
        this.h = null;
        this.f = null;
        this.a = null;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void pK() {
        sendMessage(com.yy.appbase.a.d.B, -1, -1, this.b);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.u2();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void pl() {
        sendMessage(com.yy.appbase.a.d.x, -1, -1, this.b);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s2();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.e
    public void yy() {
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(UriProvider.S(this.b));
    }
}
