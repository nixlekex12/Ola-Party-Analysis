package com.yy.hiyo.channel.component.familygroup.setting;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_manage_click").p("user_identity", r4));
    }

    public final void b(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_manage_sort_click").p("user_identity", r4);
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r6.p("family_member_manage", r7));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void c(@NotNull String r4, @NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        Intrinsics.checkNotNullParameter(r5, "uid");
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_set_click").p("user_identity", r4).p("managed_user_uid", r5);
        if (r6 == false) goto L5;
        String r8 = "0";
    L6:
        i.O(r7.p("family_member_manage", r8));
        return;
    L5:
        r8 = "1";
        goto L6
    }

    public final void d(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "uid");
        Intrinsics.checkNotNullParameter(r5, "followState");
        Intrinsics.checkNotNullParameter(r6, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "follow_button_click").p("family_memberlist_uid", r4).p("follow_state", r5).p("user_identity", r6));
    }

    public final void e(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "uid");
        Intrinsics.checkNotNullParameter(r5, "followState");
        Intrinsics.checkNotNullParameter(r6, "roleType");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_memberlist_show").p("family_memberlist_uid", r4).p("follow_state", r5).p("user_identity", r6).p("from_source", r7));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_incactive_member_click").p("user_identity", r4));
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_incactive_member_show").p("user_identity", r4));
    }

    public final void h(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "uid");
        Intrinsics.checkNotNullParameter(r5, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "remove_click").p("managed_user_uid", r4).p("user_identity", r5));
    }

    public final void i(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_sort_button_click").p("user_identity", r4));
    }

    public final void j(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_sort_button_show").p("user_identity", r4));
    }

    public final void k(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "roleType");
        Intrinsics.checkNotNullParameter(r5, "sortType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "member_sort_click").p("user_identity", r4).p("family_member_sort", r5));
    }
}
