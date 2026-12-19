package com.yy.hiyo.pk.base.ui.dialog;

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
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.edit.FixEditTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {

    @NotNull
    private final String a;

    @Nullable
    private YYImageView b;

    @Nullable
    private FixEditTextView c;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.a d;
    private int f;

    @NotNull
    private Context g;

    @Nullable
    private View h;
    private int i;

    public static final class a implements TextWatcher {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            YYImageView r0 = this.a.s();
            if (r0 == null) goto L7;
            r0.setEnabled(!TextUtils.isEmpty(String.valueOf(r2)));
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            c.r(this.a);
        }
    }

    public c(@NotNull Context r2, @NotNull com.yy.hiyo.pk.base.ui.dialog.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, R.style.cTransparentDialog);
        this.a = "PkInputDialog";
        this.g = r2;
        this.i = 70;
        this.d = r3;
        this.f = 2;
        createView();
    }

    private static final void D(c r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v();
    }

    private final void E() {
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.requestFocus();
    L5:
        a0.g(this.g, this.c);
    }

    private final void F() {
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        Editable r1 = r0.getText();
    L6:
        String r2 = String.valueOf(r1);
        if (r.e(r2) == false) goto L9;
        int r3 = 0;
    L11:
        if (r3 < this.i) goto L15;
        FixEditTextView r4 = this.c;
        if (r4 == null) goto L20;
        int r5 = R.color.color_ff4a6d;
    L18:
        r4.setTextColor(x0.b(r5));
        return;
    L20:
        return;
    L15:
        r4 = this.c;
        if (r4 == null) goto L21;
        r5 = R.color.message_input_text;
        goto L18
    L21:
        return;
    L9:
        r3 = r2.length();
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void p(c r0, DialogInterface r1) {
        D(r0, r1);
    }

    public static final /* synthetic */ void r(c r0) {
        r0.F();
    }

    private final void v() {
        a0.b(this.g, this.c);
    }

    public final void B(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "dialogText");
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        FixEditTextView r1 = this.c;
        if (r1 == null) goto L9;
        r1.setSelection(r2.length());
        return;
    }

    public final void C(int r1) {
        this.i = r1;
    }

    public final void H(int r2) {
        this.f = r2;
        if (r2 != 2) goto L9;
        FixEditTextView r3 = this.c;
        if (r3 == null) goto L8;
        r3.setInputType(2);
    L8:
        int r4 = 10;
    L14:
        this.i = r4;
        FixEditTextView r5 = this.c;
        if (r5 == null) goto L17;
        r5.setHorizontallyScrolling(false);
    L17:
        FixEditTextView r6 = this.c;
        if (r6 == null) goto L21;
        r6.setSingleLine(false);
        return;
    L21:
        return;
    L9:
        FixEditTextView r7 = this.c;
        if (r7 == null) goto L13;
        r7.setInputType(131072);
    L13:
        r4 = 70;
        goto L14
    }

    public final void I(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "dialogText");
        H(r2);
        FixEditTextView r4 = this.c;
        if (r4 == null) goto L5;
        r4.setText(r3);
    L5:
        FixEditTextView r5 = this.c;
        if (r5 == null) goto L9;
        r5.setSelection(r3.length());
        return;
    }

    public final void createView() {
        FixEditTextView r2 = null;
        View r0 = View.inflate(this.g, R.layout.layout_pk_input, null);
        this.h = r0;
        Intrinsics.e(r0);
        setContentView(r0);
        View r1 = this.h;
        if (r1 == null) goto L5;
        YYImageView r3 = (YYImageView) r1.findViewById(R.id.iv_send);
    L6:
        this.b = r3;
        View r4 = this.h;
        if (r4 == null) goto L9;
        r2 = (FixEditTextView) r4.findViewById(R.id.et_barrage);
    L9:
        this.c = r2;
        YYImageView r5 = this.b;
        if (r5 == null) goto L13;
        r5.setEnabled(false);
    L13:
        Window r6 = getWindow();
        if (r6 == null) goto L16;
        r6.clearFlags(131072);
    L16:
        Window r7 = getWindow();
        if (r7 == null) goto L19;
        r7.setSoftInputMode(4);
    L19:
        FixEditTextView r8 = this.c;
        if (r8 == null) goto L22;
        r8.addTextChangedListener(new a(this));
    L22:
        YYImageView r9 = this.b;
        if (r9 == null) goto L25;
        r9.setOnClickListener(this);
    L25:
        F();
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L21;
        com.yy.hiyo.pk.base.ui.dialog.a r4 = this.d;
        if (r4 == null) goto L15;
        FixEditTextView r1 = this.c;
        if (r1 == null) goto L13;
        Editable r2 = r1.getText();
    L14:
        r4.a(String.valueOf(r2), this.f);
        goto L15
    L13:
        r2 = null;
    L15:
        FixEditTextView r5 = this.c;
        if (r5 == null) goto L22;
        Editable r6 = r5.getText();
        if (r6 == null) goto L23;
        r6.clear();
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if (r3.getId() != R.id.iv_send) goto L7;
        r0 = true;
        goto L7
    }

    @Nullable
    public final YYImageView s() {
        return this.b;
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
        E();
        setOnDismissListener(new b(this));
        InputFilter r5 = p1.i();
        FixEditTextView r6 = this.c;
        if (r6 == null) goto L29;
        r6.setFilters(new InputFilter[]{r5, new InputFilter.LengthFilter(this.i)});
        return;
    L29:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void z(@Nullable com.yy.hiyo.pk.base.ui.dialog.a r1) {
        this.d = r1;
    }
}
