package com.yy.hiyo.channel.module.notice.newnotice;

import com.yy.hiyo.im.base.ChannelNoticeMessage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "group_notice_clear_click");
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…roup_notice_clear_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void b() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "in_sure_group_notice_clear_click");
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…roup_notice_clear_click\")");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void c(@NotNull ChannelNoticeMessage r10) {
        Intrinsics.checkNotNullParameter(r10, "item");
        if (r10.getWhetherRequest() != true) goto L5;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "group_notice_card_show").p("room_id", r10.getChannelId()).p("group_notice_message_type", String.valueOf(r10.getType())).p("role_type", String.valueOf(r10.getRolePerspectiveType())).p("group_notice_type", "1");
        String r0 = "buildHiidoEvent(EVENT_ID…\"group_notice_type\", \"1\")";
    L6:
        Intrinsics.checkNotNullExpressionValue(r11, r0);
        com.yy.appbase.extensions.e.b(r11);
        return;
    L5:
        r11 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "group_notice_card_show").p("room_id", r10.getChannelId()).p("group_notice_message_type", String.valueOf(r10.getType())).p("role_type", String.valueOf(r10.getRolePerspectiveType())).p("group_notice_type", "2");
        r0 = "buildHiidoEvent(EVENT_ID…\"group_notice_type\", \"2\")";
        goto L6
    }

    public final void d(@NotNull String r4, @NotNull ChannelNoticeMessage r5) {
        Intrinsics.checkNotNullParameter(r4, "isJoinType");
        Intrinsics.checkNotNullParameter(r5, "item");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "group_notice_card_click").p("room_id", r5.getChannelId()).p("group_notice_message_type", String.valueOf(r5.getType())).p("role_type", String.valueOf(r5.getRolePerspectiveType())).p("join_channel_or_not", r4);
        Intrinsics.checkNotNullExpressionValue(r6, "buildHiidoEvent(EVENT_ID…nnel_or_not\", isJoinType)");
        com.yy.appbase.extensions.e.b(r6);
    }

    public final void e(boolean r4, @NotNull ChannelNoticeMessage r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "group_notice_operation_click").p("room_id", r5.getChannelId()).p("group_notice_message_type", String.valueOf(r5.getType()));
        if (r4 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("requset_operation_type", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "buildHiidoEvent(EVENT_ID… (isAccept) \"1\" else \"2\")");
        com.yy.appbase.extensions.e.b(r8);
        return;
    L5:
        r7 = "2";
        goto L6
    }
}
