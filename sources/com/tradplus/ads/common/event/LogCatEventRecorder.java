package com.tradplus.ads.common.event;

import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
class LogCatEventRecorder implements EventRecorder {
    LogCatEventRecorder() {
    }

    @Override // com.tradplus.ads.common.event.EventRecorder
    public void record(BaseEvent r1) {
        LogUtil.show(r1.toString());
    }
}
