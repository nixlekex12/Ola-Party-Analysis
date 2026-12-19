package com.yy.hiyo.channel.module.recommend.discoverychannel;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    public final void b(@Nullable String r5, @Nullable String r6) {
        String r0 = String.valueOf(((n) ServiceManagerProxy.getService(n.class)).a().getFromSource());
        com.yy.yylite.commonbase.hiido.a r1 = a("20028823");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "channel_card_button_click");
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r2.p("room_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("discoverd_group_source", r0);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("discover_channels_source", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void c(@Nullable String r5, @Nullable String r6) {
        String r0 = String.valueOf(((n) ServiceManagerProxy.getService(n.class)).a().getFromSource());
        com.yy.yylite.commonbase.hiido.a r1 = a("20028823");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "channel_card_click");
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r2.p("room_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("discoverd_group_source", r0);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("discover_channels_source", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void d(@Nullable String r5, @Nullable String r6) {
        String r0 = String.valueOf(((n) ServiceManagerProxy.getService(n.class)).a().getFromSource());
        com.yy.yylite.commonbase.hiido.a r1 = a("20028823");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "channel_card_show");
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r2.p("room_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("discoverd_group_source", r0);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("discover_channels_source", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void e(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "channel_label_icon_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("channel_label", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void f(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "channel_label_icon_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("channel_label", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void g(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "toggle_channel_label_tab");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("channel_label", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }
}
