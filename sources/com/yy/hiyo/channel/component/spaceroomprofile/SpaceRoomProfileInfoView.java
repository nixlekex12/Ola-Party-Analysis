package com.yy.hiyo.channel.component.spaceroomprofile;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.e1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.databinding.r5;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.money.api.theme3d.ThemeType;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SpaceRoomProfileInfoView extends YYLinearLayout {

    @NotNull
    public static final b l = null;

    @NotNull
    private final String a;

    @NotNull
    private final i b;

    @NotNull
    private final AbsChannelWindow c;

    @NotNull
    private final r5 d;

    @Nullable
    private ChannelDetailInfo f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final c j;

    @NotNull
    private final j1 k;

    public static final class a implements com.duowan.hago.virtualscenelist.base.b {
        final /* synthetic */ SpaceRoomProfileInfoView a;

        a(SpaceRoomProfileInfoView r1) {
            this.a = r1;
        }

        @Override // com.duowan.hago.virtualscenelist.base.b
        public void a(@Nullable VirtualSceneListItemInfo r3) {
            int r0 = 0;
            if (r3 == null) goto L9;
            ThemeInfo r4 = r3.getThemeInfo();
            if (r4 == null) goto L9;
            if (r4.getTheme_type() != ThemeType.THEME_MANAGE.getValue()) goto L9;
            boolean r5 = true;
        L10:
            YYTextView r1 = SpaceRoomProfileInfoView.b0(this.a).w;
            if (r5 == true) goto L14;
            r0 = 8;
        L14:
            r1.setVisibility(r0);
            return;
        L9:
            r5 = false;
            goto L10
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ SpaceRoomProfileInfoView a;

        c(SpaceRoomProfileInfoView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ChannelDetailInfo r0) {
            b(r0);
        }

        private static final void b(ChannelDetailInfo r5) {
            String r1 = d1.o("key_last_create_3d_fill_in_info");
            if (r1 != null) goto L5;
        L8:
            boolean r3 = true;
        L10:
            if (r3 == false) goto L21;
            com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "lastFillInfoStr is null", new Object[0]);
            return;
        L21:
            com.yy.hiyo.channel.creator.bean.d r4 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(r1, com.yy.hiyo.channel.creator.bean.d.class);     // Catch: Exception -> L17
            if (r4 != null) goto L15;
            com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "lastFillInfoStr parse error: " + r1, new Object[0]);     // Catch: Exception -> L17
        L20:
            return;
        L15:
            String r6 = r5.baseInfo.name;     // Catch: Exception -> L17
            Intrinsics.checkNotNullExpressionValue(r6, "info.baseInfo.name");     // Catch: Exception -> L17
            r4.e(r6);     // Catch: Exception -> L17
            d1.y("key_last_create_3d_fill_in_info", com.yy.base.utils.json.a.o(r4));     // Catch: Exception -> L17
        L17:
            e = move-exception;
            com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "fill create error: " + Log.getStackTraceString(e), new Object[0]);
            return;
        L5:
            if (r1.length() == 0) goto L8;
            r3 = false;
            goto L10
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
        public void g5(@Nullable String r5, @Nullable final ChannelDetailInfo r6) {
            if (r6 == null) goto L9;
            SpaceRoomProfileInfoView r7 = this.a;
            SpaceRoomProfileInfoView.b0(r7).v.setText(r6.baseInfo.name);
            SpaceRoomProfileInfoView.g0(r7, r6.baseInfo.speakMode);
            if (Intrinsics.c(r6.baseInfo.getChannelId(), SpaceRoomProfileInfoView.c0(r7)) == true) goto L6;
            return;
        L6:
            if (r6.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L11;
            com.yy.base.taskexecutor.u.q(new y(r6));
            return;
        L11:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ SpaceRoomProfileInfoView a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ SpaceRoomProfileInfoView a;

            a(SpaceRoomProfileInfoView r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r3, long r4) {
                com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "refresh uinfo error, code: " + r4 + ", reason: " + r3, new Object[0]);
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<UserInfoKS> r3) {
                Intrinsics.checkNotNullParameter(r3, "userInfo");
                if (r3.isEmpty() == true) goto L5;
                SpaceRoomProfileInfoView.f0(this.a, r3.get(0));
                return;
            L5:
                com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "refresh uinfo list is null", new Object[0]);
            }
        }

        d(SpaceRoomProfileInfoView r1, com.yy.hiyo.channel.base.service.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "fetchChannelDetailInfo error channelId: " + r2 + ", errorCode: " + r3 + ", errorTips: " + r4, new Object[0]);
            ToastUtils.n(this.a.getContext(), r4);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r9, @Nullable ChannelDetailInfo r10) {
            if (r10 != null) goto L5;
            com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "fetchChannelDetailInfo info is null id: " + r9, new Object[0]);
            ToastUtils.n(this.a.getContext(), "获取房间信息失败，请稍候重试");
            return;
        L5:
            SpaceRoomProfileInfoView.e0(this.a, r10);
            String r11 = r10.baseInfo.roomAvatar;
            if (r11 != null) goto L8;
        L11:
            boolean r12 = true;
        L13:
            if (r12 == false) goto L31;
            com.yy.hiyo.channel.base.service.j r13 = this.b;
            String r5 = null;
            if (r13 == null) goto L21;
            com.yy.hiyo.channel.base.service.plugin.a r14 = r13.R2();
            if (r14 == null) goto L21;
            ChannelPluginData r15 = r14.yf();
            if (r15 == null) goto L21;
            String r16 = r15.getPluginId();
        L22:
            String r6 = "";
            if (r16 == null) goto L30;
            GameInfo r17 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(r16);
            if (r17 == null) goto L27;
            r5 = r17.getIconUrl();
        L27:
            if (r5 == null) goto L30;
            Intrinsics.checkNotNullExpressionValue(r5, "gameInfo?.iconUrl ?: \"\"");
            r6 = r5;
        L30:
            com.yy.base.imageloader.g.D(SpaceRoomProfileInfoView.b0(this.a).u, r6, 120, 120, R.drawable.ico_default_channel_cover);
        L32:
            SpaceRoomProfileInfoView.b0(this.a).v.setText(r10.baseInfo.name);
            SpaceRoomProfileInfoView.b0(this.a).t.setText(x0.l(R.string.title_channel_id_pre, new Object[]{r10.baseInfo.cvid}));
            SpaceRoomProfileInfoView.Y(this.a).d(((g0) ServiceManagerProxy.getService(g0.class)).u3(r10.baseInfo.ownerUid));
            SpaceRoomProfileInfoView.Y(this.a).d(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r10.baseInfo.ownerUid));
            ((g0) ServiceManagerProxy.getService(g0.class)).Sn(r10.baseInfo.ownerUid, new a(this.a));
            return;
        L21:
            r16 = null;
            goto L22
        L31:
            com.yy.base.imageloader.g.D(SpaceRoomProfileInfoView.b0(this.a).u, r10.baseInfo.roomAvatar, 120, 120, R.drawable.ico_default_channel_cover);
            goto L32
        L8:
            if (kotlin.text.h.C(r11) == true) goto L11;
            r12 = false;
            goto L13
        }
    }

    public static final class e implements com.yy.appbase.service.oos.b {
        final /* synthetic */ SpaceRoomProfileInfoView a;

        public static final class a implements com.yy.hiyo.channel.base.service.y.h {
            final /* synthetic */ SpaceRoomProfileInfoView a;

            a(SpaceRoomProfileInfoView r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.h
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "updateRoomAvatar error channelId: " + r2 + ", errorCode: " + r3 + ", tips: " + r4, new Object[0]);
                ToastUtils.q(this.a.getContext(), x0.k(R.string.upload_failed), 0);
            }

            @Override // com.yy.hiyo.channel.base.service.y.h
            public void onSuccess(@Nullable String r4) {
                com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "updateRoomAvatar suc url: " + r4, new Object[0]);
                com.yy.base.imageloader.g.D(SpaceRoomProfileInfoView.b0(this.a).u, r4, 120, 120, R.drawable.ico_default_channel_cover);
            }
        }

        e(SpaceRoomProfileInfoView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r3, int r4, @Nullable Exception r5) {
            com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "uploadAvatar failed, code: " + r4 + ", e: " + Log.getStackTraceString(r5), new Object[0]);
            SpaceRoomProfileInfoView.d0(this.a).a();
            if (r4 == 1016) goto L6;
            ToastUtils.q(this.a.getContext(), x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            SpaceRoomProfileInfoView.d0(this.a).a();
            if (r5 == null) goto L5;
            String r6 = r5.mUrl;
        L6:
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "uploadAvatar imgUrl: " + r6, new Object[0]);
            if (r6.length() != 0) goto L11;
            boolean r0 = true;
        L12:
            if (r0 == false) goto L15;
            ToastUtils.q(this.a.getContext(), x0.k(R.string.upload_failed), 0);
            return;
        L15:
            com.yy.hiyo.channel.base.service.y r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(SpaceRoomProfileInfoView.c0(this.a)).x();
            if (r1 == null) goto L19;
            r1.D5(r6, new a(this.a));
            return;
        L19:
            return;
        L11:
            r0 = false;
            goto L12
        L5:
            r6 = null;
            goto L6
        }
    }

    static {
        l = new b(null);
    }

    public SpaceRoomProfileInfoView(@NotNull final Context r12, @NotNull String r13, @NotNull i r14, @NotNull AbsChannelWindow r15) {
        Intrinsics.checkNotNullParameter(r12, "context");
        Intrinsics.checkNotNullParameter(r13, "mCid");
        Intrinsics.checkNotNullParameter(r14, "mListener");
        Intrinsics.checkNotNullParameter(r15, "mWindow");
        super(r12);
        this.a = r13;
        this.b = r14;
        this.c = r15;
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        int r17 = 1;
        LayoutInflater r18 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");     // Catch: Exception -> L5
        r5 r19 = r5.c(r18, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r19, "bindingInflate(this, Vie…fileInfoBinding::inflate)");
        this.d = r19;
        com.yy.base.event.kvo.helper.a r110 = new com.yy.base.event.kvo.helper.a(this);
        this.g = r110;
        this.h = new com.yy.framework.core.ui.dialog.frame.h(r12);
        this.i = kotlin.k.a(LazyThreadSafetyMode.NONE, SpaceRoomProfileInfoView$mLoadingDialog$2.INSTANCE);
        c r1 = new c(this);
        this.j = r1;
        this.k = new m(this);
        setOrientation(1);
        final com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        final com.yy.hiyo.channel.base.service.d1 r3 = r2.t3();
        r19.l.setOnClickListener(new q(this, r12));
        r19.m.setOnClickListener(new r(this));
        r19.u.setOnClickListener(new s(r3, this));
        r19.n.setOnClickListener(new t(this, r2));
        r19.p.setOnClickListener(new u(this));
        r19.s.setOnClickListener(new v(this, r12));
        r19.w.setOnClickListener(new w(this));
        ChannelDetailInfo r111 = r2.x().a1();
        this.f = r111;
        String r4 = "";
        Boolean r5 = null;
        int r6 = 0;
        if (r111 == null) goto L36;
        String r7 = r111.baseInfo.roomAvatar;
        if (r7 != null) goto L12;
    L15:
        boolean r8 = true;
    L17:
        if (r8 == false) goto L34;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r2.R2();
        if (r9 == null) goto L23;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L23;
        String r11 = r10.getPluginId();
    L24:
        if (r11 == null) goto L32;
        GameInfo r20 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(r11);
        if (r20 == null) goto L28;
        String r21 = r20.getIconUrl();
    L29:
        if (r21 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r21, "gameInfo?.iconUrl ?: \"\"");
    L33:
        com.yy.base.imageloader.g.D(r19.u, r21, 120, 120, R.drawable.ico_default_channel_cover);
    L35:
        r19.v.setText(r111.baseInfo.name);
        r19.t.setText(x0.l(R.string.title_channel_id_pre, new Object[]{r111.baseInfo.cvid}));
        UserInfoKS r22 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r111.baseInfo.ownerUid);
        Intrinsics.checkNotNullExpressionValue(r22, "getService(IUserInfoServ…o(info.baseInfo.ownerUid)");
        r110.d(r22);
        r110.d(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r111.baseInfo.ownerUid));
        r110.d(r2.M2().a());
        o0(r22);
        goto L36
    L28:
        r21 = null;
    L32:
        r21 = "";
    L23:
        r11 = null;
        goto L24
    L34:
        com.yy.base.imageloader.g.D(r19.u, r111.baseInfo.roomAvatar, 120, 120, R.drawable.ico_default_channel_cover);
        goto L35
    L12:
        if (kotlin.text.h.C(r7) == true) goto L15;
        r8 = false;
    L36:
        View r112 = r19.s;
        if (r3.S1() == false) goto L39;
        int r113 = 8;
    L40:
        r112.setVisibility(r113);
        View r114 = r19.m;
        if (r3.d4() < 10) goto L43;
    L46:
        int r115 = 0;
    L47:
        r114.setVisibility(r115);
        YYTextView r116 = r19.k;
        if (r3.S1() == false) goto L50;
        int r117 = 0;
    L51:
        r116.setVisibility(r117);
        com.yy.hiyo.channel.base.service.plugin.a r118 = r2.R2();
        if (r118 == null) goto L56;
        ChannelPluginData r119 = r118.yf();
        if (r119 == null) goto L56;
        String r120 = r119.getPluginId();
    L57:
        s1 r121 = r2.M2();
        if (r121 == null) goto L61;
        r5 = Boolean.valueOf(r121.K2());
    L61:
        if (r3.S1() == true) goto L63;
    L69:
        r19.w.setVisibility(8);
    L70:
        r19.o.setPluginId(r120);
        r19.f.setOnClickListener(new x(this, r2));
        YYRelativeLayout r122 = r19.f;
        if (r3.S1() == false) goto L73;
        int r123 = 0;
    L74:
        r122.setVisibility(r123);
        r19.h.setOnClickListener(new n(this));
        YYRelativeLayout r124 = r19.h;
        if (r3.S1() == false) goto L77;
        int r125 = 0;
    L78:
        r124.setVisibility(r125);
        YYTextView r126 = r19.g;
        Intrinsics.checkNotNullExpressionValue(r126, "mBinding.seatNumTv");
        com.yy.weight.extensions.k.H(r126);
        r19.g.setText(String.valueOf(getUnLockSeatNum()));
        r19.i.setOnClickListener(new p(this, r2));
        YYRelativeLayout r127 = r19.i;
        if (r3.O(com.yy.appbase.account.b.n()) == true) goto L82;
        r6 = 8;
    L82:
        r127.setVisibility(r6);
        com.yy.hiyo.channel.base.service.y r128 = r2.x();
        if (r128 == null) goto L89;
        ChannelDetailInfo r129 = r128.a1();
        if (r129 == null) goto L89;
        ChannelInfo r130 = r129.baseInfo;
        if (r130 == null) goto L89;
        r17 = r130.speakMode;
    L89:
        s0(r17);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a).x().c5(r1);
        m0();
        return;
    L77:
        r125 = 8;
        goto L78
    L73:
        r123 = 8;
        goto L74
    L63:
        if (Intrinsics.c(r5, Boolean.TRUE) == false) goto L69;
        com.duowan.hago.virtualscenelist.base.d r131 = (com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class);
        if (r120 == null) goto L68;
        r4 = r120;
    L68:
        r131.Se(r4, new a(this));
    L56:
        r120 = null;
        goto L57
    L50:
        r117 = 8;
        goto L51
    L43:
        if (r3.J() == true) goto L46;
        r115 = 8;
        goto L47
    L39:
        r113 = 0;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r132 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r132, "from(context)");
        r19 = r5.c(r132, this, true);
        goto L7
    }

    public static /* synthetic */ void A(SpaceRoomProfileInfoView r0, Context r1, View r2) {
        P(r0, r1, r2);
    }

    public static /* synthetic */ void B(SpaceRoomProfileInfoView r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void C(SpaceRoomProfileInfoView r0, com.yy.hiyo.channel.base.service.j r1, View r2) {
        T(r0, r1, r2);
    }

    public static /* synthetic */ void D(SpaceRoomProfileInfoView r0, View r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void E(SpaceRoomProfileInfoView r0, Context r1, View r2) {
        L(r0, r1, r2);
    }

    public static /* synthetic */ void F(SpaceRoomProfileInfoView r0, com.yy.hiyo.channel.base.service.j r1, View r2) {
        N(r0, r1, r2);
    }

    public static /* synthetic */ void H(com.yy.hiyo.channel.base.service.d1 r0, SpaceRoomProfileInfoView r1, View r2) {
        V(r0, r1, r2);
    }

    public static /* synthetic */ void J(SpaceRoomProfileInfoView r0, List r1) {
        k0(r0, r1);
    }

    private static final void K(SpaceRoomProfileInfoView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ChannelDetailInfo r6 = r4.f;
        if (r6 == null) goto L6;
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r6.baseInfo.ownerUid));
        r0.setSource(22);
        com.yy.framework.core.v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 13, -1, r0);
        r4.b.b();
        return;
    }

    private static final void L(SpaceRoomProfileInfoView r8, Context r9, View r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$context");
        ChannelDetailInfo r0 = r8.f;
        if (r0 == null) goto L6;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r0.baseInfo.getChannelId());
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IChannelCente…el(it.baseInfo.channelId)");
        ChannelReportManager r1 = new ChannelReportManager(r2);
        ChannelInfo r3 = r0.baseInfo;
        Intrinsics.checkNotNullExpressionValue(r3, "it.baseInfo");
        r1.T(r9, r3, ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r8.a).R2().yf().mode, false, false, true);
        return;
    }

    private static final void M(SpaceRoomProfileInfoView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r1.a);
        if (r3 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L9;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L9;
        String r6 = r5.getPluginId();
    L10:
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        com.duowan.hiyo.furniture.base.model.bean.b r7 = new com.duowan.hiyo.furniture.base.model.bean.b(r6);
        r7.c(1);
        com.yy.framework.core.v.r().e(com.duowan.hiyo.furniture.base.a.a.c(), r7);
        com.duowan.hiyo.furniture.base.common.a.a.l();
        return;
    L9:
        r6 = null;
        goto L10
    }

    private static final void N(SpaceRoomProfileInfoView r2, com.yy.hiyo.channel.base.service.j r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.x;
        r5.obj = r2.a;
        com.yy.framework.core.v.r().v(r5);
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "admin_click").p("room_id", r2.a);
        String r7 = null;
        if (r3 == null) goto L7;
        com.yy.hiyo.channel.base.service.d1 r0 = r3.t3();
        if (r0 == null) goto L7;
        String r1 = Integer.valueOf(r0.d4()).toString();
    L8:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("user_role", r1);
        if (r3 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r3.R2();
        if (r9 == null) goto L15;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L15;
        r7 = r10.getPluginId();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("gid", r7));
        return;
    L7:
        r1 = null;
        goto L8
    }

    private static final void O(SpaceRoomProfileInfoView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r0();
    }

    private static final void P(SpaceRoomProfileInfoView r1, Context r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$context");
        ChannelDetailInfo r4 = r1.f;
        if (r4 == null) goto L6;
        q1.g(r2).setPrimaryClip(ClipData.newPlainText("", r4.baseInfo.cvid));
        ToastUtils.l(r2, R.string.channel_setting_copy_id);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X4();
        return;
    }

    private static final void T(SpaceRoomProfileInfoView r2, com.yy.hiyo.channel.base.service.j r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.B;
        r5.obj = r2.a;
        com.yy.framework.core.v.r().v(r5);
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "speaking_threshold_set_click").p("room_id", r2.a);
        String r7 = null;
        if (r3 == null) goto L7;
        com.yy.hiyo.channel.base.service.d1 r0 = r3.t3();
        if (r0 == null) goto L7;
        String r1 = Integer.valueOf(r0.d4()).toString();
    L8:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("user_role", r1);
        if (r3 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r3.R2();
        if (r9 == null) goto L15;
        ChannelPluginData r10 = r9.yf();
        if (r10 == null) goto L15;
        r7 = r10.getPluginId();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("gid", r7));
        return;
    L7:
        r1 = null;
        goto L8
    }

    private static final void U(SpaceRoomProfileInfoView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ChannelDetailInfo r5 = r3.f;
        if (r5 == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.F;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", r3.a);
        r1.putString("contentData", r5.baseInfo.name);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        return;
    }

    private static final void V(com.yy.hiyo.channel.base.service.d1 r0, SpaceRoomProfileInfoView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0.S1() == false) goto L6;
        r1.h0();
        return;
    }

    private static final void X(SpaceRoomProfileInfoView r10, com.yy.hiyo.channel.base.service.j r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        ChannelDetailInfo r13 = r10.f;
        if (r13 == null) goto L14;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IRelationService::class.java)");
        com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) r0, r13.baseInfo.ownerUid, EPath.PATH_FROM_PARTY.getValue(), null, null, 8, null);
        i r1 = r10.b;
        String r14 = r10.a;
        long r2 = r13.baseInfo.ownerUid;
        if (r11 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r15 = r11.R2();
        if (r15 == null) goto L11;
        ChannelPluginData r16 = r15.yf();
        if (r16 == null) goto L11;
        String r17 = r16.getPluginId();
    L12:
        r1.a(r14, r2, r17);
        return;
    L11:
        r17 = null;
        goto L12
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a Y(SpaceRoomProfileInfoView r0) {
        return r0.g;
    }

    public static final /* synthetic */ r5 b0(SpaceRoomProfileInfoView r0) {
        return r0.d;
    }

    public static final /* synthetic */ String c0(SpaceRoomProfileInfoView r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h d0(SpaceRoomProfileInfoView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void e0(SpaceRoomProfileInfoView r0, ChannelDetailInfo r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void f0(SpaceRoomProfileInfoView r0, UserInfoKS r1) {
        r0.o0(r1);
    }

    public static final /* synthetic */ void g0(SpaceRoomProfileInfoView r0, int r1) {
        r0.s0(r1);
    }

    private final m0 getMLoadingDialog() {
        return (m0) this.i.getValue();
    }

    private final int getUnLockSeatNum() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        ArrayList r1 = null;
        if (r0 == null) goto L7;
        h1 r2 = r0.T2();
        if (r2 == null) goto L7;
        List<m1> r3 = r2.E();
    L9:
        if (r3 == null) goto L16;
        r1 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L12:
        if (r4.hasNext() == false) goto L16;
        Object r5 = r4.next();
        if ((!com.yy.hiyo.channel.base.e0.c(((m1) r5).c)) == false) goto L12;
        r1.add(r5);
    L16:
        StringBuilder r6 = new StringBuilder();
        r6.append("getUnLockSeatNum seatList: ");
        boolean r7 = false;
        if (r3 == null) goto L19;
        int r8 = r3.size();
    L20:
        r6.append(r8);
        r6.append(", unLockList: ");
        if (r1 == null) goto L23;
        int r9 = r1.size();
    L24:
        r6.append(r9);
        com.yy.base.logger.m.l("SpaceRoomProfileInfoView", r6.toString(), new Object[0]);
        if (r1 != null) goto L27;
    L28:
        r7 = true;
    L29:
        if (r7 == true) goto L40;
        if (r1 != null) goto L33;
        return 1;
    L33:
        return r1.size();
    L40:
        return 1;
    L27:
        if (r1.isEmpty() == false) goto L29;
    L23:
        r9 = 0;
        goto L24
    L19:
        r8 = 0;
    L7:
        r3 = null;
        goto L9
    }

    private final void h0() {
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).vu("FTEditChannelProfileCover", new o(this), 8);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
    }

    private static final void j0(SpaceRoomProfileInfoView r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "changeAvatar failed photo path is null", new Object[0]);
        ToastUtils.q(r4.getContext(), x0.k(R.string.upload_failed), 0);
        return;
    L12:
        com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "changeAvatar path: " + r5, new Object[0]);
        r4.h.x(r4.getMLoadingDialog());
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r4.u0(r5);
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    private static final void k0(SpaceRoomProfileInfoView r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.g.setText(String.valueOf(r0.getUnLockSeatNum()));
    }

    private final void o0(final UserInfoKS r14) {
        String r0 = r14.avatar3d;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        com.yy.base.imageloader.g.D(this.d.q, r14.avatar3d, 120, 120, com.yy.appbase.ui.utils.b.a(r14.sex));
        return;
    L11:
        com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "showOwnerLogo avatar 3d is null", new Object[0]);
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        final d3 r5 = null;
        if ((r2 instanceof c3) == false) goto L14;
        c3 r3 = (c3) r2;
    L15:
        if (r3 == null) goto L17;
        r5 = r3.a();
    L17:
        if (r5 == null) goto L19;
        com.hgrouter.service.b r4 = ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IDressApiService::class.java)");
        com.duowan.hiyo.dress.base.b.a.a((com.duowan.hiyo.dress.base.b) r4, this.a, kotlin.collections.r.r(new Long[]{Long.valueOf(r14.uid)}), false, new SpaceRoomProfileInfoView$showOwnerLogo$1(r14, this, r5), 4, null);
        return;
    L19:
        com.yy.base.logger.m.d("SpaceRoomProfileInfoView", "showOwnerLogo config is null", new Object[0]);
        com.yy.base.imageloader.g.Z(com.yy.appbase.ui.utils.b.a(r14.sex), this.d.q, com.yy.base.imageloader.d.a());
        return;
    L14:
        r3 = null;
        goto L15
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void r(SpaceRoomProfileInfoView r0, com.yy.hiyo.channel.base.service.j r1, View r2) {
        X(r0, r1, r2);
    }

    private final void r0() {
        e1 r0 = this.d.o.getCurRoomLvDetail();
        String r1 = null;
        if (r0 == null) goto L24;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        if (r2 == null) goto L9;
        h1 r3 = r2.T2();
        if (r3 == null) goto L9;
        List<m1> r4 = r3.E();
    L10:
        StringBuilder r5 = new StringBuilder();
        r5.append("showSetSeatNumDialog size: ");
        if (r4 == null) goto L13;
        Integer r6 = Integer.valueOf(r4.size());
    L14:
        r5.append(r6);
        boolean r7 = false;
        com.yy.base.logger.m.l("SpaceRoomProfileInfoView", r5.toString(), new Object[0]);
        com.yy.framework.core.ui.dialog.frame.h r8 = this.h;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        String r10 = this.a;
        int r11 = 1;
        if (r4 != null) goto L17;
    L18:
        r7 = true;
    L19:
        if (r7 == true) goto L23;
        if (r4 == null) goto L23;
        r11 = r4.size();
    L23:
        r8.x(new com.yy.hiyo.channel.component.spaceroomprofile.b(r9, r10, r0, r11));
        goto L24
    L17:
        if (r4.isEmpty() == false) goto L19;
    L13:
        r6 = null;
    L9:
        r4 = null;
    L24:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enter_number_set_click").p("room_id", this.a);
        com.yy.hiyo.channel.component.invite.online.search.a r13 = com.yy.hiyo.channel.component.invite.online.search.a.a;
        com.yy.hiyo.channel.base.service.j r14 = r13.a();
        if (r14 == null) goto L29;
        com.yy.hiyo.channel.base.service.d1 r15 = r14.t3();
        if (r15 == null) goto L29;
        String r16 = Integer.valueOf(r15.d4()).toString();
    L30:
        com.yy.yylite.commonbase.hiido.a r17 = r12.p("user_role", r16);
        com.yy.hiyo.channel.base.service.j r18 = r13.a();
        if (r18 == null) goto L37;
        com.yy.hiyo.channel.base.service.plugin.a r19 = r18.R2();
        if (r19 == null) goto L37;
        ChannelPluginData r20 = r19.yf();
        if (r20 == null) goto L37;
        r1 = r20.getPluginId();
    L37:
        com.yy.yylite.commonbase.hiido.i.O(r17.p("gid", r1));
        return;
    L29:
        r16 = null;
        goto L30
    }

    public static /* synthetic */ void s(SpaceRoomProfileInfoView r0, String r1) {
        j0(r0, r1);
    }

    private final void s0(int r3) {
        if (r3 != 1) goto L5;
    L12:
        YYTextView r4 = this.d.j;
        String r0 = x0.k(R.string.summary_group_free_speech);
    L13:
        r4.setText(r0);
        return;
    L5:
        if (r3 != 2) goto L7;
        r4 = this.d.j;
        int r1 = R.string.summary_group_guest_ban_speak;
    L11:
        r0 = x0.k(r1);
        goto L13
    L7:
        if (r3 != 3) goto L12;
        r4 = this.d.j;
        r1 = R.string.summary_group_all_ban_speak;
        goto L11
    }

    public static /* synthetic */ void u(SpaceRoomProfileInfoView r0, View r1) {
        U(r0, r1);
    }

    private final void u0(String r7) {
        String r0 = w1.L(r7);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = ".jpg";
    L11:
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf("cavatar/" + com.yy.appbase.account.b.n() + '_' + (System.currentTimeMillis() / ((long) 1000)) + r0, r7, new e(this));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void z(SpaceRoomProfileInfoView r0, View r1) {
        M(r0, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void l0() {
        com.yy.base.logger.m.l("SpaceRoomProfileInfoView", "onHidden", new Object[0]);
        this.g.a();
    }

    public final void m0() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        Party3dData.refreshLevelInfo$default(r0.M2().a(), this.a, false, 2, null);
        r0.x().C0(new d(this, r0), true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h1 r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a).T2();
        if (r0 == null) goto L6;
        r0.o2(this.k);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h1 r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a).T2();
        if (r0 == null) goto L6;
        r0.Q6(this.k);
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollow(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        ChannelDetailInfo r0 = this.f;
        if (r0 == null) goto L15;
        int r4 = 8;
        if (r0.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L7;
        this.d.n.setVisibility(8);
        return;
    L7:
        YYTextView r1 = this.d.n;
        if (r7.o() != Relation.FOLLOW) goto L10;
    L13:
        r1.setVisibility(r4);
        return;
    L10:
        if (r7.o() == Relation.FRIEND) goto L13;
        r4 = 0;
        goto L13
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_room_level", sourceClass = Party3dData.class, thread = 1)
    public final void onLevelInfoChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        if (r4 == null) goto L6;
        this.d.o.W(r4.t3().S1(), r4.M2().a().getLevelInfo());
        return;
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public final void onNick(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        this.d.r.setText((CharSequence) r2.o());
    }
}
