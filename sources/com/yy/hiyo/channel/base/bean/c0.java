package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private List<String> a;

    public c0() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_AVATAR_SWITCH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L7;
        List<String> r4 = com.yy.base.utils.json.a.i(r3, String.class);
        if (r4 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonList(it, String::class.java)");
        this.a = r4;
        com.yy.base.logger.m.l("GameSeatAvatarSwitchConfig", "parseConfig", new Object[0]);
        return;
    L8:
        return;
    }
}
