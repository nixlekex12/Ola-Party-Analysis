package com.yy.hiyo.plugintools;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.service.t;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.plugintools.bomb.BombPresenter;
import com.yy.hiyo.plugintools.budredhead.BudRedheadPresenter;
import com.yy.hiyo.plugintools.calculator.CalculatorPresenterProxy;
import com.yy.hiyo.plugintools.cloudgame.CloudGameToolPresenter;
import com.yy.hiyo.plugintools.common.data.SeatIndexHolderData;
import com.yy.hiyo.plugintools.pk.PkTypeSelectPresenter;
import com.yy.hiyo.plugintools.throwthunder.ThrowThunderPresenter;
import com.yy.hiyo.plugintools.turntable.TurnTablePresenterProxy;
import com.yy.hiyo.plugintools.voter.VotePanelPresenter;
import com.yy.hiyo.plugintools.voter.VoterPresenter;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PlayToolsManager extends IPlayToolsManager<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.plugintools.common.callback.a {

    @NotNull
    public static final a l = null;

    @NotNull
    private final Map<Integer, Class<? extends AbsPlayToolsPresenter>> h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final SeatIndexHolderData k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements x {
        final /* synthetic */ PlayToolsManager a;
        final /* synthetic */ e b;
        final /* synthetic */ e c;

        public static final class a implements com.yy.appbase.callback.b<String> {
            final /* synthetic */ PlayToolsManager a;
            final /* synthetic */ e b;
            final /* synthetic */ e c;

            a(PlayToolsManager r1, e r2, e r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable String r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                PlayToolsManager.nf(this.a).fm(this.b.l());
                this.a.kf(this.c);
            }
        }

        b(PlayToolsManager r1, e r2, e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            Class r0 = PlayToolsManager.pf(this.a, this.b.l());
            if (r0 != null) goto L5;
            return;
        L5:
            ((AbsPlayToolsPresenter) this.a.getPresenter(r0)).jf(new a(this.a, this.b, this.c));
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("PlayToolsManager", "showConfirmDialog cancel", new Object[0]);
        }
    }

    public static final class c implements x {
        final /* synthetic */ PlayToolsManager a;
        final /* synthetic */ e b;

        c(PlayToolsManager r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            m.l("PlayToolsManager", "showCloseDialog confirm", new Object[0]);
            Class r0 = PlayToolsManager.pf(this.a, this.b.l());
            if (r0 != null) goto L5;
            return;
        L5:
            BasePresenter r1 = this.a.getPresenter(r0);
            Intrinsics.checkNotNullExpressionValue(r1, "getPresenter(presenter)");
            AbsPlayToolsPresenter.kf((AbsPlayToolsPresenter) r1, null, 1, null);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("PlayToolsManager", "showCloseDialog cancel", new Object[0]);
        }
    }

    static {
        l = new a(null);
    }

    public PlayToolsManager() {
        LinkedHashMap r0 = new LinkedHashMap();
        this.h = r0;
        this.i = k.b(PlayToolsManager$service$2.INSTANCE);
        this.j = k.b(new PlayToolsManager$dialogManager$2(this));
        this.k = new SeatIndexHolderData();
        r0.put(Integer.valueOf(RoomPluginType.RPT_TRUTHORDARE.getValue()), BudRedheadPresenter.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_COUNTER.getValue()), CalculatorPresenterProxy.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_ROOMPK.getValue()), PkTypeSelectPresenter.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_THROWTHUNDER.getValue()), ThrowThunderPresenter.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_PARTYWHEEL.getValue()), TurnTablePresenterProxy.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_VOTER.getValue()), VoterPresenter.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_KAIKOUZHONG.getValue()), BombPresenter.class);
        r0.put(Integer.valueOf(RoomPluginType.RPT_CLOUDGAMING.getValue()), CloudGameToolPresenter.class);
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.base.a nf(PlayToolsManager r0) {
        return r0.tf();
    }

    public static final /* synthetic */ Class pf(PlayToolsManager r0, int r1) {
        return r0.uf(r1);
    }

    private final void qf(e r3) {
        e r0 = vf(r3);
        if (r0 == null) goto L7;
        yf(r3, r0);
        return;
    L7:
        if (tf().Ph(r3.l()) == false) goto L9;
        zf(r3);
        return;
    L9:
        Class<? extends AbsPlayToolsPresenter> r1 = uf(r3.l());
        if (r1 == null) goto L14;
        ((AbsPlayToolsPresenter) getPresenter(r1)).lf(r3);
        return;
    }

    private final h rf() {
        return (h) this.j.getValue();
    }

    private final com.yy.hiyo.plugintools.base.a tf() {
        return (com.yy.hiyo.plugintools.base.a) this.i.getValue();
    }

    private final Class<? extends AbsPlayToolsPresenter> uf(int r4) {
        Class<? extends AbsPlayToolsPresenter> r0 = this.h.get(Integer.valueOf(r4));
        if (r0 != null) goto L5;
        m.l("PlayToolsManager", "getToolsPresenter please register presenter id: " + r4, new Object[0]);
    L5:
        return r0;
    }

    private final e vf(e r7) {
        Object r0 = r7.b().get("key_plugin_tools_item");
        if ((r0 instanceof List) == false) goto L5;
        List r1 = (List) r0;
    L6:
        if (r1 == null) goto L18;
        Iterator r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();
        if ((r3 instanceof Integer) == false) goto L9;
        if (Intrinsics.c(r3, Integer.valueOf(r7.l())) == true) goto L9;
        Number r4 = (Number) r3;
        if (tf().Ph(r4.intValue()) == false) goto L9;
        e r5 = ((t) ServiceManagerProxy.getService(t.class)).ep(ToolsID.PluginTools.getId(), r4.intValue());
        m.l("PlayToolsManager", "isIntercept select id = " + r7.l() + ", playing id  = " + r3, new Object[0]);
        return r5;
    L18:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    private final void yf(e r5, e r6) {
        e0 r0 = new e0();
        String r1 = x0.l(R.string.tips_change_content, new Object[]{r6.o()});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…ntent, curToolsData.text)");
        r0.q(r1);
        String r2 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_ok)");
        r0.s(r2);
        String r3 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dialog_btn_no)");
        r0.o(r3);
        r0.n(new b(this, r6, r5));
        rf().x(r0);
    }

    private final void zf(e r6) {
        if (r6.l() != RoomPluginType.RPT_COUNTER.getValue()) goto L9;
        Class<? extends AbsPlayToolsPresenter> r7 = uf(r6.l());
        if (r7 != null) goto L7;
        return;
    L7:
        BasePresenter r8 = getPresenter(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "getPresenter(presenter)");
        AbsPlayToolsPresenter.kf((AbsPlayToolsPresenter) r8, null, 1, null);
        return;
    L9:
        e0 r0 = new e0();
        String r1 = x0.l(R.string.tips_play_close, new Object[]{r6.o()});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…ose, bottomItemBean.text)");
        r0.q(r1);
        String r2 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_ok)");
        r0.s(r2);
        String r3 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dialog_btn_no)");
        r0.o(r3);
        r0.n(new c(this, r6));
        rf().x(r0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        wf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.plugintools.common.callback.a
    public void R5(@NotNull com.yy.hiyo.channel.cbase.plugintools.b r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        kotlin.jvm.internal.e0.a(this.k.getList()).remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager
    public void jf() {
        e r0 = ((t) ServiceManagerProxy.getService(t.class)).ep(ToolsID.PluginTools.getId(), RoomPluginType.RPT_COUNTER.getValue());
        if (r0 != null) goto L6;
        m.l("PlayToolsManager", "handleClickCalculator return data is null, not allow open calculator", new Object[0]);
        return;
    L6:
        kf(r0);
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager
    public void kf(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Object r0 = r3.b().get("key_play_tools_url");
        if ((r0 instanceof String) == false) goto L5;
        String r1 = (String) r0;
    L7:
        if (uf(r3.l()) == null) goto L9;
        qf(r3);
        return;
    L9:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r1);
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void la(com.yy.hiyo.channel.cbase.c r1) {
        xf((com.yy.hiyo.channel.plugins.voiceroom.b) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager
    @NotNull
    public com.yy.hiyo.channel.cbase.plugintools.b lf(@Nullable YYPlaceHolderView r2) {
        com.yy.hiyo.plugintools.common.ui.a r0 = new com.yy.hiyo.plugintools.common.ui.a(this);
        r0.a(r2);
        this.k.getList().add(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager
    public void mf() {
        ((VotePanelPresenter) getPresenter(VotePanelPresenter.class)).Af();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.k.clean();
    }

    @NotNull
    public final SeatIndexHolderData sf() {
        return this.k;
    }

    public void wf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
    }

    public void xf(@Nullable com.yy.hiyo.channel.plugins.voiceroom.b r1) {
        super.la(r1);
        getPresenter(SeatPresenter.class);
    }
}
