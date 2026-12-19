package tv.athena.live.component.business.audience.repository.service.impl;

import androidx.lifecycle.t;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.yy.liveplatform.proto.nano.LpfChannel;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.Arrays;
import java.util.List;
import tv.athena.live.utils.l;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class a implements tv.athena.live.component.business.audience.repository.service.a {
    public a() {
    }

    @Override // tv.athena.live.component.business.audience.repository.service.a
    public void a(LpfChannel.GetChannelUsersReq r2, IMessageCallback<LpfChannel.GetChannelUsersResp> r3) {
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "getChannelUsers";
        r0.c = "lpfChannel";
        l.b(r0, r3);
    }

    @Override // tv.athena.live.component.business.audience.repository.service.a
    public boolean b(t<List<LpfUser.UserInfo>> r4, t<String> r5, ServiceBroadcastEvent r6) {
        if (r6 != null) goto L16;
        return false;
    L16:
    L13:
        e = move-exception;
        e.printStackTrace();
    L15:
        return false;
    L6:
        if ("channelUserNoticeBroadcast".equals(r6.getFuncName()) == false) goto L10;
        r4.q(Arrays.asList(LpfChannel.ChannelUserNoticeBroadcast.parseFrom(r6.getMessage()).users));     // Catch: InvalidProtocolBufferNanoException -> L13
        return true;
    L10:
        if ("channelUserCountBroadcast".equals(r6.getFuncName()) == false) goto L15;
        r5.q(String.valueOf(LpfChannel.ChannelUserCountBroadcast.parseFrom(r6.getMessage()).userCount));     // Catch: InvalidProtocolBufferNanoException -> L13
        goto L15
    }
}
