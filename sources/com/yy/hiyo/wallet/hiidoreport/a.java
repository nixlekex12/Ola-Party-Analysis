package com.yy.hiyo.wallet.hiidoreport;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131203").p("function_id", "retroactive_done_toast_show").p(RemoteMessageConst.Notification.CONTENT, r5));
    }

    public final void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("IM_gift_panel_show"));
    }
}
