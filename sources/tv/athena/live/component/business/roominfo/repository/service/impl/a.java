package tv.athena.live.component.business.roominfo.repository.service.impl;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplate;
import tv.athena.live.utils.l;
import tv.athena.service.api.IMessageCallback;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    public a() {
    }

    public void a(LpfLiveinfo.GetLiveInfoByUidReq r2, IMessageCallback<LpfLiveinfo.GetLiveInfoByUidResp> r3) {
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "getLiveInfoByUid";
        r0.c = "lpfLiveRoomTemplate";
        l.b(r0, r3);
    }

    public void b(LpfLiveroomtemplate.GetLiveRoomInfoReq r2, IMessageCallback<LpfLiveroomtemplate.GetLiveRoomInfoResp> r3) {
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "getLiveRoomInfo";
        r0.c = "lpfLiveRoomTemplate";
        l.b(r0, r3);
    }
}
