package com.yy.hiyo.channel.plugins.general.bottombar;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.unifyconfig.config.td;
import com.yy.appbase.util.w;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$Type;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.guide.ChannelGuidePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.textgroup.gameplay.GameEntrancePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.general.info.GeneralInfoPage;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatPresenter;
import com.yy.hiyo.channel.plugins.general.topbar.GeneralTopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.l;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BasicBottomPresenter extends BottomPresenter {

    @NotNull
    public static final a W = null;
    static final /* synthetic */ l<Object>[] X = null;
    private int K;
    private boolean L;

    @NotNull
    private final w M;

    @NotNull
    private final kotlin.j N;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> O;

    @NotNull
    private final kotlin.j P;

    @NotNull
    private final u<List<SeatItem>> Q;

    @NotNull
    private final c R;
    private boolean S;

    @Nullable
    private Runnable T;

    @Nullable
    private com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a U;

    @NotNull
    private final Runnable V;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ BasicBottomPresenter a;

        b(BasicBottomPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(BasicBottomPresenter r0, com.yy.hiyo.channel.base.service.intercepter.a r1) {
            b(r0, r1);
        }

        private static final void b(BasicBottomPresenter r2, com.yy.hiyo.channel.base.service.intercepter.a r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (BasicBottomPresenter.gj(r2) == null) goto L6;
            if (r3 == null) goto L6;
            r3.g(BasicBottomPresenter.gj(r2));
        L6:
            m.l("BasicBottomPresenter", "checkMiniChannelExist intercept!!", new Object[0]);
            r2.Zg();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("BasicBottomPresenter", "checkMiniChannelExist cancel", new Object[0]);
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
            m.l("BasicBottomPresenter", "checkMiniChannelExist ok!!!", new Object[0]);
            final com.yy.hiyo.channel.base.service.intercepter.a r0 = this.a.getChannel().D3().M7();
            if (BasicBottomPresenter.gj(this.a) == null) goto L6;
            if (r0 == null) goto L6;
            r0.g(BasicBottomPresenter.gj(this.a));
        L6:
            final BasicBottomPresenter r1 = this.a;
            BasicBottomPresenter.lj(r1, new com.yy.hiyo.channel.plugins.general.bottombar.i(r1, r0));
            if (r0 == null) goto L9;
            r0.e(BasicBottomPresenter.gj(this.a));
        L9:
            v.r().a(com.yy.framework.core.d.REAL_EXIT_CHANNEL);
        }
    }

    public static final class c implements y.b {
        final /* synthetic */ BasicBottomPresenter a;

        c(BasicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            BasicBottomPresenter.nj(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, p r2, List r3, List r4, ThemeItemBean r5) {
            z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class d extends com.yy.appbase.safelivedata.a<String> {
        d() {
        }

        @Override // com.yy.appbase.safelivedata.a, androidx.lifecycle.t, androidx.lifecycle.LiveData
        public /* bridge */ /* synthetic */ void q(Object r1) {
            r((String) r1);
        }

        public void r(@Nullable String r1) {
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ BasicBottomPresenter a;

        public e(BasicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BasicBottomPresenter.dj(this.a);
        }
    }

    public static final class f implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ BasicBottomPresenter a;

        f(BasicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r2) {
            if (r2 == null) goto L5;
            BasicBottomPresenter.mj(this.a, r2.maxChannelInput);
            return;
        }
    }

    public static final class g implements com.yy.base.imageloader.g.d {
        final /* synthetic */ RecycleImageView a;

        g(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r2) {
            this.a.setImageBitmap(x1.p(r2));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class h implements h0 {
        final /* synthetic */ BasicBottomPresenter a;

        h(BasicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("BasicBottomPresenter", "showCloseGameWindow cancel click!!!", new Object[0]);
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
            m.l("BasicBottomPresenter", "showCloseGameWindow ok click!!!", new Object[0]);
            if (this.a.getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L10;
            com.yy.hiyo.channel.base.service.c r0 = this.a.getChannel().W2();
            BaseRoomGameContext r1 = this.a.getChannel().W2().B6();
            if (r1 == null) goto L8;
            String r2 = r1.getGameId();
            if (r2 == null) goto L8;
        L9:
            r0.s4(r2, null);
            return;
        L8:
            r2 = "";
            goto L9
        L10:
            m.d("BasicBottomPresenter", "not owner or master!!!", new Object[0]);
        }
    }

    public static final class i implements h0 {
        final /* synthetic */ BasicBottomPresenter a;

        i(BasicBottomPresenter r1) {
            this.a = r1;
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
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.p.f;
            v.r().v(r0);
            BasicBottomPresenter.pj(this.a);
        }
    }

    @SourceDebugExtension
    public static final class j implements d1.f {
        final /* synthetic */ BasicBottomPresenter a;

        j(BasicBottomPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(BasicBottomPresenter r0) {
            c(r0);
        }

        private static final void c(BasicBottomPresenter r18) {
            Intrinsics.checkNotNullParameter(r18, "this$0");
            if (r18.isDestroyed() == false) goto L5;
            return;
        L5:
            if (BasicBottomPresenter.ij(r18) == true) goto L24;
            com.yy.hiyo.channel.component.bottombar.f r0 = BasicBottomPresenter.hj(r18);
            if (r0 == null) goto L12;
            View r1 = r0.getView();
            if (r1 == null) goto L12;
            View r2 = r1.findViewById(R.id.iv_voice_up_mic);
        L13:
            if (r2 != null) goto L15;
            return;
        L15:
            if (r2.getVisibility() != 0) goto L17;
            boolean r3 = true;
        L18:
            if (r3 == false) goto L23;
            FragmentActivity r4 = BasicBottomPresenter.fj(r18);
            String r5 = x0.k(R.string.guide_to_mic_up);
            Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.guide_to_mic_up)");
            View r6 = r2;
            com.yy.appbase.ui.widget.bubble.a.d(r6, r4, r5, -1, 2000, 0, 0, 0, 0, 0, Color.parseColor("#333333"), 0, null, 7136, null);
            com.yy.base.utils.d1.u("key_boolean_has_guide_base_uo_mic", true);
            return;
        L23:
            return;
        L17:
            r3 = false;
        L12:
            r2 = null;
            goto L13
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            boolean r5 = true;
            if (r4 == (-1)) goto L6;
            if (r4 == 1) goto L6;
            boolean r6 = true;
        L7:
            if (r6 == false) goto L19;
            EnterParam r7 = this.a.getChannel().v();
            if (r7 != null) goto L11;
        L13:
            r5 = false;
        L14:
            if (r5 == false) goto L16;
            return;
        L16:
            if (com.yy.base.utils.d1.g("key_boolean_has_guide_base_uo_mic", false) == true) goto L21;
            final BasicBottomPresenter r8 = this.a;
            com.yy.base.taskexecutor.u.X(new k(r8), 2500);
            return;
        L21:
            return;
        L11:
            if (r7.entry != 23) goto L13;
        L19:
            return;
        L6:
            r6 = false;
            goto L7
        }
    }

    static {
        X = new l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(BasicBottomPresenter.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
        W = new a(null);
    }

    public BasicBottomPresenter() {
        this.K = 500;
        this.M = new w(com.yy.hiyo.game.service.i.class);
        this.N = kotlin.k.b(new BasicBottomPresenter$groupPlayService$2(this));
        this.O = new d();
        this.P = kotlin.k.b(new BasicBottomPresenter$drawerStatusCallback$2(this));
        this.Q = new com.yy.hiyo.channel.plugins.general.bottombar.b(this);
        this.R = new c(this);
        this.V = new com.yy.hiyo.channel.plugins.general.bottombar.c(this);
    }

    private final com.yy.hiyo.game.service.i Aj() {
        return (com.yy.hiyo.game.service.i) this.M.a(this, X[0]);
    }

    private final o0 Bj() {
        return (o0) this.N.getValue();
    }

    private static final void Cj(BasicBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getDialogLinkManager().a();
    }

    private final boolean Dj() {
        RelativeLayout r0 = bf().r().getBarLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "page.getWindow().barLayer");
        int r1 = r0.getChildCount();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        View r4 = r0.getChildAt(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getChildAt(index)");
        if ((r4 instanceof GeneralInfoPage) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private final void Ej(String r4) {
        if (((GameEntrancePresenter) getPresenter(GameEntrancePresenter.class)).qf() == true) goto L5;
    L7:
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).tf(r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "new_guide_click").p("room_id", e()));
        return;
    L5:
        if (Intrinsics.c(getChannel().R2().yf().getPluginId(), "base") == false) goto L7;
        ((GameLobbyPresenter) getPresenter(GameLobbyPresenter.class)).Yf(r4, null);
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.c(e(), getChannel().t3().d4(), 1);
        goto L8
    }

    private static final void Fj(BasicBottomPresenter r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Oj();
    }

    private static final void Gj(BasicBottomPresenter r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.zh(r2);
    }

    private static final void Hj(BasicBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == true) goto L8;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r2 = ((IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L9;
        r2.G7();
        return;
    L9:
        return;
    }

    private final void Ij(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_screen_guide_click").p("guide_type", r4).p("click_area", "1"));
    }

    private final void Jj() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_screen_guide_click").p("click_area", "2"));
    }

    private final void Kj(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_screen_guide_show").p("guide_type", r4));
    }

    private final void Lj(String r3) {
        if (((GameEntrancePresenter) getPresenter(GameEntrancePresenter.class)).qf() == true) goto L5;
    L7:
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).tf(r3);
        return;
    L5:
        if (Intrinsics.c(getChannel().R2().yf().getPluginId(), "base") == false) goto L7;
        ((GameLobbyPresenter) getPresenter(GameLobbyPresenter.class)).Yf(r3, null);
    }

    private static final void Mj(final BasicBottomPresenter r17) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        if (r17.Dj() == false) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) r17.getMvpContext()).getLifecycle().b() != Lifecycle.State.RESUMED) goto L37;
        ((n) ServiceManagerProxy.getService(n.class)).eq().b().b(true);
        com.yy.hiyo.channel.component.bottombar.f r1 = r17.xg();
        if (r1 == null) goto L10;
        View r2 = r1.getInputView();
    L11:
        com.yy.hiyo.highlight.a.C1941a r3 = com.yy.hiyo.highlight.a.b;
        FragmentActivity r4 = r17.getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a r5 = r3.a(r4, true);
        ArrayList r6 = new ArrayList();
        if (r2 != null) goto L14;
    L23:
        final View r7 = ((GeneralTopPresenter) r17.getPresenter(GeneralTopPresenter.class)).Lg();
        if (r7 == null) goto L32;
        if (r7.getVisibility() != 0) goto L28;
        boolean r8 = true;
    L29:
        if (r8 == false) goto L32;
        r6.add(new com.yy.hiyo.highlight.parameter.b.a().e(r7).i(R.layout.layout_channel_join_guide).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(14.0f), com.yy.hiyo.highlight.util.a.b(14.0f), 0.0f, 4, null)).b(r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.g.a, com.yy.hiyo.highlight.parameter.a.f.a, com.yy.hiyo.highlight.parameter.a.c.a})).g(new BasicBottomPresenter$sendGuideRunnable$1$2(r7, r17)).a());
        r17.Kj("4");
        goto L32
    L28:
        r8 = false;
    L32:
        if ((!r6.isEmpty()) == false) goto L36;
        r5.b(true).e(r6).f(new BasicBottomPresenter$sendGuideRunnable$1$3(r17)).g(BasicBottomPresenter$sendGuideRunnable$1$4.INSTANCE).h();
        return;
    L36:
        return;
    L14:
        if (r2.getVisibility() != 0) goto L16;
        boolean r9 = true;
    L17:
        if (r9 == false) goto L23;
        com.yy.hiyo.highlight.parameter.b.a r10 = new com.yy.hiyo.highlight.parameter.b.a();
        if (r17.xh() == false) goto L21;
        r10.i(R.layout.layout_channel_send_msg_guide_teamup_channel).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(17.5f), com.yy.hiyo.highlight.util.a.b(17.5f), 0.0f, 4, null));
    L22:
        r6.add(r10.e(r2).b(r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.b.a, com.yy.hiyo.highlight.parameter.a.f.a, com.yy.hiyo.highlight.parameter.a.c.a})).g(new BasicBottomPresenter$sendGuideRunnable$1$1(r17)).a());
        r17.Kj("5");
        goto L23
    L21:
        r10.i(R.layout.layout_channel_send_msg_guide).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(16.0f), com.yy.hiyo.highlight.util.a.b(16.0f), 0.0f, 4, null));
        goto L22
    L16:
        r9 = false;
        goto L17
    L10:
        r2 = null;
        goto L11
    }

    private final void Oj() {
        int r1 = 2;
        if (getChannel().s3().c4() == true) goto L5;
    L28:
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L32;
        r0.setUpWaitMicVIew(0);
    L32:
        if (Bg().W8() == false) goto L34;
        r1 = 3;
    L34:
        com.yy.hiyo.channel.component.bottombar.f r2 = xg();
        if (r2 == null) goto L44;
        r2.setUpMicView(r1);
        return;
    L44:
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L28;
        if (Bg().W8() == false) goto L15;
        com.yy.hiyo.channel.component.bottombar.f r3 = xg();
        if (r3 == null) goto L11;
        r3.setUpMicView(3);
    L11:
        com.yy.hiyo.channel.component.bottombar.f r4 = xg();
        if (r4 == null) goto L38;
        r4.setUpWaitMicVIew(0);
        return;
    L38:
        return;
    L15:
        if (getChannel().v3().v2() == false) goto L22;
        com.yy.hiyo.channel.component.bottombar.f r5 = xg();
        if (r5 == null) goto L19;
        r5.setUpMicView(0);
    L19:
        com.yy.hiyo.channel.component.bottombar.f r6 = xg();
        if (r6 == null) goto L40;
        r6.setUpWaitMicVIew(3);
        return;
    L40:
        return;
    L22:
        com.yy.hiyo.channel.component.bottombar.f r7 = xg();
        if (r7 == null) goto L25;
        r7.setUpMicView(0);
    L25:
        com.yy.hiyo.channel.component.bottombar.f r8 = xg();
        if (r8 == null) goto L42;
        r8.setUpWaitMicVIew(2);
        return;
    }

    private final void Qj() {
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(new f0(x0.k(R.string.title_turn_off_game_plugin), false, new h(this)));
    }

    private final void Rj() {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().a();
        k0 r0 = new k0(x0.k(R.string.tip_full_up_seat), true, new com.yy.hiyo.channel.plugins.general.bottombar.f(this), false);
        r0.f(false);
        r0.e(x0.k(R.string.tip_full_in_seat_ok));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    }

    private static final void Sj(BasicBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getDialogLinkManager().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    private final void Tj(long r5) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        EnterParam r1 = getChannel().v();
        if (r1 == null) goto L5;
        T r2 = (String) r1.getExtra("key_guide_game_id", "");
    L6:
        r0.element = r2;
        CharSequence r3 = (CharSequence) r2;
        if (r3 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L16;
        r0.element = com.yy.base.utils.d1.p("key_last_win_game_id", "");
    L16:
        if (com.yy.base.utils.r.e((CharSequence) r0.element) == true) goto L19;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.plugins.general.bottombar.d(r0, this), r5);
        return;
    L19:
        return;
    L9:
        if (r3.length() == 0) goto L12;
        r4 = false;
        goto L13
    L5:
        r2 = 0;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Uj(Ref$ObjectRef r2, final BasicBottomPresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$gameId");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L14;
        GameInfo r4 = r1.getGameInfoByGid((String) r2.element);
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.component.bottombar.f r5 = r3.xg();
        if (r5 == null) goto L11;
        r5.F8(r4, new com.yy.hiyo.channel.plugins.general.bottombar.h(r3));
    L11:
        com.yy.base.utils.d1.u("key_show_channel_game_guide", true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "new_guide_show").p("room_id", r3.e()));
        return;
    L15:
        return;
    L14:
        return;
    }

    public static /* synthetic */ void Vi(BasicBottomPresenter r0) {
        Cj(r0);
    }

    private static final void Vj(BasicBottomPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullExpressionValue(r1, "gid");
        r0.Ej(r1);
    }

    public static /* synthetic */ void Wi(Ref$ObjectRef r0, BasicBottomPresenter r1) {
        Uj(r0, r1);
    }

    private final void Wj() {
        f0 r0 = new f0(x0.k(R.string.tips_in_secret_call_close), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new i(this));
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(r0);
    }

    public static /* synthetic */ void Xi(BasicBottomPresenter r0) {
        Sj(r0);
    }

    public static /* synthetic */ void Yi(BasicBottomPresenter r0, List r1) {
        Fj(r0, r1);
    }

    private final void Yj() {
        if (this.L == false) goto L5;
        return;
    L5:
        getChannel().t3().wd(new j(this));
    }

    public static /* synthetic */ void Zi(BasicBottomPresenter r0) {
        Hj(r0);
    }

    private final void Zj() {
        super.Zg();
    }

    public static /* synthetic */ void aj(BasicBottomPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Vj(r0, r1, r2);
    }

    private final void ak() {
        boolean r0 = Bj().A2();
        m.l("BasicBottomPresenter", "updatePanelSpreadStatus:" + r0, new Object[0]);
        bk(r0);
        qj(r0 ^ true);
    }

    public static /* synthetic */ void bj(BasicBottomPresenter r0) {
        Mj(r0);
    }

    public static /* synthetic */ void cj(BasicBottomPresenter r0, boolean r1) {
        Gj(r0, r1);
    }

    public static final /* synthetic */ void dj(BasicBottomPresenter r0) {
        r0.rj();
    }

    public static final /* synthetic */ boolean ej(BasicBottomPresenter r0) {
        return r0.xj();
    }

    public static final /* synthetic */ FragmentActivity fj(BasicBottomPresenter r0) {
        return r0.getContext();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a gj(BasicBottomPresenter r0) {
        return r0.U;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.f hj(BasicBottomPresenter r0) {
        return r0.xg();
    }

    public static final /* synthetic */ boolean ij(BasicBottomPresenter r0) {
        return r0.L;
    }

    public static final /* synthetic */ void jj(BasicBottomPresenter r0, String r1) {
        r0.Ij(r1);
    }

    public static final /* synthetic */ void kj(BasicBottomPresenter r0) {
        r0.Jj();
    }

    public static final /* synthetic */ void lj(BasicBottomPresenter r0, com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r1) {
        r0.U = r1;
    }

    public static final /* synthetic */ void mj(BasicBottomPresenter r0, int r1) {
        r0.K = r1;
    }

    public static final /* synthetic */ void nj(BasicBottomPresenter r0) {
        r0.Oj();
    }

    public static final /* synthetic */ void oj(BasicBottomPresenter r0, long r1) {
        r0.Tj(r1);
    }

    public static final /* synthetic */ void pj(BasicBottomPresenter r0) {
        r0.Zj();
    }

    private final void rj() {
        if (getChannel().v() != null) goto L6;
        return;
    L6:
        if (getChannel().v().entry == 190) goto L8;
        return;
    L8:
        String r0 = (String) getChannel().v().getExtra("home_game_tab_gid", "");
        Intrinsics.checkNotNullExpressionValue(r0, "gid");
        if (kotlin.text.h.C(r0) == false) goto L11;
        return;
    L11:
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r0);
        if (r1 != null) goto L14;
        return;
    L14:
        m.l("BasicBottomPresenter", "current share game mode: " + r1.getGameMode(), new Object[0]);
        int r2 = r1.getGameMode();
        if (r2 != 4) goto L17;
        m.l("BasicBottomPresenter", "not support team game.", new Object[0]);
        return;
    L17:
        if (r2 == 8) goto L19;
        Lj(r0);
        return;
    L19:
        yj(r0);
    }

    private final void sj() {
        m.l("BasicBottomPresenter", "bindObserver", new Object[0]);
        sg().d(Bj().a());
    }

    private final boolean tj() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).nf() == false) goto L6;
        ToastUtils.k(getContext(), R.string.tips_limit_guest_send_big_face, 0);
        return true;
    L6:
        return false;
    }

    private final boolean uj() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).lf() == false) goto L6;
        ToastUtils.k(getContext(), R.string.tips_limit_guest_send_gif, 0);
        return true;
    L6:
        return false;
    }

    private final boolean vj() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L10;
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getContext();
    L8:
        ToastUtils.k(r1, R.string.tips_channel_group_guest_limit_input, 0);
        return true;
    L7:
        r1 = null;
        goto L8
    L10:
        return false;
    }

    private final boolean wj() {
        com.yy.base.env.l.c r0 = com.yy.base.env.l.o();
        if (r0 == null) goto L5;
        String r1 = r0.u();
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        m.l("BasicBottomPresenter", "checkMiniChannelExist coexistenceChannel:" + r0 + ", cur:" + e() + ", isDestroy:" + isDestroyed(), new Object[0]);
        if (isDestroyed() == false) goto L12;
        return true;
    L12:
        if (Intrinsics.c(r1, e()) == false) goto L14;
    L17:
        return false;
    L14:
        if (p1.G(r1) == false) goto L17;
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0(x0.k(R.string.tips_sit_down_will_leave_party_channel), x0.k(R.string.dialog_ok), x0.k(R.string.cancel), new b(this)));
        return true;
    L5:
        r1 = null;
        goto L6
    }

    private final boolean xj() {
        e0 r0 = getChannel();
        if (r0 == null) goto L9;
        EnterParam r1 = r0.v();
        if (r1 == null) goto L9;
        if (r1.entry != 39) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == true) goto L12;
    L22:
        return false;
    L12:
        if (com.yy.base.utils.d1.g("key_show_channel_game_guide", false) == true) goto L22;
        ChannelDetailInfo r3 = Ze();
        if (r3 == null) goto L18;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L18;
        String r5 = r4.source;
    L20:
        if (Intrinsics.c(r5, "hago.game") == true) goto L22;
        return true;
    L18:
        r5 = null;
    L9:
        r2 = false;
        goto L10
    }

    private final void yj(String r4) {
        String r0 = ((com.yy.appbase.service.g0) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.serviceManage…ccountUtil.getUid()).nick");
        Bundle r1 = new Bundle();
        r1.putString("plugin_id", r4);
        r1.putString("group_id", e());
        r1.putString("room_name", x0.l(R.string.title_who_s_party_room, new Object[]{r0}));
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.X0;
        r5.setData(r1);
        v.r().v(r5);
    }

    private final com.yy.base.callback.a<Integer> zj() {
        return (com.yy.base.callback.a) this.P.getValue();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Eg(int r2) {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L5;
        vi();
        return;
    L5:
        super.Eg(r2);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ei() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Yj();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean J7() {
        return Bj().a().getMIsPannelSpread();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Jg() {
        if (vj() == true) goto L6;
        super.Jg();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Jh() {
        com.yy.base.taskexecutor.u.Y(this.V);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Lg() {
        super.Lg();
        if (getChannel().v3().a().getMIsPannelSpread() == false) goto L5;
        String r0 = "2";
    L6:
        com.yy.hiyo.channel.base.hiido.a.a.b(r0);
        return;
    L5:
        r0 = "1";
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Mh(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r2) {
        Intrinsics.checkNotNullParameter(r2, "entify");
        if (uj() == true) goto L6;
        super.Mh(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Nh(@NotNull FavorItem r2) {
        Intrinsics.checkNotNullParameter(r2, "entify");
        if (uj() == true) goto L6;
        super.Nh(r2);
        return;
    }

    public final void Nj(@DrawableRes int r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L6;
        r0.setAddBtnIconRes(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Og() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L5;
        vi();
    L7:
        if (getChannel().v3().a().getMIsPannelSpread() == false) goto L9;
        String r0 = "2";
    L10:
        com.yy.hiyo.channel.base.hiido.a.a.c(r0);
        return;
    L9:
        r0 = "1";
        goto L10
    L5:
        super.Og();
        goto L7
    }

    public final void Pj() {
        this.L = true;
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L6;
        r0.Wb();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Sg() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L5;
        vi();
        return;
    L5:
        super.Sg();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Xg() {
        super.Xg();
        TopPresenter r0 = (TopPresenter) getPresenter(TopPresenter.class);
        if (r0 == null) goto L6;
        r0.Tf();
    L6:
        if (getChannel().v3().a().getMIsPannelSpread() == false) goto L8;
        String r1 = "2";
    L9:
        com.yy.hiyo.channel.base.hiido.a.a.d(r1);
        return;
    L8:
        r1 = "1";
        goto L9
    }

    public final void Xj() {
        com.yy.hiyo.channel.plugins.family.base.e r0 = ((n) ServiceManagerProxy.getService(n.class)).eq().b();
        boolean r1 = com.yy.base.utils.d1.g("key_boolean_showed_channel_msg_guide", false);
        if (com.yy.base.env.l.G() == false) goto L6;
        if (r1 == true) goto L6;
        r0.b(true);
        com.yy.base.taskexecutor.u.X(this.V, 500);
        return;
    L6:
        r0.b(false);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Zg() {
        if (((GuestLimitPresenter) getPresenter(GuestLimitPresenter.class)).mf() == false) goto L8;
        if (getChannel().T2().W8() == true) goto L8;
        vi();
        return;
    L8:
        if (wj() == false) goto L10;
        return;
    L10:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.secretcall.a r1 = (com.yy.hiyo.channel.secretcall.a) r0.U(com.yy.hiyo.channel.secretcall.a.class);
    L14:
        boolean r2 = true;
        if (r1 != null) goto L17;
    L19:
        r2 = false;
    L20:
        if (r2 == false) goto L24;
        Wj();
        return;
    L24:
        if (getChannel().s3().c4() == true) goto L26;
    L31:
        super.Zg();
        return;
    L26:
        if (getChannel().T2().Af().size() < 5) goto L31;
        if (getChannel().T2().W8() == true) goto L31;
        Rj();
        return;
    L17:
        if (r1.XK() != true) goto L19;
    L13:
        r1 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void ah() {
        if (getChannel().v3().v2() == false) goto L5;
        getChannel().v3().Z4();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.t(getChannel().e());
        return;
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r0.f(e(), false);
        if (getChannel().v3().e9().size() < td.b.a()) goto L9;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().a();
        k0 r1 = new k0(x0.k(R.string.tip_full_in_wait_mic_seat), true, new com.yy.hiyo.channel.plugins.general.bottombar.g(this), false);
        r1.f(false);
        r1.e(x0.k(R.string.tip_full_in_seat_ok));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r1);
        r0.p0(getChannel().e(), false);
        return;
    L9:
        getChannel().v3().Kc();
    }

    public final void bk(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L6;
        r0.q5(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void dh(@Nullable FaceDbBean r2) {
        if (tj() == true) goto L6;
        super.dh(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void eh(@Nullable GifSet r2) {
        if (uj() == true) goto L6;
        super.eh(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public void f1(boolean r3) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L5;
        r0.f1(r3);
    L5:
        this.S = r3;
        if (r3 == true) goto L11;
        Runnable r4 = this.T;
        if (r4 == null) goto L10;
        r4.run();
    L10:
        this.T = null;
    L11:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.plugins.general.bottombar.e(this), 200);
    }

    @Nullable
    public final Rect getRecordIconRect() {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getRecordIconRect();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void initView() {
        super.initView();
        m.l("BasicBottomPresenter", "initView", new Object[0]);
        this.L = false;
        ChannelDetailInfo r1 = Ze();
        if (r1 == null) goto L9;
        ChannelInfo r2 = r1.baseInfo;
        if (r2 == null) goto L9;
        if (r2.isCrawler() != true) goto L9;
        boolean r3 = true;
    L10:
        RecycleImageView r4 = null;
        if (r3 == false) goto L13;
        int r5 = 3;
    L37:
        com.yy.hiyo.channel.component.bottombar.f r6 = xg();
        if (r6 == null) goto L40;
        r6.setViewType(r5);
    L40:
        com.yy.hiyo.channel.component.bottombar.f r7 = xg();
        if (r7 == null) goto L43;
        r7.setUpMicView(1);
    L43:
        com.yy.hiyo.channel.component.bottombar.f r8 = xg();
        if (r8 == null) goto L47;
        r8.setUpWaitMicVIew(0);
    L47:
        if (((ChannelGuidePresenter) getPresenter(ChannelGuidePresenter.class)).jf() == false) goto L50;
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf().Te(zj());
    L52:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L58;
        com.yy.hiyo.channel.base.l r9 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r9 == null) goto L58;
        r9.SJ(new f(this));
    L58:
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L67;
        String r10 = getChannel().v().inGameId;
        if (p1.G(r10) == false) goto L67;
        GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10);
        com.yy.hiyo.channel.component.bottombar.f r12 = xg();
        if (r12 == null) goto L64;
        r4 = r12.getPkView();
    L64:
        if (r11 == null) goto L67;
        if (r4 == null) goto L67;
        com.yy.base.imageloader.g.H(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r11.getIconUrl(), new g(r4));
    L67:
        ((ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class)).U8().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.Q);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().x().c5(this.R);
        sj();
        ak();
        com.yy.framework.core.z.i().p(v2.g, this);
        Xj();
        com.yy.base.taskexecutor.u.X(new e(this), 300);
        return;
    L50:
        if (xj() == false) goto L52;
        Tj(1000);
        goto L52
    L13:
        ChannelDetailInfo r13 = Ze();
        if (r13 == null) goto L18;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L18;
        String r15 = r14.source;
    L20:
        if (Intrinsics.c(r15, "hago.game") == false) goto L36;
        ChannelDetailInfo r16 = Ze();
        if (r16 == null) goto L35;
        ChannelInfo r17 = r16.baseInfo;
        if (r17 == null) goto L35;
        String r18 = r17.indieGameId;
        if (r18 == null) goto L35;
        com.yy.hiyo.game.service.i r19 = Aj();
        if (r19 == null) goto L30;
        GameInfo r20 = r19.getGameInfoByGid(r18);
    L31:
        if (r20 == null) goto L35;
        com.yy.hiyo.channel.component.bottombar.f r21 = xg();
        if (r21 == null) goto L35;
        r21.Ka(r20);
        goto L35
    L30:
        r20 = null;
    L35:
        r5 = 4;
        goto L37
    L36:
        r5 = 1;
    L18:
        r15 = null;
    L9:
        r3 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @NotNull
    public com.yy.appbase.safelivedata.a<String> kg() {
        return this.O;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (r3.a != v2.g) goto L12;
        Object r4 = r3.b;
        if ((r4 instanceof String) == false) goto L7;
        String r5 = (String) r4;
    L9:
        if (p1.m(r5, e()) == false) goto L13;
        Yj();
        return;
    L13:
        return;
    L7:
        r5 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public void o8(int r3) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L5;
        r0.La(a1.f().i() - r3);
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r4 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r4 == null) goto L9;
        r4.G7();
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.T = null;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.Q);
        com.yy.framework.core.z.i().t(v2.g, this);
        Jh();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public boolean ph() {
        if (mg() != BottomMvp$Type.CLOSE) goto L6;
        Qj();
        return true;
    L6:
        return false;
    }

    public final void qj(boolean r2) {
        com.yy.hiyo.channel.component.bottombar.f r0 = xg();
        if (r0 == null) goto L6;
        r0.setAddView(r2 ? 1 : 0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public int re() {
        return this.K;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_real_status", sourceClass = GroupPlayData.class)
    public final void updatePlayPannel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        m.l("BasicBottomPresenter", "panel_spread:" + r4.booleanValue(), new Object[0]);
        ak();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_wait_seat_list", sourceClass = GroupPlayData.class)
    public final void updateWaitSeatStatue(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Oj();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void zh(final boolean r4) {
        super.zh(r4);
        if (this.S == false) goto L7;
        this.T = new com.yy.hiyo.channel.plugins.general.bottombar.a(this, r4);
        return;
    L7:
        if (getChannel().t3().d4() <= 1) goto L12;
        ((TopPresenter) getPresenter(TopPresenter.class)).vf(false);
        com.yy.hiyo.channel.component.bottombar.f r5 = xg();
        if (r5 == null) goto L17;
        r5.I4(false);
        return;
    L17:
        return;
    L12:
        com.yy.hiyo.channel.component.bottombar.f r6 = xg();
        if (r6 == null) goto L15;
        r6.I4(false);
    L15:
        ((TopPresenter) getPresenter(TopPresenter.class)).vf(true);
    }
}
