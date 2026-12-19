package com.yy.hiyo.channel.plugins.party3d;

import com.live.party.R;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class j extends com.yy.hiyo.channel.plugins.voiceroom.b {
    public j(@NotNull AbsChannelWindow r2, @NotNull com.yy.hiyo.channel.cbase.i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channeel_party3d_page_channel;
    }
}
