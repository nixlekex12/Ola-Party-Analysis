package tv.athena.live.utils;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;

/* JADX INFO: loaded from: classes12.dex */
public class LiveRoomBeatHeartUtils$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<LiveRoomBeatHeartUtils> target;

    LiveRoomBeatHeartUtils$$SlyBinder(LiveRoomBeatHeartUtils r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r3) {
        LiveRoomBeatHeartUtils r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r4 = r3.obj;
        if ((r4 instanceof ApplicationStatus) == false) goto L9;
        r0.appStatus((ApplicationStatus) r4);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(ApplicationStatus.class, true, false, 0));
        return r0;
    }
}
