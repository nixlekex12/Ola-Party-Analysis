package com.yy.hiyo.pk.video.business.invite;

import net.ihago.show.api.pk.PkInviteNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    boolean isPkPageVisible();

    void otherResponse(@NotNull PkInviteNotify r1, boolean r2);

    void showInvitePanel();
}
