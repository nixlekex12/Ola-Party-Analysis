package com.yy.hiyo.tools.revenue.diypush;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.tools.revenue.databinding.s;
import com.yy.weight.edit.FixEditTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final h a;

    @NotNull
    private final s b;

    @Nullable
    private View c;

    public static final class a implements TextWatcher {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            d.z(this.a);
        }
    }

    public d(@NotNull Context r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3, R.style.cTransparentDialog);
        this.a = r4;
        s r5 = s.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(layoutInflater)");
        this.b = r5;
        YYConstraintLayout r6 = r5.b();
        this.c = r6;
        Intrinsics.e(r6);
        setContentView(r6);
        Window r7 = getWindow();
        if (r7 == null) goto L5;
        r7.clearFlags(131072);
    L5:
        Window r8 = getWindow();
        if (r8 == null) goto L8;
        r8.setSoftInputMode(4);
    L8:
        a r9 = new a(this);
        FixEditTextView r1 = r5.d;
        if (r1 == null) goto L11;
        r1.addTextChangedListener(r9);
        r1.setInputType(131072);
        r1.setHorizontallyScrolling(false);
        r1.setSingleLine(false);
    L11:
        YYTextView r10 = r5.b;
        if (r10 == null) goto L15;
        r10.setOnClickListener(new c(this));
        return;
    }

    private final void B() {
        h r0 = this.a;
        FixEditTextView r1 = this.b.d;
        if (r1 == null) goto L7;
        Editable r2 = r1.getText();
        if (r2 == null) goto L7;
        String r3 = r2.toString();
    L8:
        r0.a(r3, false);
        FixEditTextView r4 = this.b.d;
        if (r4 == null) goto L11;
        a0.b(getContext(), r4);
    L11:
        FixEditTextView r5 = this.b.d;
        if (r5 == null) goto L14;
        r5.setText("");
    L14:
        H();
        return;
    L7:
        r3 = null;
        goto L8
    }

    private static final void D(d r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.B();
    }

    private static final void E(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.onShow();
    }

    private final void F() {
        FixEditTextView r0 = this.b.d;
        if (r0 == null) goto L6;
        r0.requestFocus();
        a0.g(getContext(), r0);
        return;
    }

    @SuppressLint({"SetTextI18n"})
    private final void H() {
        FixEditTextView r0 = this.b.d;
        Integer r1 = null;
        if (r0 == null) goto L7;
        Editable r2 = r0.getText();
        if (r2 == null) goto L7;
        String r3 = r2.toString();
    L9:
        if (TextUtils.isEmpty(r3) == false) goto L17;
        YYTextView r4 = this.b.b;
        if (r4 == null) goto L13;
        r4.setBackgroundResource(R.drawable.bg_0dffffff_20dp);
        r4.setTextColor(x0.b(R.color.color_4dffffff));
    L13:
        YYTextView r5 = this.b.f;
        if (r5 == null) goto L29;
        r5.setText("30/30");
        return;
    L29:
        return;
    L17:
        YYTextView r6 = this.b.b;
        if (r6 == null) goto L20;
        r6.setBackgroundResource(R.drawable.bg_ffc102_20dp);
        r6.setTextColor(x0.b(R.color.white));
    L20:
        YYTextView r7 = this.b.f;
        if (r7 == null) goto L30;
        StringBuilder r8 = new StringBuilder();
        if (r3 == null) goto L26;
        r1 = Integer.valueOf(r3.length());
    L26:
        Intrinsics.e(r1);
        r8.append(30 - r1.intValue());
        r8.append("/30");
        r7.setText(r8.toString());
        return;
    L30:
        return;
    L7:
        r3 = null;
        goto L9
    }

    public static /* synthetic */ void p(d r0, DialogInterface r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void r(d r0) {
        E(r0);
    }

    public static /* synthetic */ void s(d r0, View r1) {
        v(r0, r1);
    }

    private static final void v(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        FixEditTextView r4 = r2.b.d;
        if (r4 == null) goto L7;
        Editable r5 = r4.getText();
        if (r5 == null) goto L7;
        String r6 = r5.toString();
    L9:
        if (TextUtils.isEmpty(r6) == true) goto L16;
        r2.dismiss();
        h r0 = r2.a;
        Intrinsics.e(r6);
        r0.a(r6, true);
        FixEditTextView r7 = r2.b.d;
        if (r7 == null) goto L17;
        Editable r8 = r7.getText();
        if (r8 == null) goto L18;
        r8.clear();
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L7:
        r6 = null;
        goto L9
    }

    public static final /* synthetic */ void z(d r0) {
        r0.H();
    }

    public final void C(@Nullable String r2) {
        if (r2 == null) goto L7;
        FixEditTextView r0 = this.b.d;
        if (r0 == null) goto L8;
        r0.setText(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L9;
        r1.gravity = 80;
    L9:
        if (r1 == null) goto L12;
        r1.width = -1;
    L12:
        if (r1 == null) goto L15;
        r1.height = -2;
    L15:
        Window r2 = getWindow();
        if (r2 == null) goto L20;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L20;
        r3.setPadding(0, 0, 0, 0);
    L20:
        Window r4 = getWindow();
        if (r4 == null) goto L24;
        r4.setAttributes(r1);
    L24:
        F();
        InputFilter r5 = p1.i();
        FixEditTextView r6 = this.b.d;
        if (r6 == null) goto L28;
        r6.setFilters(new InputFilter[]{r5, new InputFilter.LengthFilter(30)});
    L28:
        setOnDismissListener(new com.yy.hiyo.tools.revenue.diypush.a(this));
        View r7 = this.c;
        if (r7 == null) goto L32;
        r7.post(new b(this));
        return;
    L32:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
