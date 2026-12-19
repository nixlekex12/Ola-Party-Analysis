package tv.athena.live.player;

import tv.athena.core.axis.d;

/* JADX INFO: loaded from: classes12.dex */
public final class IAthLivePlayerEngine$$AxisBinder implements d<IAthLivePlayerEngine> {
    public IAthLivePlayerEngine$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ IAthLivePlayerEngine buildAxisPoint(Class<IAthLivePlayerEngine> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public IAthLivePlayerEngine buildAxisPoint2(Class<IAthLivePlayerEngine> r1) {
        return new tv.athena.live.player.vodplayer.c();
    }
}
