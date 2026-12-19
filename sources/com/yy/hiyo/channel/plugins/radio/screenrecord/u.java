package com.yy.hiyo.channel.plugins.radio.screenrecord;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.edit.FixEditTextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {

    @NotNull
    public static final a m = null;

    @NotNull
    private final Context a;

    @Nullable
    private View b;

    @Nullable
    private FixEditTextView c;

    @Nullable
    private YYImageView d;

    @Nullable
    private YYImageView f;

    @Nullable
    private View g;

    @Nullable
    private com.yy.appbase.util.n.a h;
    private boolean i;
    private boolean j;

    @Nullable
    private c k;

    @Nullable
    private b l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1);
    }

    public interface c {
        void a(int r1);
    }

    public static final class d extends com.yy.appbase.util.n.a {
        final /* synthetic */ u k;

        d(u r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r3, int r4) {
            u.z(this.k, false);
            u.v(this.k, r3);
            if (r3 == false) goto L7;
            c r5 = u.s(this.k);
            if (r5 == null) goto L9;
            r5.a(r4);
            return;
        L9:
            return;
        L7:
            this.k.dismiss();
        }
    }

    static {
        m = new a(null);
    }

    public u(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, R.style.cTransparentDialog);
        this.a = r2;
        E();
    }

    private final void B() {
        com.yy.base.utils.a0.b(this.a, this.c);
    }

    private final void C() {
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setOnClickListener(new s(this));
        return;
    }

    private static final void D(u r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j = true;
    }

    private final void E() {
        View r0 = View.inflate(this.a, R.layout.layout_input_dialog_post, null);
        this.b = r0;
        Intrinsics.e(r0);
        setContentView(r0);
        Window r1 = getWindow();
        Intrinsics.e(r1);
        r1.clearFlags(131072);
        Window r2 = getWindow();
        Intrinsics.e(r2);
        r2.setSoftInputMode(4);
        View r3 = this.b;
        Intrinsics.e(r3);
        this.c = (FixEditTextView) r3.findViewById(R.id.et_msg);
        View r4 = this.b;
        Intrinsics.e(r4);
        this.d = (YYImageView) r4.findViewById(R.id.iv_emoji);
        View r5 = this.b;
        Intrinsics.e(r5);
        this.f = (YYImageView) r5.findViewById(R.id.iv_send_btn);
        View r6 = findViewById(R.id.view_else);
        this.g = r6;
        Intrinsics.e(r6);
        r6.setOnClickListener(this);
        YYImageView r7 = this.d;
        Intrinsics.e(r7);
        r7.setOnClickListener(this);
        YYImageView r8 = this.f;
        Intrinsics.e(r8);
        r8.setOnClickListener(this);
        C();
    }

    private static final void L(u r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.B();
        com.yy.appbase.util.n.a r3 = r1.h;
        if (r3 == null) goto L8;
        FixEditTextView r0 = r1.c;
        if (r0 == null) goto L9;
        com.yy.appbase.util.n.c(r0, r3);
        r1.h = null;
        return;
    L9:
        return;
    }

    private final void N() {
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.requestFocus();
    L5:
        com.yy.base.utils.a0.g(this.a, this.c);
    }

    public static /* synthetic */ void p(u r0, DialogInterface r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void r(u r0, View r1) {
        D(r0, r1);
    }

    public static final /* synthetic */ c s(u r0) {
        return r0.k;
    }

    public static final /* synthetic */ void v(u r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void z(u r0, boolean r1) {
        r0.j = r1;
    }

    public final void F() {
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.setTextPasteCallback(null);
        this.c = null;
    L5:
        this.l = null;
    }

    public final void H(@Nullable b r1) {
        this.l = r1;
    }

    public final void I(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        FixEditTextView r1 = this.c;
        if (r1 == null) goto L9;
        r1.setSelection(r2.length());
        return;
    }

    @JvmOverloads
    public final void K() {
        if ((this.a instanceof Activity) == false) goto L7;
        d r2 = new d(this, this.b);
        this.h = r2;
        Intrinsics.e(r2);
        r2.f(true);
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        com.yy.appbase.util.n.d(r0, this.h);
    L7:
        setOnDismissListener(new t(this));
        FixEditTextView r1 = this.c;
        if (r1 == null) goto L11;
        r1.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(500)});
    L11:
        show();
        N();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        if (r3.getId() != R.id.iv_send_btn) goto L15;
        FixEditTextView r4 = this.c;
        if (r4 == null) goto L9;
        Editable r5 = r4.getText();
        if (r5 == null) goto L9;
        String r6 = r5.toString();
    L10:
        if (r6 == null) goto L16;
        b r0 = this.l;
        if (r0 == null) goto L16;
        r0.a(r6);
    L16:
        dismiss();
        return;
    L9:
        r6 = null;
        goto L10
    L15:
        if (r3.getId() == R.id.view_else) goto L16;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FixEditTextView r0 = this.c;
        if (r0 == null) goto L7;
        if (r0 == null) goto L8;
        r0.h();
        return;
    L8:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L12;
        r4.setAttributes(r1);
        return;
    }
}
