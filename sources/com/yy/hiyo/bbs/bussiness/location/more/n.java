package com.yy.hiyo.bbs.bussiness.location.more;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private b a;

    @Nullable
    private YYTextView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYTextView g;
    private boolean h;
    private int i;

    public n() {
    }

    public static /* synthetic */ void a(n r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(n r0, View r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void c(n r0, Dialog r1, View r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void d(n r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void e(n r0, View r1) {
        f(r0, r1);
    }

    private static final void f(n r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        boolean r8 = !r6.h;
        r6.h = r8;
        if (r8 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "choose_button_click");
        String r3 = "4";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("choose_type", r3).p("token", ""));
        r6.m();
        return;
    L5:
        r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "choose_button_click");
        r3 = "5";
        goto L6
    }

    private static final void g(n r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r4 = r1.a;
        if (r4 == null) goto L5;
        r4.q2(r1.i, r1.h);
    L5:
        r2.dismiss();
    }

    private static final void h(n r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "choose_button_click").p("choose_type", "1").p("token", ""));
        r2.i = 0;
        r2.n();
    }

    private static final void i(n r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "choose_button_click").p("choose_type", "2").p("token", ""));
        r2.i = 2;
        r2.n();
    }

    private static final void j(n r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "choose_button_click").p("choose_type", "3").p("token", ""));
        r2.i = 1;
        r2.n();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.s0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        Window r0 = r4.getWindow();
        if (r0 == null) goto L7;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L8:
        if (r1 == null) goto L10;
        r1.gravity = 80;
    L10:
        if (r1 == null) goto L12;
        r1.width = -1;
    L12:
        if (r0 == null) goto L14;
        r0.setAttributes(r1);
    L14:
        Intrinsics.e(r0);
        r0.setContentView(R.layout.dialog_location_select);
        this.b = (YYTextView) r0.findViewById(R.id.tvAll);
        this.c = (YYTextView) r0.findViewById(R.id.tvMan);
        this.d = (YYTextView) r0.findViewById(R.id.tvWoman);
        this.f = (YYImageView) r0.findViewById(R.id.chat_room_message_switch);
        this.g = (YYTextView) r0.findViewById(R.id.tvConfirm);
        YYImageView r2 = this.f;
        if (r2 == null) goto L17;
        r2.setOnClickListener(new i(this));
    L17:
        YYTextView r3 = this.g;
        if (r3 == null) goto L20;
        r3.setOnClickListener(new j(this, r4));
    L20:
        YYTextView r5 = this.b;
        if (r5 == null) goto L23;
        r5.setOnClickListener(new k(this));
    L23:
        YYTextView r6 = this.c;
        if (r6 == null) goto L26;
        r6.setOnClickListener(new l(this));
    L26:
        YYTextView r7 = this.d;
        if (r7 == null) goto L29;
        r7.setOnClickListener(new m(this));
    L29:
        m();
        n();
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void k(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    public final void l(int r1, boolean r2) {
        this.h = r2;
        this.i = r1;
    }

    public final void m() {
        if (this.h == false) goto L7;
        YYImageView r0 = this.f;
        if (r0 == null) goto L12;
        int r1 = R.drawable.icon_on;
    L10:
        r0.setBackgroundResource(r1);
        return;
    L12:
        return;
    L7:
        r0 = this.f;
        if (r0 == null) goto L13;
        r1 = R.drawable.icon_off;
        goto L10
    }

    public final void n() {
        int r0 = this.i;
        if (r0 != 0) goto L5;
        YYTextView r1 = this.b;
        if (r1 == null) goto L48;
        r1.setTextColor(com.yy.base.utils.i.e("#ffffff"));
    L48:
        YYTextView r2 = this.b;
        if (r2 == null) goto L51;
        r2.setBackgroundResource(R.drawable.shape_filter_content);
    L51:
        YYTextView r3 = this.c;
        if (r3 == null) goto L54;
        r3.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L54:
        YYTextView r4 = this.c;
        if (r4 == null) goto L57;
        r4.setBackgroundResource(R.drawable.shape_filter_content_default);
    L57:
        YYTextView r5 = this.d;
        if (r5 == null) goto L60;
        r5.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L60:
        YYTextView r6 = this.d;
        if (r6 == null) goto L66;
    L62:
        r6.setBackgroundResource(R.drawable.shape_filter_content_default);
        return;
    L66:
        return;
    L5:
        if (r0 != 1) goto L7;
        YYTextView r7 = this.d;
        if (r7 == null) goto L30;
        r7.setTextColor(com.yy.base.utils.i.e("#ffffff"));
    L30:
        YYTextView r8 = this.d;
        if (r8 == null) goto L33;
        r8.setBackgroundResource(R.drawable.shape_filter_content);
    L33:
        YYTextView r9 = this.c;
        if (r9 == null) goto L36;
        r9.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L36:
        YYTextView r10 = this.c;
        if (r10 == null) goto L39;
        r10.setBackgroundResource(R.drawable.shape_filter_content_default);
    L39:
        YYTextView r11 = this.b;
        if (r11 == null) goto L42;
        r11.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L42:
        r6 = this.b;
        if (r6 != null) goto L62;
        return;
    L7:
        if (r0 != 2) goto L67;
        YYTextView r12 = this.c;
        if (r12 == null) goto L12;
        r12.setTextColor(com.yy.base.utils.i.e("#ffffff"));
    L12:
        YYTextView r13 = this.c;
        if (r13 == null) goto L15;
        r13.setBackgroundResource(R.drawable.shape_filter_content);
    L15:
        YYTextView r14 = this.b;
        if (r14 == null) goto L18;
        r14.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L18:
        YYTextView r15 = this.b;
        if (r15 == null) goto L21;
        r15.setBackgroundResource(R.drawable.shape_filter_content_default);
    L21:
        YYTextView r16 = this.d;
        if (r16 == null) goto L24;
        r16.setTextColor(com.yy.base.utils.i.e("#0b0505"));
    L24:
        r6 = this.d;
        if (r6 != null) goto L62;
        return;
    }
}
