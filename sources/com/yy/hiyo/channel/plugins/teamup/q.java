package com.yy.hiyo.channel.plugins.teamup;

import com.live.party.R;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends com.yy.hiyo.channel.plugins.voiceroom.b {
    public q(@NotNull AbsChannelWindow r2, @NotNull com.yy.hiyo.channel.cbase.i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channeel_teamup_page_channel;
    }
}
