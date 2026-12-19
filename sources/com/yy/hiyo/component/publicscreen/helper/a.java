package com.yy.hiyo.component.publicscreen.helper;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n                .eventId(EVENT_ID)");
        return r0;
    }

    private final String b(int r2) {
        if (r2 != 11) goto L5;
        return "3";
    L5:
        if (r2 != 200) goto L7;
    L14:
        return "2";
    L7:
        if (r2 == 300) goto L14;
        switch(r2) {
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            default: goto L9;
        };
    L9:
        switch(r2) {
            case 100: goto L14;
            case 101: goto L14;
            case 102: goto L14;
            case 103: goto L14;
            default: goto L10;
        };
    L10:
        return "1";
    L11:
        return "5";
    L12:
        return "6";
    L13:
        return "4";
    }

    @JvmStatic
    public static final void c(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        a r0 = a;
        i.O(r0.a().p("function_id", "screen_fledglinguser_click").p("room_type", r0.b(r4)).p("gid", r5));
    }

    @JvmStatic
    public static final void d(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        a r0 = a;
        i.O(r0.a().p("function_id", "screen_fledglinguser_show").p("room_type", r0.b(r4)).p("gid", r5));
    }
}
