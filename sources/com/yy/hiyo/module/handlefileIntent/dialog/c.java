package com.yy.hiyo.module.handlefileIntent.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.h;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.hiyo.module.handlefileIntent.o;
import com.yy.hiyo.module.handlefileIntent.p;
import com.yy.hiyo.module.handlefileIntent.q;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private final o a;

    @NotNull
    private final p b;

    @Nullable
    private final a c;
    private CircleImageView d;
    private YYTextView e;
    private YYImageView f;
    private YYButton g;
    private YYButton h;
    private EditText i;
    private TextView j;
    private Dialog k;

    public interface a {
        void a(@NotNull String r1);
    }

    public c(@NotNull o r2, @NotNull p r3, @Nullable a r4) {
        Intrinsics.checkNotNullParameter(r2, "mShareContactsBean");
        Intrinsics.checkNotNullParameter(r3, "mShareData");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(c r0, View r1, Dialog r2, View r3) {
        g(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(c r0, View r1, Dialog r2, View r3) {
        f(r0, r1, r2, r3);
    }

    private final void d(Context r2, View r3) {
        q1.i(r2).hideSoftInputFromWindow(r3.getWindowToken(), 2);
    }

    private final void e(final View r6, final Dialog r7) {
        View r0 = r6.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.iv_avatar)");
        this.d = (CircleImageView) r0;
        View r1 = r6.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.tv_name)");
        this.e = (YYTextView) r1;
        View r2 = r6.findViewById(R.id.iv_share_img);
        Intrinsics.checkNotNullExpressionValue(r2, "view.findViewById(R.id.iv_share_img)");
        this.f = (YYImageView) r2;
        View r3 = r6.findViewById(R.id.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(r3, "view.findViewById(R.id.btn_cancel)");
        this.g = (YYButton) r3;
        View r4 = r6.findViewById(R.id.btn_short_buy);
        Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.btn_short_buy)");
        this.h = (YYButton) r4;
        View r5 = r6.findViewById(R.id.tv_share_text);
        Intrinsics.checkNotNullExpressionValue(r5, "view.findViewById(R.id.tv_share_text)");
        this.j = (TextView) r5;
        View r8 = r6.findViewById(R.id.et_input);
        Intrinsics.checkNotNullExpressionValue(r8, "view.findViewById(R.id.et_input)");
        EditText r9 = (EditText) r8;
        this.i = r9;
        YYButton r10 = null;
        if (r9 != null) goto L5;
        Intrinsics.x("mYYEditTextInput");
        r9 = null;
    L5:
        r9.setInputType(131072);
        EditText r11 = this.i;
        if (r11 != null) goto L8;
        Intrinsics.x("mYYEditTextInput");
        r11 = null;
    L8:
        r11.setGravity(48);
        EditText r12 = this.i;
        if (r12 != null) goto L11;
        Intrinsics.x("mYYEditTextInput");
        r12 = null;
    L11:
        r12.setSingleLine(false);
        EditText r13 = this.i;
        if (r13 != null) goto L14;
        Intrinsics.x("mYYEditTextInput");
        r13 = null;
    L14:
        r13.setMaxLines(2);
        EditText r14 = this.i;
        if (r14 != null) goto L17;
        Intrinsics.x("mYYEditTextInput");
        r14 = null;
    L17:
        r14.setHorizontallyScrolling(false);
        YYButton r15 = this.g;
        if (r15 != null) goto L20;
        Intrinsics.x("mYYButtonCancel");
        r15 = null;
    L20:
        r15.setOnClickListener(new com.yy.hiyo.module.handlefileIntent.dialog.a(this, r6, r7));
        YYButton r16 = this.h;
        if (r16 != null) goto L23;
        Intrinsics.x("mYYButtonConfirm");
    L24:
        r10.setOnClickListener(new b(this, r6, r7));
        Context r17 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r17, "view.context");
        h(r17);
        return;
    L23:
        r10 = r16;
        goto L24
    }

    private static final void f(c r0, View r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$view");
        Intrinsics.checkNotNullParameter(r2, "$dialog");
        Context r4 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "view.context");
        EditText r5 = r0.i;
        if (r5 != null) goto L5;
        Intrinsics.x("mYYEditTextInput");
        r5 = null;
    L5:
        r0.d(r4, r5);
        r2.cancel();
    }

    private static final void g(c r2, View r3, Dialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$view");
        Intrinsics.checkNotNullParameter(r4, "$dialog");
        Context r6 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "view.context");
        EditText r7 = r2.i;
        EditText r0 = null;
        if (r7 != null) goto L5;
        Intrinsics.x("mYYEditTextInput");
        r7 = null;
    L5:
        r2.d(r6, r7);
        r4.cancel();
        if (r2.c == null) goto L13;
        EditText r8 = r2.i;
        if (r8 != null) goto L10;
        Intrinsics.x("mYYEditTextInput");
    L11:
        r2.c.a(r0.getText().toString());
        return;
    L10:
        r0 = r8;
        goto L11
    }

    private final void h(Context r5) {
        CircleImageView r0 = this.d;
        TextView r1 = null;
        YYImageView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mCircleImageView");
        r0 = null;
    L5:
        g.Q(r0, this.a.b());
        YYTextView r3 = this.e;
        if (r3 != null) goto L8;
        Intrinsics.x("mYYTextViewNick");
        r3 = null;
    L8:
        r3.setText(this.a.d());
        p r4 = this.b;
        if ((r4 instanceof com.yy.hiyo.module.handlefileIntent.g) == false) goto L19;
        YYImageView r6 = this.f;
        if (r6 != null) goto L13;
        Intrinsics.x("mYYImageViewShare");
        r6 = null;
    L13:
        r6.setVisibility(0);
        h r7 = com.bumptech.glide.c.x(r5).w(((com.yy.hiyo.module.handlefileIntent.g) this.b).a()).h(com.bumptech.glide.load.engine.h.b).c0(Priority.HIGH).l();
        YYImageView r8 = this.f;
        if (r8 != null) goto L16;
        Intrinsics.x("mYYImageViewShare");
    L17:
        r7.D0(r2);
        return;
    L16:
        r2 = r8;
        goto L17
    L19:
        if ((r4 instanceof q) == false) goto L30;
        TextView r9 = this.j;
        if (r9 != null) goto L23;
        Intrinsics.x("mShareText");
        r9 = null;
    L23:
        r9.setVisibility(0);
        TextView r10 = this.j;
        if (r10 != null) goto L26;
        Intrinsics.x("mShareText");
    L27:
        r1.setText(((q) this.b).a());
        return;
    L26:
        r1 = r10;
        goto L27
    }

    public final void c() {
        Dialog r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("mDialog");
        r0 = null;
    L5:
        r0.cancel();
    }

    public final void i(@NotNull Context r9) {
        Intrinsics.checkNotNullParameter(r9, "context");
        View r0 = LayoutInflater.from(r9).inflate(R.layout.dialog_share_image, null);
        androidx.appcompat.app.b r1 = new androidx.appcompat.app.b.a(r9).setCancelable(false).setView(r0).create();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder(context)\n       …ew)\n            .create()");
        this.k = r1;
        Window r3 = r1.getWindow();
        r1.setCancelable(false);
        r1.setCanceledOnTouchOutside(false);
        if (r3 != null) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "contentView");
        e(r0, r1);
        r3.setContentView(r0);
        r3.setGravity(17);
        r3.setBackgroundDrawableResource(R.color.transparent);
        r3.clearFlags(131080);
        r3.setSoftInputMode(18);
        WindowManager.LayoutParams r2 = r3.getAttributes();
        r2.height = (int) (((double) w0.g(r9)) * 0.45d);
        r2.width = (int) (((double) w0.j(r9)) * 0.8d);
        r3.setAttributes(r2);
        r1.show();
    }
}
