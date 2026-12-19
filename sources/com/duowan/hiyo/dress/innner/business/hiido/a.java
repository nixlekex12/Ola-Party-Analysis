package com.duowan.hiyo.dress.innner.business.hiido;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("color_page_close_click"));
    }

    public final void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("color_buttom_click"));
    }

    public final void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("color_page_show"));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("comfirm_buttom_click"));
    }

    public final void e() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("diy_page_show"));
    }

    public final void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("texture_buttom_click"));
    }

    public final void g(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("texture_choose_click").p("map_number", r3));
    }

    public final void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("texture_page_show"));
    }

    public final void i(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("private_diy_click");
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        i.O(r0.p("status", r4));
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public final void j(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("public_diy_click");
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        i.O(r0.p("status", r4));
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public final void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("recall_buttom_click"));
    }

    public final void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("renew_buttom_click"));
    }

    public final void m(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "id");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("diy_model_click").p("goods_id", r3));
    }

    public final void n() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("next_buttom_click"));
    }

    public final void o() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("diy_model_page_show"));
    }

    public final void p(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("upload_diygood_click");
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        i.O(r0.p("status", r4));
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public final void q() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("upload_photo_click"));
    }

    public final void r() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e("uploadsuccess_pop_show"));
    }
}
