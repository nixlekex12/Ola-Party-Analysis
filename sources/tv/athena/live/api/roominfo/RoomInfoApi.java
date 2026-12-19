package tv.athena.live.api.roominfo;

import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import java.util.Map;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
public interface RoomInfoApi extends b {

    public interface RoomInfoListener {
        void onRoomInfoChange(MicInfo r1);

        void onRoomInfoStatusChange(RoomInfoWrapper r1);
    }

    public interface StreamStatusListener {
        void onStreamStatusChange(MicInfo r1);
    }

    void addRoomInfoListener(RoomInfoListener r1);

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    @Deprecated
    LpfLiveinfo.LiveInfo getLiveInfo();

    void getLiveRoomInfo(long r1);

    void getLiveRoomInfoByUid(long r1, int r3, IDataCallback<LpfLiveinfo.LiveInfo> r4);

    Boolean getLiveStatusByUid(Long r1);

    LpfLiveinterconnect.LiveInterconnectInfo getMicInfo(int r1);

    Map<Integer, LpfLiveinterconnect.LiveInterconnectInfo> getMicInfos();

    RoomInfoWrapper getRoomInfoWrapper();

    @Deprecated
    void observeLiveInfo(n r1, u<LpfLiveinfo.LiveInfo> r2);

    void removeRoomInfoListener(RoomInfoListener r1);
}
