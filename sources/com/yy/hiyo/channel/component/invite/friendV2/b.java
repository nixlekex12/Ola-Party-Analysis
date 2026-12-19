package com.yy.hiyo.channel.component.invite.friendV2;

import android.content.Context;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends com.hgrouter.service.b {
    void D7(@NotNull Context r1, @NotNull j r2, @NotNull g r3, @NotNull com.yy.hiyo.channel.component.invite.friend.b r4, @NotNull com.yy.hiyo.channel.component.invite.friend.data.j r5, @NotNull InvitePanelFrom r6);

    void Oa();

    void bs(@NotNull CurrentHolderPosition r1);

    @NotNull
    FriendPageData getData();
}
