package tv.athena.live.component.business.roominfo;

import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import java.util.Map;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.roominfo.RoomInfoApi;
import tv.athena.live.api.roominfo.RoomInfoWrapper;

/* JADX INFO: loaded from: classes12.dex */
public class a implements RoomInfoApi {
    private RoomInfoComponent a;

    public a(RoomInfoComponent r1) {
        this.a = r1;
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public void addRoomInfoListener(RoomInfoApi.RoomInfoListener r2) {
        RoomInfoComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L10;
        this.a.f().addRoomInfoListener(r2);
        return;
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi, tv.athena.live.base.arch.b
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return RoomInfoApi.class;
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public LpfLiveinfo.LiveInfo getLiveInfo() {
        return this.a.f().o().f();
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public void getLiveRoomInfo(long r2) {
        RoomInfoComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L10;
        this.a.f().m(Long.valueOf(r2));
        return;
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public void getLiveRoomInfoByUid(long r2, int r4, IDataCallback<LpfLiveinfo.LiveInfo> r5) {
        RoomInfoComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L10;
        this.a.f().getLiveRoomInfoByUid(r2, r4, r5);
        return;
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public Boolean getLiveStatusByUid(Long r4) {
        return Boolean.valueOf(this.a.f().n(r4.longValue()));
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public LpfLiveinterconnect.LiveInterconnectInfo getMicInfo(int r2) {
        return this.a.f().getMicInfo(r2);
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public Map<Integer, LpfLiveinterconnect.LiveInterconnectInfo> getMicInfos() {
        return this.a.f().getMicInfos();
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public RoomInfoWrapper getRoomInfoWrapper() {
        return this.a.f().getRoomInfoWrapper();
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public void observeLiveInfo(n r2, u<LpfLiveinfo.LiveInfo> r3) {
        this.a.f().o().j(r2, r3);
    }

    @Override // tv.athena.live.api.roominfo.RoomInfoApi
    public void removeRoomInfoListener(RoomInfoApi.RoomInfoListener r2) {
        RoomInfoComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L10;
        this.a.f().removeRoomInfoListener(r2);
        return;
    }
}
