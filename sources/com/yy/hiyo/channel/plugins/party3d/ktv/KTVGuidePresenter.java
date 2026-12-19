package com.yy.hiyo.channel.plugins.party3d.ktv;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.guidehandler.GuideLevelData;
import com.yy.hiyo.channel.plugins.party3d.Party3dGuidePresenter;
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
public final class KTVGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.guidehandler.c {

    @NotNull
    public static final a p = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;
    private boolean j;
    private boolean k;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c l;

    @Nullable
    private com.yy.hiyo.channel.component.guidehandler.b m;

    @NotNull
    private Function0<Unit> n;

    @NotNull
    private final j1 o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ KTVGuidePresenter a;

        b(KTVGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            if (KTVGuidePresenter.qf(this.a) == false) goto L9;
            com.yy.hiyo.channel.guide.callback.c r3 = KTVGuidePresenter.nf(this.a);
            if (r3 == null) goto L7;
            r3.b();
        L7:
            KTVGuidePresenter.rf(this.a, null);
            return;
        L9:
            if (this.a.getChannel().T2().W8() == false) goto L13;
            KTVGuidePresenter.lf(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((KTV3dPresenter) this.a.getPresenter(KTV3dPresenter.class)).mf();
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.f();
        }
    }

    static {
        p = new a(null);
    }

    public KTVGuidePresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.n = KTVGuidePresenter$mF$1.INSTANCE;
        this.o = new d(this);
    }

    private static final void Af(KTVGuidePresenter r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("KTVGuidePresenter", "seat update", new Object[0]);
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
        r3.sf();
        goto L9
    }

    private final void Bf() {
        m.l("KTVGuidePresenter", "unBindObserver", new Object[0]);
        this.h.a();
    }

    public static /* synthetic */ void jf(KTVGuidePresenter r0, List r1) {
        Af(r0, r1);
    }

    public static /* synthetic */ void kf(KTVGuidePresenter r0) {
        wf(r0);
    }

    public static final /* synthetic */ void lf(KTVGuidePresenter r0) {
        r0.sf();
    }

    public static final /* synthetic */ void mf(KTVGuidePresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c nf(KTVGuidePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void pf(KTVGuidePresenter r0) {
        r0.xf();
    }

    public static final /* synthetic */ boolean qf(KTVGuidePresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ void rf(KTVGuidePresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.l = r1;
    }

    private final void sf() {
        m.l("KTVGuidePresenter", "showGuide", new Object[0]);
        if (isDestroyed() == false) goto L8;
        com.yy.hiyo.channel.component.guidehandler.b r0 = this.m;
        if (r0 == null) goto L10;
        r0.a(Ud());
        return;
    L10:
        return;
    L8:
        getChannel().M2().wc(new KTVGuidePresenter$addShowGuideTask$1(this), 1);
    }

    private final void tf() {
        m.l("KTVGuidePresenter", "bindObserver", new Object[0]);
        this.h.d(getChannel().M2().a());
    }

    private final void uf() {
        if (isDestroyed() == false) goto L9;
        com.yy.hiyo.channel.component.guidehandler.b r0 = this.m;
        if (r0 == null) goto L33;
        r0.a(Ud());
        return;
    L33:
        return;
    L9:
        if (yf() == false) goto L15;
        com.yy.hiyo.channel.component.guidehandler.b r1 = this.m;
        if (r1 == null) goto L34;
        r1.a(Ud());
        return;
    L34:
        return;
    L15:
        if (((Party3dGuidePresenter) getPresenter(Party3dGuidePresenter.class)).If() == false) goto L23;
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == true) goto L23;
        com.yy.hiyo.channel.component.guidehandler.b r2 = this.m;
        if (r2 == null) goto L35;
        r2.b(Ud());
        return;
    L35:
        return;
    L23:
        if (getChannel().T2().W8() == true) goto L31;
        com.yy.hiyo.channel.component.guidehandler.b r3 = this.m;
        if (r3 == null) goto L28;
        r3.a(Ud());
    L28:
        if (this.k == true) goto L36;
        this.k = true;
        this.j = false;
        return;
    L36:
        return;
    L31:
        ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).nf(new KTVGuidePresenter$checkShowGuide$1(this));
    }

    private static final void wf(KTVGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.guidehandler.b r0 = r1.m;
        if (r0 == null) goto L6;
        r0.a(r1.Ud());
        return;
    }

    private final void xf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (getChannel().T2().W8() == false) goto L8;
        this.i = true;
        sf();
    L8:
        zf();
    }

    private final boolean yf() {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).z1() == false) goto L12;
        com.yy.hiyo.channel.guide.callback.c r0 = this.l;
        if (r0 != null) goto L7;
    L9:
        return false;
    L7:
        if (r0.a() != true) goto L9;
        return true;
    L12:
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L26;
        if (d1.g("key_ktv_song_panel" + com.yy.appbase.account.b.n(), false) == true) goto L28;
        com.yy.hiyo.channel.guide.callback.c r1 = this.l;
        if (r1 != null) goto L18;
    L20:
        boolean r2 = false;
    L21:
        if (r2 == true) goto L29;
        return false;
    L29:
        return true;
    L18:
        if (r1.a() != true) goto L20;
        r2 = true;
        goto L21
    L28:
        return true;
    L26:
        return d1.g("key_ktv_song_panel" + com.yy.appbase.account.b.n(), false);
    }

    private final void zf() {
        m.l("KTVGuidePresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.o);
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ee(@NotNull com.yy.hiyo.channel.component.guidehandler.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.m = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        this.l = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new b(this));
        tf();
        return;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ke(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public GuideLevelData Ud() {
        return GuideLevelData.KTV_GUIDE;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public Function0<Unit> Y9() {
        return this.n;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        m.l("KTVGuidePresenter", "handleLoadCompleted", new Object[0]);
        s1 r0 = getChannel().M2();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.virtualGameService");
        s1.a.a(r0, new AnonymousClass1(this), 0, 2, null);
        xf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Bf();
    }

    public final void vf() {
        m.l("KTVGuidePresenter", "finishGuide", new Object[0]);
        u.X(new e(this), 500);
    }
}
