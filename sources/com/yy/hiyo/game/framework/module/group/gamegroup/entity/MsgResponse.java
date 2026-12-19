package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MsgResponse {

    @NotNull
    private final List<BaseImMsg> msgs;

    public MsgResponse(@NotNull List<BaseImMsg> r2) {
        Intrinsics.checkNotNullParameter(r2, "msgs");
        this.msgs = r2;
    }

    @NotNull
    public final List<BaseImMsg> getMsgs() {
        return this.msgs;
    }
}
