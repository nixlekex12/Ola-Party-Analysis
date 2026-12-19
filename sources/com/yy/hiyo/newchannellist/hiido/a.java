package com.yy.hiyo.newchannellist.hiido;

import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.c1;
import com.yy.base.utils.network.g;
import com.yy.hiyo.newchannellist.j;
import com.yy.hiyo.newchannellist.l;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.c;
import com.yy.hiyo.newchannellist.v5.listui.holder.r;
import com.yy.hiyo.newchannellist.z;
import com.yy.yylite.commonbase.hiido.i;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.TopTabType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new a();
        b = "guide_tag_id";
    }

    private a() {
    }

    private final void s(com.yy.hiyo.channel.module.recommend.base.channelhiido.a r9, l r10) {
        String r0 = r9.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "bean.toString()");
        String r1 = u(r0);
        if (r9.k() > 2000) goto L5;
    L7:
        boolean r2 = false;
    L8:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_content_show").p("content_show", r1).p("room_high", r9.i());
        if (r9.D() == false) goto L11;
        String r4 = String.valueOf(r9.c());
    L12:
        com.yy.yylite.commonbase.hiido.a r5 = r3.p("content_type_id", r4);
        String r6 = b;
        String r7 = "2";
        if (r9.B() == false) goto L15;
        String r8 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.a r11 = r5.p(r6, r8).p("room_show_high", r9.j()).p("token", r9.z()).p("tab_id", r9.x()).p("server_module_id", r9.w()).p("first_level_tab", r9.f()).p("second_level_tab", r9.v()).p("icon_style", r9.h()).p("nation_code", r9.n()).p("gid", r9.g()).p("radio_model", r9.r()).p("live_type", r9.a()).p("turn_info", r9.d()).p("party_enter_source", r9.p()).p("empty_seat", String.valueOf(r9.e())).p("online_numbers", String.valueOf(r9.o())).p("room_cover", String.valueOf(r10.i())).p("recommend_tag_type", String.valueOf(r10.v())).p("page_level_id", "1").p("module_type", String.valueOf(a(r10))).p("room_distribute_type", String.valueOf(r9.s())).p("num_id", r9.q().toString());
        String r12 = "0";
        if (r9.A() == false) goto L19;
        String r13 = "1";
    L20:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("is_cool_start", r13);
        if (r9.M == false) goto L23;
        String r15 = "1";
    L24:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("if_screen", r15).p("room_id", r9.t());
        if (r2 == true) goto L28;
        r7 = "1";
    L28:
        com.yy.yylite.commonbase.hiido.a r17 = r16.p("room_tag_type", r7);
        if (r2 == false) goto L31;
        r12 = String.valueOf(r9.k() - AdError.SERVER_ERROR_CODE);
    L31:
        com.yy.yylite.commonbase.hiido.a r18 = r17.p("room_level_tag", r12);
        Intrinsics.checkNotNullExpressionValue(r18, "obtain().eventId(\"200288…000).toString() else \"0\")");
        int r19 = r9.N;
        if (r19 == (-1)) goto L35;
        r18.p("banner_id", String.valueOf(r19));
    L35:
        if ((r10 instanceof c) == false) goto L37;
        c r110 = (c) r10;
        r18.p("act_id", r110.H());
        r18.q(com.yy.hiyo.cactivity.base.bean.b.c(r110.G().act_info));
    L37:
        i.O(r18);
        m.o();
        return;
    L23:
        r15 = "0";
        goto L24
    L19:
        r13 = "0";
        goto L20
    L15:
        r8 = "2";
        goto L16
    L11:
        r4 = "";
        goto L12
    L5:
        if (r9.k() > 2200) goto L7;
        r2 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        if ((r2 instanceof com.yy.hiyo.newchannellist.a) == false) goto L5;
    L19:
        return 17;
    L5:
        if ((r2 instanceof com.yy.hiyo.newchannellist.b) == true) goto L19;
        if ((r2 instanceof r) == false) goto L11;
        return 18;
    L11:
        if ((r2 instanceof j) == false) goto L16;
        if (((j) r2).a().i() == false) goto L16;
        return 19;
    L16:
        if ((r2 instanceof com.yy.hiyo.newchannellist.v5.listui.holder.b) == false) goto L18;
        return 20;
    L18:
        return 1;
    }

    public final int b(int r3) {
        if (r3 != ECategory.EMyOwnChannel.getValue()) goto L6;
        return 3;
    L6:
        if (r3 != ECategory.ERecommend.getValue()) goto L9;
        return 1;
    L9:
        if (r3 != ECategory.EPickMe.getValue()) goto L12;
        return 9;
    L12:
        if (r3 != ECategory.EKTV.getValue()) goto L15;
        return 10;
    L15:
        if (r3 != ECategory.EGame.getValue()) goto L18;
        return 2;
    L18:
        if (r3 != ECategory.EBBSTopic.getValue()) goto L21;
        return 4;
    L21:
        if (r3 != ECategory.ERadio.getValue()) goto L24;
        return 5;
    L24:
        if (r3 != ECategory.ENearby.getValue()) goto L27;
        return 6;
    L27:
        if (r3 != ECategory.EChat.getValue()) goto L30;
        return 8;
    L30:
        if (r3 != ECategory.GCC.getValue()) goto L33;
        return 11;
    L33:
        if (r3 != ECategory.EMultiVideo.getValue()) goto L36;
        return 12;
    L36:
        if (r3 != ECategory.EShowRrecTag.getValue()) goto L39;
        return 5;
    L39:
        if (r3 != ECategory.EShowGlobalLive.getValue()) goto L42;
        return 5;
    L42:
        if (r3 != ECategory.EGlobalChannel.getValue()) goto L45;
        return 13;
    L45:
        if (r3 != ECategory.EFamilyChannel.getValue()) goto L47;
        return 14;
    L47:
        return 0;
    }

    public final void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "friends_in_room_btn_click"));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "friends_in_room_btn_show"));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "code");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "nearby_second_menu_click").p("nearby_second_menu", r4));
    }

    public final void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "nearby_second_menu_show"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_button_show"));
    }

    public final void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_button_click"));
    }

    public final void i() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "search_button_click"));
    }

    public final void j() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "search_button_show"));
    }

    public final void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_list_show_v5"));
    }

    public final void l(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "slide_down_refresh").p("second_level_tab", String.valueOf(r4)));
    }

    public final void m(long r9, int r11, @NotNull String r12, @NotNull l r13, int r14, @NotNull Map<String, String> r15) {
        Intrinsics.checkNotNullParameter(r12, "cid");
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r15, "hiidoExtra");
        if ((r13 instanceof z) == false) goto L5;
        long r0 = ((z) r13).O();
    L6:
        int r4 = 0;
        if (r0 > 2000) goto L9;
    L11:
        boolean r2 = false;
    L12:
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "content_click").p("second_level_tab", String.valueOf(r9)).p("room_distribute_type", String.valueOf(r13.k())).p("num_id", String.valueOf(r11)).p("module_type", String.valueOf(a(r13))).p("room_cover", String.valueOf(r13.i())).p("room_id", r12).p("first_level_tab", String.valueOf(TopTabType.TOP_TAB_TYPE_V5.getValue())).p("second_level_tab", String.valueOf(r9)).p("tab_id", String.valueOf(r14)).p("gid", r13.l()).p("online_numbers", String.valueOf(r13.q())).p("nation_code", r13.o()).p("empty_seat", String.valueOf(r13.j())).p("token", r13.z()).p("recommend_tag_type", String.valueOf(r13.v()));
        if (r2 == false) goto L15;
        String r16 = "2";
    L16:
        com.yy.yylite.commonbase.hiido.a r17 = r10.p("room_tag_type", r16);
        if (r2 == false) goto L19;
        String r18 = String.valueOf(r0 - ((long) AdError.SERVER_ERROR_CODE));
    L20:
        com.yy.yylite.commonbase.hiido.a r19 = r17.p("room_level_tag", r18).q(r15);
        if ((r13 instanceof com.yy.hiyo.newchannellist.a) == false) goto L24;
        r19.p("banner_id", String.valueOf(((com.yy.hiyo.newchannellist.a) r13).G()));
    L24:
        if ((r13 instanceof com.yy.hiyo.newchannellist.b) == false) goto L30;
        StringBuilder r110 = new StringBuilder();
        r110.append("");
        com.yy.hiyo.newchannellist.a r111 = ((com.yy.hiyo.newchannellist.b) r13).G();
        if (r111 == null) goto L28;
        r4 = r111.G();
    L28:
        r110.append(r4);
        r19.p("banner_id", r110.toString());
    L30:
        if ((r13 instanceof c) == false) goto L32;
        r19.p("act_id", ((c) r13).H());
    L32:
        i.O(r19);
        return;
    L19:
        r18 = "0";
        goto L20
    L15:
        r16 = "1";
        goto L16
    L9:
        if (r0 > 2200) goto L11;
        r2 = true;
        goto L12
    L5:
        r0 = 5;
        goto L6
    }

    public final void n(long r4, int r6, int r7, @NotNull l r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        r0.e0(r8.g());
        r0.n0(r8.A());
        r0.H(r8.h());
        r0.T(r8.n());
        r0.m0(r8.z());
        r0.j0(String.valueOf(r6));
        r0.K(String.valueOf(TopTabType.TOP_TAB_TYPE_V5.getValue()));
        r0.h0(String.valueOf(r4));
        r0.X(r8.o());
        r0.L(r8.l());
        if ((r8 instanceof com.yy.hiyo.newchannellist.m) == true) goto L5;
        String r5 = "";
    L9:
        r0.c0(r5);
        r0.E(String.valueOf(r8.e()));
        r0.J(r8.j());
        r0.Y(r8.q());
        r0.W(String.valueOf(a.a(r8)));
        r0.d0(r8.k());
        r0.b0(String.valueOf(r7));
        int r9 = 0;
        if (r8.k() != EventTracking.EVENT_TRACKING_COLD_BOOST.getValue()) goto L12;
        boolean r10 = true;
    L13:
        r0.F(r10);
        r0.M = r8.x();
        if ((r8 instanceof z) == false) goto L17;
        r0.S((int) ((z) r8).O());
    L17:
        if ((r8 instanceof com.yy.hiyo.newchannellist.a) == false) goto L20;
        r0.N = ((com.yy.hiyo.newchannellist.a) r8).G();
    L20:
        if ((r8 instanceof com.yy.hiyo.newchannellist.b) == false) goto L25;
        com.yy.hiyo.newchannellist.a r11 = ((com.yy.hiyo.newchannellist.b) r8).G();
        if (r11 == null) goto L24;
        r9 = r11.G();
    L24:
        r0.N = r9;
    L25:
        s(r0, r8);
        return;
    L12:
        r10 = false;
        goto L13
    L5:
        if (r8.A() == false) goto L7;
        r5 = "1";
        goto L9
    L7:
        r5 = "2";
        goto L9
    }

    public final void o(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "second_level_tab_click").p("second_level_tab", String.valueOf(r4)));
    }

    public final void p(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "second_level_tab_slide").p("second_level_tab", String.valueOf(r4)));
    }

    public final void q() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_second_menu_click"));
    }

    public final void r() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_second_menu_show"));
    }

    public final void t(@NotNull String r5, long r6, boolean r8, long r9) {
        Intrinsics.checkNotNullParameter(r5, "key");
        boolean r0 = g.N(com.yy.base.g.b);
        if (r8 == true) goto L6;
        m.d("HomeHiidoUtils", "request: %s, error: %s!", new Object[]{r5, String.valueOf(r9)});
    L6:
        if (c1.d() == false) goto L16;
        if (r8 == false) goto L9;
    L13:
        if (r8 == false) goto L15;
        r9 = 0;
    L15:
        String r10 = String.valueOf(r9);
    L12:
        i.I(r5, r6, r10);
        return;
    L9:
        if (com.yy.hiyo.proto.r.o().v() == false) goto L11;
        if (r0 == true) goto L13;
    L11:
        r10 = "250";
        goto L12
    }

    @NotNull
    public final String u(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "token");
        String r0 = URLEncoder.encode(r4, "UTF-8");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "encode(token, \"UTF-8\")");     // Catch: Exception -> L5
        return r0;
    L5:
        e = move-exception;
        m.l("HomeHiidoUtils", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return r4;
    }
}
