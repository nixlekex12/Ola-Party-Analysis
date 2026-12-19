package tv.athena.live.api.channel;

import tv.athena.core.axis.d;
import tv.athena.live.channel.ChannelServiceImpl;

/* JADX INFO: loaded from: classes12.dex */
public final class IChannelService$$AxisBinder implements d<IChannelService> {
    public IChannelService$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ IChannelService buildAxisPoint(Class<IChannelService> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public IChannelService buildAxisPoint2(Class<IChannelService> r1) {
        return new ChannelServiceImpl();
    }
}
