package com.yy.hiyo.im.session.ui.window;

import com.yy.hiyo.im.session.base.data.BaseTab;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    @NotNull
    public static final o a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BaseTab.Type.values().length];
            r0[BaseTab.Type.CHAT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[BaseTab.Type.ROOM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[BaseTab.Type.CHANNEL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[BaseTab.Type.DISCOVER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        a = new o();
    }

    private o() {
    }

    private final com.yy.yylite.commonbase.hiido.a o(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    public final void A(@NotNull BaseTab.Type r4) {
        Intrinsics.checkNotNullParameter(r4, "tabType");
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        String r6 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L20;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_guide_show");
        if (r1 == null) goto L20;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("sidebar_type", r6);
    L21:
        com.yy.yylite.commonbase.hiido.i.O(r7);
        return;
    L20:
        r7 = null;
        goto L21
    L5:
        if (r5 != 2) goto L7;
        r6 = "2";
        goto L15
    L7:
        if (r5 != 3) goto L9;
        r6 = "3";
        goto L15
    L9:
        if (r5 == 4) goto L11;
        r6 = "0";
        goto L15
    L11:
        r6 = "4";
        goto L15
    }

    public final void a() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "im_channel_guide_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("guide_type", "1");
        if (r2 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("click_area", "1");
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        return;
    L9:
        r3 = null;
        goto L10
    }

    public final void b() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "im_channel_guide_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("guide_type", "1");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "im_channel_guide_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("click_area", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void d(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "channel_invite_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("room_id", r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void e(@Nullable String r5, @Nullable Integer r6) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        com.yy.yylite.commonbase.hiido.a r1 = null;
        if (r0 == null) goto L12;
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("function_id", "channel_page_show");
        if (r2 == null) goto L12;
        if (r6 == null) goto L8;
        String r7 = r6.toString();
    L9:
        com.yy.yylite.commonbase.hiido.a r8 = r2.p("room_amount", r7);
        if (r8 == null) goto L12;
        r1 = r8.p("room_id", r5);
        goto L12
    L8:
        r7 = null;
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }

    public final void f(int r4, @Nullable String r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_click");
        if (r1 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("unread_message_amount", String.valueOf(r4));
        if (r7 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("room_id", r5);
        if (r8 == null) goto L16;
        if (r6 == false) goto L12;
        String r9 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("channel_type", r9);
        if (r10 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("sidebar_type", "3");
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r11);
        return;
    L12:
        r9 = "2";
    L16:
        r11 = null;
        goto L17
    }

    public final void g(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_double_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("room_id", r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_double_click_guide_show");
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void i(@Nullable String r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_show");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("unread_message_amount", String.valueOf(r5));
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("sidebar_type", "3");
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L11:
        r8 = null;
        goto L12
    }

    public final void j(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("unread_message_amount", String.valueOf(r4));
        if (r5 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("sidebar_type", "1");
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r6);
        return;
    L9:
        r6 = null;
        goto L10
    }

    public final void k(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_show");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("unread_message_amount", String.valueOf(r4));
        if (r5 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("sidebar_type", "1");
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r6);
        return;
    L9:
        r6 = null;
        goto L10
    }

    public final void l(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "channel_create_party_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("room_id", r4);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void m() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("sidebar_type", "4");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void n() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("sidebar_type", "4");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void p() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "message_page_show");
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void q() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "my_room_page_show");
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void r() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "im_channel_guide_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("guide_type", "2");
        if (r2 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("click_area", "1");
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r3);
        return;
    L9:
        r3 = null;
        goto L10
    }

    public final void s() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "im_channel_guide_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("guide_type", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void t(int r4, int r5, int r6) {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023781");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "IM_message_num");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("message_num", String.valueOf(r4));
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("message_singe_num", String.valueOf(r5));
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("pin_num", String.valueOf(r6));
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void u() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("sidebar_type", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void v() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("sidebar_type", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void w() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_slide_guide_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("click_area", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void x() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_slide");
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void y(@NotNull BaseTab.Type r5) {
        Intrinsics.checkNotNullParameter(r5, "tabType");
        int r6 = a.a[r5.ordinal()];
        if (r6 != 1) goto L5;
        String r7 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L22;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_guide_click");
        if (r1 == null) goto L22;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("click_area", "1");
        if (r2 == null) goto L22;
        com.yy.yylite.commonbase.hiido.a r8 = r2.p("sidebar_type", r7);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L22:
        r8 = null;
        goto L23
    L5:
        if (r6 != 2) goto L7;
        r7 = "2";
        goto L15
    L7:
        if (r6 != 3) goto L9;
        r7 = "3";
        goto L15
    L9:
        if (r6 == 4) goto L11;
        r7 = "0";
        goto L15
    L11:
        r7 = "4";
        goto L15
    }

    public final void z() {
        com.yy.yylite.commonbase.hiido.a r0 = o("20023799");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sidebar_guide_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("click_area", "2");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }
}
