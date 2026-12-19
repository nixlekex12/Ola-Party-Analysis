package com.yy.hiyo.channel.plugins.family.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60133114");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void A() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_post_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…N_ID, \"family_post_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void B(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_ranking_click").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…     .put(KEY_ROLE, role)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void C() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_set");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…UNCTION_ID, \"family_set\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void D(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_share").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put… .put(KEY_ROLE, roleType)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void E(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "familyId");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "party_room_join_family_pop_join_click").p("Family_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…ut(\"Family_id\", familyId)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void F(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "familyId");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "party_room_join_family_pop_show").p("Family_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…ut(\"Family_id\", familyId)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void G(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_open_game_click").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put… .put(KEY_ROLE, roleType)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void H(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_party_show").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put… .put(KEY_ROLE, roleType)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void I(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_party_click").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put… .put(KEY_ROLE, roleType)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void J(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "fid");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "famil_vault_entrance").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("cid", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n                …         .put(\"cid\", fid)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void b() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_level_medal_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…amily_level_medal_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "creat_family_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…ID, \"creat_family_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void d() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "creat_family_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…_ID, \"creat_family_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "fid");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "enter_family_click").p("Family_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "fid");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "enter_family_show").p("Family_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void g(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "discover_family_click").p("family_level", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…level\", level.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void h(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "discover_family_join_click").p("family_level", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…level\", level.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void i() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "discover_family_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…, \"discover_family_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void j() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_join_activity_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…ily_join_activity_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void k(boolean r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "Party_sidebar_group_activity_show");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("if_family", r6).p("Family_id", r5);
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void l() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_more_activity_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…ily_more_activity_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void m(boolean r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "Party_sidebar_group_activity_more_click");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("if_family", r6).p("Family_id", r5);
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void n(boolean r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "Party_sidebar_group_activity_show");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("if_family", r6).p("Family_id", r5);
        Intrinsics.checkNotNullExpressionValue(r7, "event()\n            .put…   .put(\"Family_id\", fid)");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void o(boolean r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "party_room_family_click");
        if (r4 == false) goto L5;
        String r7 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("Family_room_type", r7).p("room_id", r5).p("gid", r6);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n            .put…         .put(\"gid\", gid)");
        com.yy.appbase.extensions.e.b(r8);
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void p(boolean r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "party_room_family_show");
        if (r4 == false) goto L5;
        String r7 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("Family_room_type", r7).p("room_id", r5).p("gid", r6);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n            .put…         .put(\"gid\", gid)");
        com.yy.appbase.extensions.e.b(r8);
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void q() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_group_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…_ID, \"family_group_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void r() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_activity_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put… \"family_activity_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void s() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_activity_more");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…, \"family_activity_more\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void t() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_activity_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…, \"family_activity_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void u(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "action");
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_bottom_button_click").p("family_bottom_button", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…y_bottom_button\", action)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void v(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "family_level_click").p("user_identity", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…     .put(KEY_ROLE, role)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void w() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_member_add");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…_ID, \"family_member_add\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void x() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_member_more");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…ID, \"family_member_more\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void y(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r6 = a().p("function_id", "family_information_show").p("source_family_information", r4).p("user_identity", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…     .put(KEY_ROLE, role)");
        com.yy.appbase.extensions.e.b(r6);
    }

    public final void z() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "family_post_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…_ID, \"family_post_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }
}
