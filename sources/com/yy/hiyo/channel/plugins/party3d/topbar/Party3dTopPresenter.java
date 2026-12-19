package com.yy.hiyo.channel.plugins.party3d.topbar;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.component.spaceroomprofile.h;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.component.topbar.virtual.BaseVirtualTopPresenter;
import com.yy.hiyo.channel.databinding.m2;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActPresenter;
import com.yy.hiyo.channel.plugins.party3d.camp.ScoreboardPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.rank.KTVRoomRankPresenter;
import com.yy.hiyo.channel.plugins.party3d.profile.ProfileGuidePresenter;
import com.yy.hiyo.channel.plugins.party3d.setting.Party3dSettingPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dTopPresenter extends BaseVirtualTopPresenter {

    @NotNull
    private static final a H = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a D;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c E;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c F;
    private boolean G;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ Party3dTopPresenter a;

        b(Party3dTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            if (Party3dTopPresenter.Ng(this.a) == true) goto L5;
        L7:
            com.yy.hiyo.channel.guide.callback.c r3 = Party3dTopPresenter.Jg(this.a);
            if (r3 == null) goto L10;
            r3.b();
        L10:
            Party3dTopPresenter.Pg(this.a, null);
            return;
        L5:
            if (this.a.getChannel().t3().S1() == false) goto L7;
            Party3dTopPresenter.Mg(this.a);
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((Party3dSettingPresenter) this.a.getPresenter(Party3dSettingPresenter.class)).Hf();
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.i();
        }
    }

    public static final class c implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ Party3dTopPresenter a;

        c(Party3dTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            if (d1.g("key_upgrade_tips_is_show", false) == false) goto L5;
        L13:
            com.yy.hiyo.channel.guide.callback.c r3 = Party3dTopPresenter.Kg(this.a);
            if (r3 == null) goto L16;
            r3.b();
        L16:
            Party3dTopPresenter.Qg(this.a, null);
            return;
        L5:
            if (this.a.getChannel().t3().S1() == false) goto L13;
            if (Party3dTopPresenter.Hg(this.a) == null) goto L13;
            if ((Party3dTopPresenter.Hg(this.a) instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L13;
            if (Party3dTopPresenter.Ig(this.a) == false) goto L18;
            Party3dTopPresenter.Og(this.a, false);
            Party3dTopPresenter.Sg(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((ProfileGuidePresenter) this.a.getPresenter(ProfileGuidePresenter.class)).nf();
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.l();
        }
    }

    @SourceDebugExtension
    public static final class d implements com.duowan.hago.virtualscenelist.base.b {
        final /* synthetic */ Party3dTopPresenter a;
        final /* synthetic */ String b;

        d(Party3dTopPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hago.virtualscenelist.base.b
        public void a(@Nullable VirtualSceneListItemInfo r5) {
            boolean r0 = true;
            int r1 = 0;
            if (r5 == null) goto L9;
            ThemeInfo r6 = r5.getThemeInfo();
            if (r6 == null) goto L9;
            if (r6.getTheme_type() != ThemeType.THEME_MANAGE.getValue()) goto L9;
            boolean r7 = true;
        L10:
            boolean r2 = d1.g("key_show_furniture_red_dot", true);
            if (r7 == false) goto L14;
            if (r2 == false) goto L14;
        L15:
            g r8 = Party3dTopPresenter.Hg(this.a);
            YYView r3 = null;
            if ((r8 instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L18;
            com.yy.hiyo.channel.plugins.party3d.topbar.b r9 = (com.yy.hiyo.channel.plugins.party3d.topbar.b) r8;
        L19:
            if (r9 == null) goto L23;
            m2 r10 = r9.getBinding();
            if (r10 == null) goto L23;
            r3 = r10.c;
        L23:
            if (r3 == null) goto L29;
            if (r0 == true) goto L28;
            r1 = 8;
        L28:
            r3.setVisibility(r1);
        L29:
            if (r0 == false) goto L31;
            com.yy.hiyo.channel.cbase.module.party3d.a.a.n(this.b);
        L31:
            this.a.ah(r0);
            return;
        L18:
            r9 = null;
        L14:
            r0 = false;
        L9:
            r7 = false;
            goto L10
        }
    }

    static {
        H = new a(null);
    }

    public Party3dTopPresenter() {
        this.D = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ g Hg(Party3dTopPresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ boolean Ig(Party3dTopPresenter r0) {
        return r0.G;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c Jg(Party3dTopPresenter r0) {
        return r0.E;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c Kg(Party3dTopPresenter r0) {
        return r0.F;
    }

    public static final /* synthetic */ void Lg(Party3dTopPresenter r0) {
        super.Ef();
    }

    public static final /* synthetic */ void Mg(Party3dTopPresenter r0) {
        r0.Xg();
    }

    public static final /* synthetic */ boolean Ng(Party3dTopPresenter r0) {
        return r0.Yg();
    }

    public static final /* synthetic */ void Og(Party3dTopPresenter r0, boolean r1) {
        r0.G = r1;
    }

    public static final /* synthetic */ void Pg(Party3dTopPresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.E = r1;
    }

    public static final /* synthetic */ void Qg(Party3dTopPresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.F = r1;
    }

    public static final /* synthetic */ void Rg(Party3dTopPresenter r0, boolean r1) {
        r0.Zg(r1);
    }

    public static final /* synthetic */ void Sg(Party3dTopPresenter r0) {
        r0.bh();
    }

    private final void Tg() {
        this.E = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new b(this));
    }

    private final void Ug() {
        this.F = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new c(this));
    }

    private final void Vg() {
        m.l("Party3dTopPresenter", "bindObserver", new Object[0]);
        this.D.d(((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu());
        this.D.d(getChannel().M2().a());
    }

    private final void Wg() {
        s1 r0 = getChannel().M2();
        YYView r1 = null;
        String r2 = null;
        r2 = null;
        r1 = null;
        if (r0 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r0.K2());
    L7:
        if (C8() == true) goto L9;
    L18:
        ah(false);
        g r4 = yf();
        if ((r4 instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L21;
        com.yy.hiyo.channel.plugins.party3d.topbar.b r5 = (com.yy.hiyo.channel.plugins.party3d.topbar.b) r4;
    L22:
        if (r5 == null) goto L26;
        m2 r6 = r5.getBinding();
        if (r6 == null) goto L26;
        r1 = r6.c;
    L26:
        if (r1 == null) goto L31;
        r1.setVisibility(8);
        return;
    L31:
        return;
    L21:
        r5 = null;
        goto L22
    L9:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L18;
        com.duowan.hago.virtualscenelist.base.d r7 = (com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class);
        com.yy.hiyo.channel.base.service.plugin.a r8 = getChannel().R2();
        if (r8 == null) goto L15;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L15;
        r2 = r9.getPluginId();
    L15:
        if (r2 != null) goto L17;
        r2 = "";
    L17:
        r7.Se(r2, new d(this, r2));
        return;
    L5:
        r3 = null;
        goto L7
    }

    private final void Xg() {
        k.w(this, new Party3dTopPresenter$handlePromotingSceneInner$1(this));
    }

    private final boolean Yg() {
        com.yy.hiyo.channel.guide.callback.c r0 = this.E;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return false;
    L10:
        List<VirtualSceneListItemInfo> r2 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo();
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L12:
        if (r4.hasNext() == false) goto L17;
        Object r5 = r4.next();
        if (((VirtualSceneListItemInfo) r5).isNewScene() == false) goto L12;
        r3.add(r5);
        goto L12
    L17:
        if ((!r3.isEmpty()) == true) goto L19;
    L21:
        return false;
    L19:
        if (d1.g("key_should_show_new_virtual_scene_tips", false) == false) goto L21;
        return true;
    L5:
        if (r0.a() != true) goto L7;
        r1 = true;
        goto L8
    }

    private final void Zg(boolean r3) {
        if (yf() != null) goto L5;
        return;
    L5:
        if ((yf() instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == true) goto L7;
        return;
    L7:
        if (getChannel().t3().S1() == false) goto L20;
        if (r3 == false) goto L21;
        com.yy.hiyo.channel.guide.callback.c r4 = this.F;
        boolean r0 = false;
        if (r4 != null) goto L12;
    L14:
        if (r0 == false) goto L16;
        this.G = true;
        return;
    L16:
        bh();
        return;
    L12:
        if (r4.a() != true) goto L14;
        r0 = true;
        goto L14
    L21:
        return;
    }

    private final void bh() {
        ProfileGuidePresenter r0 = (ProfileGuidePresenter) getPresenter(ProfileGuidePresenter.class);
        g r1 = yf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        RecycleImageView r2 = ((com.yy.hiyo.channel.plugins.party3d.topbar.b) r1).getBinding().i;
        Intrinsics.checkNotNullExpressionValue(r2, "mView as Party3dTopView).binding.ivOnline");
        r0.rf(r2, new Party3dTopPresenter$showUpgradeBubble$1(this));
    }

    private final void ch() {
        m.l("Party3dTopPresenter", "unBindObserver", new Object[0]);
        this.D.a();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Ef() {
        int r0 = getChannel().M2().z7();
        boolean r2 = true;
        if (r0 == 1) goto L6;
        r2 = false;
    L6:
        ChannelDetailInfo r3 = getChannel().x().a1();
        if (r3 == null) goto L11;
        ChannelDynamicInfo r4 = r3.dynamicInfo;
        if (r4 == null) goto L11;
        long r5 = r4.onlines;
    L12:
        m.l("Party3dTopPresenter", "checkRoomGuide canShow:" + r2 + " reason:" + r0 + " onlines:" + r5, new Object[0]);
        if (r2 == false) goto L18;
        if (r5 != 1) goto L18;
        com.duowan.hiyo.dress.base.b r1 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        FragmentActivity r6 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "mvpContext.context");
        r1.va(r6, e(), cf(), new Party3dTopPresenter$handleClickBack$1(this));
        return;
    L18:
        if (r5 != 1) goto L20;
        com.yy.hiyo.channel.cbase.module.party3d.a.a.u(e(), cf(), r0);
    L20:
        super.Ef();
        return;
    L11:
        r5 = 0;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.topbar.virtual.BaseVirtualTopPresenter
    public void Eg(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        kg(new com.yy.hiyo.channel.plugins.party3d.topbar.b(r1));
        g r0 = yf();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        g r2 = yf();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        r4.c((com.yy.hiyo.channel.plugins.party3d.topbar.b) r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void If() {
        com.yy.hiyo.channel.cbase.module.party3d.a r0 = com.yy.hiyo.channel.cbase.module.party3d.a.a;
        r0.p(e(), cf());
        new h((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), e(), ef()).W();
        g r1 = yf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        YYView r2 = ((com.yy.hiyo.channel.plugins.party3d.topbar.b) r1).getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r2, "mView as Party3dTopView).binding.furnitureRedDot");
        if (r2.getVisibility() != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        d1.u("key_show_furniture_red_dot", false);
        g r4 = yf();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        YYView r5 = ((com.yy.hiyo.channel.plugins.party3d.topbar.b) r4).getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r5, "mView as Party3dTopView).binding.furnitureRedDot");
        r5.setVisibility(8);
        r0.m(cf());
    L8:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_information_enter_click").p("room_id", e()).p("game_id", cf()));
        return;
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Jf() {
        if (C8() == false) goto L6;
        String r0 = "1";
    L9:
        com.yy.hiyo.channel.cbase.module.party3d.a.a.s(e(), cf(), r0);
        if ((yf() instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L13;
        Party3dSettingPresenter r1 = (Party3dSettingPresenter) getPresenter(Party3dSettingPresenter.class);
        g r2 = yf();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        YYFrameLayout r3 = ((com.yy.hiyo.channel.plugins.party3d.topbar.b) r2).getBinding().m;
        Intrinsics.checkNotNullExpressionValue(r3, "mView as Party3dTopView).binding.settingIv");
        r1.Of(r3);
        return;
    L13:
        return;
    L6:
        if (getChannel().T2().W8() == false) goto L8;
        r0 = "2";
        goto L9
    L8:
        r0 = "3";
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void Lf() {
        super.Lf();
        com.yy.yylite.commonbase.hiido.a r0 = e.a("20028823").p("function_id", "invite_space_click");
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…d\", \"invite_space_click\")");
        e.b(r0);
    }

    public final void ah(final boolean r6) {
        if ((yf() instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L6;
        m.l("Party3dTopPresenter", "handleInviteTips", new Object[0]);
        Party3dData.refreshLevelInfo$default(getChannel().M2().a(), e(), false, 2, null);
        getChannel().M2().wc(new Party3dTopPresenter$showInviteGuideDialogTip$1(this, r6), 1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void gg(boolean r3) {
        super.gg(r3);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dAnchorActPresenter.class) == false) goto L6;
        ((Party3dAnchorActPresenter) getPresenter(Party3dAnchorActPresenter.class)).setVisible(r3);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_room_level", sourceClass = Party3dData.class)
    public final void handleLevelChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        m.l("Party3dTopPresenter", "handleLevelChange " + getChannel().M2().a().getLevelInfo(), new Object[0]);
        if ((yf() instanceof com.yy.hiyo.channel.plugins.party3d.topbar.b) == false) goto L6;
        g r4 = yf();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.party3d.topbar.Party3dTopView");
        ((com.yy.hiyo.channel.plugins.party3d.topbar.b) r4).L3(getChannel().M2().a().getLevelInfo());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        m.l("Party3dTopPresenter", "handleLoadCompleted", new Object[0]);
        Xg();
        Wg();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_itemList", sourceClass = VirtualSceneListData.class, thread = 1)
    public final void handleSettingRedDot(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Xg();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        Tg();
        Ug();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void ng(boolean r6) {
        super.ng(r6);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dAnchorActPresenter.class) == false) goto L5;
        ((Party3dAnchorActPresenter) getPresenter(Party3dAnchorActPresenter.class)).setVisible(r6);
    L5:
        if (r6 == true) goto L10;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dSettingPresenter.class) == false) goto L10;
        ((Party3dSettingPresenter) getPresenter(Party3dSettingPresenter.class)).Hf();
    L10:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(KTVRoomRankPresenter.class) == false) goto L13;
        ((KTVRoomRankPresenter) getPresenter(KTVRoomRankPresenter.class)).setVisible(r6);
    L13:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(ScoreboardPresenter.class) == false) goto L16;
        ((ScoreboardPresenter) getPresenter(ScoreboardPresenter.class)).setVisible(r6);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ch();
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).QN();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.virtual.BaseVirtualTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        Vg();
    }
}
