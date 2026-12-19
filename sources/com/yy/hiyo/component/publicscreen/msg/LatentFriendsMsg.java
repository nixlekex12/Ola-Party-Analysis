package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LatentFriendsMsg extends BaseImMsg {

    @Nullable
    private AssistGameFriendsBean assistGameFriendsBean;

    public LatentFriendsMsg(@NotNull AssistGameFriendsBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.assistGameFriendsBean = r2;
    }

    public LatentFriendsMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final AssistGameFriendsBean getAssistGameFriendsBean() {
        return this.assistGameFriendsBean;
    }

    public final void setAssistGameFriendsBean(@Nullable AssistGameFriendsBean r1) {
        this.assistGameFriendsBean = r1;
    }
}
