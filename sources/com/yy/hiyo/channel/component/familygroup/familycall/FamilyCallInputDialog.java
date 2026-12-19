package com.yy.hiyo.channel.component.familygroup.familycall;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.util.n;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.a0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyCallInputDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final Context a;
    private View b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private k j;

    @Nullable
    private com.yy.appbase.callback.j k;

    @Nullable
    private n.a l;

    public static final class a extends com.yy.appbase.callback.j {
        final /* synthetic */ FamilyCallInputDialog a;

        a(FamilyCallInputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.j, android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
            super.afterTextChanged(r1);
            FamilyCallInputDialog.z(this.a);
        }
    }

    public static final class b extends n.a {
        final /* synthetic */ FamilyCallInputDialog k;

        b(FamilyCallInputDialog r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r1, int r2) {
            if (r1 == true) goto L5;
            this.k.dismiss();
            return;
        }
    }

    public FamilyCallInputDialog(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        super(r2, R.style.cTransparentDialog);
        this.a = r2;
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.NONE;
        this.c = kotlin.k.a(r3, new FamilyCallInputDialog$inputView$2(this));
        this.d = kotlin.k.a(r3, new FamilyCallInputDialog$inputLineView$2(this));
        this.f = kotlin.k.a(r3, new FamilyCallInputDialog$counterView$2(this));
        this.g = kotlin.k.a(r3, new FamilyCallInputDialog$inputLine$2(this));
        this.h = kotlin.k.a(r3, new FamilyCallInputDialog$closeView$2(this));
        this.i = kotlin.k.a(r3, new FamilyCallInputDialog$elseView$2(this));
        createView();
    }

    private final RecycleImageView B() {
        return (RecycleImageView) this.h.getValue();
    }

    private final YYTextView C() {
        return (YYTextView) this.f.getValue();
    }

    private final YYView D() {
        return (YYView) this.i.getValue();
    }

    private final YYView E() {
        return (YYView) this.g.getValue();
    }

    private final YYView F() {
        return (YYView) this.d.getValue();
    }

    private final YYEditText H() {
        return (YYEditText) this.c.getValue();
    }

    private final void I() {
        a0.b(this.a, H());
    }

    private final void K() {
        B().setOnClickListener(new e(this));
        D().setOnClickListener(new f(this));
    }

    private static final void L(FamilyCallInputDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    private static final void N(FamilyCallInputDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    private final void P() {
        setOnDismissListener(new d(this));
        this.k = new a(this);
        H().addTextChangedListener(this.k);
        View r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("rootView");
        r0 = null;
    L5:
        b r1 = new b(this, r0);
        this.l = r1;
        r1.f(true);
        n.d(F(), this.l);
    }

    private static final void R(FamilyCallInputDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.I();
        k r3 = r1.j;
        if (r3 == null) goto L10;
        Editable r0 = r1.H().getText();
        if (r0 == null) goto L8;
        String r4 = r0.toString();
        if (r4 == null) goto L8;
    L9:
        r3.a(r4);
    L8:
        r4 = "";
    L10:
        r1.S();
    }

    private final void S() {
        H().removeTextChangedListener(this.k);
        this.k = null;
        this.j = null;
        n.c(F(), this.l);
        this.l = null;
    }

    private final void V() {
        H().requestFocus();
        a0.g(this.a, H());
    }

    private final void W() {
        Editable r0 = H().getText();
        boolean r1 = false;
        if (r0 == null) goto L5;
        int r2 = r0.length();
    L6:
        if (r2 >= 0) goto L8;
    L10:
        if (r1 == false) goto L12;
        YYTextView r3 = C();
        r3.setTextColor(com.yy.base.utils.i.e("#BBBBBB"));
        r3.setText(r2 + "/24");
        YYView r4 = E();
        String r5 = "#E7E7E7";
    L13:
        r4.setBackgroundColor(com.yy.base.utils.i.e(r5));
        return;
    L12:
        YYTextView r6 = C();
        r5 = "#FF4A6D";
        r6.setTextColor(com.yy.base.utils.i.e("#FF4A6D"));
        r6.setText("24/24");
        r4 = E();
        goto L13
    L8:
        if (r2 >= 24) goto L10;
        r1 = true;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    private final void createView() {
        View r2 = null;
        View r0 = View.inflate(this.a, R.layout.layout_family_call_input_dialog, null);
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(ctx, R.layout.la…_call_input_dialog, null)");
        this.b = r0;
        if (r0 != null) goto L5;
        Intrinsics.x("rootView");
    L6:
        setContentView(r2);
        Window r1 = getWindow();
        if (r1 == null) goto L9;
        r1.clearFlags(131072);
    L9:
        Window r3 = getWindow();
        if (r3 == null) goto L12;
        r3.setSoftInputMode(4);
    L12:
        K();
        P();
        return;
    L5:
        r2 = r0;
        goto L6
    }

    public static /* synthetic */ void p(FamilyCallInputDialog r0, DialogInterface r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void r(FamilyCallInputDialog r0, View r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void s(FamilyCallInputDialog r0, View r1) {
        N(r0, r1);
    }

    public static final /* synthetic */ View v(FamilyCallInputDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ void z(FamilyCallInputDialog r0) {
        r0.W();
    }

    public final void T(@Nullable k r1) {
        this.j = r1;
    }

    public final void U() {
        show();
        V();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
    L8:
        Window r2 = getWindow();
        if (r2 == null) goto L13;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L13;
        r3.setPadding(0, 0, 0, 0);
    L13:
        Window r4 = getWindow();
        if (r4 == null) goto L18;
        r4.setAttributes(r1);
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
