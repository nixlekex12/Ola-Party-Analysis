package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelActivityCardMsg extends BaseImMsg {

    @Nullable
    private ActMsg channelActivityBean;

    public ChannelActivityCardMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    public ChannelActivityCardMsg(@NotNull ActMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.channelActivityBean = r2;
    }

    @Nullable
    public final ActMsg getChannelActivityBean() {
        return this.channelActivityBean;
    }

    public final void setChannelActivityBean(@Nullable ActMsg r1) {
        this.channelActivityBean = r1;
    }
}
