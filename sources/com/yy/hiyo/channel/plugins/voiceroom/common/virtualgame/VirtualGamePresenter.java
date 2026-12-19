package com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame;

import android.view.View;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.VirtualRoomViewBean;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.virtual.BaseVirtualBottomPresenter;
import com.yy.hiyo.channel.component.bottombar.virtual.VirtualInputEntrancePresenter;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.channel.component.music.virtualgamemusic.GameMusicPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topbar.virtual.VirtualTopBackPresenter;
import com.yy.hiyo.channel.service.party3d.Party3dPopupManager;
import com.yy.hiyo.game.base.ComboVisibleBean;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class VirtualGamePresenter extends IVirtualGamePresenter {

    @NotNull
    public static final a p = null;

    @Nullable
    private VirtualViewContainer l;

    @Nullable
    private YYConstraintLayout m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.event.b o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.b {
        final /* synthetic */ VirtualGamePresenter a;

        b(VirtualGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void g() {
            VirtualGamePresenter.Af(this.a, true);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void q() {
            VirtualGamePresenter.Af(this.a, false);
        }
    }

    static {
        p = new a(null);
    }

    public VirtualGamePresenter() {
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.o = new b(this);
    }

    public static final /* synthetic */ void Af(VirtualGamePresenter r0, boolean r1) {
        r0.Gf(r1);
    }

    private final void Cf() {
        m.l("VirtualGamePresenter", "bindObserver", new Object[0]);
        this.n.d(getChannel().M2().a());
        if (s8.b.b() == true) goto L6;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).jf(this.o);
        return;
    }

    private final void Gf(boolean r4) {
        m.l("VirtualGamePresenter", "notifyGameComboVisible show:" + r4, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.NotifyComboVisible, new ComboVisibleBean(r4));
    }

    private final void Jf(boolean r2) {
        VirtualViewContainer r0 = this.l;
        if (r0 == null) goto L7;
        r0.setInterceptTouch(!r2);
        return;
    }

    private final void Of() {
        m.l("VirtualGamePresenter", "unBindObserver", new Object[0]);
        this.n.a();
    }

    public final void Bf() {
        if (s8.b.b() == false) goto L6;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).jf(this.o);
        return;
    }

    public abstract void Df(@Nullable c r1);

    public abstract void Ef(@Nullable c r1);

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@Nullable c r5, boolean r6) {
        super.Fc(r5, r6);
        m.l("VirtualGamePresenter", "onPageAttach", new Object[0]);
        if (r6 == false) goto L5;
    L7:
        getChannel().M2().a().setLoadGameCompleted(false);
        if (this.l != null) goto L10;
        Ef(r5);
        Df(r5);
    L10:
        Jf(false);
        Lf(true);
        if (r5 == null) goto L13;
        AbsChannelWindow r7 = r5.r();
    L14:
        if (r7 == null) goto L17;
        r7.setSoftInputMode(48);
    L17:
        Cf();
        return;
    L13:
        r7 = null;
        goto L14
    L5:
        if (Intrinsics.c(getChannel().v().extra.get("openDress"), Boolean.TRUE) == false) goto L7;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "decoration_page_expose"));
        goto L7
    }

    public abstract void Ff();

    public final void Hf() {
        ((TopPresenter) getPresenter(TopPresenter.class)).ng(true);
        ((BottomPresenter) getPresenter(BottomPresenter.class)).fi(true);
        YYConstraintLayout r0 = this.m;
        if (r0 == null) goto L7;
        r0.setVisibility(0);
        return;
    }

    public void If(boolean r1) {
    }

    protected final void Kf(@Nullable YYConstraintLayout r1) {
        this.m = r1;
    }

    public final void Lf(boolean r2) {
        ((VirtualTopBackPresenter) getPresenter(VirtualTopBackPresenter.class)).kf(r2);
    }

    public final void Mf(boolean r2) {
        ((VirtualInputEntrancePresenter) getPresenter(VirtualInputEntrancePresenter.class)).kf(r2);
    }

    protected final void Nf(@Nullable VirtualViewContainer r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L8;
        Jf(true);
        Mf(false);
        Lf(false);
        vf(true);
        m.l("VirtualGamePresenter", "handleLoadCompleted", new Object[0]);
        if (isDestroyed() == true) goto L9;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Af();
        ((BaseVirtualBottomPresenter) getPresenter(BaseVirtualBottomPresenter.class)).pj();
        Ff();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r4) {
        super.la(r4);
        m.l("VirtualGamePresenter", "onPageDetach", new Object[0]);
        Of();
        getChannel().M2().a().setLoadGameCompleted(false);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.l = null;
        this.m = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void uf(boolean r7) {
        VirtualViewContainer r0 = this.l;
        if (r0 == null) goto L14;
        int r1 = r0.getChildCount();
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L20;
        View r4 = r0.getChildAt(r3);
        if ((r4 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.a) == false) goto L13;
        if (r7 == false) goto L11;
        r4.setVisibility(0);
        goto L13
    L11:
        if (((com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.a) r4).z0() == false) goto L13;
        r4.setVisibility(4);
    L13:
        r3 = r3 + 1;
        goto L5
    L20:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void vf(boolean r3) {
        VirtualViewContainer r0 = this.l;
        if (r0 == null) goto L9;
        if (r3 == false) goto L7;
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        goto L9
    L7:
        r1 = 8;
    L9:
        if (r3 == true) goto L12;
        Mf(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void wf(@NotNull List<VirtualRoomViewBean> r7) {
        Intrinsics.checkNotNullParameter(r7, "list");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L60;
        VirtualRoomViewBean r2 = (VirtualRoomViewBean) r8.next();
        String r3 = r2.getId();
        int r5 = 0;
        switch(r3.hashCode()) {
            case -1855408664: goto L55;
            case -1422950858: goto L51;
            case -1396342996: goto L47;
            case -1297085990: goto L43;
            case -868071810: goto L39;
            case -255682665: goto L35;
            case 106541: goto L28;
            case 518597685: goto L17;
            case 1864676304: goto L13;
            case 2047724474: goto L9;
            default: goto L4;
        };
    L9:
        if (r3.equals("cameraShare") == false) goto L4;
        ((BaseVirtualBottomPresenter) getPresenter(BaseVirtualBottomPresenter.class)).sj(r2.getVisible());
        goto L4
    L13:
        if (r3.equals("sceneUpGrade") == false) goto L4;
        getChannel().M2().A3(r2.getVisible());
        goto L4
    L17:
        if (r3.equals("publicScreen") == false) goto L4;
        YYConstraintLayout r4 = this.m;
        if (r4 == null) goto L4;
        if (r2.getVisible() == true) goto L26;
        r5 = 4;
    L26:
        r4.setVisibility(r5);
        goto L4
    L28:
        if (r3.equals("ktv") == false) goto L4;
        if (getChannel().R2().yf().isKtv3D() == true) goto L32;
        m.w("VirtualGamePresenter", "setVirtualViewVisible:" + r2.getVisible() + " not ktv scene", new Object[0]);
        goto L4
    L32:
        ((IKTV3dGamePresenter) getPresenter(IKTV3dGamePresenter.class)).setVisible(r2.getVisible());
        goto L4
    L35:
        if (r3.equals("rightBannerActivity") == false) goto L4;
        ((RightBannerActivityPresenter) getPresenter(RightBannerActivityPresenter.class)).lf(Boolean.valueOf(r2.getVisible()));
        goto L4
    L39:
        if (r3.equals("topBar") == false) goto L4;
        ((TopPresenter) getPresenter(TopPresenter.class)).ng(r2.getVisible());
        goto L4
    L43:
        if (r3.equals("anchorTask") == false) goto L4;
        ((TopPresenter) getPresenter(TopPresenter.class)).gg(r2.getVisible());
        goto L4
    L47:
        if (r3.equals("banner") == false) goto L4;
        If(r2.getVisible());
        goto L4
    L51:
        if (r3.equals("action") == false) goto L4;
        ((BaseVirtualBottomPresenter) getPresenter(BaseVirtualBottomPresenter.class)).rj(r2.getVisible());
        goto L4
    L55:
        if (r3.equals("bottomBar") == false) goto L4;
        ((BottomPresenter) getPresenter(BottomPresenter.class)).fi(r2.getVisible());
        if (r2.getVisible() == false) goto L4;
        getChannel().d().j(Party3dPopupManager.h.b());
        goto L4
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void xf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        ((GameMusicPresenter) getPresenter(GameMusicPresenter.class)).qf(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.IVirtualGamePresenter
    public void yf() {
        ((GameMusicPresenter) getPresenter(GameMusicPresenter.class)).rf();
    }
}
