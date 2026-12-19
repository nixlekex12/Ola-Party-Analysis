package tv.athena.live.component.business.report;

import tv.athena.live.base.arch.c;
import tv.athena.live.base.arch.d;

/* JADX INFO: loaded from: classes12.dex */
public class ReportComponent extends tv.athena.live.base.mvvmImpl.a<a, c, b> {
    public ReportComponent() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected c h() {
        return null;
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ d i() {
        return k();
    }

    protected a j() {
        return new a(this);
    }

    protected b k() {
        return new b(this.a);
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        ((b) this.d).l();
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((b) this.d).i();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
