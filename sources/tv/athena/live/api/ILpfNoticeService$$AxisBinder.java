package tv.athena.live.api;

import tv.athena.core.axis.d;
import tv.athena.live.serviceimpl.LpfNoticeServiceImpl;

/* JADX INFO: loaded from: classes12.dex */
public final class ILpfNoticeService$$AxisBinder implements d<ILpfNoticeService> {
    public ILpfNoticeService$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ ILpfNoticeService buildAxisPoint(Class<ILpfNoticeService> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public ILpfNoticeService buildAxisPoint2(Class<ILpfNoticeService> r1) {
        return new LpfNoticeServiceImpl();
    }
}
