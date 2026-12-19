package com.duowan.hiyo.virtualscene.gamevirtual;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d0;
import com.duowan.hiyo.virtualscene.module.GameMessagePresent;
import com.duowan.hiyo.virtualscene.module.Prop3dPresenter;
import com.duowan.hiyo.virtualscene.module.SceneContainerPresent;
import com.duowan.hiyo.virtualscene.module.diy.DiyGamePresenter;
import com.duowan.hiyo.virtualscene.module.dressup.DressPresent;
import com.duowan.hiyo.virtualscene.module.furniture.FurnitureGamePresenter;
import com.duowan.hiyo.virtualscene.module.furniture.UnSupportFurniturePresenter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.mvp.base.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class GameVirtualScene extends com.duowan.hiyo.virtualscene.a implements GameMessagePresent.a {
    private volatile boolean h;

    @NotNull
    private final j i;

    @Nullable
    private VirtualSceneGamePlayer.a j;

    @NotNull
    private List<n> k;

    public static final class a implements VirtualSceneGamePlayer.a {
        final /* synthetic */ GameVirtualScene a;

        a(GameVirtualScene r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.VirtualSceneGamePlayer.a
        @Nullable
        public String a() {
            com.duowan.hiyo.virtualscene.base.bean.b r0 = this.a.p().e();
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.f();
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.VirtualSceneGamePlayer.a
        public boolean b() {
            com.duowan.hiyo.virtualscene.base.bean.b r0 = this.a.p().e();
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.l();
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.VirtualSceneGamePlayer.a
        public boolean c() {
            com.duowan.hiyo.virtualscene.base.bean.b r0 = this.a.p().e();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.i();
        }

        @Override // com.duowan.hiyo.virtualscene.gamevirtual.VirtualSceneGamePlayer.a
        @NotNull
        public IGameCallAppHandler[] d() {
            return ((GameMessagePresent) this.a.o().getPresenter(GameMessagePresent.class)).getSupportHandler();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ com.duowan.hiyo.virtualscene.base.a a;
        final /* synthetic */ com.duowan.hiyo.virtualscene.base.bean.b b;
        final /* synthetic */ GameVirtualScene c;

        b(com.duowan.hiyo.virtualscene.base.a r1, com.duowan.hiyo.virtualscene.base.bean.b r2, GameVirtualScene r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r8, @Nullable String r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            com.duowan.hiyo.virtualscene.base.a r1 = this.a;
            if (r1 == null) goto L9;
            String r3 = this.b.g();
            if (r9 != null) goto L7;
            r9 = "";
        L7:
            r1.a(r8, r3, r9, this.c.i(), this.b.h());
            return;
        }

        public void a(@Nullable Integer r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            com.duowan.hiyo.virtualscene.base.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(0, this.b.g(), "join success", this.c.i(), this.b.h());
            return;
        }
    }

    public GameVirtualScene(@NotNull String r2, @NotNull String r3, @NotNull com.duowan.hiyo.virtualscene.a.b r4) {
        Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.i = k.b(GameVirtualScene$mVirtualSceneGamePlayer$2.INSTANCE);
        this.k = new ArrayList();
        com.yy.base.event.kvo.a.c(q().m(), this);
    }

    private final VirtualSceneGamePlayer q() {
        return (VirtualSceneGamePlayer) this.i.getValue();
    }

    private final void r(com.duowan.hiyo.virtualscene.base.bean.b r3) {
        ((SceneContainerPresent) o().getPresenter(SceneContainerPresent.class)).cf(r3.j());
        ((GameMessagePresent) o().getPresenter(GameMessagePresent.class)).cf(this);
        o().getPresenter(Prop3dPresenter.class);
        o().getPresenter(FurnitureGamePresenter.class);
    }

    private final void s() {
        if (this.h == false) goto L5;
        return;
    L5:
        this.j = new a(this);
        q().r(this.j);
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).bc(null);
        this.h = true;
    }

    private final void t() {
        o().getPresenter(DiyGamePresenter.class);
        o().getPresenter(DressPresent.class);
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    public void a(int r3, @Nullable n r4) {
        m.l("GameVirtualScene", "leaveVirtualScene leaveReason = " + r3 + '}', new Object[0]);
        if (r4 != null) goto L5;
    L7:
        q().d();
        ((SceneContainerPresent) o().getPresenter(SceneContainerPresent.class)).cf(null);
        return;
    L5:
        if (this.k.contains(r4) == true) goto L7;
        this.k.add(r4);
        goto L7
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    public void c(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        Intrinsics.checkNotNullParameter(r6, "cid");
        m.l("GameVirtualScene", "虚拟场景预加载", new Object[0]);
        p().g(r5);
        p().f(r6);
        s();
        VirtualSceneGamePlayer r7 = q();
        FragmentActivity r0 = l().getEnv().getActivity();
        Intrinsics.checkNotNullExpressionValue(r0, "callback.getEnv().activity");
        r7.p(r4, r0, r5);
    }

    @Override // com.duowan.hiyo.virtualscene.module.GameMessagePresent.a
    public void d(@NotNull String r2, @NotNull AppNotifyGameDefine r3, @NotNull IAppCallGameCallback r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        Intrinsics.checkNotNullParameter(r4, "callback");
        q().c(r2, r3, r4);
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    @Nullable
    public p e() {
        return q().l();
    }

    @Override // com.duowan.hiyo.virtualscene.module.GameMessagePresent.a
    public void g(@NotNull String r2, @NotNull AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        u(r2, r3);
    }

    @Override // com.duowan.hiyo.virtualscene.a, com.duowan.hiyo.virtualscene.base.b
    public void h(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r10, @Nullable com.duowan.hiyo.virtualscene.base.a r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.PARAM);
        super.h(r10, r11);
        m.l("GameVirtualScene", "joinVirtualScene  param= " + r10, new Object[0]);
        if (r10.b() != null) goto L7;
        if (r11 == null) goto L17;
        com.duowan.hiyo.virtualscene.base.a.C0283a.a(r11, 2, r10.g(), "container is null", null, r10.h(), 8, null);
        return;
    L17:
        return;
    L7:
        q().u(r10.n());
        q().v(r10.o());
        q().w(r10.k());
        q().q(r10.e());
        q().t(r10.m());
        p().h(r10);
        if (q().m().getMLife() == 1) goto L10;
        s();
    L10:
        ViewGroup r4 = r10.b();
        if (r4 == null) goto L18;
        r(r10);
        VirtualSceneGamePlayer r2 = q();
        String r3 = r10.d();
        String r0 = r10.a();
        if (r0 != null) goto L15;
        r0 = "";
    L15:
        r2.x(r3, r4, r0, r10.g(), new b(r11, r10, this));
        return;
    }

    @Override // com.duowan.hiyo.virtualscene.base.b
    @NotNull
    public com.duowan.hiyo.virtualscene.c i() {
        return new d(o());
    }

    @Override // com.duowan.hiyo.virtualscene.a
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        if (p1.k("soloshow_unity", m()) == false) goto L7;
        return j0.e(o.a(FurnitureGamePresenter.class, UnSupportFurniturePresenter.class));
    L7:
        return super.k();
    }

    @KvoMethodAnnotation(name = "player_life", sourceClass = VirtualSceneGamePlayerData.class)
    public final void onGameLifeChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        m.l("GameVirtualScene", "onGameLifeChange " + r4.o(), new Object[0]);
        Integer r5 = (Integer) r4.o();
        if (r5 == null) goto L37;
        int r6 = r5.intValue();
        if (r6 != 0) goto L7;
        i r7 = o().G2();
        Lifecycle.Event r0 = Lifecycle.Event.ON_CREATE;
    L31:
        r7.E0(r0);
        return;
    L7:
        if (r6 != 6) goto L9;
        Iterator<T> r8 = n().iterator();
    L23:
        if (r8.hasNext() == false) goto L25;
        ((com.duowan.hiyo.virtualscene.d) r8.next()).b(q().m().getGameExitType(), getSessionId());
        goto L23
    L25:
        Iterator<T> r9 = this.k.iterator();
    L27:
        if (r9.hasNext() == false) goto L29;
        ((n) r9.next()).onLeave();
        goto L27
    L29:
        this.k.clear();
        com.yy.base.event.kvo.a.e(q().m(), this);
        r7 = o().G2();
        r0 = Lifecycle.Event.ON_DESTROY;
        goto L31
    L9:
        if (r6 != 3) goto L11;
        Iterator<T> r10 = n().iterator();
    L19:
        if (r10.hasNext() == false) goto L40;
        ((com.duowan.hiyo.virtualscene.d) r10.next()).c(getSessionId());
        goto L19
    L40:
        return;
    L11:
        if (r6 != 4) goto L38;
        t();
        Iterator<T> r11 = n().iterator();
    L15:
        if (r11.hasNext() == false) goto L39;
        ((com.duowan.hiyo.virtualscene.d) r11.next()).a(getSessionId());
        goto L15
    L39:
        return;
    L38:
        return;
    }

    public final void u(@NotNull String r2, @NotNull AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        q().o(r2, r3);
    }

    public final void v(@NotNull t r2) {
        Intrinsics.checkNotNullParameter(r2, "bridge");
        q().s(r2);
    }
}
