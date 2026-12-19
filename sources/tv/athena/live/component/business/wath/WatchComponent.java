package tv.athena.live.component.business.wath;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.base.arch.d;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class WatchComponent extends tv.athena.live.base.mvvmImpl.a<WatchComponentApi, tv.athena.live.base.arch.c<?>, WatchViewModel> {
    private WatchViewModel f;

    public WatchComponent() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
        ((WatchViewModel) this.d).D();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    @Nullable
    protected tv.athena.live.base.arch.c<?> h() {
        return null;
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ d i() {
        return k();
    }

    @NotNull
    protected WatchComponentApi j() {
        return new c(this);
    }

    @NotNull
    protected WatchViewModel k() {
        WatchViewModel r0 = new WatchViewModel();
        this.f = r0;
        r0.L(this);
        WatchViewModel r1 = this.f;
        if (r1 != null) goto L5;
        Intrinsics.r();
    L5:
        return r1;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        WatchViewModel r0 = this.f;
        if (r0 == null) goto L6;
        r0.E(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((WatchViewModel) this.d).s();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
        WatchViewModel r0 = this.f;
        if (r0 == null) goto L6;
        r0.F();
        return;
    }
}
