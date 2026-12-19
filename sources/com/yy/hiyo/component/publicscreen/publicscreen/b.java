package com.yy.hiyo.component.publicscreen.publicscreen;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60088684");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n                .eventId(EVENT_ID)");
        return r0;
    }

    private final void d(String r3) {
        i.O(a().p("function_id", r3));
    }

    public final void b() {
        d("publicscreen_translation_close_click");
    }

    public final void c() {
        d("publicscreen_translation_copy_click");
    }

    public final void e() {
        d("publicscreen_translation_mention_click");
    }

    public final void f() {
        d("publicscreen_translation_report_click");
    }

    public final void g() {
        d("publicscreen_translation_translate_click");
    }

    public final void h() {
        d("publicscreen_translation_popups_show");
    }
}
