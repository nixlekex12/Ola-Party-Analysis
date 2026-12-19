package com.yy.hiyo.bbs.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;
    private static boolean b;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final String b(int r2) {
        return d.a.b(r2);
    }

    private final a0 c(int r2) {
        if (r2 == 10) goto L5;
        return null;
    L5:
        return ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).Z7();
    }

    private final com.yy.yylite.commonbase.hiido.a d(BasePostInfo r12, long r13, String r15, int r16, int r17, String r18) {
        a0 r2 = c(r16);
        Integer r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.b;
        String r5 = r2.c;
        int r6 = r2.a;
    L12:
        if (r12 == null) goto L16;
        Long r7 = r12.getCreatorUid();
        if (r7 == null) goto L16;
        long r8 = r7.longValue();
    L17:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", String.valueOf(r13)).p("follow_enter_type", r15);
        String r10 = "";
        if (r4 != null) goto L20;
        r4 = "";
    L20:
        com.yy.yylite.commonbase.hiido.a r1 = r9.p("post_id", r4).p("post_pg_source", b(r16));
        if (r5 != null) goto L23;
        r5 = "";
    L23:
        com.yy.yylite.commonbase.hiido.a r11 = r1.p("token", r5).p("send_post_uid", String.valueOf(r8));
        if (r12 == null) goto L27;
        String r14 = r12.getTagId();
        if (r14 == null) goto L27;
    L28:
        com.yy.yylite.commonbase.hiido.a r19 = r11.p("tag_id", r14).p("post_detail_pg_source", d.a.a(r6));
        if (r18 == null) goto L32;
        r10 = r18;
    L32:
        com.yy.yylite.commonbase.hiido.a r20 = r19.p("head_click_post_id", r10);
        if (r12 == null) goto L35;
        r3 = Integer.valueOf(r12.getRequestSource());
    L35:
        com.yy.yylite.commonbase.hiido.a r21 = r20.p("request_source", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r21, "obtain()\n               …requestSource.toString())");
        return r21;
    L27:
        r14 = "";
    L16:
        r8 = 0;
        goto L17
    L5:
        if (r12 == null) goto L7;
        r4 = r12.getPostId();
    L8:
        if (r12 == null) goto L10;
        r5 = r12.getToken();
    L11:
        r6 = r17;
        goto L12
    L10:
        r5 = null;
        goto L11
    L7:
        r4 = null;
        goto L8
    }

    private final com.yy.yylite.commonbase.hiido.a e(String r3, long r4, String r6, String r7, String r8, int r9) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3).p("follow_uid", String.valueOf(r4)).p("follow_enter_type", r6);
        if (r7 != null) goto L5;
        r7 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = r5.p("post_id", r7).p("post_pg_source", b(r9));
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("token", r8);
        Intrinsics.checkNotNullExpressionValue(r11, "obtain()\n            .ev…put(\"token\", token ?: \"\")");
        return r11;
    }

    private final com.yy.yylite.commonbase.hiido.a f(BasePostInfo r12, long r13, String r15, int r16, int r17, String r18) {
        a0 r2 = c(r16);
        Integer r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.b;
        String r5 = r2.c;
        int r6 = r2.a;
    L12:
        if (r12 == null) goto L16;
        Long r7 = r12.getCreatorUid();
        if (r7 == null) goto L16;
        long r8 = r7.longValue();
    L17:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_uid", String.valueOf(r13)).p("follow_enter_type", r15);
        String r10 = "";
        if (r4 != null) goto L20;
        r4 = "";
    L20:
        com.yy.yylite.commonbase.hiido.a r1 = r9.p("post_id", r4).p("post_pg_source", b(r16));
        if (r5 != null) goto L23;
        r5 = "";
    L23:
        com.yy.yylite.commonbase.hiido.a r11 = r1.p("token", r5).p("send_post_uid", String.valueOf(r8));
        if (r12 == null) goto L27;
        String r14 = r12.getTagId();
        if (r14 == null) goto L27;
    L28:
        com.yy.yylite.commonbase.hiido.a r19 = r11.p("tag_id", r14).p("post_detail_pg_source", d.a.a(r6));
        if (r18 == null) goto L32;
        r10 = r18;
    L32:
        com.yy.yylite.commonbase.hiido.a r20 = r19.p("head_click_post_id", r10);
        if (r12 == null) goto L35;
        r3 = Integer.valueOf(r12.getRequestSource());
    L35:
        com.yy.yylite.commonbase.hiido.a r21 = r20.p("request_source", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r21, "obtain()\n               …requestSource.toString())");
        return r21;
    L27:
        r14 = "";
    L16:
        r8 = 0;
        goto L17
    L5:
        if (r12 == null) goto L7;
        r4 = r12.getPostId();
    L8:
        if (r12 == null) goto L10;
        r5 = r12.getToken();
    L11:
        r6 = r17;
        goto L12
    L10:
        r5 = null;
        goto L11
    L7:
        r4 = null;
        goto L8
    }

    public static /* synthetic */ void o(a r9, BasePostInfo r10, long r11, String r13, int r14, int r15, String r16, int r17, Object r18) {
        if ((r17 & 16) == 0) goto L5;
        int r7 = 0;
    L7:
        if ((r17 & 32) == 0) goto L9;
        String r8 = "";
    L10:
        r9.n(r10, r11, r13, r14, r7, r8);
        return;
    L9:
        r8 = r16;
        goto L10
    L5:
        r7 = r15;
        goto L7
    }

    public static /* synthetic */ void v(a r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.t(r1, r2);
    }

    public final void g(int r4, long r5) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_load_more").p("upload_time", String.valueOf(r5)).p("post_pg_source", b(r4)));
    }

    public final void h(int r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "token");
        long r1 = System.currentTimeMillis() - r8;
        if (r1 >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_load_more_success").p("complete_time", String.valueOf(r1)).p("upload_time", String.valueOf(r8)).p("post_pg_source", b(r7)).p("token", r10));
    }

    public final void i(int r4, long r5) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_refresh").p("upload_time", String.valueOf(r5)).p("post_pg_source", b(r4)));
    }

    public final void j(int r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "token");
        long r1 = System.currentTimeMillis() - r8;
        if (r1 >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_refresh_success").p("upload_time", String.valueOf(r8)).p("complete_time", String.valueOf(r1)).p("post_pg_source", b(r7)).p("token", r10));
    }

    public final void k(long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "token");
        if (r5 >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_cold_start_pre_loading").p("complete_time", String.valueOf(r5)).p("token", r7));
    }

    public final void l(long r4) {
        if (r4 >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_cold_start_success").p("complete_time", String.valueOf(r4)));
    }

    public final void m(long r4) {
        if (r4 >= 0) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "bbs_cold_start_success_pic").p("complete_time", String.valueOf(r4)));
    }

    public final void n(@Nullable BasePostInfo r2, long r3, @NotNull String r5, int r6, int r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r5, "enterType");
        com.yy.appbase.extensions.e.b(d(r2, r3, r5, r6, r7, r8));
    }

    public final void p(long r4, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_top_module_poster_click").p("send_post_uid", String.valueOf(r4)).p("post_pg_source", b(r6)));
    }

    public final void q(long r4, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "follow_top_module_poster_show").p("send_post_uid", String.valueOf(r4)).p("post_pg_source", b(r6)));
    }

    public final void r(@Nullable BasePostInfo r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "post_top_tag_detail_click");
        if (r4 == null) goto L6;
        String r1 = r4.getToken();
        if (r1 == null) goto L6;
    L7:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("token", r1);
        int r3 = 1;
        if (r4 == null) goto L16;
        ArrayList<TagBean> r5 = r4.getMTags();
        if (r5 == null) goto L16;
        TagBean r6 = (TagBean) r.j0(r5);
        if (r6 == null) goto L16;
        if (r6.getMIsFollowing() == false) goto L16;
        r3 = 2;
    L16:
        com.yy.yylite.commonbase.hiido.a r7 = r2.p("post_attributes", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(KEY_FUNCTION….toString()\n            )");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L6:
        r1 = "";
        goto L7
    }

    public final void s() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "per_center_empty_pg_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…er_center_empty_pg_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void t(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "send_post_but_click");
        if (b == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("if_pop", r1).p("post_pg_source", r4).p("tag_id", r5));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void u(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r6, "role");
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "send_post_but_click");
        if (b == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("if_pop", r1).p("post_pg_source", r4).p("room_id", r5).p("user_role", r6));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void w(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "tagId");
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "send_post_but_show");
        if (b == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("if_pop", r1).p("post_pg_source", b(r4)).p("tag_id", r5));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void x(@Nullable BasePostInfo r2, long r3, @NotNull String r5, int r6, int r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r5, "enterType");
        com.yy.appbase.extensions.e.b(f(r2, r3, r5, r6, r7, r8));
    }

    public final void y(long r10, @NotNull String r12, @Nullable String r13, @Nullable String r14, int r15) {
        Intrinsics.checkNotNullParameter(r12, "enterType");
        com.yy.appbase.extensions.e.b(e("no_follow_ok_click", r10, r12, r13, r14, r15));
    }

    public final void z(boolean r1) {
        b = r1;
    }
}
