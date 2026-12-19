package com.yy.hiyo.channel.plugins.party3d.action;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.action.VirtualGameActionPresenter;
import com.yy.hiyo.channel.component.action.d;
import com.yy.hiyo.channel.component.guidehandler.GuideLevelData;
import com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ActionGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.guidehandler.c {

    @NotNull
    public static final a p = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;
    private boolean j;
    private boolean k;

    @Nullable
    private com.yy.hiyo.channel.component.guidehandler.b l;

    @NotNull
    private Function0<Unit> m;

    @NotNull
    private final j1 n;

    @NotNull
    private final d o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d {
        final /* synthetic */ ActionGuidePresenter a;

        b(ActionGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.action.d
        public void onHide() {
            this.a.pf();
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.party3d.action.b {
        final /* synthetic */ ActionGuidePresenter a;

        c(ActionGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.action.b
        public void a() {
            com.yy.hiyo.channel.component.guidehandler.b r0 = ActionGuidePresenter.kf(this.a);
            if (r0 == null) goto L6;
            r0.a(this.a.Ud());
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.action.b
        public void onClick() {
            ((Party3dBottomPresenter) this.a.getPresenter(Party3dBottomPresenter.class)).lj();
            ((VirtualGameActionPresenter) this.a.getPresenter(VirtualGameActionPresenter.class)).lf(this.a.rf());
        }
    }

    static {
        p = new a(null);
    }

    public ActionGuidePresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.m = ActionGuidePresenter$mF$1.INSTANCE;
        this.n = new com.yy.hiyo.channel.plugins.party3d.action.c(this);
        this.o = new b(this);
    }

    public static /* synthetic */ void jf(ActionGuidePresenter r0, List r1) {
        uf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.guidehandler.b kf(ActionGuidePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void lf(ActionGuidePresenter r0) {
        r0.sf();
    }

    public static final /* synthetic */ void mf(ActionGuidePresenter r0) {
        r0.yf();
    }

    private final void nf() {
        m.l("ActionGuidePresenter", "bindObserver", new Object[0]);
        this.h.d(getChannel().M2().a());
    }

    private final void sf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (getChannel().T2().W8() == false) goto L8;
        this.i = true;
        xf();
    L8:
        tf();
    }

    private final void tf() {
        m.l("ActionGuidePresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.n);
    }

    private static final void uf(ActionGuidePresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("ActionGuidePresenter", "seat update", new Object[0]);
        if (r3.getChannel().T2().W8() == true) goto L5;
        r3.i = false;
        return;
    L5:
        if (r3.i == false) goto L7;
    L9:
        r3.i = true;
        return;
    L7:
        if (r3.j == true) goto L9;
        r3.j = true;
        r3.xf();
        goto L9
    }

    private final void xf() {
        m.l("ActionGuidePresenter", "showGuide", new Object[0]);
        if (isDestroyed() == false) goto L8;
        com.yy.hiyo.channel.component.guidehandler.b r0 = this.l;
        if (r0 == null) goto L10;
        r0.a(Ud());
        return;
    L10:
        return;
    L8:
        getChannel().M2().wc(new ActionGuidePresenter$showGuide$1(this), 1);
    }

    private final void yf() {
        m.l("ActionGuidePresenter", "showGuide", new Object[0]);
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L6;
        m.l("ActionGuidePresenter", "showGuide return", new Object[0]);
        return;
    L6:
        new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).y(new com.yy.hiyo.channel.plugins.party3d.action.a(new c(this)));
    }

    private final void zf() {
        m.l("ActionGuidePresenter", "unBindObserver", new Object[0]);
        this.h.a();
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ee(@NotNull com.yy.hiyo.channel.component.guidehandler.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.l = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        nf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ke(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public GuideLevelData Ud() {
        return GuideLevelData.DANCE_ACTION;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public Function0<Unit> Y9() {
        return this.m;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        m.l("ActionGuidePresenter", "handleLoadCompleted", new Object[0]);
        s1 r0 = getChannel().M2();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.virtualGameService");
        s1.a.a(r0, new AnonymousClass1(this), 0, 2, null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        zf();
    }

    public final void pf() {
        m.l("ActionGuidePresenter", "finishGuide", new Object[0]);
        ((VirtualGameActionPresenter) getPresenter(VirtualGameActionPresenter.class)).qf(this.o);
        com.yy.hiyo.channel.component.guidehandler.b r0 = this.l;
        if (r0 == null) goto L6;
        r0.a(Ud());
        return;
    }

    public final boolean qf() {
        return this.k;
    }

    @NotNull
    public final d rf() {
        return this.o;
    }

    public final void vf(boolean r1) {
        this.j = r1;
    }

    public final void wf(boolean r1) {
        this.k = r1;
    }
}
