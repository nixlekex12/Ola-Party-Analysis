package tv.athena.live.component.business.activitybar.repository;

import com.yy.liveplatform.proto.nano.LpfActivity;
import tv.athena.live.utils.l;
import tv.athena.service.api.IMessageCallback;

/* JADX INFO: loaded from: classes12.dex */
public class a implements b {
    public a() {
    }

    @Override // tv.athena.live.component.business.activitybar.repository.b
    public void a(long r2, boolean r4, IMessageCallback<LpfActivity.IfActivityWindowPresentResp> r5) {
        LpfActivity.IfActivityWindowPresentReq r0 = new LpfActivity.IfActivityWindowPresentReq();
        r0.anchorFlag = r4;
        r0.sid = r2;
        l.e r3 = new l.e();
        r3.b = "ifActivityWindowPresent";
        r3.c = "lpfActivity";
        r3.d = r0;
        l.b(r3, r5);
    }
}
