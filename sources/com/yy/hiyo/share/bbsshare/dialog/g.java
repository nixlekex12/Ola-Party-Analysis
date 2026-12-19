package com.yy.hiyo.share.bbsshare.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.data.BBSShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a k = null;

    @Nullable
    private final com.yy.hiyo.share.bbsshare.b a;

    @NotNull
    private final String b;

    @Nullable
    private final List<com.yy.hiyo.bbs.base.bean.a> c;

    @Nullable
    private BBSShareData d;

    @Nullable
    private YYEditText f;

    @Nullable
    private YYTextView g;

    @Nullable
    private RoundConerImageView h;

    @Nullable
    private Context i;

    @Nullable
    private LoadingStatusLayout j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public g(@NotNull ShareData r2, @Nullable com.yy.hiyo.share.bbsshare.b r3, @NotNull String r4, @Nullable List<com.yy.hiyo.bbs.base.bean.a> r5) {
        Intrinsics.checkNotNullParameter(r2, "shareData");
        Intrinsics.checkNotNullParameter(r4, "shareContent");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r2.getBBSShareData();
    }

    public static /* synthetic */ void a(g r0, DialogInterface r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(g r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(View r0) {
        m(r0);
    }

    public static /* synthetic */ void d(Dialog r0, g r1, View r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void e(g r0, DialogInterface r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void f(g r0, View r1) {
        l(r0, r1);
    }

    private static final void h(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.share.bbsshare.b r2 = r0.a;
        if (r2 == null) goto L6;
        r2.mention();
        return;
    }

    private static final void i(Dialog r0, g r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        com.yy.hiyo.share.bbsshare.b r3 = r1.a;
        if (r3 == null) goto L13;
        YYEditText r4 = r1.f;
        if (r4 == null) goto L10;
        Editable r5 = r4.getText();
        if (r5 == null) goto L10;
        String r6 = r5.toString();
        if (r6 == null) goto L10;
    L11:
        r3.onClose(r6);
        return;
    L10:
        r6 = "";
        goto L11
    }

    private static final void j(g r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.share.bbsshare.b r2 = r0.a;
        if (r2 == null) goto L13;
        YYEditText r3 = r0.f;
        if (r3 == null) goto L10;
        Editable r4 = r3.getText();
        if (r4 == null) goto L10;
        String r5 = r4.toString();
        if (r5 == null) goto L10;
    L11:
        r2.onClose(r5);
        return;
    L10:
        r5 = "";
        goto L11
    }

    private static final void k(g r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g();
    }

    private static final void l(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.share.bbsshare.b r2 = r0.a;
        if (r2 == null) goto L12;
        YYEditText r3 = r0.f;
        if (r3 == null) goto L9;
        Editable r4 = r3.getText();
        if (r4 == null) goto L9;
        String r5 = r4.toString();
    L10:
        r2.shareToBBS(r5);
        return;
    L9:
        r5 = null;
        goto L10
    }

    private static final void m(View r2) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_post_pop_text_click"));
    }

    private final void n(Dialog r4) {
        Window r0 = r4.getWindow();
        WindowManager.LayoutParams r1 = null;
        if (r0 == null) goto L7;
        WindowManager r2 = r0.getWindowManager();
        if (r2 == null) goto L7;
        Display r3 = r2.getDefaultDisplay();
    L8:
        Window r5 = r4.getWindow();
        if (r5 == null) goto L11;
        r1 = r5.getAttributes();
    L11:
        if (r1 == null) goto L16;
        r1.gravity = 80;
        if (r3 == null) goto L15;
        r1.width = r3.getWidth() * 1;
    L15:
        Window r6 = r4.getWindow();
        Intrinsics.e(r6);
        r6.setAttributes(r1);
    L16:
        Window r7 = r4.getWindow();
        if (r7 == null) goto L19;
        r7.clearFlags(131072);
    L19:
        Window r8 = r4.getWindow();
        if (r8 == null) goto L23;
        r8.setSoftInputMode(4);
        return;
    L23:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void g() {
        LoadingStatusLayout r0 = this.j;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.v0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r10) {
        if (r10 == null) goto L59;
        n(r10);
        this.i = r10.getContext();
        r10.setCanceledOnTouchOutside(false);
        com.yy.hiyo.share.databinding.a r1 = com.yy.hiyo.share.databinding.a.c(r10.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r1, "inflate(layoutInflater)");
        r10.setContentView(r1.b());
        this.j = r1.c;
        BBSShareData r2 = this.d;
        String r3 = null;
        if (r2 == null) goto L6;
        Integer r4 = Integer.valueOf(r2.getInnerMode());
    L8:
        if (r4 == null) goto L14;
        if (r4.intValue() != 2) goto L14;
    L12:
        boolean r5 = true;
    L21:
        if (r5 == false) goto L24;
        ViewStub r6 = r1.h;
    L23:
        r6.inflate();
        this.h = (RoundConerImageView) r1.b().findViewById(R.id.rcivCover);
        this.f = (YYEditText) r1.b().findViewById(R.id.etInput);
        this.g = (YYTextView) r1.b().findViewById(R.id.tvMention);
    L30:
        if (TextUtils.isEmpty(this.b) == true) goto L34;
        YYEditText r7 = this.f;
        if (r7 == null) goto L34;
        r7.setText(this.b);
    L34:
        RoundConerImageView r8 = this.h;
        BBSShareData r9 = this.d;
        if (r9 == null) goto L37;
        String r11 = r9.getImgPath();
    L38:
        com.yy.base.imageloader.g.Q(r8, r11);
        YYTextView r12 = this.g;
        if (r12 == null) goto L41;
        r12.setOnClickListener(new com.yy.hiyo.share.bbsshare.dialog.a(this));
    L41:
        r1.b.setOnClickListener(new b(r10, this));
        r10.setOnCancelListener(new c(this));
        r10.setOnDismissListener(new d(this));
        if (this.d == null) goto L45;
        r1.d.setOnClickListener(new e(this));
    L45:
        if (r.f(this.c) == true) goto L55;
        YYTextView r13 = this.g;
        if (r13 == null) goto L55;
        StringBuilder r14 = new StringBuilder();
        r14.append('@');
        List<com.yy.hiyo.bbs.base.bean.a> r15 = this.c;
        if (r15 == null) goto L54;
        com.yy.hiyo.bbs.base.bean.a r0 = r15.get(0);
        if (r0 == null) goto L54;
        r3 = r0.b();
    L54:
        r14.append(r3);
        r13.setText(r14.toString());
    L55:
        YYEditText r16 = this.f;
        if (r16 == null) goto L60;
        r16.setOnClickListener(new f());
        return;
    L60:
        return;
    L37:
        r11 = null;
        goto L38
    L24:
        if (r4 == null) goto L30;
        if (r4.intValue() != 1) goto L30;
        r6 = r1.g;
    L14:
        if (r4 != null) goto L17;
    L19:
        r5 = false;
        goto L21
    L17:
        if (r4.intValue() != 3) goto L19;
    L6:
        r4 = null;
        goto L8
    }

    @Nullable
    public final String o() {
        YYEditText r0 = this.f;
        if (r0 == null) goto L5;
        Editable r1 = r0.getText();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    public final void p() {
        LoadingStatusLayout r0 = this.j;
        if (r0 == null) goto L7;
        r0.setVisibility(0);
        return;
    }
}
