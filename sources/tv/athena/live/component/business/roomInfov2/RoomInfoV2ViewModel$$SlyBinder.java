package tv.athena.live.component.business.roomInfov2;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class RoomInfoV2ViewModel$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<RoomInfoV2ViewModel> target;

    RoomInfoV2ViewModel$$SlyBinder(RoomInfoV2ViewModel r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r4) {
        RoomInfoV2ViewModel r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r4.obj;
        if ((r1 instanceof ApplicationStatus) == false) goto L8;
        r0.appStatus((ApplicationStatus) r1);
    L8:
        Object r5 = r4.obj;
        if ((r5 instanceof ServiceBroadcastEvent) == false) goto L12;
        r0.onBroadcastGroupEvent((ServiceBroadcastEvent) r5);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(ApplicationStatus.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(ServiceBroadcastEvent.class, true, false, 0));
        return r0;
    }
}
