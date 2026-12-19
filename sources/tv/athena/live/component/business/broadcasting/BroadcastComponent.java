package tv.athena.live.component.business.broadcasting;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.base.manager.g;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class BroadcastComponent extends tv.athena.live.base.mvvmImpl.a<IBroadcastComponentApi, BroadcastView, d> {
    private final String f;
    private BroadcastView g;
    private d h;
    private IBroadcastComponentApi i;

    public BroadcastComponent() {
        this.f = "BroadcastComponent";
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
        IBroadcastComponentApi r0 = this.i;
        if ((r0 instanceof BroadcastComponentApiImpl) == true) goto L5;
        r0 = null;
    L5:
        BroadcastComponentApiImpl r1 = (BroadcastComponentApiImpl) r0;
        if (r1 == null) goto L9;
        r1.b(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ tv.athena.live.base.arch.c h() {
        return k();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ tv.athena.live.base.arch.d i() {
        return l();
    }

    @NotNull
    protected IBroadcastComponentApi j() {
        g r0 = d();
        Intrinsics.d(r0, "componentManager");
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = r0.a().e();
        if (r1 != null) goto L5;
        Intrinsics.r();
    L5:
        BroadcastComponentApiImpl r2 = new BroadcastComponentApiImpl(r1);
        this.i = r2;
        return r2;
    }

    @NotNull
    protected BroadcastView k() {
        BroadcastView r0 = new BroadcastView();
        r0.h(this);
        this.g = r0;
        return r0;
    }

    @NotNull
    protected d l() {
        d r0 = new d();
        r0.e(this);
        this.h = r0;
        return r0;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        tv.athena.live.utils.a.f(this.f, "onCreate");
        d r0 = this.h;
        if (r0 == null) goto L5;
        r0.b(this);
    L5:
        IBroadcastComponentApi r1 = this.i;
        if ((r1 instanceof BroadcastComponentApiImpl) == true) goto L8;
        r1 = null;
    L8:
        BroadcastComponentApiImpl r2 = (BroadcastComponentApiImpl) r1;
        if (r2 == null) goto L12;
        r2.v(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        tv.athena.live.utils.a.f(this.f, "onDestroy");
        d r0 = this.h;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        BroadcastView r1 = this.g;
        if (r1 == null) goto L8;
        r1.f();
    L8:
        IBroadcastComponentApi r2 = this.i;
        if (r2 == null) goto L12;
        r2.onDestroy();
        return;
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
        IBroadcastComponentApi r0 = this.i;
        if (r0 == null) goto L5;
        r0.onLeave();
    L5:
        d r1 = this.h;
        if (r1 == null) goto L9;
        r1.d();
        return;
    }
}
