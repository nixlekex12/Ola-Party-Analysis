package tv.athena.live.api.broadcast;

import com.thunder.livesdk.ThunderEventHandler;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.bean.RoomMsg;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata
public interface LiveThunderListener {
    void onCaptureVolumeIndication(int r1, int r2, int r3);

    void onConnectionStatus(int r1);

    void onError(int r1);

    void onFirstLocalAudioFrameSent(int r1);

    void onFirstLocalVideoFrameSent(int r1);

    void onJoinRoomSuccess(@NotNull String r1, @NotNull String r2, int r3);

    void onLeaveRoom(@NotNull RoomMsg r1);

    void onNetworkQuality(@NotNull String r1, int r2, int r3);

    void onNetworkTypeChanged(int r1);

    void onPlayVolumeIndication(@Nullable ThunderEventHandler.AudioVolumeInfo[] r1, int r2);

    void onRemoteAudioStopped(@NotNull String r1, boolean r2);

    void onRemoteVideoPlay(@NotNull String r1, int r2, int r3, int r4);

    void onRemoteVideoStopped(@NotNull String r1, boolean r2);

    void onRoomStats(@NotNull RoomMsg r1);

    void onUserJoined(@NotNull String r1, int r2);

    void onUserOffline(@NotNull String r1, int r2);

    void onVideoSizeChanged(@NotNull String r1, int r2, int r3, int r4);
}
