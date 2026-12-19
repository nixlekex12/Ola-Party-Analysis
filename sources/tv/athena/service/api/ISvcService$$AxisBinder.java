package tv.athena.service.api;

import tv.athena.core.axis.d;
import tv.athena.service.impl.b;

/* JADX INFO: loaded from: classes12.dex */
public final class ISvcService$$AxisBinder implements d<ISvcService> {
    public ISvcService$$AxisBinder() {
    }

    @Override // tv.athena.core.axis.d
    public /* bridge */ /* synthetic */ ISvcService buildAxisPoint(Class<ISvcService> r1) {
        return buildAxisPoint2(r1);
    }

    @Override // tv.athena.core.axis.d
    /* JADX INFO: renamed from: buildAxisPoint, reason: avoid collision after fix types in other method */
    public ISvcService buildAxisPoint2(Class<ISvcService> r1) {
        return new b();
    }
}
