package com.yy.hiyo.channel.plugins.teamup.screenlive;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@Nullable String r4) {
        i.O(a().p("function_id", "end_click").p("room_id", r4));
    }
}
