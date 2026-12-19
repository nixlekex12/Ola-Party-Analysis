package tv.athena.live.api.link_mic;

import tv.athena.core.axis.d;
import tv.athena.live.component.business.link_mic.LinkMicServiceImpl;

/* JADX INFO: loaded from: classes12.dex */
public final class ILinkMicService$$AxisBinder implements d<ILinkMicService> {
    public ILinkMicService$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ ILinkMicService buildAxisPoint(Class<ILinkMicService> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public ILinkMicService buildAxisPoint2(Class<ILinkMicService> r1) {
        return new LinkMicServiceImpl();
    }
}
