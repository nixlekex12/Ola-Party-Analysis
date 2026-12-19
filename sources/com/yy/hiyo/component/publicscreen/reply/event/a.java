package com.yy.hiyo.component.publicscreen.reply.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.yy.appbase.common.event.a {

    @NotNull
    private final BaseImMsg a;

    public a(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
    }

    @NotNull
    public final BaseImMsg a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnClickReply(msg=" + this.a + ')';
    }
}
