package tv.athena.live.player.vodplayer;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class VodPlayerEventHandler$$SlyBinder implements tv.athena.core.sly.b.InterfaceC2842b {
    private tv.athena.core.sly.b messageDispatcher;
    private WeakReference<VodPlayerEventHandler> target;

    VodPlayerEventHandler$$SlyBinder(VodPlayerEventHandler r2, tv.athena.core.sly.b r3) {
        this.target = new WeakReference(r2);
        this.messageDispatcher = r3;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public void handlerMessage(Message r4) {
        VodPlayerEventHandler r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r4.obj;
        if ((r1 instanceof a) == false) goto L8;
        r0.onGslbStatusEvent((a) r1);
    L8:
        Object r5 = r4.obj;
        if ((r5 instanceof tv.athena.live.channel.c) == false) goto L12;
        r0.onChannelStatusEvent((tv.athena.live.channel.c) r5);
        return;
    }

    @Override // tv.athena.core.sly.b.InterfaceC2842b
    public ArrayList<tv.athena.core.sly.b.a> messages() {
        ArrayList<tv.athena.core.sly.b.a> r0 = new ArrayList();
        r0.add(new tv.athena.core.sly.b.a(a.class, true, false, 0));
        r0.add(new tv.athena.core.sly.b.a(tv.athena.live.channel.c.class, true, false, 0));
        return r0;
    }
}
