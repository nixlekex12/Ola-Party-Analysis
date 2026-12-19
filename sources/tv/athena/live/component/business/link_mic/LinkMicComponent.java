package tv.athena.live.component.business.link_mic;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.link_mic.ILinkMicApi;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LinkMicComponent extends tv.athena.live.base.mvvmImpl.a<ILinkMicApi, c, d> {
    private c f;
    private d g;
    private b h;

    public LinkMicComponent() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
        b r0 = this.h;
        if (r0 == null) goto L6;
        r0.a(this);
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
    protected ILinkMicApi j() {
        b r0 = new b();
        this.h = r0;
        return r0;
    }

    @NotNull
    protected c k() {
        c r0 = new c();
        this.f = r0;
        return r0;
    }

    @NotNull
    protected d l() {
        d r0 = new d(this);
        this.g = r0;
        return r0;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        d r0 = this.g;
        if (r0 == null) goto L6;
        r0.q(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        d r0 = this.g;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
