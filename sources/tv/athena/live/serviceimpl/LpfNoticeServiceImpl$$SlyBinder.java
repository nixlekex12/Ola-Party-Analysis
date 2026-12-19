package tv.athena.live.serviceimpl;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tv.athena.core.sly.b;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class LpfNoticeServiceImpl$$SlyBinder implements b.InterfaceC2842b {
    private b messageDispatcher;
    private WeakReference<LpfNoticeServiceImpl> target;

    LpfNoticeServiceImpl$$SlyBinder(LpfNoticeServiceImpl r2, b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r3) {
        LpfNoticeServiceImpl r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r4 = r3.obj;
        if ((r4 instanceof ServiceUnicastEvent) == false) goto L9;
        r0.registerUnicast((ServiceUnicastEvent) r4);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<b.a> messages() {
        ArrayList<b.a> r0 = new ArrayList();
        r0.add(new b.a(ServiceUnicastEvent.class, true, false, 0));
        return r0;
    }
}
