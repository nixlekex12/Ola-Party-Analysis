package com.yy.hiyo.channel.component.invite.online;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    public static final o a = null;

    static {
        a = new o();
    }

    private o() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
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
    public static final void c(@Nullable String r3, @Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a.a().p("function_id", "invite_mike_click").p("gid", r3).p("room_id", r4));
    }

    @JvmStatic
    public static final void d(@Nullable String r3, @Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a.a().p("function_id", "quick_hello_click").p("gid", r3).p("room_id", r4));
    }

    @JvmStatic
    public static final void e() {
        com.yy.yylite.commonbase.hiido.i.O(a.a().p("function_id", "online_fledglinguser_close_click"));
    }

    @JvmStatic
    public static final void f(int r4, @NotNull String r5, @Nullable String r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        o r0 = a;
        com.yy.yylite.commonbase.hiido.i.O(r0.a().p("function_id", "r_users_click").p("room_type", r0.b(r4)).p("gid", r5).p("room_id", r6).p("r_users_uid", String.valueOf(r7)));
    }

    @JvmStatic
    public static final void g(int r4, @NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        o r0 = a;
        com.yy.yylite.commonbase.hiido.i.O(r0.a().p("function_id", "r_users_page_show").p("room_type", r0.b(r4)).p("gid", r5).p("room_id", r6).p("userRole", String.valueOf(r7)));
    }

    @JvmStatic
    public static final void h(int r4, @NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        o r0 = a;
        com.yy.yylite.commonbase.hiido.i.O(r0.a().p("function_id", "r_users_tab_click").p("room_type", r0.b(r4)).p("gid", r5).p("room_id", r6).p("userRole", String.valueOf(r7)));
    }

    @JvmStatic
    public static final void i(int r4, @NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        o r0 = a;
        com.yy.yylite.commonbase.hiido.i.O(r0.a().p("function_id", "r_users_tab_show").p("room_type", r0.b(r4)).p("gid", r5).p("room_id", r6).p("userRole", String.valueOf(r7)));
    }

    @JvmStatic
    public static final void j(@Nullable String r3, @Nullable String r4, int r5, boolean r6, long r7) {
        com.yy.yylite.commonbase.hiido.a r8 = a.a().p("function_id", "r_users_show").p("gid", r3).p("room_id", r4).p("r_users_num_id", String.valueOf(r5));
        if (r6 == false) goto L5;
        String r9 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("r_users_if_onmic", r9).p("r_users_uid", String.valueOf(r7)));
        return;
    L5:
        r9 = "1";
        goto L6
    }
}
