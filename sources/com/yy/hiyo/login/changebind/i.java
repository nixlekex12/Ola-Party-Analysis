package com.yy.hiyo.login.changebind;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i {

    @SourceDebugExtension
    public static final class a implements TextWatcher {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public a(Function1 r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r5) {
            Function1 r6 = this.a;
            List r0 = this.b;
            boolean r3 = false;
            if ((r0 instanceof Collection) == true) goto L5;
        L7:
            Iterator r1 = r0.iterator();
        L9:
            if (r1.hasNext() == false) goto L16;
            if (((EditText) r1.next()).getText().toString().length() != 0) goto L13;
            boolean r2 = true;
        L14:
            if (r2 == false) goto L9;
            r3 = true;
            goto L16
        L13:
            r2 = false;
        L16:
            r6.invoke(Boolean.valueOf(!r3));
            return;
        L5:
            if (r0.isEmpty() == false) goto L7;
            goto L7
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, View.OnFocusChangeListener r1, View r2, boolean r3) {
        f(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void b(View r0) {
        g(r0);
    }

    public static final /* synthetic */ void c(View r0) {
        h(r0);
    }

    public static final /* synthetic */ void d(List r0, Function1 r1) {
        i(r0, r1);
    }

    public static final void e(@NotNull EditText r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        final View.OnFocusChangeListener r0 = r3.getOnFocusChangeListener();
        final Ref$BooleanRef r1 = new Ref$BooleanRef();
        r1.element = r3.hasFocus();
        r3.setOnFocusChangeListener(new h(r1, r0));
    }

    private static final void f(Ref$BooleanRef r1, View.OnFocusChangeListener r2, View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "$hasFocusBefore");
        if (r4 == false) goto L5;
    L7:
        r1.element = r4;
        if (r2 == null) goto L11;
        r2.onFocusChange(r3, r4);
        return;
    L11:
        return;
    L5:
        if (r1.element == false) goto L7;
        com.yy.base.utils.a0.b(r3.getContext(), r3);
        goto L7
    }

    private static final void g(View r1) {
        Context r2 = r1.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).getWindow().setSoftInputMode(32);
    }

    private static final void h(View r1) {
        Context r2 = r1.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).getWindow().setSoftInputMode(0);
    }

    private static final void i(List<? extends EditText> r3, Function1<? super Boolean, Unit> r4) {
        Iterator<T> r0 = r3.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((EditText) r0.next()).addTextChangedListener(new a(r4, r3));
        goto L4
    }
}
