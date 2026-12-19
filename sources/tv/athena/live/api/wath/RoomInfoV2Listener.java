package tv.athena.live.api.wath;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfUser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface RoomInfoV2Listener {
    void onChannelCloseChange(@NotNull Function1<? super Boolean, Unit> r1);

    void onChannelInfoChange(@NotNull Function1<? super LpfLiveinfo.ChannelLiveInfo, Unit> r1);

    void onLiveBzTypeChange(@NotNull Function1<? super Integer, Unit> r1);

    void onLiveStatusChange(@NotNull Function1<? super Integer, Unit> r1);

    void onOwUserInfoChange(@NotNull Function1<? super LpfUser.UserInfo, Unit> r1);

    void onRoomInfoV2ExtendChange(@NotNull Function1<? super String, Unit> r1);
}
