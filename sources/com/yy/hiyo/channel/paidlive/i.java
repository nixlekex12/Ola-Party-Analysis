package com.yy.hiyo.channel.paidlive;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.a0;
import com.yy.weight.edit.FixEditTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Context a;

    @Nullable
    private b b;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.q c;

    @NotNull
    private final c d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(int r1);
    }

    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r5) {
            Intrinsics.checkNotNullParameter(r5, "s");
            if (r5.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L19;
            int r1 = Integer.parseInt(r5.toString());     // Catch: Exception -> L14
            if (r1 <= 99999) goto L11;
            int r2 = r5.length();     // Catch: Exception -> L14
            String r3 = "99999";
        L10:
            r5.replace(0, r2, r3);     // Catch: Exception -> L14
            return;
        L11:
            if (r1 >= 1) goto L21;
            r2 = r5.length();     // Catch: Exception -> L14
            r3 = "1";
            goto L10
        L21:
            return;
        L14:
            e = move-exception;
            e.printStackTrace();
            return;
        L19:
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    static {
        f = new a(null);
    }

    public i(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, R.style.cTransparentDialog);
        this.a = r2;
        com.yy.hiyo.channel.base.databinding.q r3 = com.yy.hiyo.channel.base.databinding.q.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(layoutInflater)");
        this.c = r3;
        this.d = new c();
        z();
    }

    private static final void B(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.b;     // Catch: NumberFormatException -> L7
        if (r3 == null) goto L9;
        r3.a(Integer.parseInt(r1.c.c.getText().toString()));     // Catch: NumberFormatException -> L7
    L9:
        r1.dismiss();
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    private static final void C(i r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v();
    }

    private static final boolean D(i r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 6) goto L6;
        r0.v();
        return true;
    L6:
        return false;
    }

    private final void H() {
        this.c.c.requestFocus();
        a0.g(this.a, this.c.c);
    }

    public static /* synthetic */ void p(i r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void r(i r0, DialogInterface r1) {
        C(r0, r1);
    }

    public static /* synthetic */ boolean s(i r0, TextView r1, int r2, KeyEvent r3) {
        return D(r0, r1, r2, r3);
    }

    private final void v() {
        a0.b(this.a, this.c.c);
    }

    private final void z() {
        setContentView(this.c.b());
        this.c.b.setOnClickListener(new f(this));
        setOnDismissListener(new g(this));
        Window r0 = getWindow();
        Intrinsics.e(r0);
        r0.clearFlags(131072);
        Window r1 = getWindow();
        Intrinsics.e(r1);
        r1.setSoftInputMode(4);
        this.c.c.addTextChangedListener(this.d);
        this.c.c.setOnEditorActionListener(new h(this));
    }

    public final void E(@Nullable b r1) {
        this.b = r1;
    }

    public final void F(int r2) {
        if (r2 <= 0) goto L4;
        this.c.c.setText(String.valueOf(r2));
        FixEditTextView r3 = this.c.c;
        r3.setSelection(r3.getText().length());
    L5:
        show();
        return;
    L4:
        this.c.c.setText("");
        goto L5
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
        if (r4 == null) goto L11;
        r4.setAttributes(r1);
    L11:
        H();
    }
}
