package tv.athena.live.component.business.audience;

import tv.athena.live.base.arch.c;
import tv.athena.live.base.arch.d;

/* JADX INFO: loaded from: classes12.dex */
public class AudienceComponent extends tv.athena.live.base.mvvmImpl.a<a, b, AudienceViewModel> {
    public AudienceComponent() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ c h() {
        return k();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ d i() {
        return l();
    }

    protected a j() {
        return new a(this);
    }

    protected b k() {
        return new b(this.a);
    }

    protected AudienceViewModel l() {
        return new AudienceViewModel(this.a);
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((AudienceViewModel) this.d).h();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
