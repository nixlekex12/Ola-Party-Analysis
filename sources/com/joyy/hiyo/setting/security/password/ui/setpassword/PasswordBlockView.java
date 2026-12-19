package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class PasswordBlockView extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.p a;

    @NotNull
    private Function0<Unit> b;

    @Nullable
    private final Editable c;
    private boolean d;

    @SourceDebugExtension
    public static final class a implements TextWatcher {
        final /* synthetic */ Function1 a;

        public a(Function1 r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            this.a.invoke(r2);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @JvmOverloads
    public PasswordBlockView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.p r7 = com.joyy.hido.setting.databinding.p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…extBlockBinding::inflate)");
        this.a = r7;
        this.b = PasswordBlockView$onOverlapClick$1.INSTANCE;
        this.c = r7.c.getText();
        this.d = true;
        PasswordEditText r0 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pwdEditText");
        com.yy.weight.extensions.k.H(r0);
        r7.c.setImeOptions(1);
        r7.b.setOnClickListener(new h(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.p.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(PasswordBlockView r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(PasswordBlockView r0) {
        pc(r0);
    }

    private static final void jc(PasswordBlockView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.invoke();
    }

    private static final void pc(PasswordBlockView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Object r0 = r2.getContext().getSystemService("input_method");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) r0).showSoftInput(r2.a.c, 1);
    }

    public final boolean getInputEnable() {
        return this.d;
    }

    @NotNull
    public final Function0<Unit> getOnOverlapClick() {
        return this.b;
    }

    @Nullable
    public final Editable getText() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull Function1<? super Editable, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "afterTextChanged");
        PasswordEditText r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pwdEditText");
        r0.addTextChangedListener(new a(r3));
    }

    public final void mc() {
        this.a.c.requestFocus();
        post(new g(this));
    }

    public final void setInputEnable(boolean r2) {
        this.d = r2;
        this.a.b.setClickable(!r2);
    }

    public final void setOnEditKeyListener(@Nullable View.OnKeyListener r2) {
        this.a.c.setOnKeyListener(r2);
    }

    public final void setOnOverlapClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
