package tv.athena.live.component.business.activitybar;

import android.text.TextUtils;
import com.yy.liveplatform.proto.nano.LpfActivity;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.activitybar.ActivityBarApi;
import tv.athena.live.base.arch.d;
import tv.athena.service.api.event.ServiceBroadcastEvent;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class ActivityBarComponent extends tv.athena.live.base.mvvmImpl.a<ActivityBarApi, b, c> {
    public ActivityBarComponent() {
    }

    private void j(String r3, String r4, byte[] r5) {
        if (r3.equals("activityWindowListBroadcast") == false) goto L11;
        tv.athena.live.utils.a.c("ActivityBarComponent", "ActivityBroadcast: " + r3);     // Catch: Exception -> L6
        LpfActivity.ActivityWindowListBroadcast r6 = LpfActivity.ActivityWindowListBroadcast.parseFrom(r5);     // Catch: Exception -> L6
        o(r6.showUrl, r6.activityWindowData);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void k(String r3, String r4, byte[] r5) {
        if (r3.equals("activityDataBroadcast") == false) goto L11;
        tv.athena.live.utils.a.c("ActivityBarComponent", "ActivityDataBroadcast: " + r3);     // Catch: Exception -> L6
        o(null, LpfActivity.ActivityWindowListBroadcast.parseFrom(r5).activityWindowData);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void o(String r2, String r3) {
        ((a) getApi()).k(r2, r3);
    }

    @Override // tv.athena.live.base.arch.a
    public void a() {
        ((a) getApi()).g((b) this.c);
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.b g() {
        return l();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ tv.athena.live.base.arch.c h() {
        return m();
    }

    @Override // tv.athena.live.base.mvvmImpl.a
    protected /* bridge */ /* synthetic */ d i() {
        return n();
    }

    protected ActivityBarApi l() {
        a r0 = new a();
        r0.l(this.a);
        return r0;
    }

    protected b m() {
        b r0 = new b();
        r0.n(this.a);
        return r0;
    }

    protected c n() {
        return new c(this.a);
    }

    @MessageBinding
    public void onActivityBroadcastEvent(ServiceBroadcastEvent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        j(r4.getFuncName(), null, r4.getMessage());
        k(r4.getFuncName(), null, r4.getMessage());
    }

    @MessageBinding
    public void onActivityDataBroadcastEvent(ServiceUnicastEvent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.getFuncName()) == true) goto L9;
        j(r4.getFuncName(), "ActivityWindow", r4.getMessage());
        k(r4.getFuncName(), "ActivityData", r4.getMessage());
        return;
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onCreate() {
        tv.athena.core.sly.a.a.b(this);
    }

    @Override // tv.athena.live.base.mvvmImpl.a, tv.athena.live.base.arch.e
    public void onDestroy() {
        super.onDestroy();
        if (getApi() == null) goto L5;
        ((a) getApi()).h();
    L5:
        tv.athena.live.component.business.activitybar.webview.jsapi.c.b.a();
        e().f();
        tv.athena.core.sly.a.a.c(this);
    }

    @Override // tv.athena.live.base.arch.e
    public void onLeave() {
    }
}
