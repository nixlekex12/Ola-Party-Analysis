package tv.athena.live.component.business.roomInfov2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.base.arch.c;
import tv.athena.live.base.arch.d;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomInfoV2Component extends tv.athena.live.base.mvvmImpl.a<a, c<?>, RoomInfoV2ViewModel> {
    private RoomInfoV2ViewModel f;

    public RoomInfoV2Component() {
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return j();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    @Nullable
    protected c<?> h() {
        return null;
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    public /* bridge */ /* synthetic */ d i() {
        return k();
    }

    @NotNull
    protected a j() {
        return new a(this);
    }

    @NotNull
    protected RoomInfoV2ViewModel k() {
        RoomInfoV2ViewModel r0 = new RoomInfoV2ViewModel();
        this.f = r0;
        return r0;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        super.onCreate();
        RoomInfoV2ViewModel r0 = this.f;
        if (r0 == null) goto L6;
        r0.k(this);
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        ((RoomInfoV2ViewModel) this.d).i();
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
        RoomInfoV2ViewModel r0 = (RoomInfoV2ViewModel) this.d;
        if (r0 == null) goto L6;
        r0.onLeave();
        return;
    }
}
