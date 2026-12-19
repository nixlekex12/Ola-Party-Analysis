package com.yy.hiyo.channel.component.youtubeshare;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.databinding.m4;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ShareLinkInputDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final Context a;
    private final int b;

    @NotNull
    private final a c;
    private m4 d;

    @Nullable
    private View f;

    @Nullable
    private Dialog g;

    public interface a {
        void Y6();

        void j7(@NotNull String r1, @NotNull Function2<? super ShareLinkBean, ? super String, Unit> r2);
    }

    public ShareLinkInputDialog(@NotNull Context r2, int r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "doAction");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(ShareLinkInputDialog r0, View r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void b(ShareLinkInputDialog r0, DialogInterface r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void c(ShareLinkInputDialog r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void d(ShareLinkInputDialog r0, View r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void e(ShareLinkInputDialog r0, View r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void f(View r0, ShareLinkInputDialog r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ Context g(ShareLinkInputDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ Dialog h(ShareLinkInputDialog r0) {
        return r0.g;
    }

    public static final /* synthetic */ int i(ShareLinkInputDialog r0) {
        return r0.b;
    }

    private static final void j(ShareLinkInputDialog r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_cancel").p("user_role", String.valueOf(r2.b)));
    }

    private final void k(View r7) {
        m4 r8 = this.d;
        m4 r0 = null;
        if (r8 != null) goto L5;
        Intrinsics.x("binding");
        r8 = null;
    L5:
        r8.f.setText(x0.l(R.string.tips_share_search_button, new Object[]{"🎬"}));
        m4 r9 = this.d;
        if (r9 != null) goto L8;
        Intrinsics.x("binding");
        r9 = null;
    L8:
        r9.c.setOnClickListener(new b(this));
        m4 r10 = this.d;
        if (r10 != null) goto L11;
        Intrinsics.x("binding");
        r10 = null;
    L11:
        r10.b.setOnClickListener(new c(this));
        m4 r11 = this.d;
        if (r11 != null) goto L14;
        Intrinsics.x("binding");
        r11 = null;
    L14:
        r11.d.setOnClickListener(new d(this));
        m4 r12 = this.d;
        if (r12 != null) goto L17;
        Intrinsics.x("binding");
    L18:
        r0.f.setOnClickListener(new e(this));
        return;
    L17:
        r0 = r12;
        goto L18
    }

    private static final void l(ShareLinkInputDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Dialog r4 = r2.g;
        if (r4 == null) goto L5;
        r4.dismiss();
    L5:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_cancel").p("user_role", String.valueOf(r2.b)));
    }

    private static final void m(final ShareLinkInputDialog r3, final View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r4.postDelayed(new f(r4, r3), 200);
    }

    private static final void n(View r1, ShareLinkInputDialog r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.requestFocus();
        r1.requestFocusFromTouch();
        a0.d(r2.a, r1);
    }

    private static final void o(final ShareLinkInputDialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m4 r6 = r4.d;
        m4 r0 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("binding");
        r6 = null;
    L5:
        final String r7 = r6.b.getText().toString();
        if (r7.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        ToastUtils.l(r4.a, R.string.empty_share_url_toast);
        return;
    L12:
        r4.c.j7(r7, new ShareLinkInputDialog$initView$3$1(r4, r7));
        Context r8 = r4.a;
        m4 r9 = r4.d;
        if (r9 != null) goto L15;
        Intrinsics.x("binding");
    L16:
        a0.b(r8, r0.b);
        return;
    L15:
        r0 = r9;
        goto L16
    L8:
        r2 = false;
        goto L9
    }

    private static final void p(ShareLinkInputDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_search").p("user_role", String.valueOf(r2.b)));
        r2.c.Y6();
        Dialog r4 = r2.g;
        if (r4 == null) goto L6;
        r4.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 == null) goto L8;
        m4 r0 = m4.c(r3.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(dialog.layoutInflater)");
        this.d = r0;
        this.g = r3;
        if (r0 != null) goto L6;
        Intrinsics.x("binding");
        r0 = null;
    L6:
        YYConstraintLayout r1 = r0.b();
        this.f = r1;
        Intrinsics.e(r1);
        k(r1);
        View r2 = this.f;
        Intrinsics.e(r2);
        r3.setContentView(r2);
        Window r4 = r3.getWindow();
        Intrinsics.e(r4);
        WindowManager.LayoutParams r5 = r4.getAttributes();
        r5.width = CommonExtensionsKt.d(275).intValue();
        r5.height = CommonExtensionsKt.d(250).intValue();
        Window r6 = r3.getWindow();
        Intrinsics.e(r6);
        r6.setAttributes(r5);
        Window r7 = r3.getWindow();
        Intrinsics.e(r7);
        r7.clearFlags(131072);
        Window r8 = r3.getWindow();
        Intrinsics.e(r8);
        r8.setWindowAnimations(R.style.DialogAnimation);
        r3.setOnCancelListener(new com.yy.hiyo.channel.component.youtubeshare.a(this));
        return;
    }
}
