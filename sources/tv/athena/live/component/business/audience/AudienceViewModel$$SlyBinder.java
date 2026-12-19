package tv.athena.live.component.business.audience;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class AudienceViewModel$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<AudienceViewModel> target;

    AudienceViewModel$$SlyBinder(AudienceViewModel r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r3) {
        AudienceViewModel r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r4 = r3.obj;
        if ((r4 instanceof ServiceBroadcastEvent) == false) goto L9;
        r0.onBroadcastGroupEvent((ServiceBroadcastEvent) r4);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(ServiceBroadcastEvent.class, true, false, 0));
        return r0;
    }
}
