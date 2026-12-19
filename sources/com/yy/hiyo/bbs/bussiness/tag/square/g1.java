package com.yy.hiyo.bbs.bussiness.tag.square;

import com.huawei.hms.push.HmsMessageService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 {

    @NotNull
    public static final g1 a = null;

    static {
        a = new g1();
    }

    private g1() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@NotNull String r5, @NotNull String r6, long r7, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r9, "name");
        if (r7 < 10000) goto L6;
        r9 = String.valueOf(r7);
    L6:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "aggregate_card_click").p("module_name", r5).p("token", r6).p("originators_uid", r9).p("recommended_banner_type", "5"));
    }

    public final void c(@NotNull String r5, @NotNull String r6, int r7, long r8) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "aggregate_bit_card_show").p("module_name", r5).p("token", r6).p("num_id", String.valueOf(r7)).p("originators_uid", String.valueOf(r8)));
    }

    public final void d(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "aggregate_more_click").p("module_name", r5).p("token", r6).p("recommended_banner_type", "5"));
    }

    public final void e(@NotNull String r5, @NotNull String r6, int r7, long r8) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_recommend_card_show").p("module_name", r5).p("token", r6).p("num_id", String.valueOf(r7)).p("send_post_uid", String.valueOf(r8)));
    }

    public final void f(@NotNull String r5, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_recommend_close_click").p("module_name", r5).p("token", r6).p("send_post_uid", String.valueOf(r7)));
    }

    public final void g(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_recommend_more_click").p("module_name", r5).p("token", r6));
    }

    public final void h(@NotNull String r5, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_recommend_user_click").p("module_name", r5).p("token", r6).p("send_post_uid", String.valueOf(r7)));
    }

    public final void i(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r7, "tagId");
        Intrinsics.checkNotNullParameter(r8, "subjectId");
        Intrinsics.checkNotNullParameter(r9, "tabType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "hot_tag_click").p("module_name", r5).p("token", r6).p("tag_id", r7).p(HmsMessageService.SUBJECT_ID, r8).p("tab_type", r9));
    }

    public final void j(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r7, "tagId");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "hot_tag_module_show").p("module_name", r5).p("token", r6).p("tag_id", r7));
    }

    public final void k(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r7, "subjectId");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "hot_tag_more_click").p("module_name", r5).p(HmsMessageService.SUBJECT_ID, r7).p("token", r6));
    }

    public final void l(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r7, "moduleType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "nearby_more_click").p("module_name", r5).p("token", r6).p("module_type", r7));
    }

    public final void m(@NotNull String r5, @NotNull String r6, int r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r10, "moduleType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "nearby_user_card_show").p("module_name", r5).p("token", r6).p("num_id", String.valueOf(r7)).p("send_post_uid", String.valueOf(r8)).p("module_type", r10));
    }

    public final void n(@NotNull String r5, @NotNull String r6, long r7, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        Intrinsics.checkNotNullParameter(r9, "moduleType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "nearby_user_click").p("module_name", r5).p("token", r6).p("send_post_uid", String.valueOf(r7)).p("module_type", r9));
    }

    public final void o(@NotNull String r5, @NotNull String r6, int r7, long r8) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "square_mid_discover_card_show").p("module_name", r5).p("token", r6).p("num_id", String.valueOf(r7)).p("send_post_uid", String.valueOf(r8)));
    }

    public final void p(@NotNull String r5, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "square_mid_discover_click").p("module_name", r5).p("token", r6).p("send_post_uid", String.valueOf(r7)));
    }

    public final void q(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "moduleName");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "square_mid_discover_more_click").p("module_name", r5).p("token", r6));
    }
}
