package com.tradplus.ads.common.event;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class EventDispatcher {
    private final Iterable<EventRecorder> mEventRecorders;
    private final Handler.Callback mHandlerCallback;
    private final Looper mLooper;
    private final Handler mMessageHandler;

    EventDispatcher(Iterable<EventRecorder> r2, Looper r3) {
        this.mEventRecorders = r2;
        this.mLooper = r3;
        Handler.Callback r4 = new AnonymousClass1(this);
        this.mHandlerCallback = r4;
        this.mMessageHandler = new Handler(r3, r4);
    }

    static /* synthetic */ Iterable access$000(EventDispatcher r0) {
        return r0.mEventRecorders;
    }

    public void dispatch(BaseEvent r3) {
        Message.obtain(this.mMessageHandler, 0, r3).sendToTarget();
    }

    Iterable<EventRecorder> getEventRecorders() {
        return this.mEventRecorders;
    }

    Handler.Callback getHandlerCallback() {
        return this.mHandlerCallback;
    }
}
