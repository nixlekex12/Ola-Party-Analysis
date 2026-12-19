package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame;

import com.live.party.R;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.l0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends l0 {
    public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.l0, com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channel_room_interactive_game_page;
    }
}
