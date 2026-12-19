package com.yy.hiyo.component.publicscreen.reply;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_reply_click").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, "1"));
    }

    public final void c(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_reply_show").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, "1"));
    }

    public final void d(@Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_cite_click").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, String.valueOf(r5)));
    }

    public final void e(@Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_cite_show").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, String.valueOf(r5)));
    }

    public final void f(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_reply_click").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, "2"));
    }

    public final void g(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "message_reply_show").p("room_id", r4).p(RemoteMessageConst.MSGTYPE, "2"));
    }
}
