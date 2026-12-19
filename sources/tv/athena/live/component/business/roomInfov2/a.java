package tv.athena.live.component.business.roomInfov2;

import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.roominfov2.RoomInfoV2Api;
import tv.athena.live.utils.j;
import tv.athena.live.utils.l;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements RoomInfoV2Api {
    private final RoomInfoV2Component a;

    public a(@NotNull RoomInfoV2Component r2) {
        Intrinsics.g(r2, "mComponent");
        this.a = r2;
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void addRoomInfoV2Listener(@NotNull RoomInfoV2Api.RoomInfoV2Listener r2) {
        Intrinsics.g(r2, "roomInfoV2Listener");
        this.a.f().addRoomInfoV2Listener(r2);
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void batchGetLiveRoomInfoReqV2(@NotNull String[] r2, @NotNull l.f<LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2> r3) {
        Intrinsics.g(r2, "streamRoomIds");
        Intrinsics.g(r3, "callback");
        j.c.a(r2, r3);
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return RoomInfoV2Api.class;
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void getLiveRoomInfoRespV2(@NotNull String r2) {
        Intrinsics.g(r2, "streamRoomId");
        this.a.f().getLiveRoomInfoRespV2(r2);
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r2) {
        Intrinsics.g(r2, "roomInfoV2");
        this.a.f().handleRoomInfoV2(r2);
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r2, long r3) {
        Intrinsics.g(r2, "roomInfoV2");
        this.a.f().handleRoomInfoV2(r2, r3);
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api
    public void removeRoomInfoV2Listener(@NotNull RoomInfoV2Api.RoomInfoV2Listener r2) {
        Intrinsics.g(r2, "roomInfoV2Listener");
        this.a.f().removeRoomInfoV2Listener(r2);
    }
}
