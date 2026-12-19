package tv.athena.live.base.manager;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.service.api.event.SvcStateEvent;

/* JADX INFO: loaded from: classes12.dex */
public class LiveRoomComponentManager$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<LiveRoomComponentManager> target;

    LiveRoomComponentManager$$SlyBinder(LiveRoomComponentManager r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r4) {
        LiveRoomComponentManager r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r4.obj;
        if ((r1 instanceof SvcStateEvent) == false) goto L8;
        r0.onSvcStateEvent((SvcStateEvent) r1);
    L8:
        Object r2 = r4.obj;
        if ((r2 instanceof tv.athena.live.channel.d) == false) goto L11;
        r0.onRoomStatusEvent((tv.athena.live.channel.d) r2);
    L11:
        Object r5 = r4.obj;
        if ((r5 instanceof ApplicationStatus) == false) goto L15;
        r0.appStatus((ApplicationStatus) r5);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(SvcStateEvent.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(tv.athena.live.channel.d.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(ApplicationStatus.class, true, false, 0));
        return r0;
    }
}
