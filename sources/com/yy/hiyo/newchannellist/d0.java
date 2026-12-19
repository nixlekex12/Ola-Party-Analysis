package com.yy.hiyo.newchannellist;

import biz.PluginType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    @NotNull
    public static final d0 a = null;

    static {
        a = new d0();
    }

    private d0() {
    }

    @NotNull
    public final String a(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gameid");
        if (r2 != PluginType.PLUGIN_TYPE_NONE.getValue()) goto L6;
        return "chatroom";
    L6:
        if (r2 != PluginType.PT_BASE.getValue()) goto L9;
        return "base";
    L9:
        if (r2 != PluginType.PT_CHAT.getValue()) goto L14;
        return "chat";
    L14:
        return r3;
    }
}
