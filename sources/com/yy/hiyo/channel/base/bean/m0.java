package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private InnerPkConfigData a;

    public m0() {
    }

    @Nullable
    public final InnerPkConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.INNER_PK_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L7;
        InnerPkConfigData r4 = (InnerPkConfigData) com.yy.base.utils.json.a.j(r3, InnerPkConfigData.class);
        if (r4 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonObject(it, InnerPkConfigData::class.java)");
        this.a = r4;
        com.yy.base.logger.m.l("VoiceRoomPkConfig", "parseConfig", new Object[0]);
        return;
    L8:
        return;
    }
}
