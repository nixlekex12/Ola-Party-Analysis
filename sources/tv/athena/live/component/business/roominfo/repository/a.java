package tv.athena.live.component.business.roominfo.repository;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplate;
import tv.athena.service.api.IMessageCallback;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private tv.athena.live.component.business.roominfo.repository.service.impl.a a;

    public a() {
        this.a = new tv.athena.live.component.business.roominfo.repository.service.impl.a();
    }

    public void a(long r2, int r4, IMessageCallback<LpfLiveinfo.GetLiveInfoByUidResp> r5) {
        LpfLiveinfo.GetLiveInfoByUidReq r0 = new LpfLiveinfo.GetLiveInfoByUidReq();
        r0.uid = r2;
        r0.liveBzType = r4;
        this.a.a(r0, r5);
    }

    public void b(long r2, IMessageCallback<LpfLiveroomtemplate.GetLiveRoomInfoResp> r4) {
        LpfLiveroomtemplate.GetLiveRoomInfoReq r0 = new LpfLiveroomtemplate.GetLiveRoomInfoReq();
        r0.sid = r2;
        this.a.b(r0, r4);
    }
}
