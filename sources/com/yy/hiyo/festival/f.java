package com.yy.hiyo.festival;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131029");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@Nullable String r4) {
        i.O(a().p("function_id", "customize_purchase_click").p("room_id", r4));
    }

    public final void c(@Nullable String r4) {
        i.O(a().p("function_id", "screen_edit_show").p("room_id", r4));
    }
}
