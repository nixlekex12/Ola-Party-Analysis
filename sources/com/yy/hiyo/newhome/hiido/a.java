package com.yy.hiyo.newhome.hiido;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.hiido.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C2190a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[HomeNaviType.CHAT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[HomeNaviType.ME.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    private final String a(HomeNaviType r2) {
        int r3 = C2190a.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        return "room_tab_click_v5";
    L5:
        if (r3 != 2) goto L7;
        return "game_tab_click_v5";
    L7:
        if (r3 != 3) goto L9;
        return "discover_tab_click_v5";
    L9:
        if (r3 != 4) goto L11;
        return "message_tab_click_v5";
    L11:
        if (r3 == 5) goto L13;
        return "";
    L13:
        return "me_tab_click_v5";
    }

    public final void b(@NotNull HomeNaviType r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", a(r4));
        if (r5 < 0) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("if_red_point", r6);
        if (r4 != HomeNaviType.DISCOVER) goto L9;
        r7.p("discover_tab_source", "0");
    L9:
        i.O(r7);
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "discover_tab_show_v5").p("discover_tab_source", "0"));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131203").p("function_id", "bubble_click").p("bubble_content_id", r4));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131203").p("function_id", "bubble_content_id").p("bubble_content_id", r4));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131203").p("function_id", "ug_sign_click").p("from_source", r4));
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131203").p("function_id", "ug_sign_impr").p("from_source", r4));
    }
}
