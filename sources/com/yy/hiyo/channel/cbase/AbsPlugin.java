package com.yy.hiyo.channel.cbase;

import android.content.Context;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.l;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class AbsPlugin<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> implements i, com.yy.hiyo.mvp.base.callback.a {

    @NotNull
    private final e0 a;

    @NotNull
    private final EnterParam b;

    @NotNull
    private final ChannelPluginData c;

    @NotNull
    private final m d;
    private CONTEXT f;
    private PAGE g;
    private AbsChannelWindow h;
    private boolean i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final t<Boolean> k;
    public com.yy.hiyo.channel.cbase.context.pagelifecycle.e l;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ AbsPlugin<PAGE, CONTEXT> a;

        a(AbsPlugin<PAGE, CONTEXT> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void l() {
            AbsPlugin.d(this.a, false);
            com.yy.hiyo.channel.cbase.context.c r0 = this.a.r();
            c r1 = AbsPlugin.a(this.a);
            if (r1 != null) goto L5;
            Intrinsics.x("page");
            r1 = null;
        L5:
            r0.tF(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onDetach() {
            AbsPlugin.d(this.a, true);
            com.yy.hiyo.channel.cbase.context.c r0 = this.a.r();
            c r1 = AbsPlugin.a(this.a);
            if (r1 != null) goto L5;
            Intrinsics.x("page");
            r1 = null;
        L5:
            r0.hA(r1);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onHidden() {
            ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Ou("voice_room");
            this.a.r().E0(Lifecycle.Event.ON_STOP);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            ((IGameService) ServiceManagerProxy.getService(IGameService.class)).on("voice_room");
            this.a.r().E0(Lifecycle.Event.ON_RESUME);
        }
    }

    public AbsPlugin(@NotNull e0 r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.i = true;
        this.j = kotlin.k.b(AbsPlugin$pluginLifecycle$2.INSTANCE);
        t<Boolean> r6 = new t();
        r6.q(Boolean.FALSE);
        this.k = r6;
    }

    public static final /* synthetic */ c a(AbsPlugin r0) {
        return r0.g;
    }

    public static final /* synthetic */ void d(AbsPlugin r0, boolean r1) {
        r0.i = r1;
    }

    private final void f() {
        t().G4(new a(this));
    }

    private final SceneAudioConfig o() {
        l r0 = (l) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if (r0 == null) goto L7;
        SceneAudioConfig r1 = r0.b(this.c.getMode());
        if (r1 == null) goto L7;
        return r1;
    L7:
        return u();
    }

    private final CopyOnWriteArrayList<com.yy.hiyo.channel.cbase.module.e> v() {
        return (CopyOnWriteArrayList) this.j.getValue();
    }

    @Nullable
    public final Object A(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (Intrinsics.c(this.k.f(), Boolean.TRUE) == false) goto L6;
        return null;
    L6:
        return z(r3);
    }

    public void C(@Nullable k r1) {
        if (r1 == null) goto L5;
        r1.onFinished();
        return;
    }

    protected void D(@NotNull PAGE r3, @NotNull CONTEXT r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Iterator<T> r0 = v().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.channel.cbase.module.e) r0.next()).b(this, r3, r4);
        goto L4
    }

    @NotNull
    public final t<Boolean> E() {
        return this.k;
    }

    public final boolean G() {
        return this.i;
    }

    public boolean I() {
        return false;
    }

    public boolean J() {
        return false;
    }

    public abstract boolean K();

    public void M(@Nullable Function1<? super Boolean, Unit> r2) {
        if (r2 == null) goto L5;
        r2.invoke(Boolean.TRUE);
        return;
    }

    public final void N() {
        SwordHelper.updateVisibleWindow("channel/" + this.c.getId());
        X(new com.yy.hiyo.channel.cbase.context.pagelifecycle.e(this.a.e()));
        this.f = (CONTEXT) i(this.c);
        r().ky(t());
        r().of(k());
        f();
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.c.getId());
        if (GameInfo.isSupportRoomGame(r0) == false) goto L7;
        com.yy.hiyo.game.kvomodule.b r1 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r1 == null) goto L7;
        r1.T(r0);
    L7:
        Iterator<T> r2 = v().iterator();
    L9:
        if (r2.hasNext() == false) goto L11;
        ((com.yy.hiyo.channel.cbase.module.e) r2.next()).c(this);
        goto L9
    L11:
        t0 r3 = this.a.D3();
        if (r3 == null) goto L14;
        r3.xd(o(), n());
    L14:
        P();
    }

    @NotNull
    public final ChannelPluginData Nd() {
        return this.c;
    }

    public void P() {
    }

    public void Q() {
        PAGE r0 = this.g;
        if (r0 == null) goto L8;
        if (r0 != null) goto L6;
        Intrinsics.x("page");
        r0 = null;
    L6:
        r0.A();
        return;
    }

    public final void R() {
        t().T7();
    }

    public void T(@Nullable Function1<? super Boolean, Unit> r3) {
        if (r3 == null) goto L5;
        r3.invoke(Boolean.TRUE);
    L5:
        if (this.a.T2().Fa(com.yy.appbase.account.b.n()) == true) goto L7;
        return;
    L7:
        if (d1.g("voice_room_first_minimized", false) == true) goto L11;
        d1.u("voice_room_first_minimized", true);
        ToastUtils.k(r().getContext(), R.string.short_tips_room_minimize, 0);
        return;
    }

    @NotNull
    public final PAGE U() {
        PAGE r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("page");
        return null;
    L6:
        return r0;
    }

    public final void X(@NotNull com.yy.hiyo.channel.cbase.context.pagelifecycle.e r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void Y(@NotNull AbsChannelWindow r5) {
        Intrinsics.checkNotNullParameter(r5, "window");
        this.h = r5;
        PAGE r0 = (PAGE) h(r5);
        this.g = r0;
        AbsChannelDrawerWindow r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("page");
        r0 = null;
    L5:
        r0.F(t());
        PAGE r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("page");
        r1 = null;
    L8:
        r5.setMainPage(r1);
        PAGE r3 = this.g;
        if (r3 != null) goto L11;
        Intrinsics.x("page");
        r3 = null;
    L11:
        D(r3, r());
        l r4 = (l) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if (r4 == null) goto L21;
        float r6 = r4.d(this.c.getMode());
        if (r6 >= 0.0f) goto L16;
        return;
    L16:
        if ((r5 instanceof AbsChannelDrawerWindow) == false) goto L18;
        r2 = (AbsChannelDrawerWindow) r5;
    L18:
        if (r2 == null) goto L23;
        r2.Jc(r6);
        return;
    L23:
        return;
    }

    public final void Z(int r2, @NotNull AbsChannelWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        if ((r3 instanceof AbsChannelDrawerWindow) == false) goto L5;
        AbsChannelDrawerWindow r4 = (AbsChannelDrawerWindow) r3;
    L6:
        if (r4 == null) goto L9;
        r4.setDrawerLockMode(r2);
        return;
    L9:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.i
    @NotNull
    public String e() {
        String r0 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        return r0;
    }

    public final void g(@NotNull com.yy.hiyo.channel.cbase.module.e r2) {
        Intrinsics.checkNotNullParameter(r2, "lifecycle");
        if (v().contains(r2) == true) goto L8;
        v().add(r2);
        if (this.f == null) goto L9;
        r().Mr(r2.i(this));
        return;
    L9:
        return;
    }

    @NotNull
    public final e0 getChannel() {
        return this.a;
    }

    @NotNull
    public final Context getContext() {
        FragmentActivity r0 = r().getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
        return r0;
    }

    @NotNull
    protected abstract PAGE h(@NotNull AbsChannelWindow r1);

    @NotNull
    protected abstract CONTEXT i(@NotNull ChannelPluginData r1);

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.k;
    }

    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r1 = v().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.putAll(((com.yy.hiyo.channel.cbase.module.e) r1.next()).i(this));
        goto L4
    L6:
        return r0;
    }

    public void l() {
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Ou("voice_room");
        PAGE r0 = this.g;
        GameInfo r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("page");
        r0 = null;
    L5:
        r0.j();
        AbsChannelWindow r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("window");
        r2 = null;
    L8:
        r2.uc();
        r().onDestroy();
        this.k.q(Boolean.TRUE);
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L12;
        r1 = r3.getGameInfoByGid(this.c.getId());
    L12:
        if (GameInfo.isSupportRoomGame(r1) == false) goto L16;
        com.yy.hiyo.game.kvomodule.b r4 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r4 == null) goto L16;
        r4.G(r1);
    L16:
        Iterator<T> r5 = v().iterator();
    L18:
        if (r5.hasNext() == false) goto L20;
        ((com.yy.hiyo.channel.cbase.module.e) r5.next()).e(this);
        goto L18
    L20:
        v().clear();
    }

    public void m(@Nullable Function0<Unit> r1) {
        l();
        if (r1 == null) goto L6;
        r1.invoke();
        return;
    }

    public boolean n() {
        return l.b.h();
    }

    @NotNull
    public final EnterParam p() {
        return this.b;
    }

    @NotNull
    public final CONTEXT r() {
        CONTEXT r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mvpContext");
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.pagelifecycle.e t() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("pageLifeDispatcher");
        return null;
    }

    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.f();
    }

    public final void w(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (Intrinsics.c(this.k.f(), Boolean.TRUE) == false) goto L5;
        return;
    L5:
        y(r3);
    }

    public void y(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
    }

    @Nullable
    public Object z(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }
}
