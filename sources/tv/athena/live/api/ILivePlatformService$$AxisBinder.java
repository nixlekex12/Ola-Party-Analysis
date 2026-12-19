package tv.athena.live.api;

import tv.athena.core.axis.d;
import tv.athena.live.basesdk.liveroom.impl.LivePlatformService;

/* JADX INFO: loaded from: classes12.dex */
public final class ILivePlatformService$$AxisBinder implements d<ILivePlatformService> {
    public ILivePlatformService$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ ILivePlatformService buildAxisPoint(Class<ILivePlatformService> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public ILivePlatformService buildAxisPoint2(Class<ILivePlatformService> r1) {
        return new LivePlatformService();
    }
}
