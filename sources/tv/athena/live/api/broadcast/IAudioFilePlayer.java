package tv.athena.live.api.broadcast;

import com.thunder.livesdk.ThunderAudioFilePlayer;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IAudioFilePlayer {

    @Metadata
    public interface AudioPlayerCallback {
        void onAudioFilePlayEnd();

        void onAudioFileVolume(long r1, long r3, long r5);
    }

    @Deprecated
    void addAudioPlayerCallback(@NotNull String r1, @NotNull AudioPlayerCallback r2);

    int close(@NotNull String r1);

    int destroyAudioFilePlayer(@NotNull String r1);

    void destroyAudioFilePlayer();

    int enablePublish(@NotNull String r1, boolean r2);

    @Nullable
    Long getCurrentPlayTimeMS(@NotNull String r1);

    @Nullable
    Long getTotalPlayTimeMS(@NotNull String r1);

    int pause(@NotNull String r1);

    int play(@NotNull String r1);

    int play(@NotNull String r1, @Nullable ThunderAudioFilePlayer.j r2, @Nullable Boolean r3);

    int resume(@NotNull String r1);

    void setPlayVolume(@NotNull String r1, int r2);

    int setPlayerNotify(@NotNull String r1, @NotNull ThunderAudioFilePlayer.j r2);

    int stop(@NotNull String r1);
}
