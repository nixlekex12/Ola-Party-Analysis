package tv.athena.live.component.business.roominfo;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class RoomInfoViewModel$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<RoomInfoViewModel> target;

    RoomInfoViewModel$$SlyBinder(RoomInfoViewModel r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r4) {
        RoomInfoViewModel r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r4.obj;
        if ((r1 instanceof ServiceBroadcastEvent) == false) goto L8;
        r0.onBroadcastGroupEvent((ServiceBroadcastEvent) r1);
    L8:
        Object r5 = r4.obj;
        if ((r5 instanceof ApplicationStatus) == false) goto L12;
        r0.appStatus((ApplicationStatus) r5);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(ServiceBroadcastEvent.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(ApplicationStatus.class, true, false, 0));
        return r0;
    }
}
