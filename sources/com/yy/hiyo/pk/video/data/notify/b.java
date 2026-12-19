package com.yy.hiyo.pk.video.data.notify;

import biz.ActivityEntry;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import net.ihago.show.api.pk.PkInviteNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.ToggleMediaNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    void a(@NotNull ToggleMediaNotify r1);

    void b(@NotNull PKAnchorEntranceNotify r1);

    void c(@NotNull PkPhaseInfo r1, @NotNull ConnectInfo r2);

    void d(@NotNull PkInviteNotify r1);

    void e(@NotNull ConnectNotify r1);

    void g(@NotNull ActivityEntry r1);
}
