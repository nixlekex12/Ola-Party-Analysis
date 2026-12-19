package com.yy.appbase.thirdreport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    private final ThirdTrackEvent.Platform a;

    @NotNull
    private final ThirdTrackEvent.Platform b;

    @NotNull
    private final ThirdTrackEvent.Platform c;

    @NotNull
    private final List<a> d;

    public c() {
        ThirdTrackEvent.Platform r7 = ThirdTrackEvent.Platform.AF;
        this.a = r7;
        this.b = r7;
        this.c = ThirdTrackEvent.Platform.All;
        this.d = r.p(new a[]{new a(r7, "20028823", r.p(new b[]{new b("enter_room", "shouye_enter_room"), new b("content_click", "shouye_content_click"), new b("second_level_tab_click", "shouye_second_level_tab_click"), new b("game_second_menu_click", "shouye_game_second_menu_click"), new b("create_room_button_click", "shouye_create_room_button_click"), new b("search_button_click", "shouye_search_button_click"), new b("create_room_start_click", "create_room_start_click"), new b("create_room_succ", "create_room_succ"), new b("into_room_click", "space_into_room_click"), new b("seat_click", "space_seat_click"), new b("householder_follow_click", "space_householder_follow_click"), new b("avatar_follow_click", "space_avatar_follow_click"), new b("go_space_click", "space_go_space_click"), new b("space_ride_click", "space_ride_click"), new b("soloshow_page_button_click", "space_soloshow_page_button_click"), new b("gift_button_click", "2Droom_gift_button_click"), new b("gift_donate_back", "2Droom_gift_donate_back"), new b("gold_lack_show", "2Droom_gold_lack_show"), new b("cont_gift_but_show", "2Droom_cont_gift_but_show"), new b("cont_gift_back", "2Droom_cont_gift_back")}), false, 8, null), new a(r7, "60131092", r.p(new b[]{new b("fitting_buy_click", "3Droom_fitting_buy_click"), new b("goods_details_buy_click", "3Droom_goods_details_buy_click"), new b("shopping_buy_click", "3Droom_shopping_buy_click")}), false, 8, null), new a(r7, "60131032", r.p(new b[]{new b("interact_panel_prop_give_click", "3Droom_interact_panel_prop_give_click"), new b("combe_click", "3Droom_combe_click")}), false, 8, null), new a(r7, "60131030", r.p(new b[]{new b("desk_start_click", "space_desk_start_click"), new b("start_again_click", "space_start_again_click")}), false, 8, null)});
    }

    public final boolean a(@NotNull com.yy.yylite.commonbase.hiido.a r9) {
        Intrinsics.checkNotNullParameter(r9, "event");
        List<a> r0 = this.d;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (Intrinsics.c(((a) r3).a(), r9.h()) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
        boolean r5 = false;
    L10:
        if (r4.hasNext() == false) goto L24;
        a r6 = (a) r4.next();
        String r7 = r9.i().get("function_id");
        Iterator<T> r8 = r6.b().iterator();
    L12:
        HashMap r10 = null;
        if (r8.hasNext() == false) goto L17;
        Object r11 = r8.next();
        if (Intrinsics.c(((b) r11).a(), r7) == false) goto L12;
    L18:
        b r12 = (b) r11;
        if (r12 == null) goto L10;
        if (r6.c() == false) goto L23;
        r10 = new HashMap(r9.i());
    L23:
        h.a.g(r6.d(), new ThirdTrackEvent(r12.b(), r10));
        r5 = true;
        goto L10
    L17:
        r11 = null;
        goto L18
    L24:
        return r5;
    }
}
