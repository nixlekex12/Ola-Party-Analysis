package tv.athena.live.basesdk.liveroom.impl;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.api.ILivePlatformService;
import tv.athena.live.api.LivePlatformConfig;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.base.manager.b;
import tv.athena.live.base.manager.g;
import tv.athena.live.base.manager.h;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.live.utils.a;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = ILivePlatformService.class)
@Metadata
public final class LivePlatformService implements ILivePlatformService, m {
    private final String a;

    public LivePlatformService() {
        this.a = "LivePlatformService";
        a.f("LivePlatformService", "init ");
        n r0 = w.h();     // Catch: Exception -> L5
        Intrinsics.d(r0, "ProcessLifecycleOwner.get()");     // Catch: Exception -> L5
        r0.getLifecycle().a(this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        a.f(this.a, "init error " + e.getMessage());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void appOnBackground() {
        a.f(this.a, "appOnBackground");
        tv.athena.core.sly.a.a.a(new ApplicationStatus(ApplicationStatus.Status.ONBACKGROUND));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void appOnForeground() {
        a.f(this.a, "appOnForeground");
        tv.athena.core.sly.a.a.a(new ApplicationStatus(ApplicationStatus.Status.ONFOREGROUND));
    }

    @Override // tv.athena.live.api.ILivePlatformService
    @Nullable
    public g createActivityManager(@NotNull FragmentActivity r2, @NotNull Bundle r3, @Nullable Long r4, @Nullable Long r5, @NotNull List<String> r6) {
        Intrinsics.g(r2, "activity");
        Intrinsics.g(r3, "savedInstanceState");
        Intrinsics.g(r6, "componentConfigs");
        return h.a(r2, r3, r4, r5, r6);
    }

    @Override // tv.athena.live.api.ILivePlatformService
    @Nullable
    public g createLiveRoomComponentManager(@Nullable Long r2, @Nullable Long r3, @NotNull List<String> r4, @NotNull LiveRoomBzMode r5) {
        Intrinsics.g(r4, "componentConfig");
        Intrinsics.g(r5, "liveRoomBzMode");
        return h.c(String.valueOf(r2), r3, r4, r5);
    }

    @Override // tv.athena.live.api.ILivePlatformService
    @Nullable
    public g createLiveRoomComponentManager(@Nullable Long r2, @NotNull b r3, @NotNull LiveRoomBzMode r4) {
        Intrinsics.g(r3, "config");
        Intrinsics.g(r4, "liveRoomBzMode");
        return h.b.b(r2, r3, r4);
    }

    @Override // tv.athena.live.api.ILivePlatformService
    @Nullable
    public LivePlatformConfig getLivePlatformConfig() {
        tv.athena.live.basesdk.liveroom.b r0 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r0, "LivePlatformSdk.getInstance()");
        return r0.l();
    }

    @Override // tv.athena.live.api.ILivePlatformService
    public void init(@NotNull LivePlatformConfig r2) {
        Intrinsics.g(r2, "config");
        tv.athena.live.basesdk.liveroom.b.k().p(r2);
    }

    @Override // tv.athena.live.api.ILivePlatformService
    public void updataCdnDecodeType(@NotNull ILivePlatformService.CdnDecodeType r4) {
        Intrinsics.g(r4, "type");
        a.f(this.a, "updataCdnDecodeType type=" + r4);
        BaseDataConfig.Q(r4);
    }

    @Override // tv.athena.live.api.ILivePlatformService
    public void updateRtcConfig(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "uid");
        Intrinsics.g(r3, "defaultRtcConfigPath");
        tv.athena.live.basesdk.liveroom.b.k().z(r2, r3);
    }
}
