package com.yy.hiyo.channel.plugins.chat.theme;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.themeroom.ThemeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    private final com.yy.yylite.commonbase.hiido.a k() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void l(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        com.yy.yylite.commonbase.hiido.i.O(r2.p("function_id", r3));
    }

    private final String v(int r2) {
        if (r2 != ThemeType.ThemeType_CoCreate.getValue()) goto L5;
        return "1";
    L5:
        return "0";
    }

    public final void a(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "get_theme_card_but_click");
    }

    public final void b(@NotNull String r4, int r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r8 = k().p("gid", "10").p("room_id", r4).p("id", String.valueOf(r5)).p("type", v(r6));
        if (r7 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("state", r9);
        Intrinsics.checkNotNullExpressionValue(r10, "event()\n                … (isOpened) \"1\" else \"0\")");
        l(r10, "levitatin_ball_click");
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void c(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "open_button_click");
    }

    public final void d(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "open_now_but_click");
    }

    public final void e(int r4, @NotNull com.yy.hiyo.channel.base.service.j r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "channel");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r5.e()).p("theme_id", String.valueOf(r4)).p("user_role", String.valueOf(r5.t3().d4())).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "over_theme_but_click");
    }

    public final void f(@NotNull String r4, int r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r8 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5));
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("click_type", r9).p("type", v(r7));
        Intrinsics.checkNotNullExpressionValue(r10, "event()\n                …hemeType2Type(themeType))");
        l(r10, "over_theme_second_popup_click");
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void g(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "theme_card_share_layer_click");
    }

    public final void h(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = k().p("gid", "10").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n                …     .put(\"room_id\", cid)");
        l(r5, "theme_entrance_click");
    }

    public final void i(@NotNull com.yy.hiyo.channel.base.service.j r4, int r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r8 = k().p("gid", "10").p("room_id", r4.e()).p("theme_id", String.valueOf(r5));
        if (r6 == false) goto L5;
        String r9 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("model_status", r9).p("user_role", String.valueOf(r4.t3().d4())).p("type", v(r7));
        Intrinsics.checkNotNullExpressionValue(r10, "event()\n                …hemeType2Type(themeType))");
        l(r10, "theme_room_layer_click");
        return;
    L5:
        r9 = "1";
        goto L6
    }

    public final void j(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "theme_send_but_click");
    }

    public final void m(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "get_theme_card_but_show");
    }

    public final void n(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "open_now_but_show");
    }

    public final void o(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "over_theme_second_popup_show");
    }

    public final void p(@NotNull String r4, int r5, int r6, int r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r9 = k().p("gid", "10").p("room_id", r4).p("id", String.valueOf(r5)).p("type", v(r6));
        if (r8 == false) goto L5;
        String r10 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("state", r10).p(RemoteMessageConst.FROM, String.valueOf(r7));
        Intrinsics.checkNotNullExpressionValue(r11, "event()\n                …    .put(\"from\", \"$from\")");
        l(r11, "list_show");
        return;
    L5:
        r10 = "0";
        goto L6
    }

    public final void q(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "theme_card_share_layer_show");
    }

    public final void r(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r5 = k().p("gid", "10").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n                …     .put(\"room_id\", cid)");
        l(r5, "theme_entrance_show");
    }

    public final void s(@NotNull String r4, int r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r8 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5));
        if (r6 == false) goto L5;
        String r9 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("model_status", r9).p("type", v(r7));
        Intrinsics.checkNotNullExpressionValue(r10, "event()\n                …hemeType2Type(themeType))");
        l(r10, "theme_room_layer_show");
        return;
    L5:
        r9 = "1";
        goto L6
    }

    public final void t(@NotNull com.yy.hiyo.channel.base.service.j r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.yylite.commonbase.hiido.a r6 = k().p("gid", "10").p("room_id", r4.e()).p("user_role", String.valueOf(r4.t3().d4()));
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("open_status", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n                … (isOpened) \"1\" else \"0\")");
        l(r8, "theme_room_popup_show");
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void u(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = k().p("gid", "10").p("room_id", r4).p("theme_id", String.valueOf(r5)).p("type", v(r6));
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n                …hemeType2Type(themeType))");
        l(r7, "theme_send_but_show");
    }
}
