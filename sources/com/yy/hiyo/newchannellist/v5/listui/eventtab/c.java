package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActDetail;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.newchannellist.l {

    @NotNull
    private final String x;

    @NotNull
    private final ActDetail y;

    public c(@NotNull String r2, @NotNull ActDetail r3) {
        Intrinsics.checkNotNullParameter(r2, "actId");
        Intrinsics.checkNotNullParameter(r3, "actDetail");
        this.x = r2;
        this.y = r3;
    }

    @NotNull
    public final ActDetail G() {
        return this.y;
    }

    @NotNull
    public final String H() {
        return this.x;
    }
}
