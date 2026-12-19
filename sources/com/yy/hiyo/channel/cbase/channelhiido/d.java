package com.yy.hiyo.channel.cbase.channelhiido;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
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

    public final void a(@Nullable String r3, int r4) {
        i("float_more_click", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4))}));
    }

    public final void b(@Nullable String r3, int r4) {
        i("float_more_show", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4))}));
    }

    public final void c(@Nullable String r3, int r4, long r5) {
        i("img_paidlive_card_click", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4)), o.a("recive_user_uid", String.valueOf(r5))}));
    }

    public final void d(@Nullable String r3, int r4, long r5) {
        i("img_paidlive_card_show", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4)), o.a("recive_user_uid", String.valueOf(r5))}));
    }

    public final void e(@Nullable String r3, int r4) {
        i("invitation_click", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4))}));
    }

    public final void f(@Nullable String r3, int r4) {
        i("invitation_show", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", String.valueOf(r4))}));
    }

    public final void g(@Nullable String r3) {
        i("paidlist_entrance_click", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", "1")}));
    }

    public final void h(@Nullable String r3) {
        i("paidlist_entrance_show", j0.k(new Pair[]{o.a("cid", String.valueOf(r3)), o.a("live_type", "1")}));
    }

    public final void i(@NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "functionId");
        Intrinsics.checkNotNullParameter(r4, "params");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").e(r3).q(r4));
    }

    public final void j() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_page_person_entra_click"));
    }

    public final void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_page_price_entra_click"));
    }

    public final void l(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_page_personpanel_button_click").p("person_level", String.valueOf(r4)));
    }

    public final void m(@NotNull String r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60131029");
        if (r6 == false) goto L5;
        String r2 = "paidlive_confirmbutton_click";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("function_id", r2).p("cid", r5);
        String r0 = "1";
        if (r7 == false) goto L9;
        String r9 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("switch_state", r9);
        if (r6 == true) goto L14;
        r0 = "2";
    L14:
        i.O(r10.p("live_type", r0));
        return;
    L9:
        r9 = "2";
        goto L10
    L5:
        r2 = "paidlive_startbutton_click";
        goto L6
    }

    public final void n(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "watch_free_over_page_click").p("cid", r5));
    }

    public final void o(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "watch_free_over_page_show").p("cid", r5));
    }

    public final void p(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "watch_free_img_click").p("cid", r5));
    }

    public final void q(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "watch_free_img_show").p("cid", r5));
    }

    public final void r(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Pair[] r1 = new Pair[2];
        r1[0] = o.a("cid", r3);
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        r1[1] = o.a("live_type", r5);
        i("paidlive_income_switch_click", j0.k(r1));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void s(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_room_page_pricepanel_button_click").p("price_level", String.valueOf(r4)));
    }

    public final void t(@NotNull String r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "paidlive_setting_page_show").p("cid", r5);
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        i.O(r8.p("live_type", r9).p(RemoteMessageConst.FROM, String.valueOf(r7)));
        return;
    L5:
        r9 = "2";
        goto L6
    }

    public final void u(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "paidlive_entrance_click").p("cid", r5);
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        i.O(r7.p("live_type", r8));
        return;
    L5:
        r8 = "2";
        goto L6
    }

    public final void v(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "paidlive_entrance_show").p("cid", r5);
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        i.O(r7.p("live_type", r8));
        return;
    L5:
        r8 = "2";
        goto L6
    }
}
