package tv.athena.live.component.business.videoarea;

import tv.athena.live.api.videoarea.VideoAreaComponentApi;

/* JADX INFO: loaded from: classes12.dex */
public class VideoAreaComponent extends tv.athena.live.base.mvvmImpl.a<VideoAreaComponentApi, b, c> {
    private c f;

    public VideoAreaComponent() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
        ((c) this.d).h();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.c h() {
        return k();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.d i() {
        return l();
    }

    protected VideoAreaComponentApi j() {
        return new a(this);
    }

    protected b k() {
        return new b(this.a);
    }

    protected c l() {
        c r0 = new c();
        this.f = r0;
        r0.j(this);
        return this.f;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        c r0 = this.f;
        if (r0 == null) goto L6;
        r0.i(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((c) this.d).g();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
