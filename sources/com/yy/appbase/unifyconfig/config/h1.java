package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.data.ChannelJumpBackData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends a {

    @NotNull
    private final String a;
    private ChannelJumpBackData b;

    public h1() {
        this.a = "AdConfigData";
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_JUMP_BACK_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        Object r5 = com.yy.base.utils.json.a.j(r4, ChannelJumpBackData.class);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…JumpBackData::class.java)");     // Catch: Exception -> L4
        this.b = (ChannelJumpBackData) r5;     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
