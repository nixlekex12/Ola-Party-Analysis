package com.yy.hiyo.channel.anchorfansclub;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a f() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60041647");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void g(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    public final void a() {
        g(f(), "bottom_floating_layer_guide_click");
    }

    public final void b() {
        g(f(), "charge_finish_guide_send_click");
    }

    public final void c() {
        g(f(), "create_fan_group_guide_click");
    }

    public final void d() {
        g(f(), "exclusive_gift_send_guide_click");
    }

    public final void e() {
        g(f(), "guide_bubble_click");
    }

    public final void h() {
        g(f(), "bottom_floating_layer_guide_show");
    }

    public final void i() {
        g(f(), "charge_finish_guide_send_show");
    }

    public final void j() {
        g(f(), "create_fan_group_guide_show");
    }

    public final void k() {
        g(f(), "exclusive_gift_send_guide_show");
    }

    public final void l() {
        g(f(), "guide_bubble_show");
    }
}
