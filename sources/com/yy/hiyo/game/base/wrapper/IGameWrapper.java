package com.yy.hiyo.game.base.wrapper;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.media.MediaExtInfo;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.callback.m;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.protocol.c;
import com.yy.hiyo.voice.base.bean.BgMusicState;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameWrapper {

    public static final class DefaultImpls {
        public static void exit3DGame(@NotNull IGameWrapper r0, @NotNull String r1, @Nullable n r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "sessionId");
        }

        public static void exitGame(@NotNull IGameWrapper r0, @Nullable m r1) {
        }

        public static void start3DGame(@NotNull IGameWrapper r0, @NotNull StartVirtualParam r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.PARAM);
        }

        public static boolean startGame(@NotNull IGameWrapper r0, @NotNull YYFrameLayout r1, @Nullable GameInfo r2, @Nullable String r3, @Nullable String r4, @Nullable t r5, @Nullable String r6, @Nullable String r7, boolean r8, boolean r9, @NotNull HashMap<String, Integer> r10) {
            Intrinsics.checkNotNullParameter(r1, "gameContainer");
            Intrinsics.checkNotNullParameter(r10, "startGameParam");
            return false;
        }
    }

    void appCallGameWithCallback(@NotNull String r1, @NotNull AppNotifyGameDefine r2, @NotNull IAppCallGameCallback r3);

    void appNotifyGame(long r1, @Nullable AppNotifyGameDefine r3, @Nullable Object r4);

    void exit3DGame(@NotNull String r1, @Nullable n r2, int r3);

    void exitGame(@Nullable m r1);

    void gen3dAvatarAndScene();

    void getRoleState(long r1, long r3, @Nullable IAppCallGameCallback r5);

    boolean isPlayingRoomGame(@Nullable String r1);

    void onBackKeyPressed();

    void onBgmStateChange(@NotNull BgMusicState r1);

    void onDetach(@Nullable j r1);

    void onHide(@Nullable String r1);

    void onMediaExtInfoChange(@NotNull MediaExtInfo r1);

    void onMicListStatusCallback(@Nullable List<? extends MicStatusBean> r1, @Nullable IComGameCallAppCallBack r2);

    void onMicListStatusChange(@Nullable List<? extends MicStatusBean> r1);

    void onShow(@Nullable String r1);

    void onUserSpeakStatus(@NotNull List<? extends GameUserSpeakStatus> r1);

    void onUserSpeakStatus(@Nullable Map<Long, Boolean> r1);

    void openDiyPage();

    void openPhotoMode();

    void openPvp();

    void openVirtual();

    void playAction(long r1, long r3, int r5);

    void pvpVoucherChange();

    void registerGameLifecycle(@Nullable c r1);

    void setUserHasLeftGame();

    void start3DGame(@NotNull StartVirtualParam r1);

    boolean startGame(@NotNull YYFrameLayout r1, @Nullable GameInfo r2, @Nullable String r3, @Nullable String r4, @Nullable t r5, @Nullable String r6, @Nullable String r7, boolean r8, boolean r9, @NotNull HashMap<String, Integer> r10);
}
