package tv.athena.live.api.roominfov2;

import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.base.arch.b;
import tv.athena.live.utils.l;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface RoomInfoV2Api extends b {

    @Metadata
    public interface RoomInfoV2Listener {
        void onRoomInfoV2Change(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r1);
    }

    void addRoomInfoV2Listener(@NotNull RoomInfoV2Listener r1);

    void batchGetLiveRoomInfoReqV2(@NotNull String[] r1, @NotNull l.f<LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2> r2);

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    void getLiveRoomInfoRespV2(@NotNull String r1);

    void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r1);

    void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r1, long r2);

    void removeRoomInfoV2Listener(@NotNull RoomInfoV2Listener r1);
}
