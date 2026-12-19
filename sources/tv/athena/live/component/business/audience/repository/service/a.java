package tv.athena.live.component.business.audience.repository.service;

import androidx.lifecycle.t;
import com.yy.liveplatform.proto.nano.LpfChannel;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.List;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public interface a {
    void a(LpfChannel.GetChannelUsersReq r1, IMessageCallback<LpfChannel.GetChannelUsersResp> r2);

    boolean b(t<List<LpfUser.UserInfo>> r1, t<String> r2, ServiceBroadcastEvent r3);
}
