package com.yy.hiyo.emotion.base.customemoji;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    @NotNull
    public static final j a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;

    static {
        a = new j();
        b = "";
        c = "";
        d = "";
    }

    private j() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void n(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(b().p("function_id", r3).p("scene_type", "2"));
    }

    private final void o(String r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(b().p("function_id", r3).p("scene_type", "2").p("num", String.valueOf(r4)));
    }

    private final void p(String r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", r3).p("scene_type", "1").p("num", String.valueOf(r4)));
    }

    private final void q(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", r3).p("scene_type", "1"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a b() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…           .put(GID, gid)");
        return r0;
    }

    public final void c(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "userRole");
        Intrinsics.checkNotNullParameter(r4, "gid");
        b = r2;
        c = r3;
        d = r4;
    }

    public final void d() {
        n("face_up_click");
    }

    public final void e() {
        q("face_up_click");
    }

    public final void f() {
        n("face_manage_edit_click");
    }

    public final void g() {
        q("face_manage_edit_click");
    }

    public final void h(int r2) {
        o("face_up_photo_click", r2);
    }

    public final void i(int r2) {
        p("face_up_photo_click", r2);
    }

    public final void j(int r2) {
        o("face_manage_delete_ok_click", r2);
    }

    public final void k(int r2) {
        p("face_manage_delete_ok_click", r2);
    }

    public final void l(int r2) {
        o("face_manage_delete_click", r2);
    }

    public final void m(int r2) {
        p("face_manage_delete_click", r2);
    }

    public final void r(int r2) {
        o("face_manage_select_face_click", r2);
    }

    public final void s(int r2) {
        p("face_manage_select_face_click", r2);
    }
}
