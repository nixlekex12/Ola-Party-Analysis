package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class BillboardTipMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private final String billboardMsg;

    public BillboardTipMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "billboardMsg");
        this.billboardMsg = r2;
    }

    @NotNull
    public final String getBillboardMsg() {
        return this.billboardMsg;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }
}
