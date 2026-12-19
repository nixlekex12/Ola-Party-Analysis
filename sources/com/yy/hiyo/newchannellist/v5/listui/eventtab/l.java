package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActDetail;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c {
    private Boolean A;

    @NotNull
    private final ActDetail z;

    public l(@NotNull ActDetail r3) {
        Intrinsics.checkNotNullParameter(r3, "detail");
        String r0 = r3.act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r0, "detail.act_info.act_id");
        super(r0, r3);
        this.z = r3;
        this.A = r3.is_uid_booked;
    }

    @NotNull
    public final ActDetail I() {
        return this.z;
    }

    public final Boolean J() {
        return this.A;
    }

    public final void K(Boolean r1) {
        this.A = r1;
    }
}
