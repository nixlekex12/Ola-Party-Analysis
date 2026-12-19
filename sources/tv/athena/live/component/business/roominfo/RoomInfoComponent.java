package tv.athena.live.component.business.roominfo;

import tv.athena.live.base.arch.c;
import tv.athena.live.base.arch.d;

/* JADX INFO: loaded from: classes12.dex */
public class RoomInfoComponent extends tv.athena.live.base.mvvmImpl.a<a, c, RoomInfoViewModel> {
    private RoomInfoViewModel f;

    public RoomInfoComponent() {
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

    protected RoomInfoViewModel k() {
        RoomInfoViewModel r0 = new RoomInfoViewModel();
        this.f = r0;
        return r0;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        this.f.C(this);
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((RoomInfoViewModel) this.d).l();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
