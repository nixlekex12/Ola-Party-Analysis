package com.yy.hiyo.im.session.report;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.im.session.model.u;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    public static final void c(@NotNull u r3) {
        Intrinsics.checkNotNullParameter(r3, "session");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "8").p("message_uit_amount_redpoint", String.valueOf(r3.E())).p("left_time", String.valueOf(r3.E0())));
    }

    public final void a(@NotNull u r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "session");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "8").p("message_uit_amount_redpoint", String.valueOf(r5)).p("left_time", String.valueOf(r4.E0())));
    }

    public final void b(@NotNull u r4) {
        Intrinsics.checkNotNullParameter(r4, "session");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "interested_account_delete").p("message_uit_amount_redpoint", String.valueOf(r4.E())).p("left_time", String.valueOf(r4.E0())));
    }
}
