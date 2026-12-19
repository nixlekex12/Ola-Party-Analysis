package com.yy.hiyo.channel.plugins.party3d.setting;

import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.component.guidehandler.GuideControllerPresenter;
import com.yy.hiyo.channel.component.guidehandler.GuideLevelData;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelReportManager;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.party3d.Party3dGuidePresenter;
import com.yy.hiyo.channel.plugins.party3d.camp.FootballPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.hiyo.channel.plugins.party3d.soloshow.SoloShowSettingPresenter;
import com.yy.hiyo.channel.plugins.party3d.switchscene.Party3dSceneSwitchPresenter;
import com.yy.hiyo.channel.plugins.party3d.switchscene.ScenePanelType;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dSettingPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.guidehandler.c {

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;
    private boolean j;
    private boolean k;

    @Nullable
    private Runnable l;

    @Nullable
    private PopupWindow m;

    @NotNull
    private Function0<Unit> n;

    @Nullable
    private com.yy.hiyo.channel.component.guidehandler.b o;

    @Nullable
    private com.yy.weight.bubble.g p;

    public static final class a implements SettingMenuView.a {
        final /* synthetic */ Party3dSettingPresenter a;
        final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.setting.Party3dSettingPresenter$a$a, reason: collision with other inner class name */
        public static final class C1613a implements x {
            final /* synthetic */ Party3dSettingPresenter a;

            C1613a(Party3dSettingPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void a() {
                ((FootballPresenter) this.a.getPresenter(FootballPresenter.class)).uf();
            }

            @Override // com.yy.appbase.ui.dialog.x
            public void cancel() {
            }
        }

        a(Party3dSettingPresenter r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void a() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            Party3dSettingPresenter.yf(this.a);
            com.yy.hiyo.channel.cbase.module.party3d.a.a.j(this.a.e(), this.a.cf());
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void b() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            ((TopPresenter) this.a.getPresenter(TopPresenter.class)).ag();
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void c() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60131070").p("function_id", "scene_choose_click").p("source", "2");
            if (this.b == false) goto L8;
            String r2 = "1";
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r1.p("if_red_dot", r2));
            ((Party3dSceneSwitchPresenter) this.a.getPresenter(Party3dSceneSwitchPresenter.class)).kf(ScenePanelType.SWITCH);
            return;
        L8:
            r2 = "0";
            goto L9
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void d() {
            ChannelInfo r3 = this.a.Ze().baseInfo;
            if (r3 == null) goto L5;
            Party3dSettingPresenter r0 = this.a;
            ChannelReportManager r1 = Party3dSettingPresenter.sf(r0);
            FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) r0.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
            r1.X(r2, r3, r0.B(), false, false, true);
        L5:
            com.yy.weight.bubble.g r4 = this.a.Ff();
            if (r4 == null) goto L9;
            r4.dismiss();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void e() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            ((MusicPlayerPresenter) this.a.getPresenter(MusicPlayerPresenter.class)).gg();
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            if (r1 == null) goto L12;
            com.yy.yylite.commonbase.hiido.a r2 = r1.p("function", "music_click");
            if (r2 == null) goto L12;
            com.yy.yylite.commonbase.hiido.a r3 = r2.p("room_id", this.a.e());
            if (r3 == null) goto L12;
            com.yy.yylite.commonbase.hiido.a r4 = r3.p("game_id", this.a.cf());
        L13:
            com.yy.yylite.commonbase.hiido.i.O(r4);
            return;
        L12:
            r4 = null;
            goto L13
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void f() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            com.yy.framework.core.ui.dialog.frame.h r1 = Party3dSettingPresenter.tf(this.a);
            e0 r2 = new e0();
            Party3dSettingPresenter r3 = this.a;
            String r4 = x0.k(R.string.camp_reset_score_tip);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.camp_reset_score_tip)");
            r2.q(r4);
            r2.n(new C1613a(r3));
            r1.x(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void g() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L6;
            r0.dismiss();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.setting.SettingMenuView.a
        public void h() {
            com.yy.weight.bubble.g r0 = this.a.Ff();
            if (r0 == null) goto L5;
            r0.dismiss();
        L5:
            ((SoloShowSettingPresenter) this.a.getPresenter(SoloShowSettingPresenter.class)).jf();
        }
    }

    public Party3dSettingPresenter() {
        this.h = kotlin.k.b(new Party3dSettingPresenter$mDialogLinkManager$2(this));
        this.i = kotlin.k.b(new Party3dSettingPresenter$mChannelReportManager$2(this));
        this.n = Party3dSettingPresenter$mF$1.INSTANCE;
    }

    private final com.yy.base.taskexecutor.job.a<List<p>> Bf() {
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(new ArrayList()).c(new m(this));
        Intrinsics.checkNotNullExpressionValue(r0, "just(mutableListOf<Setti…)\n            }\n        }");
        return com.yy.base.taskexecutor.job.d.c(r0, new Party3dSettingPresenter$buildSettingItem$2(this));
    }

    private static final void Cf(Party3dSettingPresenter r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.getChannel().t3().S1() == false) goto L27;
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L5:
        List<KTVRoomSongInfo> r2 = null;
        if (r0.hasNext() == false) goto L10;
        Object r1 = r0.next();
        if (((VirtualSceneListItemInfo) r1).isNewScene() == false) goto L5;
    L12:
        if (r1 == null) goto L14;
        boolean r7 = true;
    L16:
        if (r9.getChannel().R2().yf().isKtv3D() == false) goto L21;
        com.yy.hiyo.ktvtool.base.service.b r11 = ((KTV3dPresenter) r9.getPresenter(KTV3dPresenter.class)).kf();
        if (r11 == null) goto L20;
        r2 = r11.c();
    L20:
        boolean r8 = r.f(r2);
    L22:
        r10.add(new p(Type.SWITCH_SCENE, R.drawable.party3d_icon_switch_scene, R.string.party3d_menu_switch, r7, r8));
        return;
    L21:
        r8 = true;
        goto L22
    L14:
        r7 = false;
        goto L16
    L10:
        r1 = null;
        goto L12
    }

    private final ChannelReportManager Df() {
        return (ChannelReportManager) this.i.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h Ef() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.h.getValue();
    }

    private final boolean If() {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).z1() == false) goto L7;
        return true;
    L7:
        return d1.g("key_should_show_new_virtual_scene_tips", false);
    }

    private final void Jf(BubbleLinearLayout r4, RoundImageView r5, RecycleImageView r6, View r7, final Function0<Unit> r8, VirtualSceneListItemInfo r9) {
        final com.yy.weight.bubble.g r0 = new com.yy.weight.bubble.g(r4, r4);
        r0.l(false);
        r0.m(true);
        r0.o(R.style.AnimationSettingPop);
        r0.q(r7, BubbleStyle.ArrowDirection.Up);
        r0.setOnDismissListener(new i(this, r8));
        if (r6 == null) goto L5;
        r6.setOnClickListener(new j(r0));
    L5:
        this.k = true;
        com.yy.base.logger.m.l("Party3dSettingPresenter", "show tips for " + r9, new Object[0]);
        float r10 = (float) 32;
        com.yy.base.imageloader.g.D(r5, r9.getGameInfo().getIconUrl(), w0.d(r10), w0.d(r10), R.drawable.icon_default_photo);
        Runnable r11 = new k(r0);
        this.l = r11;
        u.X(r11, 5000);
        this.m = r0;
    }

    private static final void Kf(com.yy.weight.bubble.g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$pop");
        r0.dismiss();
    }

    private static final void Lf(com.yy.weight.bubble.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$pop");
        r1.dismiss();
    }

    private static final void Mf(Party3dSettingPresenter r1, Function0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k = false;
        com.yy.hiyo.channel.component.guidehandler.b r0 = r1.o;
        if (r0 == null) goto L5;
        r0.a(r1.Ud());
    L5:
        if (r2 == null) goto L8;
        r2.invoke();
        return;
    }

    private final void Nf() {
        Ef().x(new g(af(), 30, new Party3dSettingPresenter$showEditNameDialog$1(this)));
    }

    private static final void Pf(final Party3dSettingPresenter r7, View r8, List r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$anchorView");
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) r7.getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        SettingMenuView r0 = new SettingMenuView(r2, null, 0, 6, null);
        Intrinsics.checkNotNullExpressionValue(r9, "settingMenuBean");
        r0.setData(r9);
        r0.setFillColor(-1);
        Float r10 = Float.valueOf(6.0f);
        r0.setCornerRadius(CommonExtensionsKt.d(r10).floatValue());
        r0.setArrowWidth(CommonExtensionsKt.d(Float.valueOf(10.0f)).floatValue());
        r0.setArrowHeight(CommonExtensionsKt.d(r10).floatValue());
        com.yy.weight.bubble.g r11 = new com.yy.weight.bubble.g(r0, r0);
        r7.p = r11;
        boolean r1 = false;
        r11.l(false);
        com.yy.weight.bubble.g r12 = r7.p;
        if (r12 == null) goto L5;
        r12.m(true);
    L5:
        com.yy.weight.bubble.g r13 = r7.p;
        if (r13 == null) goto L8;
        r13.o(R.style.AnimationSettingPop);
    L8:
        com.yy.weight.bubble.g r14 = r7.p;
        if (r14 == null) goto L11;
        r14.q(r8, BubbleStyle.ArrowDirection.Up);
    L11:
        com.yy.weight.bubble.g r15 = r7.p;
        if (r15 == null) goto L14;
        r15.setOnDismissListener(new n(r7));
    L14:
        r7.j = true;
        Iterator<T> r16 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L16:
        if (r16.hasNext() == false) goto L20;
        Object r17 = r16.next();
        if (((VirtualSceneListItemInfo) r17).isNewScene() == false) goto L16;
    L21:
        if (r17 == null) goto L23;
        r1 = true;
    L23:
        com.yy.yylite.commonbase.hiido.a r18 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "switch_scene_show");
        if (r1 == false) goto L26;
        String r19 = "1";
    L27:
        com.yy.yylite.commonbase.hiido.i.O(r18.p("if_red_dot", r19));
        r0.setClickListener(new a(r7, r1));
        return;
    L26:
        r19 = "0";
        goto L27
    L20:
        r17 = null;
        goto L21
    }

    private static final void Qf(Party3dSettingPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j = false;
    }

    private final void Rf(final View r4, final Function0<Unit> r5) {
        boolean r1 = If();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dGuidePresenter.class) == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        if (this.j == false) goto L12;
        return;
    L12:
        if (getChannel().t3().S1() == false) goto L18;
        if (r0 == true) goto L19;
        u.q(new l(this, r4, r5));
        return;
    L19:
        return;
    L18:
        return;
    L5:
        if (((Party3dGuidePresenter) getPresenter(Party3dGuidePresenter.class)).If() == false) goto L7;
        r0 = true;
        goto L8
    }

    private static final void Sf(final Party3dSettingPresenter r4, final View r5, final Function0 r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$anchorView");
        List<VirtualSceneListItemInfo> r0 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if (((VirtualSceneListItemInfo) r3).isNewScene() == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if ((!r1.isEmpty()) == true) goto L12;
        r1 = null;
    L12:
        if (r1 == null) goto L27;
        List r7 = kotlin.collections.r.f(r1);
        if (r7 == null) goto L28;
        final VirtualSceneListItemInfo r8 = (VirtualSceneListItemInfo) r7.get(0);
        if (r8 != null) goto L18;
        return;
    L18:
        if (r4.j == false) goto L20;
        return;
    L20:
        d1.u("key_should_show_new_virtual_scene_tips", false);
        com.yy.weight.extensions.k.w(r4, new Party3dSettingPresenter$showTips$1$3$1(r4, r5, r6, r8));
        return;
    L28:
        return;
    }

    public static /* synthetic */ void jf(Party3dSettingPresenter r0, View r1, Function0 r2) {
        Sf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(Party3dSettingPresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void lf(com.yy.weight.bubble.g r0) {
        Lf(r0);
    }

    public static /* synthetic */ void mf(com.yy.weight.bubble.g r0, View r1) {
        Kf(r0, r1);
    }

    public static /* synthetic */ void nf(Party3dSettingPresenter r0, View r1, List r2) {
        Pf(r0, r1, r2);
    }

    public static /* synthetic */ void pf(Party3dSettingPresenter r0, Function0 r1) {
        Mf(r0, r1);
    }

    public static /* synthetic */ void qf(Party3dSettingPresenter r0, List r1) {
        Cf(r0, r1);
    }

    public static final /* synthetic */ Runnable rf(Party3dSettingPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ ChannelReportManager sf(Party3dSettingPresenter r0) {
        return r0.Df();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h tf(Party3dSettingPresenter r0) {
        return r0.Ef();
    }

    public static final /* synthetic */ PopupWindow uf(Party3dSettingPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void vf(Party3dSettingPresenter r0, Runnable r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void wf(Party3dSettingPresenter r0, PopupWindow r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void xf(Party3dSettingPresenter r0, BubbleLinearLayout r1, RoundImageView r2, RecycleImageView r3, View r4, Function0 r5, VirtualSceneListItemInfo r6) {
        r0.Jf(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void yf(Party3dSettingPresenter r0) {
        r0.Nf();
    }

    public static final /* synthetic */ void zf(Party3dSettingPresenter r0, View r1, Function0 r2) {
        r0.Rf(r1, r2);
    }

    public final void Af(@NotNull final View r3, @Nullable final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "anchorView");
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L5;
        Rf(r3, r4);
        return;
    L5:
        ((GuideControllerPresenter) getPresenter(GuideControllerPresenter.class)).kf(this, new Party3dSettingPresenter$addToRunTips$1(this, r3, r4));
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ee(@NotNull com.yy.hiyo.channel.component.guidehandler.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.o = r2;
    }

    @Nullable
    public final com.yy.weight.bubble.g Ff() {
        return this.p;
    }

    public final void Gf() {
        com.yy.weight.bubble.g r0 = this.p;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public final void Hf() {
        com.yy.weight.extensions.k.w(this, new Party3dSettingPresenter$hideTips$1(this));
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ke(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void Of(@NotNull final View r3) {
        Intrinsics.checkNotNullParameter(r3, "anchorView");
        Bf().c(new h(this, r3)).g();
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public GuideLevelData Ud() {
        return GuideLevelData.NEW_SCENE;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public Function0<Unit> Y9() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Hf();
    }
}
