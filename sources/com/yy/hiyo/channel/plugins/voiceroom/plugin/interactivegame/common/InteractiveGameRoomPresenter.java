package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.common;

import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.game.AssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGameContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InteractiveGameRoomPresenter extends AssistGameRoomPresenter {
    public InteractiveGameRoomPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter
    @NotNull
    public RoomGameContainer ag() {
        if (this.u != null) goto L5;
        FragmentActivity r2 = ((c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        this.u = new RoomGameContainer(r2, new a(), null, 4, null);
    L5:
        RoomGameContainer r0 = this.u;
        Intrinsics.checkNotNullExpressionValue(r0, "roomGameContainer");
        return r0;
    }
}
