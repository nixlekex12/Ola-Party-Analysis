package tv.athena.live.component.business.audience.repository;

import androidx.lifecycle.t;
import com.yy.liveplatform.proto.nano.LpfChannel;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.List;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    tv.athena.live.component.business.audience.repository.service.a a;

    public a() {
        this.a = new tv.athena.live.component.business.audience.repository.service.impl.a();
    }

    public void a(long r2, int r4, int r5, IMessageCallback<LpfChannel.GetChannelUsersResp> r6) {
        LpfChannel.GetChannelUsersReq r0 = new LpfChannel.GetChannelUsersReq();
        r0.sid = r2;
        r0.count = r4;
        r0.offset = r5;
        this.a.a(r0, r6);
    }

    public boolean b(t<List<LpfUser.UserInfo>> r2, t<String> r3, ServiceBroadcastEvent r4) {
        return this.a.b(r2, r3, r4);
    }
}
