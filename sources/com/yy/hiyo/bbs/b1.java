package com.yy.hiyo.bbs;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import biz.UserInfo;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.videorecord.VideoRateInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.ChannelAct;
import net.ihago.bbs.srv.mgr.FollowCard;
import net.ihago.bbs.srv.mgr.FollowCreateChannel;
import net.ihago.bbs.srv.mgr.FollowJoinChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b1 {

    @NotNull
    public static final b1 a = null;

    static {
        a = new b1();
    }

    private b1() {
    }

    private final com.yy.yylite.commonbase.hiido.a c() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final TagBean e(BasePostInfo r2) {
        if (r.f(r2.getMTags()) == true) goto L6;
        ArrayList<TagBean> r3 = r2.getMTags();
        Intrinsics.e(r3);
        return r3.get(0);
    L6:
        return null;
    }

    private final String f(BasePostInfo r5) {
        int r0 = com.yy.hiyo.bbs.base.s.a.a(r5);
        boolean r2 = true;
        if (r0 != 1) goto L5;
        return "1";
    L5:
        if (r0 != 2) goto L7;
        return "7";
    L7:
        if (r0 != 3) goto L9;
        ArrayList<TagBean> r6 = r5.getMTags();
        if (r6 != null) goto L24;
    L26:
        r2 = false;
    L27:
        if (r2 == false) goto L39;
        TagBean r7 = r6.get(0);
        Intrinsics.checkNotNullExpressionValue(r7, "tagList[0]");
        if (r7.getMType() != 8) goto L40;
        return "12";
    L40:
        return "2";
    L39:
        return "2";
    L24:
        if ((!r6.isEmpty()) != true) goto L26;
    L9:
        if (r0 != 4) goto L11;
        return "9";
    L11:
        if (r0 != 5) goto L13;
        return "3";
    L13:
        if (r0 != 17) goto L15;
        return "10";
    L15:
        if (r0 == 33) goto L17;
        return "";
    L17:
        return "13";
    }

    private final com.yy.hiyo.bbs.base.bean.a0 g(int r2) {
        if (r2 == 10) goto L9;
        if (r2 == 14) goto L9;
        return null;
    L9:
        return ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).Z7();
    }

    public static /* synthetic */ void g1(b1 r9, String r10, String r11, String r12, String r13, int r14, int r15, int r16, Object r17) {
        if ((r16 & 1) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r16 & 2) == 0) goto L9;
        String r4 = "";
    L11:
        if ((r16 & 32) == 0) goto L13;
        int r8 = 0;
    L14:
        r9.f1(r3, r4, r12, r13, r14, r8);
        return;
    L13:
        r8 = r15;
        goto L14
    L9:
        r4 = r11;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    public static /* synthetic */ void i1(b1 r9, String r10, String r11, String r12, String r13, int r14, int r15, int r16, Object r17) {
        if ((r16 & 1) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r16 & 2) == 0) goto L9;
        String r4 = "";
    L11:
        if ((r16 & 32) == 0) goto L13;
        int r8 = -1;
    L14:
        r9.h1(r3, r4, r12, r13, r14, r8);
        return;
    L13:
        r8 = r15;
        goto L14
    L9:
        r4 = r11;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    private final void m(com.yy.yylite.commonbase.hiido.a r1) {
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }

    public static /* synthetic */ void n0(b1 r13, BasePostInfo r14, int r15, String r16, String r17, String r18, String r19, String r20, int r21, String r22, int r23, Object r24) {
        if ((r23 & 4) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r23 & 8) == 0) goto L9;
        String r7 = "";
    L11:
        if ((r23 & 16) == 0) goto L13;
        String r8 = "";
    L15:
        if ((r23 & 32) == 0) goto L17;
        String r9 = "";
    L19:
        if ((r23 & 64) == 0) goto L21;
        String r10 = "";
    L23:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        int r11 = -1;
    L27:
        if ((r23 & 256) == 0) goto L29;
        String r12 = "";
    L30:
        r13.l0(r14, r15, r6, r7, r8, r9, r10, r11, r12);
        return;
    L29:
        r12 = r22;
        goto L30
    L25:
        r11 = r21;
        goto L27
    L21:
        r10 = r20;
        goto L23
    L17:
        r9 = r19;
        goto L19
    L13:
        r8 = r18;
        goto L15
    L9:
        r7 = r17;
        goto L11
    L5:
        r6 = r16;
        goto L7
    }

    public static /* synthetic */ void w0(b1 r0, int r1, BasePostInfo r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = 0;
    L5:
        r0.v0(r1, r2, r3, r4);
    }

    public final void A(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_but_click").p("create_type", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION….put(\"create_type\", type)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void A0(@NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "post_more_follow_click").p("post_id", r5).p("post_pg_source", d(r6)).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void A1(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "submit_confirm_pop_show").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void B(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_but_show").p("create_type", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION….put(\"create_type\", type)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void B0(@NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "post_more_nolike_click").p("post_id", r5).p("post_pg_source", d(r6)).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void B1(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "submit_confirm_pop_yes_but_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void C(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_upload_picture_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void C0(@Nullable BasePostInfo r5) {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "post_manage_show");
        String r1 = null;
        if (r5 == null) goto L8;
        TagBean r2 = e(r5);
        if (r2 == null) goto L7;
        String r3 = r2.getMId();
    L9:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("tag_id", r3);
        if (r5 == null) goto L12;
        r1 = r5.getPostId();
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("post_id", r1).p("operator_uid", String.valueOf(com.yy.appbase.account.b.n())));
        return;
    L7:
        r3 = null;
        goto L9
    L8:
        r3 = "";
        goto L9
    }

    public final void C1(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "submit_create_btn_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void D(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "describ_but_click").p("describ_source", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…escribeSource.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void D0(int r5, @NotNull BasePostInfo r6, int r7, @NotNull String r8, @Nullable String r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        Intrinsics.checkNotNullParameter(r8, "contentType");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r11 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r12 = c().p("function_id", "post_content_button").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r14 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r15 = r13.p("tag_id", r14);
        Long r16 = r6.getCreatorUid();
        if (r16 == null) goto L16;
        String r17 = r16.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("send_post_uid", r17).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r19 = "";
        if (r7 < 0) goto L20;
        String r20 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r21 = r18.p("num_id", r20).p("post_content_type", r8).p(RemoteMessageConst.Notification.URL, r9);
        if (r.k(r8, "1") == false) goto L24;
        String r22 = String.valueOf(r10);
    L25:
        com.yy.yylite.commonbase.hiido.a r23 = r21.p("num", r22);
        if (r0 == null) goto L28;
        r2 = r0.b;
    L28:
        if (r2 == null) goto L31;
        r19 = r2;
    L31:
        com.yy.yylite.commonbase.hiido.a r24 = r23.p("head_click_post_id", r19);
        if (r0 == null) goto L35;
        String r25 = r0.c;
        if (r25 == null) goto L35;
    L36:
        com.yy.yylite.commonbase.hiido.i.O(r24.p("token", r25).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r11)).p("activity_id", r6.getPostTagActid()));
        return;
    L35:
        r25 = r6.getToken();
        goto L36
    L24:
        r22 = "";
        goto L25
    L20:
        r20 = "";
        goto L21
    L16:
        r17 = null;
        goto L17
    L12:
        r14 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void D1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "submit_edit_btn_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION… \"submit_edit_btn_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void E(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "describ_pg_show").p("describ_source", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…urce\", source.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void E0(@NotNull String r5, @NotNull String r6, int r7, @NotNull String r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "tagId");
        Intrinsics.checkNotNullParameter(r8, "token");
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "post_else_click").p("post_id", r5).p("tag_id", r6).p("post_pg_source", d(r7)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r9)).p("token", r8);
        Intrinsics.checkNotNullExpressionValue(r10, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r10);
    }

    public final void E1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "bannerId");
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "tag_square_banner_pg_show").p("banner_id", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…ut(\"banner_id\", bannerId)");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void F() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_mid_discover_show"));
    }

    public final void F0(@NotNull List<? extends BasePostInfo> r8, int r9, long r10) {
        Intrinsics.checkNotNullParameter(r8, "postInfoList");
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r1 = r8.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L13;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        BasePostInfo r5 = (BasePostInfo) r3;
        if (r2 >= kotlin.collections.r.o(r8)) goto L11;
        StringBuilder r6 = new StringBuilder();
        r6.append(r5.getToken());
        r6.append('#');
        r6.append(r5.getPostId());
        r6.append('$');
    L12:
        r0.append(r6.toString());
        r2 = r4;
        goto L4
    L11:
        r6 = new StringBuilder();
        r6.append(r5.getToken());
        r6.append('#');
        r6.append(r5.getPostId());
        goto L12
    L13:
        String r11 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "contentBuilder.toString()");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_pg_show").p("post_pg_source", d(r9)).p("remain_time", String.valueOf(r10)).p("token", r11));
        com.yy.base.logger.m.o();
    }

    public final void F1(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "bannerId");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "tag_square_banner_pg_tag_click").p("banner_id", r4).p("tag_id", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(KEY_FUNCTION…    .put(\"tag_id\", tagId)");
        com.yy.appbase.extensions.e.b(r6);
    }

    public final void G() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "edit_fill_paperwork_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…it_fill_paperwork_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void G0(int r4, @NotNull BasePostInfo r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "post_report_click").p("post_pg_source", d(r4)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7));
        TagBean r9 = e(r5);
        String r0 = null;
        if (r9 == null) goto L5;
        String r10 = r9.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p(HmsMessageService.SUBJECT_ID, r10);
        TagBean r12 = e(r5);
        if (r12 == null) goto L9;
        String r13 = r12.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("tag_id", r13);
        Long r15 = r5.getCreatorUid();
        if (r15 == null) goto L13;
        r0 = r15.toString();
    L13:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("send_post_uid", r0).p("post_type", f(r5)).p("post_id", r5.getPostId());
        if (r6 < 0) goto L16;
        String r17 = String.valueOf(r6 + 1);
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("num_id", r17));
        return;
    L16:
        r17 = "";
        goto L17
    L9:
        r13 = null;
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    public final void G1(@NotNull String r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r6, "topicId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "channel_tag_click").p("room_id", r4).p("tab_type", r6).p("post_pg_source", d(r5)));
    }

    public final void H() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "edit_upload_picture_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…it_upload_picture_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void H0(@NotNull BasePostInfo r4, int r5, long r6, int r8) {
        Intrinsics.checkNotNullParameter(r4, "postInfo");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_content_time").p("post_id", r4.getPostId()).p("token", r4.getToken()).p("post_pg_source", d(r5)).p("remain_time", String.valueOf(r6)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8)).p("request_source", String.valueOf(r4.getRequestSource())));
        com.yy.base.logger.m.o();
    }

    public final void H1(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "topicId");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        Intrinsics.checkNotNullParameter(r6, "numId");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "channel_tag_enter_show").p(HmsMessageService.SUBJECT_ID, r4).p("tag_id", r5).p("num_id", r6).p("tab_type", r4).p("room_id", r7));
    }

    public final void I(@NotNull BasePostInfo r5, @NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "goodComment");
        Intrinsics.checkNotNullParameter(r6, "postToken");
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "feed_good_comment_click");
        String r1 = r5.getPostId();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r9 = r0.p("comment_id", r1).p("post_pg_source", d(r7)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8));
        String r10 = r5.getRootId();
        if (r10 == null) goto L9;
        r2 = r10;
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("post_id", r2).p("token", r6));
    }

    public final void I0(@NotNull String r5, @NotNull String r6, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "tagId");
        Intrinsics.checkNotNullParameter(r8, "token");
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "post_add_boutton_click").p("post_id", r5).p("tag_id", r6).p("post_pg_source", d(r7)).p("token", r8);
        Intrinsics.checkNotNullExpressionValue(r9, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r9);
    }

    public final void I1(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "channel_tag_more_click").p("post_pg_source", d(r4)));
    }

    public final void J(boolean r5, @NotNull BasePostInfo r6, @NotNull String r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "goodComment");
        Intrinsics.checkNotNullParameter(r7, "postToken");
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "feed_like_good_comment");
        String r1 = r6.getPostId();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = r0.p("comment_id", r1).p("post_pg_source", d(r8)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r9));
        String r11 = r6.getRootId();
        if (r11 == null) goto L9;
        r2 = r11;
    L9:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("post_id", r2).p("token", r7);
        if (r5 == false) goto L12;
        String r13 = "2";
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("good_type", r13));
        return;
    L12:
        r13 = "1";
        goto L13
    }

    public final void J0(int r5, @NotNull BasePostInfo r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r8 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "post_tag_click").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r11 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("tag_id", r11);
        Long r13 = r6.getCreatorUid();
        if (r13 == null) goto L16;
        String r14 = r13.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("send_post_uid", r14).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r16 = "";
        if (r7 < 0) goto L20;
        String r17 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("num_id", r17);
        if (r0 == null) goto L24;
        r2 = r0.b;
    L24:
        if (r2 == null) goto L27;
        r16 = r2;
    L27:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("head_click_post_id", r16);
        if (r0 == null) goto L31;
        String r20 = r0.c;
        if (r20 == null) goto L31;
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r19.p("token", r20).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8)).p("request_source", String.valueOf(r6.getRequestSource())));
        return;
    L31:
        r20 = r6.getToken();
        goto L32
    L20:
        r17 = "";
        goto L21
    L16:
        r14 = null;
        goto L17
    L12:
        r11 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void J1() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "tag_channel_pg_show"));
    }

    public final void K(@NotNull FollowCard r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_post_show").p("num_id", String.valueOf(r4.fans_num)).p("follow_uid", String.valueOf(r4.user.uid));
        List<UserInfo> r5 = r4.follower;
        Intrinsics.checkNotNullExpressionValue(r5, "data.follower");
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(((UserInfo) r6.next()).uid);
        goto L4
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r1)).p("page", "NewDiscoveryFollowPage"));
    }

    public final void K0() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "new_dis_post_pg_click");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev… \"new_dis_post_pg_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void K1(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "topicId");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        Intrinsics.checkNotNullParameter(r6, "numId");
        Intrinsics.checkNotNullParameter(r7, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "tag_channel_show").p(HmsMessageService.SUBJECT_ID, r4).p("tag_id", r5).p("num_id", r6).p("room_id", r7));
    }

    public final void L(@NotNull ChannelAct r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_show").p("activity_id", r4.act_id).p("room_id", r4.cid).p("page", "NewDiscoveryFollowPage"));
    }

    public final void L0() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "new_dis_post_pg_show");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…, \"new_dis_post_pg_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void L1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "tag_detail_describ_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…ag_detail_describ_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void M(@NotNull FollowCreateChannel r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_channel_created_show").p("room_id", r4.channels.get(0).cinfo.cid).p("page", "NewDiscoveryFollowPage").p("send_post_uid", String.valueOf(r4.user.uid)));
    }

    public final void M0(@NotNull BasePostInfo r5, int r6, long r7, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r6);
        if (r0 == null) goto L5;
        r9 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "recommend_post_show").p("post_id", r5.getPostId()).p("post_pg_source", d(r6)).p("remain_time", String.valueOf(r7)).p("post_type", f(r5));
        TagBean r11 = e(r5);
        String r12 = null;
        if (r11 == null) goto L8;
        String r13 = r11.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r14 = r8.p(HmsMessageService.SUBJECT_ID, r13);
        TagBean r15 = e(r5);
        if (r15 == null) goto L12;
        String r16 = r15.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r17 = r14.p("tag_id", r16);
        String r18 = "";
        if (r10 < 0) goto L16;
        String r19 = String.valueOf(r10 + 1);
    L17:
        com.yy.yylite.commonbase.hiido.a r20 = r17.p("num_id", r19);
        Long r110 = r5.getCreatorUid();
        if (r110 == null) goto L20;
        String r111 = r110.toString();
    L21:
        com.yy.yylite.commonbase.hiido.a r21 = r20.p("send_post_uid", r111);
        if (r0 == null) goto L24;
        r12 = r0.b;
    L24:
        if (r12 == null) goto L27;
        r18 = r12;
    L27:
        com.yy.yylite.commonbase.hiido.a r22 = r21.p("head_click_post_id", r18);
        if (r0 == null) goto L31;
        String r23 = r0.c;
        if (r23 == null) goto L31;
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r22.p("token", r23).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r9)).p("request_source", String.valueOf(r5.getRequestSource())));
        return;
    L31:
        r23 = r5.getToken();
        goto L32
    L20:
        r111 = null;
        goto L21
    L16:
        r19 = "";
        goto L17
    L12:
        r16 = null;
        goto L13
    L8:
        r13 = null;
        goto L9
    }

    public final void M1(long r4, int r6) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "tag_detail_edit_click").p("create_uid", String.valueOf(r4)).p("view_mode", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…de\", viewMode.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void N(@NotNull FollowJoinChannel r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_channel_joined_show").p("room_id", r4.channel.cinfo.cid).p("page", "NewDiscoveryFollowPage").p("num_id", String.valueOf(r4.total_join));
        List<UserInfo> r5 = r4.users;
        Intrinsics.checkNotNullExpressionValue(r5, "data.users");
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(((UserInfo) r6.next()).uid);
        goto L4
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r1)));
    }

    public final void N0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "follow_recommend_show"));
    }

    public final void N1(long r4, int r6) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "tag_detail_share_click").p("create_uid", String.valueOf(r4)).p("view_mode", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…de\", viewMode.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void O(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "token");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "aggregate_bit_show").p("token", r5).p("recommended_banner_type", "5"));
    }

    public final void O0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "follow_recommend_pg2_follow_click"));
    }

    public final void O1(@NotNull String r5, int r6, @NotNull String r7, int r8, @Nullable String r9, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r5, "createUid");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r11 = c().p("function_id", "tag_detail_show").p("create_uid", r5).p("view_mode", String.valueOf(r6)).p("token", r7).p("tag_detail_pg_source", String.valueOf(r8));
        if (r9 != null) goto L5;
        r9 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("activity_id", r9);
        if (r10 != null) goto L8;
        r10 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("tag_id", r10);
        Intrinsics.checkNotNullExpressionValue(r13, "event().put(KEY_FUNCTION…ut(\"tag_id\", tagId ?: \"\")");
        com.yy.appbase.extensions.e.b(r13);
    }

    public final void P() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "click_good_comment_icon"));
    }

    public final void P0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "follow_recommend_pg2_show"));
    }

    public final void P1(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "tag_detail_show_time").p("tag_id", r4).p("remain_time", String.valueOf(r5)));
    }

    public final void Q(int r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, boolean r8) {
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "like_comment").p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r4));
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("token", r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("comment_id", r6);
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("post_id", r7);
        if (r8 == false) goto L14;
        String r13 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("good_type", r13));
        return;
    L14:
        r13 = "2";
        goto L15
    }

    public final void Q0(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "follow_recommend_pg2_user_click").p("other_uid", String.valueOf(r4)));
    }

    public final void Q1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "tag_edit_pg_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION_ID, \"tag_edit_pg_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void R(int r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, boolean r9) {
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "like_comment").p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r4));
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("token", r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("comment_id", r6);
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("reply_comment_id", r7);
        if (r8 != null) goto L14;
        r8 = "";
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("post_id", r8);
        if (r9 == false) goto L17;
        String r15 = "1";
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("good_type", r15));
        return;
    L17:
        r15 = "2";
        goto L18
    }

    public final void R0() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "review_unpass_pop_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…review_unpass_pop_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void R1(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "activityId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "enter_activity").p("activity_id", r4).p("post_id", r5));
    }

    public final void S() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "tab_user_follow_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION… \"tab_user_follow_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void S0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "songId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "shoot_same_song_but_click").p("song_id", r4));
    }

    public final void S1(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_game_play").p("post_id", r5).p("tag_id", r4));
    }

    public final void T(@NotNull String r5, @NotNull String r6, long r7, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "tagId");
        Intrinsics.checkNotNullParameter(r9, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "tab_user_head_click").p("post_id", r5).p("tag_id", r6).p("other_uid", String.valueOf(r7)).p("token", r9);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void T0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "songId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "shoot_same_song_but_show").p("song_id", r4));
    }

    public final void T1() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_filter_click"));
    }

    public final void U(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_detail_take_same_enter_click").p("post_pg_source", d(1)).p("post_id", r4).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r5)));
    }

    public final void U0(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "same_pop_create_btn_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void U1() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_filter_confirm"));
    }

    public final void V(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "MTV_sing_this_song_btn_click").p("post_id", String.valueOf(r4)).p("song_id", String.valueOf(r5)));
    }

    public final void V0(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "same_pop_fill_tag_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void V1() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_filter_distance"));
    }

    public final void W() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "MTV_post_btn_click"));
    }

    public final void W0(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "same_pop_go_to_tag_detail_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void W1(long r4, int r6, int r7, @Nullable TagBean r8) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "tag_follow_click").p("create_uid", String.valueOf(r4)).p("view_mode", String.valueOf(r6)).p("follow_status", String.valueOf(r7));
        String r9 = "";
        if (r8 == null) goto L6;
        String r10 = r8.getMTopicId();
        if (r10 == null) goto L6;
    L7:
        com.yy.yylite.commonbase.hiido.a r11 = r5.p(HmsMessageService.SUBJECT_ID, r10);
        if (r8 == null) goto L13;
        String r12 = r8.getMId();
        if (r12 == null) goto L13;
        r9 = r12;
    L13:
        com.yy.yylite.commonbase.hiido.a r13 = r11.p("tag_id", r9).p("post_pg_source", d(3));
        Intrinsics.checkNotNullExpressionValue(r13, "event().put(KEY_FUNCTION…_ATTACH_PAGE_TAG_DETAIL))");
        com.yy.appbase.extensions.e.b(r13);
        return;
    L6:
        r10 = "";
        goto L7
    }

    public final void X() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "MTV_post_page_show"));
    }

    public final void X0(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "same_pop_show").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void X1(long r4, int r6) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "tag_more_click").p("create_uid", String.valueOf(r4)).p("view_mode", String.valueOf(r6));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…de\", viewMode.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void Y(boolean r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "MTV_post_stuatus");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("MTV_post_status", r6).p("MTV_post_time", String.valueOf(r5 / 1000)));
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void Y0() {
        A("5");
    }

    public final void Y1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_bar_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION_ID, \"search_bar_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void Z() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "MTV_sing_this_song_pull").p("MTV_pull_status", "1"));
    }

    public final void Z0() {
        B("5");
    }

    public final void Z1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_but_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION_ID, \"search_but_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void a(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "role");
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "channel_post_pg_show");
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("room_id", r4).p("user_role", r5));
    }

    public final void a0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_mid_newer_post_click"));
    }

    public final void a1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_history_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…, \"search_history_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void a2() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_history_close_btn_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…history_close_btn_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "tag_choose_click").p("tag_id", r4));
    }

    public final void b0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_mid_newer_post_show"));
    }

    public final void b1() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_result_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…D, \"search_result_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void b2() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "search_pg_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION_ID, \"search_pg_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void c0(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r6);
        if (r0 == null) goto L5;
        int r1 = r0.g();
        String r2 = r0.c();
        long r3 = r0.e();
    L7:
        if (r1 == 2) goto L10;
        r2 = String.valueOf(r3);
    L10:
        if (r1 != 2) goto L12;
        String r4 = "2";
    L16:
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_banner_but_click").p("token", r6.getToken()).p("post_banner_type", r4).p("originators_uid", r2));
        return;
    L12:
        if (r1 == 3) goto L14;
        r4 = "3";
        goto L16
    L14:
        r4 = "1";
        goto L16
    L5:
        r1 = 0;
        r2 = "";
        r3 = 0;
        goto L7
    }

    public final void c1(int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "search_result_show").p("search_result", String.valueOf(r4)).p("search_result_number", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(KEY_FUNCTION…hResultNumber.toString())");
        com.yy.appbase.extensions.e.b(r6);
    }

    public final void c2(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "source");
        Intrinsics.checkNotNullParameter(r6, "bannerId");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "tag_square_banner_click").p("tag_square_pg_source", r5).p("banner_id", r6).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…     .put(\"token\", token)");
        com.yy.appbase.extensions.e.b(r8);
    }

    @NotNull
    public final String d(int r2) {
        return com.yy.hiyo.bbs.base.d.a.b(r2);
    }

    public final void d0(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r6);
        if (r0 == null) goto L5;
        int r1 = r0.g();
        String r2 = r0.c();
        long r3 = r0.e();
    L7:
        if (r1 == 2) goto L10;
        r2 = String.valueOf(r3);
    L10:
        if (r1 != 2) goto L12;
        String r4 = "2";
    L19:
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_banner_click").p("token", r6.getToken()).p("post_banner_type", r4).p("originators_uid", r2));
        return;
    L12:
        if (r1 != 3) goto L14;
        r4 = "1";
        goto L19
    L14:
        if (r1 == 4) goto L16;
        r4 = "3";
        goto L19
    L16:
        r4 = "4";
        goto L19
    L5:
        r1 = 0;
        r2 = "";
        r3 = 0;
        goto L7
    }

    public final void d1(@Nullable BasePostInfo r6, @Nullable com.yy.hiyo.share.base.bean.c r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "source");
        String r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.b());
    L7:
        if (r1 != null) goto L10;
    L12:
        com.yy.yylite.commonbase.hiido.a r2 = c().p("function_id", "post_share_icon_click");
        if (r6 == null) goto L15;
        r0 = r6.getPostId();
    L15:
        com.yy.yylite.commonbase.hiido.a r9 = r2.p("post_id", r0);
        if (r7 == null) goto L19;
        String r10 = Long.valueOf(r7.c()).toString();
        if (r10 == null) goto L19;
    L20:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("distributors_uid", r10).p("share_source", r8).p("share_icon_source", String.valueOf(r1)));
        return;
    L19:
        r10 = "0";
        goto L20
    L10:
        if (r1.intValue() != (-1)) goto L12;
        r1 = 0;
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    public final void d2(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "source");
        Intrinsics.checkNotNullParameter(r6, "bannerId");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "tag_square_banner_show").p("tag_square_type", r5).p("banner_id", r6).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…     .put(\"token\", token)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void e0(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r0 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r6);
        if (r0 == null) goto L5;
        int r1 = r0.g();
        String r2 = r0.c();
        long r3 = r0.e();
    L7:
        if (r1 == 2) goto L10;
        r2 = String.valueOf(r3);
    L10:
        if (r1 != 2) goto L12;
        String r4 = "2";
    L16:
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_banner_show").p("token", r6.getToken()).p("post_banner_type", r4).p("originators_uid", r2));
        return;
    L12:
        if (r1 == 3) goto L14;
        r4 = "3";
        goto L16
    L14:
        r4 = "1";
        goto L16
    L5:
        r1 = 0;
        r2 = "";
        r3 = 0;
        goto L7
    }

    public final void e1(@Nullable BasePostInfo r5, @NotNull com.yy.hiyo.share.base.bean.c r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "bean");
        Intrinsics.checkNotNullParameter(r7, "source");
        if (r6.b() <= 0) goto L5;
        int r0 = r6.b();
    L6:
        com.yy.yylite.commonbase.hiido.a r1 = c().p("function_id", "post_share_icon_show");
        if (r5 == null) goto L9;
        String r8 = r5.getPostId();
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("post_id", r8).p("distributors_uid", String.valueOf(r6.c())).p("share_source", r7).p("share_icon_source", String.valueOf(r0)));
        return;
    L9:
        r8 = null;
        goto L10
    L5:
        r0 = 0;
        goto L6
    }

    public final void e2(@NotNull String r5, @NotNull String r6, @NotNull String r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "tabType");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "tagId");
        Intrinsics.checkNotNullParameter(r9, "token");
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "tag_square_tag_click").p("tag_square_type", r6).p("tag_square_tab_type", r5).p("tag_id", r7).p("tag_num", String.valueOf(r8)).p("token", r9);
        Intrinsics.checkNotNullExpressionValue(r10, "event().put(KEY_FUNCTION…     .put(\"token\", token)");
        com.yy.appbase.extensions.e.b(r10);
    }

    public final void f0() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "send_post_text_ok"));
    }

    public final void f1(@NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r6, "tagId");
        Intrinsics.checkNotNullParameter(r7, "postId");
        Intrinsics.checkNotNullParameter(r8, "source");
        Intrinsics.checkNotNullParameter(r9, "token");
        com.yy.hiyo.bbs.base.bean.a0 r1 = g(r10);
        if (r1 == null) goto L5;
        r11 = r1.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r12 = c().p("function_id", "share_button_click").p("tagid", r6).p("post_id", r7).p("share_source", r8).p("post_pg_source", d(r10));
        String r13 = null;
        if (r1 == null) goto L8;
        String r14 = r1.b;
    L9:
        if (r14 != null) goto L11;
        r14 = "";
    L11:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("head_click_post_id", r14);
        if (r1 == null) goto L14;
        r13 = r1.c;
    L14:
        if (r13 == null) goto L17;
        r9 = r13;
    L17:
        com.yy.yylite.commonbase.hiido.a r16 = r15.p("token", r9).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r11));
        Intrinsics.checkNotNullExpressionValue(r16, "event().put(KEY_FUNCTION…tailPgSource(detailFrom))");
        com.yy.appbase.extensions.e.b(r16);
        return;
    L8:
        r14 = null;
        goto L9
    }

    public final void f2(@NotNull String r5, @NotNull String r6, @NotNull String r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "tabType");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "tagId");
        Intrinsics.checkNotNullParameter(r9, "token");
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "tag_square_tag_show").p("tag_square_type", r6).p("tag_square_tab_type", r5).p("tag_id", r7).p("tag_num", String.valueOf(r8)).p("token", r9);
        Intrinsics.checkNotNullExpressionValue(r10, "event().put(KEY_FUNCTION…     .put(\"token\", token)");
        com.yy.appbase.extensions.e.b(r10);
    }

    public final void g0(int r5, @NotNull BasePostInfo r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r8 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "post_comment_click").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r11 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("tag_id", r11);
        Long r13 = r6.getCreatorUid();
        if (r13 == null) goto L16;
        String r14 = r13.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("send_post_uid", r14).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r16 = "";
        if (r7 < 0) goto L20;
        String r17 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("num_id", r17);
        if (r0 == null) goto L24;
        r2 = r0.b;
    L24:
        if (r2 == null) goto L27;
        r16 = r2;
    L27:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("head_click_post_id", r16);
        if (r0 == null) goto L31;
        String r20 = r0.c;
        if (r20 == null) goto L31;
    L32:
        com.yy.yylite.commonbase.hiido.a r21 = r19.p("token", r20).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8)).p("request_source", String.valueOf(r6.getRequestSource()));
        if (TextUtils.isEmpty(r6.getActivityId()) == true) goto L35;
        r21.p("activity_id", r6.getActivityId());
    L35:
        com.yy.yylite.commonbase.hiido.i.O(r21);
        return;
    L31:
        r20 = r6.getToken();
        goto L32
    L20:
        r17 = "";
        goto L21
    L16:
        r14 = null;
        goto L17
    L12:
        r11 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void g2() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "topic_pg2_module_click"));
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "con_my_channel_but_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…on_my_channel_but_click\")");
        m(r0);
    }

    public final void h0(int r4, @NotNull BasePostInfo r5, @NotNull BasePostInfo r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "rootPost");
        Intrinsics.checkNotNullParameter(r6, "commentPost");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "comment_remove_button_click").p("post_pg_source", d(r4));
        TagBean r0 = e(r5);
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p(HmsMessageService.SUBJECT_ID, r2);
        TagBean r3 = e(r5);
        if (r3 == null) goto L9;
        String r10 = r3.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("tag_id", r10);
        Long r12 = r5.getCreatorUid();
        if (r12 == null) goto L13;
        r1 = r12.toString();
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("send_post_uid", r1).p("post_type", f(r5)).p("post_id", r5.getPostId()).p("token", r5.getToken()).p("comment_id", r6.getPostId()).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7)));
        return;
    L9:
        r10 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public final void h1(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r5, "tagId");
        Intrinsics.checkNotNullParameter(r6, "postId");
        Intrinsics.checkNotNullParameter(r7, "source");
        Intrinsics.checkNotNullParameter(r8, "token");
        com.yy.yylite.commonbase.hiido.a r11 = c().p("function_id", "share_button_show").p("tagid", r5).p("post_id", r6).p("share_source", r7).p("token", r8).p("post_pg_source", d(r9)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r10));
        Intrinsics.checkNotNullExpressionValue(r11, "event().put(KEY_FUNCTION…PgSource(postDetailFrom))");
        com.yy.appbase.extensions.e.b(r11);
    }

    public final void h2(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "topicId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "subject_tab_click").p(HmsMessageService.SUBJECT_ID, r4));
    }

    public final void i() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "con_my_channel_but_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…con_my_channel_but_show\")");
        m(r0);
    }

    public final void i0(int r4, @NotNull BasePostInfo r5, @NotNull BasePostInfo r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "rootPost");
        Intrinsics.checkNotNullParameter(r6, "commentPost");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "comment_reply_button_click").p("post_pg_source", d(r4));
        TagBean r0 = e(r5);
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p(HmsMessageService.SUBJECT_ID, r2);
        TagBean r3 = e(r5);
        if (r3 == null) goto L9;
        String r10 = r3.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("tag_id", r10);
        Long r12 = r5.getCreatorUid();
        if (r12 == null) goto L13;
        String r13 = r12.toString();
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("send_post_uid", r13).p("post_type", f(r5)).p("post_id", r5.getPostId()).p("token", r5.getToken());
        Long r15 = r6.getCreatorUid();
        if (r15 == null) goto L17;
        r1 = r15.toString();
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("recieve_comment_uid", r1).p("comment_id", r6.getPostId()).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7)));
        return;
    L13:
        r13 = null;
        goto L14
    L9:
        r10 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public final void i2(int r14, @Nullable BasePostInfo r15, int r16, int r17, int r18, int r19, int r20, @NotNull String r21, @NotNull String r22) {
        Intrinsics.checkNotNullParameter(r21, "reason");
        Intrinsics.checkNotNullParameter(r22, "videoUrl");
        com.yy.hiyo.bbs.base.bean.a0 r5 = g(r14);
        if (r5 == null) goto L5;
        int r6 = r5.a;
    L6:
        boolean r7 = false;
        if (r15 == null) goto L15;
        VideoSectionInfo r9 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r15);
        if (r9 == null) goto L15;
        List<VideoRateInfo> r10 = r9.getMRates();
        if (r10 == null) goto L15;
        if ((!r10.isEmpty()) != true) goto L15;
        r7 = true;
    L15:
        if (r7 == false) goto L17;
        String r8 = "1";
    L18:
        com.yy.yylite.commonbase.hiido.a r11 = c().p("function_id", "video_post_play");
        Integer r12 = null;
        String r13 = "";
        if (r15 == null) goto L24;
        TagBean r110 = e(r15);
        if (r110 == null) goto L23;
        String r111 = r110.getMTopicId();
    L25:
        com.yy.yylite.commonbase.hiido.a r23 = r11.p(HmsMessageService.SUBJECT_ID, r111);
        if (r15 == null) goto L31;
        TagBean r112 = e(r15);
        if (r112 == null) goto L30;
        String r113 = r112.getMId();
    L32:
        com.yy.yylite.commonbase.hiido.a r24 = r23.p("tag_id", r113);
        if (r15 == null) goto L38;
        Long r114 = r15.getCreatorUid();
        if (r114 == null) goto L38;
        String r115 = r114.toString();
        if (r115 == null) goto L38;
    L39:
        com.yy.yylite.commonbase.hiido.a r25 = r24.p("send_post_uid", r115);
        if (r15 == null) goto L42;
        String r116 = f(r15);
    L43:
        com.yy.yylite.commonbase.hiido.a r26 = r25.p("post_type", r116);
        if (r15 == null) goto L46;
        String r117 = r15.getPostId();
    L47:
        com.yy.yylite.commonbase.hiido.a r2 = r26.p("post_id", r117).p("post_pg_source", d(r14)).p("start_interval", String.valueOf(r17)).p("report_type", String.valueOf(r20)).p("player_interval", String.valueOf(r18)).p("loop_cnt", String.valueOf(r19)).p("reason", r21).p("video_url", r22).p("hasRates", r8);
        if (r5 == null) goto L50;
        String r3 = r5.b;
    L51:
        if (r3 != null) goto L53;
        r3 = "";
    L53:
        com.yy.yylite.commonbase.hiido.a r4 = r2.p("head_click_post_id", r3);
        if (r5 == null) goto L59;
        String r27 = r5.c;
        if (r27 == null) goto L59;
    L58:
        r13 = r27;
    L63:
        com.yy.yylite.commonbase.hiido.a r28 = r4.p("token", r13).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r6));
        if (r15 == null) goto L66;
        r12 = Integer.valueOf(r15.getRequestSource());
    L66:
        com.yy.yylite.commonbase.hiido.i.O(r28.p("request_source", String.valueOf(r12)));
        return;
    L59:
        if (r15 == null) goto L61;
        r27 = r15.getToken();
    L62:
        if (r27 != null) goto L58;
    L61:
        r27 = null;
        goto L62
    L50:
        r3 = null;
        goto L51
    L46:
        r117 = null;
        goto L47
    L42:
        r116 = "";
    L38:
        r115 = "";
        goto L39
    L30:
        r113 = null;
        goto L32
    L31:
        r113 = "";
        goto L32
    L23:
        r111 = null;
        goto L25
    L24:
        r111 = "";
        goto L25
    L17:
        r8 = "0";
        goto L18
    L5:
        r6 = r16;
        goto L6
    }

    public final void j(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "con_my_channel_pop_click").p("con_my_channel_type", "1").p("con_type", (String) CommonExtensionsKt.y(r5, "1", "2")).p("room_id", r4);
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…put(\"room_id\", channelId)");
        m(r6);
    }

    public final void j0(int r4, @NotNull BasePostInfo r5, @NotNull BasePostInfo r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "rootPost");
        Intrinsics.checkNotNullParameter(r6, "commentPost");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "comment_submit_button_click").p("post_pg_source", d(r4));
        TagBean r0 = e(r5);
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p(HmsMessageService.SUBJECT_ID, r2);
        TagBean r3 = e(r5);
        if (r3 == null) goto L9;
        String r10 = r3.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("tag_id", r10);
        Long r12 = r5.getCreatorUid();
        if (r12 == null) goto L13;
        String r13 = r12.toString();
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("send_post_uid", r13).p("post_type", f(r5)).p("post_id", r5.getPostId()).p("token", r5.getToken()).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7)).p("request_source", String.valueOf(r5.getRequestSource()));
        Long r15 = r6.getCreatorUid();
        if (r15 == null) goto L17;
        r1 = r15.toString();
    L17:
        r14.p("recieve_comment_uid", r1);
        r14.p("comment_id", r6.getPostId());
        com.yy.yylite.commonbase.hiido.i.O(r14);
        return;
    L13:
        r13 = null;
        goto L14
    L9:
        r10 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public final void j1(@NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r3, "tagId");
        Intrinsics.checkNotNullParameter(r4, "postId");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "source");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "share_panel_channel_cilck").p("tagid", r3).p("post_id", r4).p("room_id", r5).p("share_source", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…t(\"share_source\", source)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void j2(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "tabType");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "tag_square_tab_click").p("tag_square_type", r6).p("tag_square_tab_type", r5).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n            .put…     .put(\"token\", token)");
        m(r8);
    }

    public final void k() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "con_my_channel_pop_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…con_my_channel_pop_show\")");
        m(r0);
    }

    public final void k0(int r5, @NotNull BasePostInfo r6, int r7, @NotNull String r8, @Nullable String r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        Intrinsics.checkNotNullParameter(r8, "contentType");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r11 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r12 = c().p("function_id", "post_content_click").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r14 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r15 = r13.p("tag_id", r14);
        Long r16 = r6.getCreatorUid();
        if (r16 == null) goto L16;
        String r17 = r16.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("send_post_uid", r17).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r19 = "";
        if (r7 < 0) goto L20;
        String r20 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r21 = r18.p("num_id", r20).p("post_content_type", r8).p(RemoteMessageConst.Notification.URL, r9);
        if (r.k(r8, "1") == false) goto L24;
        String r22 = String.valueOf(r10);
    L25:
        com.yy.yylite.commonbase.hiido.a r23 = r21.p("num", r22);
        if (r0 == null) goto L28;
        String r24 = r0.b;
    L29:
        if (r24 == null) goto L32;
        r19 = r24;
    L32:
        com.yy.yylite.commonbase.hiido.a r25 = r23.p("head_click_post_id", r19);
        if (r0 == null) goto L36;
        String r26 = r0.c;
        if (r26 == null) goto L36;
    L37:
        com.yy.yylite.commonbase.hiido.a r27 = r25.p("token", r26).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r11)).p("activity_id", r6.getActivityId()).p("request_source", String.valueOf(r6.getRequestSource())).p("room_id", r6.getShareChannelId());
        BasePostInfo.e r28 = r6.getSharedChannel();
        if (r28 == null) goto L40;
        r2 = r28.h();
    L40:
        com.yy.yylite.commonbase.hiido.i.O(r27.p("gid", r2));
        return;
    L36:
        r26 = r6.getToken();
        goto L37
    L28:
        r24 = null;
        goto L29
    L24:
        r22 = "";
        goto L25
    L20:
        r20 = "";
        goto L21
    L16:
        r17 = null;
        goto L17
    L12:
        r14 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void k1(@NotNull String r4, @NotNull String r5, int r6, @NotNull String r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r7, "source");
        if (r6 != 0) goto L5;
        String r9 = "6";
    L25:
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "share_panel_click").p("tagid", r4).p("post_id", r5).p("share_text_id", String.valueOf(r8)).p("share_panel_type", r9).p("share_source", r7);
        Intrinsics.checkNotNullExpressionValue(r10, "event().put(KEY_FUNCTION…t(\"share_source\", source)");
        com.yy.appbase.extensions.e.b(r10);
        return;
    L5:
        if (r6 != 1) goto L7;
        r9 = "5";
        goto L25
    L7:
        if (r6 != 2) goto L9;
        r9 = "1";
        goto L25
    L9:
        if (r6 != 3) goto L11;
        r9 = "3";
        goto L25
    L11:
        if (r6 != 5) goto L13;
        r9 = "2";
        goto L25
    L13:
        if (r6 == 13) goto L19;
        switch(r6) {
            case 9: goto L18;
            case 10: goto L17;
            case 11: goto L16;
            default: goto L15;
        };
    L15:
        r9 = "";
        goto L25
    L16:
        r9 = "9";
        goto L25
    L17:
        r9 = "7";
        goto L25
    L18:
        r9 = "4";
        goto L25
    L19:
        r9 = "8";
        goto L25
    }

    public final void k2(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "tabType");
        Intrinsics.checkNotNullParameter(r6, "source");
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "tag_square_show").p("tag_square_type", r6).p("tag_square_tab_type", r5).p("token", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event()\n            .put…     .put(\"token\", token)");
        m(r8);
    }

    public final void l(@Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "distance");
        com.yy.yylite.commonbase.hiido.a r1 = c().p("function_id", "single_post_detail_pg_show");
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("post_id", r5).p("distance", r6));
    }

    public final void l0(@NotNull BasePostInfo r33, int r34, @NotNull String r35, @NotNull String r36, @NotNull String r37, @NotNull String r38, @NotNull String r39, int r40, @NotNull String r41) {
        Intrinsics.checkNotNullParameter(r33, "postInfo");
        Intrinsics.checkNotNullParameter(r35, "numId");
        Intrinsics.checkNotNullParameter(r36, "itemHeight");
        Intrinsics.checkNotNullParameter(r37, "itemVisibleHeight");
        Intrinsics.checkNotNullParameter(r38, "parentToken");
        Intrinsics.checkNotNullParameter(r39, "parentPostId");
        Intrinsics.checkNotNullParameter(r41, "qualityCommentId");
        if (TextUtils.isEmpty(r33.getCid()) == false) goto L5;
        int r0 = 2;
    L6:
        com.yy.hiyo.bbs.base.bean.a0 r4 = g(r34);
        if (r4 == null) goto L9;
        int r5 = r4.a;
    L10:
        ArrayList<TagBean> r6 = r33.getMTags();
        if (r6 == null) goto L13;
        TagBean r7 = (TagBean) kotlin.collections.r.j0(r6);
    L15:
        if (r7 == null) goto L18;
        String r17 = r7.getMTopicId();
        if (r17 == null) goto L18;
    L19:
        if (r7 == null) goto L22;
        String r18 = r7.getMId();
        if (r18 == null) goto L22;
    L23:
        String r19 = String.valueOf(r33.getCreatorUid());
        String r20 = r33.getPostId();
        if (r20 != null) goto L26;
        r20 = "";
    L26:
        String r21 = f(r33);
        String r22 = r33.getActivityId();
        boolean r3 = Intrinsics.c(com.yy.appbase.abtest.newab.d.u.getTest(), com.yy.appbase.abtest.newab.a.d);
        String r9 = r33.getDistance();
        if (r9 != null) goto L29;
        r9 = "";
    L29:
        String r24 = (String) CommonExtensionsKt.y(r3, r9, "");
        BasePostInfo.b r8 = r33.getExtData();
        if (r8 == null) goto L34;
        int r10 = 1;
        if (r8.e() != true) goto L35;
        boolean r25 = true;
    L36:
        if (r4 == null) goto L39;
        String r11 = r4.c;
        if (r11 == null) goto L39;
    L42:
        String r23 = r11;
    L43:
        String r26 = com.yy.hiyo.bbs.base.d.a.a(r5);
        if (r7 != null) goto L46;
        int r27 = 1;
    L50:
        if (r4 == null) goto L52;
        String r12 = r4.b;
    L53:
        if (r12 != null) goto L55;
        String r28 = "";
    L56:
        int r29 = r33.getRequestSource();
        String r30 = r33.getShareChannelId();
        BasePostInfo.e r1 = r33.getSharedChannel();
        if (r1 == null) goto L62;
        String r2 = r1.h();
        if (r2 == null) goto L62;
        String r31 = r2;
    L63:
        m0(r17, r18, r19, r20, r21, r35, r34, r22, r24, r0, r25, r23, r36, r37, r38, r39, r26, r27, r28, r29, r41, r30, r31);
        return;
    L62:
        r31 = "";
        goto L63
    L55:
        r28 = r12;
        goto L56
    L52:
        r12 = null;
        goto L53
    L46:
        if (r7.getMIsFollowing() == false) goto L48;
        r10 = 2;
    L48:
        r27 = r10;
    L39:
        r11 = r33.getToken();
        if (r11 != null) goto L42;
        r23 = "";
    L35:
        r25 = false;
        goto L36
    L34:
        r10 = 1;
    L22:
        r18 = "";
    L18:
        r17 = "";
        goto L19
    L13:
        r7 = null;
        goto L15
    L9:
        r5 = r40;
        goto L10
    L5:
        r0 = 1;
        goto L6
    }

    public final void l1(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "uid");
        Intrinsics.checkNotNullParameter(r7, "source");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "share_panel_friend_click").p("tagid", r4).p("post_id", r5).p("other_uid", r6).p("share_source", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(KEY_FUNCTION…t(\"share_source\", source)");
        com.yy.appbase.extensions.e.b(r8);
    }

    public final void m0(@NotNull String r19, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24, int r25, @NotNull String r26, @NotNull String r27, int r28, boolean r29, @NotNull String r30, @NotNull String r31, @NotNull String r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, int r36, @NotNull String r37, int r38, @NotNull String r39, @NotNull String r40, @NotNull String r41) {
        Intrinsics.checkNotNullParameter(r19, "topicId");
        Intrinsics.checkNotNullParameter(r20, "tagId");
        Intrinsics.checkNotNullParameter(r21, "sendUid");
        Intrinsics.checkNotNullParameter(r22, "postId");
        Intrinsics.checkNotNullParameter(r23, "postType");
        Intrinsics.checkNotNullParameter(r24, "numId");
        Intrinsics.checkNotNullParameter(r26, "activityId");
        Intrinsics.checkNotNullParameter(r27, "distance");
        Intrinsics.checkNotNullParameter(r30, "token");
        Intrinsics.checkNotNullParameter(r31, "itemHeight");
        Intrinsics.checkNotNullParameter(r32, "itemVisibleHeight");
        Intrinsics.checkNotNullParameter(r33, "parentToken");
        Intrinsics.checkNotNullParameter(r34, "parentPostId");
        Intrinsics.checkNotNullParameter(r35, "postDetailFromSource");
        Intrinsics.checkNotNullParameter(r37, "headClickPostId");
        Intrinsics.checkNotNullParameter(r39, "qualityCommentId");
        Intrinsics.checkNotNullParameter(r40, "roomId");
        Intrinsics.checkNotNullParameter(r41, "gid");
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "post_content_show").p(HmsMessageService.SUBJECT_ID, r19).p("tag_id", r20).p("send_post_uid", r21).p("post_id", r22).p("post_type", r23).p("post_pg_source", d(r25)).p("num_id", r24).p("distance", r27).p("if_in_channel", String.valueOf(r28));
        if (r29 == false) goto L5;
        String r2 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("if_digest", r2).p("token", r30).p("post_high", r31).p("post_show_high", r32).p("parent_token", r33).p("parent_post_id", r34).p("post_detail_pg_source", r35).p("head_click_post_id", r37).p("post_attributes", String.valueOf(r36)).p("request_source", String.valueOf(r38)).p("room_id", r40).p("gid", r41);
        if (TextUtils.isEmpty(r26) == true) goto L10;
        r1.p("activity_id", r26);
    L10:
        if ((!kotlin.text.h.C(r39)) == false) goto L12;
        r1.p("comment_id", r39);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r1);
        com.yy.base.logger.m.o();
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public final void m1(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "source");
        com.yy.yylite.commonbase.hiido.a r7 = c().p("function_id", "share_panel_show").p("tagid", r4).p("post_id", r5).p("share_source", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(KEY_FUNCTION…t(\"share_source\", source)");
        com.yy.appbase.extensions.e.b(r7);
    }

    public final void n(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        Intrinsics.checkNotNullParameter(r5, "activityId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_detail_show").p("post_id", r4).p("activity_id", r5));
    }

    public final void n1(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "postId");
        Intrinsics.checkNotNullParameter(r6, "uid");
        Intrinsics.checkNotNullParameter(r7, "source");
        Intrinsics.checkNotNullParameter(r8, "roomId");
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "share_panel_usually_chat_cilck").p("tagid", r4).p("post_id", r5).p("other_uid", r6).p("share_source", r7).p("room_id", r8);
        Intrinsics.checkNotNullExpressionValue(r9, "event().put(KEY_FUNCTION…  .put(\"room_id\", roomId)");
        com.yy.appbase.extensions.e.b(r9);
    }

    public final void o(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "tip");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "add_tag_page_post_click").p("tip_subject", r4).p("tag_id", r5));
    }

    public final void o0(int r4, @NotNull BasePostInfo r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "post_delete_click").p("post_pg_source", d(r4)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7));
        TagBean r9 = e(r5);
        String r0 = null;
        if (r9 == null) goto L5;
        String r10 = r9.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p(HmsMessageService.SUBJECT_ID, r10);
        TagBean r12 = e(r5);
        if (r12 == null) goto L9;
        String r13 = r12.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("tag_id", r13);
        Long r15 = r5.getCreatorUid();
        if (r15 == null) goto L13;
        r0 = r15.toString();
    L13:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("send_post_uid", r0).p("post_type", f(r5)).p("post_id", r5.getPostId());
        if (r6 < 0) goto L16;
        String r17 = String.valueOf(r6 + 1);
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("num_id", r17));
        return;
    L16:
        r17 = "";
        goto L17
    L9:
        r13 = null;
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    public final void o1(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_good_double_click").p("like_type", String.valueOf(r4)));
    }

    @SuppressLint({"LogUsage"})
    public final void p(int r4, long r5, long r7, @Nullable BasePostInfo r9, int r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r12, "role");
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "send_post_req_public").p("res", String.valueOf(r4)).p("upload_time", String.valueOf(r5)).p("ab_value", "B").p("complete_time", String.valueOf(r7));
        String r8 = null;
        String r13 = "";
        if (r9 == null) goto L8;
        TagBean r14 = e(r9);
        if (r14 == null) goto L7;
        String r15 = r14.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r16 = r6.p(HmsMessageService.SUBJECT_ID, r15);
        if (r9 == null) goto L15;
        TagBean r17 = e(r9);
        if (r17 == null) goto L14;
        String r18 = r17.getMId();
    L16:
        com.yy.yylite.commonbase.hiido.a r19 = r16.p("tag_id", r18);
        if (r9 == null) goto L22;
        Long r20 = r9.getCreatorUid();
        if (r20 == null) goto L21;
        String r21 = r20.toString();
    L23:
        com.yy.yylite.commonbase.hiido.a r22 = r19.p("send_post_uid", r21);
        if (r9 == null) goto L26;
        r13 = f(r9);
    L26:
        com.yy.yylite.commonbase.hiido.a r23 = r22.p("post_type", r13);
        if (r9 == null) goto L29;
        r8 = r9.getPostId();
    L29:
        com.yy.yylite.commonbase.hiido.i.O(r23.p("post_id", r8).p("post_pg_source", d(r10)).p("room_id", r11).p("user_role", r12));
        return;
    L21:
        r21 = null;
        goto L23
    L22:
        r21 = "";
        goto L23
    L14:
        r18 = null;
        goto L16
    L15:
        r18 = "";
        goto L16
    L7:
        r15 = null;
        goto L9
    L8:
        r15 = "";
        goto L9
    }

    public final void p0(@NotNull String r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "postId");
        Intrinsics.checkNotNullParameter(r6, "switchType");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "post_detail_down_slide_switch").p("post_pg_source", d(1)).p("post_id", r4).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r5)).p("switch_post_type", r6));
    }

    public final void p1(@NotNull BasePostInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_module_click").p("post_id", r4.getPostId()).p("token", r4.getToken()).p("post_pg_source", d(2)).p("module_name", "Hago Tv").p("num_id", String.valueOf(r5 + 1)));
    }

    public final void q(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "bannerId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "bbs_banner_click").p("banner_id", r4));
    }

    public final void q0(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "token");
        com.yy.yylite.commonbase.hiido.a r7 = c().p("function_id", "detail_page_show").p("detail_type", r5).p("token", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(KEY_FUNCTION…   .put(KEY_TOKEN, token)");
        com.yy.appbase.extensions.e.b(r7);
    }

    public final void q1(@NotNull BasePostInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "list_more_but_click").p("post_id", r4.getPostId()).p("token", r4.getToken()).p("post_pg_source", d(2)).p("module_name", "Hago Tv").p("num_id", String.valueOf(r5 + 1)).p("module_id", "4"));
    }

    public final void r(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "bannerId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "bbs_banner_show").p("banner_id", r4));
    }

    public final void r0(int r7, long r8, int r10, @Nullable BasePostInfo r11) {
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r7);
        if (r0 == null) goto L5;
        r10 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r1 = c().p("function_id", "post_effect_time");
        Integer r2 = null;
        String r3 = "";
        if (r11 == null) goto L11;
        TagBean r4 = e(r11);
        if (r4 == null) goto L10;
        String r5 = r4.getMTopicId();
    L12:
        com.yy.yylite.commonbase.hiido.a r6 = r1.p(HmsMessageService.SUBJECT_ID, r5);
        if (r11 == null) goto L18;
        TagBean r9 = e(r11);
        if (r9 == null) goto L17;
        String r12 = r9.getMId();
    L19:
        com.yy.yylite.commonbase.hiido.a r13 = r6.p("tag_id", r12);
        if (r11 == null) goto L25;
        Long r14 = r11.getCreatorUid();
        if (r14 == null) goto L25;
        String r15 = r14.toString();
        if (r15 == null) goto L25;
    L26:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("send_post_uid", r15);
        if (r11 == null) goto L29;
        String r17 = f(r11);
    L30:
        com.yy.yylite.commonbase.hiido.a r18 = r16.p("post_type", r17);
        if (r11 == null) goto L33;
        String r19 = r11.getPostId();
    L34:
        com.yy.yylite.commonbase.hiido.a r20 = r18.p("post_id", r19).p("post_pg_source", d(r7)).p("remain_time", String.valueOf(r8));
        if (r0 == null) goto L37;
        String r21 = r0.b;
    L38:
        if (r21 != null) goto L40;
        r21 = "";
    L40:
        com.yy.yylite.commonbase.hiido.a r22 = r20.p("head_click_post_id", r21);
        if (r0 == null) goto L46;
        String r23 = r0.c;
        if (r23 == null) goto L46;
    L45:
        r3 = r23;
    L50:
        com.yy.yylite.commonbase.hiido.a r24 = r22.p("token", r3).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r10));
        if (r11 == null) goto L53;
        r2 = Integer.valueOf(r11.getRequestSource());
    L53:
        com.yy.yylite.commonbase.hiido.i.O(r24.p("request_source", String.valueOf(r2)));
        return;
    L46:
        if (r11 == null) goto L48;
        r23 = r11.getToken();
    L49:
        if (r23 != null) goto L45;
    L48:
        r23 = null;
        goto L49
    L37:
        r21 = null;
        goto L38
    L33:
        r19 = null;
        goto L34
    L29:
        r17 = "";
    L25:
        r15 = "";
        goto L26
    L17:
        r12 = null;
        goto L19
    L18:
        r12 = "";
        goto L19
    L10:
        r5 = null;
        goto L12
    L11:
        r5 = "";
        goto L12
    }

    public final void r1(@NotNull BasePostInfo r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_module_show").p("post_id", r4.getPostId()).p("token", r4.getToken()).p("post_pg_source", d(2)).p("module_name", "Hago Tv").p("num_id", String.valueOf(r5 + 1)));
    }

    public final void s(int r6, int r7, int r8, @Nullable String r9) {
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r6);
        if (r0 == null) goto L5;
        r8 = r0.a;
    L5:
        String r1 = "";
        if (r0 == null) goto L11;
        String r2 = r0.c;
        if (r2 == null) goto L11;
        r9 = r2;
    L13:
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "bbs_show_time").p("post_pg_source", d(r6)).p("remain_time", String.valueOf(r7));
        if (r0 == null) goto L16;
        String r11 = r0.b;
    L17:
        if (r11 == null) goto L20;
        r1 = r11;
    L20:
        com.yy.yylite.commonbase.hiido.i.O(r10.p("head_click_post_id", r1).p("token", r9).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8)));
        return;
    L16:
        r11 = null;
    L11:
        if (r9 != null) goto L13;
        r9 = "";
        goto L13
    }

    public final void s0(int r5, @NotNull BasePostInfo r6, int r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r9 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r10 = c().p("function_id", "post_good_click").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r11 = r10.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r12 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r13 = r11.p("tag_id", r12);
        Long r14 = r6.getCreatorUid();
        if (r14 == null) goto L16;
        String r15 = r14.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("send_post_uid", r15).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r17 = "";
        if (r7 < 0) goto L20;
        String r18 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r19 = r16.p("num_id", r18);
        if (r8 == false) goto L24;
        String r20 = "1";
    L25:
        com.yy.yylite.commonbase.hiido.a r21 = r19.p("good_type", r20);
        if (r0 == null) goto L28;
        r2 = r0.b;
    L28:
        if (r2 == null) goto L31;
        r17 = r2;
    L31:
        com.yy.yylite.commonbase.hiido.a r22 = r21.p("head_click_post_id", r17);
        if (r0 == null) goto L35;
        String r23 = r0.c;
        if (r23 == null) goto L35;
    L36:
        com.yy.yylite.commonbase.hiido.a r24 = r22.p("token", r23).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r9)).p("request_source", String.valueOf(r6.getRequestSource()));
        if (TextUtils.isEmpty(r6.getActivityId()) == true) goto L39;
        r24.p("activity_id", r6.getActivityId());
    L39:
        com.yy.yylite.commonbase.hiido.i.O(r24);
        return;
    L35:
        r23 = r6.getToken();
        goto L36
    L24:
        r20 = "2";
        goto L25
    L20:
        r18 = "";
        goto L21
    L16:
        r15 = null;
        goto L17
    L12:
        r12 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void s1() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "squre_pg_show"));
    }

    public final void t(int r5, @NotNull BasePostInfo r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r7 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r1 = c().p("function_id", "post_chat_click").p("post_id", r6.getPostId());
        Long r2 = r6.getCreatorUid();
        String r3 = null;
        if (r2 == null) goto L8;
        String r4 = r2.toString();
    L9:
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("send_post_uid", r4).p("post_type", f(r6));
        TagBean r9 = e(r6);
        if (r9 == null) goto L12;
        r3 = r9.getMId();
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("tag_id", r3).p("post_pg_source", d(r5)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7)));
        return;
    L8:
        r4 = null;
        goto L9
    }

    public final void t0() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "new_guide_pop_close_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION…w_guide_pop_close_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void t1(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "subjectId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "squre_pg_show_time").p(HmsMessageService.SUBJECT_ID, r4).p("remain_time", String.valueOf(r5)));
    }

    public final void u(@Nullable String r4, @Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "pgSource");
        if (r4 == null) goto L7;
        if (r5 == null) goto L8;
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "enter_channel_room_bybbs").p("post_id", r4).p("create_uid", r5).p("post_pg_source", r6));
        return;
    L8:
        return;
    }

    public final void u0() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "new_guide_pop_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(KEY_FUNCTION_ID, \"new_guide_pop_show\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void u1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "topicId");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "squre_pg_subject_show").p(HmsMessageService.SUBJECT_ID, r4));
    }

    public final void v(int r4, @Nullable String r5, @Nullable String r6, @NotNull String r7, @NotNull String r8, @NotNull BasePostInfo r9, boolean r10, @Nullable String r11) {
        Intrinsics.checkNotNullParameter(r7, "tagId");
        Intrinsics.checkNotNullParameter(r8, "activityId");
        Intrinsics.checkNotNullParameter(r9, "basePostInfo");
        com.yy.yylite.commonbase.hiido.a r12 = c().p("function_id", "comment_show").p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r4));
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("comment_id", r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("post_id", r6).p("tag_id", r7).p("activity_id", r8).p("post_type", f(r9));
        if (r10 == false) goto L11;
        String r15 = "3";
    L12:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("good_type", r15);
        if (r11 != null) goto L15;
        r11 = "";
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("token", r11));
        return;
    L11:
        r15 = "4";
        goto L12
    }

    public final void v0(int r5, @NotNull BasePostInfo r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "postInfo");
        com.yy.hiyo.bbs.base.bean.a0 r0 = g(r5);
        if (r0 == null) goto L5;
        r8 = r0.a;
    L5:
        com.yy.yylite.commonbase.hiido.a r9 = c().p("function_id", "post_head_click").p("post_pg_source", d(r5));
        TagBean r1 = e(r6);
        String r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMTopicId();
    L9:
        com.yy.yylite.commonbase.hiido.a r10 = r9.p(HmsMessageService.SUBJECT_ID, r3);
        TagBean r4 = e(r6);
        if (r4 == null) goto L12;
        String r11 = r4.getMId();
    L13:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("tag_id", r11);
        Long r13 = r6.getCreatorUid();
        if (r13 == null) goto L16;
        String r14 = r13.toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("send_post_uid", r14).p("post_type", f(r6)).p("post_id", r6.getPostId());
        String r16 = "";
        if (r7 < 0) goto L20;
        String r17 = String.valueOf(r7 + 1);
    L21:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("num_id", r17);
        if (r0 == null) goto L24;
        r2 = r0.b;
    L24:
        if (r2 == null) goto L27;
        r16 = r2;
    L27:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("head_click_post_id", r16);
        if (r0 == null) goto L31;
        String r20 = r0.c;
        if (r20 == null) goto L31;
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r19.p("token", r20).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r8)).p("request_source", String.valueOf(r6.getRequestSource())));
        return;
    L31:
        r20 = r6.getToken();
        goto L32
    L20:
        r17 = "";
        goto L21
    L16:
        r14 = null;
        goto L17
    L12:
        r11 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void v1() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_post_detail_user_head_click"));
    }

    public final void w(@Nullable String r4, @Nullable String r5, @Nullable String r6, @NotNull BasePostInfo r7, @Nullable String r8, int r9, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r7, "basePostInfo");
        com.yy.yylite.commonbase.hiido.a r11 = c().p("function_id", "comment_effect_time").p("post_id", r4).p("tag_id", r5).p("activity_id", r6).p("post_type", f(r7)).p("remain_time", r8).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r9));
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("token", r10));
    }

    public final void w1(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "state");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_post_detail_user_more_click").p("post_person_active", r4));
    }

    public final void x(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_fill_paperwork_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void x0(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "post_lead_btn_click").p("view_mode", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…de\", viewMode.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void x1() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_post_detail_user_show"));
    }

    public final void y(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_fill_tag_name").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void y0(int r4, @NotNull BasePostInfo r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "postInfo");
        com.yy.yylite.commonbase.hiido.a r8 = c().p("function_id", "post_more_click").p("post_pg_source", d(r4)).p("post_detail_pg_source", com.yy.hiyo.bbs.base.d.a.a(r7));
        TagBean r9 = e(r5);
        String r0 = null;
        if (r9 == null) goto L5;
        String r10 = r9.getMTopicId();
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p(HmsMessageService.SUBJECT_ID, r10);
        TagBean r12 = e(r5);
        if (r12 == null) goto L9;
        String r13 = r12.getMId();
    L10:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("tag_id", r13);
        Long r15 = r5.getCreatorUid();
        if (r15 == null) goto L13;
        r0 = r15.toString();
    L13:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("send_post_uid", r0).p("post_type", f(r5)).p("post_id", r5.getPostId());
        if (r6 < 0) goto L16;
        String r17 = String.valueOf(r6 + 1);
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r16.p("num_id", r17).p("token", r5.getToken()));
        return;
    L16:
        r17 = "";
        goto L17
    L9:
        r13 = null;
        goto L10
    L5:
        r10 = null;
        goto L6
    }

    public final void y1() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "square_post_follow_click"));
    }

    public final void z(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "create_pg_show").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }

    public final void z0(@Nullable BasePostInfo r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "type");
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "post_manage_click");
        String r1 = null;
        if (r5 == null) goto L8;
        TagBean r2 = e(r5);
        if (r2 == null) goto L7;
        String r3 = r2.getMId();
    L9:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("tag_id", r3);
        if (r5 == null) goto L12;
        r1 = r5.getPostId();
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("post_id", r1).p("post_manage_type", r6));
        return;
    L7:
        r3 = null;
        goto L9
    L8:
        r3 = "";
        goto L9
    }

    public final void z1(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = c().p("function_id", "submit_confirm_pop_no_but_click").p("create_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(KEY_FUNCTION…\", createType.toString())");
        com.yy.appbase.extensions.e.b(r5);
    }
}
