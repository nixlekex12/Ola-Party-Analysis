package com.yy.hiyo.channel.component.channellist;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    private final String a() {
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        String r3 = r2.getPluginId();
    L10:
        if (r3 != null) goto L13;
        return "";
    L13:
        return r3;
    L9:
        r3 = null;
        goto L10
    }

    private final String b(String r2) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L11;
        j r3 = r0.tm(r2);
        if (r3 == null) goto L11;
        d1 r4 = r3.t3();
        if (r4 == null) goto L11;
        String r5 = Integer.valueOf(r4.d4()).toString();
        if (r5 == null) goto L11;
        return r5;
    L11:
        return "";
    }

    private final String c(String r2) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L13;
        j r3 = r0.tm(r2);
        if (r3 == null) goto L13;
        y r4 = r3.x();
        if (r4 == null) goto L13;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.firstType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    private final String d(String r2) {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L13;
        j r3 = r0.tm(r2);
        if (r3 == null) goto L13;
        y r4 = r3.x();
        if (r4 == null) goto L13;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        Integer r7 = Integer.valueOf(r6.secondType);
    L15:
        return String.valueOf(r7);
    L13:
        r7 = null;
        goto L15
    }

    public final void e(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "channel_sidebar_invite_click").p("room_id", r4).p("user_role", b(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…ole\", getRole(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void f(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "channel_sidebar_member_list_click").p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…put(\"room_id\", channelId)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void g(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "channel_sidebar_set_click").p("room_id", r4).p("user_role", b(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…ole\", getRole(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void h(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "channel_sidebar_show").p("room_id", r4).p("user_role", b(r4)).p("themeone_id", c(r4)).p("themetwo_id", d(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…, getThemeTwo(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void i(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "Party_sidebar_channel_show").p("gid", a()).p("room_id", r4).p("user_role", b(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…ole\", getRole(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void j(@Nullable String r4, boolean r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "Party_sidebar_enter_channel_click").p("gid", a()).p("room_id", r4).p("user_role", b(r4));
        if (r5 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r7.p("if_family", r8).p("Family_id", r6);
        Intrinsics.checkNotNullExpressionValue(r9, "buildHiidoEvent(TIP_PART…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r9);
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public final void k(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "party__data__show").p("gid", a()).p("room_id", r4).p("user_role", b(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…ole\", getRole(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void l(@Nullable String r4, boolean r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "Party_sidebar_show").p("gid", a()).p("room_id", r4).p("user_role", b(r4));
        if (r5 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r7.p("if_family", r8).p("Family_id", r6);
        Intrinsics.checkNotNullExpressionValue(r9, "buildHiidoEvent(TIP_PART…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r9);
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public final void m(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "Party_sidebar_set_Click").p("gid", a()).p("room_id", r4).p("user_role", b(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(TIP_PART…ole\", getRole(channelId))");
        com.yy.appbase.extensions.e.b(r5);
    }
}
