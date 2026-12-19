package com.yy.hiyo.channel.base.service.familypartyactivity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("60129080").p("function_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(EVENT_I…function_id\", functionId)");
        return r4;
    }

    public final void b(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "1";
    L5:
        i.O(a("announce_click").p("announce_status", r4));
        return;
    L4:
        r4 = "0";
        goto L5
    }

    public final void c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        i.O(a("book_click").p("position", r3));
    }

    public final void d() {
        i.O(a("cancel_click"));
    }

    public final void e(int r3) {
        if (r3 != 15) goto L5;
        String r4 = "creator";
    L6:
        i.O(a("entrance_click").p("member_type", r4));
        return;
    L5:
        r4 = "admin";
        goto L6
    }

    public final void f(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("initiate_click");
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("name_content", r4);
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        i.O(r6.p("details_content", r5));
    }

    public final void g(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        i.O(a("join_click").p("position", r3));
    }

    public final void h() {
        i.O(a("knowmoredetails_click"));
    }
}
