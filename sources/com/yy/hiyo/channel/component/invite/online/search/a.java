package com.yy.hiyo.channel.component.invite.online.search;

import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static j b;

    static {
        a = new a();
    }

    private a() {
    }

    private final String b() {
        j r0 = b;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        String r3 = r2.getPluginId();
    L10:
        if (r3 != null) goto L13;
        return "0";
    L13:
        return r3;
    L9:
        r3 = null;
        goto L10
    }

    private final com.yy.yylite.commonbase.hiido.a c(String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3).p("gid", b());
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(EVENT_I…d).put(KEY_GID, getGid())");
        return r4;
    }

    @Nullable
    public final j a() {
        return b;
    }

    public final void d() {
        i.O(c("search_result_invite_mic_click"));
    }

    public final void e() {
        i.O(c("search_no_result_show"));
    }

    public final void f() {
        i.O(c("search_result_show"));
    }

    public final void g() {
        i.O(c("finish_search_click"));
    }

    public final void h() {
        i.O(c("online_list_search_icon_click"));
    }

    public final void i() {
        i.O(c("online_list_search_icon_show"));
    }

    public final void j() {
        i.O(c("search_result_user_info_click"));
    }

    public final void k(@Nullable j r1) {
        b = r1;
    }
}
