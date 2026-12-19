package tv.athena.live.component.business.activitybar;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.service.api.event.ServiceBroadcastEvent;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class ActivityBarComponent$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<ActivityBarComponent> target;

    ActivityBarComponent$$SlyBinder(ActivityBarComponent r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r4) {
        ActivityBarComponent r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r4.obj;
        if ((r1 instanceof ServiceBroadcastEvent) == false) goto L8;
        r0.onActivityBroadcastEvent((ServiceBroadcastEvent) r1);
    L8:
        Object r5 = r4.obj;
        if ((r5 instanceof ServiceUnicastEvent) == false) goto L12;
        r0.onActivityDataBroadcastEvent((ServiceUnicastEvent) r5);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(ServiceBroadcastEvent.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(ServiceUnicastEvent.class, true, false, 0));
        return r0;
    }
}
