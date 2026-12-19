package tv.athena.live.component.business.broadcasting;

import com.yy.liveplatform.proto.nano.LpfMedia;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.broadcast.bean.StartLiveParams;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface e {
    void a(@NotNull String r1, @NotNull String r2, @Nullable String r3, int r4, int r5, @Nullable IDataCallback<Integer> r6);

    void b(@NotNull BroadcastComponent r1);

    void c(int r1, int r2, @Nullable tv.athena.live.vsprotocol.a r3);

    void changeLiveMediaType(int r1, @NotNull IDataCallback<LpfMedia.UpdateMediaTypeResp> r2);

    void changeLiveRoomType(int r1, @NotNull IDataCallback<LpfMedia.ChangeLiveRoomTypeResp> r2);

    void checkLivePermission(int r1, @NotNull IDataCallback<LpfMedia.CheckLivePermissionResp> r2);

    void d(@Nullable tv.athena.live.vsprotocol.a r1, @Nullable BroadcastComponentApiImpl.b r2);

    void onDestroy();

    void onLeave();

    void startLive(@NotNull StartLiveParams r1);

    void stopLive(@Nullable String r1, @Nullable IDataCallback<LpfMedia.EndLiveResp> r2);

    void takeMic(boolean r1);

    void uploadCoverUrl(@NotNull String r1, @Nullable IDataCallback<String> r2);
}
