package com.yy.hiyo.linkmic.base;

import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.Set;
import net.ihago.channel.srv.mgr.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.hgrouter.service.b {
    void cleanLinkMicHandler();

    @NotNull
    LiveData<Long> getAnchorLinkMicPrice(@NotNull String r1);

    @NotNull
    LiveData<Long> getLatestWaitingUser(@NotNull String r1);

    @Nullable
    e getLinkMicHandler(@NotNull com.yy.hiyo.linkmic.base.bean.a r1);

    @NotNull
    LiveData<Set<Long>> getWaitingListData(@NotNull String r1);

    @NotNull
    List<Long> getWaitingUsers(@NotNull String r1);

    void handleLeaveRoomNotify(@NotNull String r1, long r2);

    void handleNotify(@NotNull String r1, int r2, @NotNull Notify r3);

    void isSupportLinkMic(long r1, @NotNull f r3);

    boolean isSupportLinkMic();

    void openRechargeDialog(@NotNull String r1);

    void showPayErrorToast(boolean r1, @NotNull String r2);
}
