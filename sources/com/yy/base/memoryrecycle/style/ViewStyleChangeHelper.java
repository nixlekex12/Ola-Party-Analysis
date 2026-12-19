package com.yy.base.memoryrecycle.style;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewStyleChangeHelper implements com.yy.base.memoryrecycle.style.a {

    @NotNull
    private final View a;
    private int b;

    @Nullable
    private TypedValue c;

    @Nullable
    private TypedValue d;

    @Nullable
    private TypedValue f;

    @Nullable
    private TypedValue g;

    @Nullable
    private ColorStateList h;

    @Nullable
    private ColorStateList i;
    private boolean j;

    public static final class a implements ViewGroup.OnHierarchyChangeListener {
        final /* synthetic */ ViewStyleChangeHelper a;

        a(ViewStyleChangeHelper r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(@Nullable View r1, @Nullable View r2) {
            if ((r2 instanceof com.yy.base.memoryrecycle.style.a) == false) goto L5;
            com.yy.base.memoryrecycle.style.a r3 = (com.yy.base.memoryrecycle.style.a) r2;
        L6:
            if (r3 == null) goto L9;
            r3.changeStyle(ViewStyleChangeHelper.c(this.a));
            return;
        L9:
            return;
        L5:
            r3 = null;
            goto L6
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(@Nullable View r1, @Nullable View r2) {
        }
    }

    public ViewStyleChangeHelper(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "originView");
        this.a = r2;
    }

    public static final /* synthetic */ TypedValue a(ViewStyleChangeHelper r0) {
        return r0.c;
    }

    public static final /* synthetic */ TypedValue b(ViewStyleChangeHelper r0) {
        return r0.f;
    }

    public static final /* synthetic */ int c(ViewStyleChangeHelper r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(ViewStyleChangeHelper r0, TypedValue r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void e(ViewStyleChangeHelper r0, TypedValue r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void f(ViewStyleChangeHelper r0, ColorStateList r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void g(ViewStyleChangeHelper r0, TypedValue r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(ViewStyleChangeHelper r0, TypedValue r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void i(ViewStyleChangeHelper r0, ColorStateList r1) {
        r0.i = r1;
    }

    private final void j(int r2) {
        if (r2 != 2) goto L7;
        TypedValue r3 = this.c;
        if (r3 == null) goto L11;
    L9:
        t(r3);
        return;
    L11:
        return;
    L7:
        r3 = this.d;
        if (r3 != null) goto L9;
    }

    private final void k(int r3) {
        View r0 = this.a;
        if ((r0 instanceof ImageView) == true) goto L6;
        return;
    L6:
        if (r3 != 2) goto L10;
        TypedValue r4 = this.f;
        if (r4 == null) goto L14;
    L12:
        u((ImageView) r0, r4);
        return;
    L14:
        return;
    L10:
        r4 = this.g;
        if (r4 != null) goto L12;
    }

    private final void l(int r5) {
        if ((this.a instanceof com.yy.base.memoryrecycle.style.a) == true) goto L5;
        return;
    L5:
        o();
        j(r5);
        View r0 = this.a;
        if ((r0 instanceof ViewGroup) == false) goto L16;
        int r1 = ((ViewGroup) r0).getChildCount();
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L21;
        KeyEvent.Callback r3 = ((ViewGroup) this.a).getChildAt(r2);
        if ((r3 instanceof com.yy.base.memoryrecycle.style.a) == false) goto L12;
        com.yy.base.memoryrecycle.style.a r4 = (com.yy.base.memoryrecycle.style.a) r3;
    L13:
        if (r4 == null) goto L15;
        r4.changeStyle(r5);
    L15:
        r2 = r2 + 1;
        goto L8
    L12:
        r4 = null;
        goto L13
    L21:
        return;
    L16:
        k(r5);
        m(r5);
    }

    private final void m(int r3) {
        View r0 = this.a;
        if ((r0 instanceof TextView) == true) goto L6;
        return;
    L6:
        if (r3 != 2) goto L10;
        ColorStateList r4 = this.h;
        if (r4 == null) goto L14;
    L12:
        ((TextView) r0).setTextColor(r4);
        return;
    L14:
        return;
    L10:
        r4 = this.i;
        if (r4 != null) goto L12;
    }

    private final boolean n(TypedValue r2) {
        int r3 = r2.type;
        if (r3 >= 28) goto L5;
    L7:
        return false;
    L5:
        if (r3 > 31) goto L7;
        return true;
    }

    private final void o() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        View r0 = this.a;
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ViewGroup r1 = (ViewGroup) r0;
    L9:
        if (r1 == null) goto L12;
        r1.setOnHierarchyChangeListener(new a(this));
        return;
    L12:
        return;
    L8:
        r1 = null;
        goto L9
    }

    private final void q(AttributeSet r5) {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = this.b;
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "originView.context");
        int[] r2 = {R.attr.dark_background, R.attr.dark_mode, R.attr.dark_src, R.attr.dark_textColor};
        Intrinsics.checkNotNullExpressionValue(r2, "ViewStyleDark");
        s(r5, r1, r2, new ViewStyleChangeHelper$loadAttributesInner$1(r0, this));
        r(r5);
        int r6 = r0.element;
        if (r6 == 0) goto L6;
        changeStyle(r6);
        return;
    }

    private final void r(AttributeSet r4) {
        final int[] r0 = {android.R.attr.background, android.R.attr.src, android.R.attr.textColor};
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "originView.context");
        s(r4, r1, r0, new ViewStyleChangeHelper$loadOriginAtt$1(this, r0));
    }

    private final void t(TypedValue r2) {
        if (n(r2) == false) goto L5;
        this.a.setBackgroundColor(r2.data);
        return;
    L5:
        this.a.setBackgroundResource(r2.resourceId);
    }

    private final void u(ImageView r2, TypedValue r3) {
        if (n(r3) == false) goto L5;
        r2.setImageDrawable(new ColorDrawable(r3.data));
        return;
    L5:
        r2.setImageResource(r3.resourceId);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        if (this.b != r2) goto L5;
        return;
    L5:
        this.b = r2;
        l(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        if (g.f == true) goto L13;
        com.yy.base.a.d("ViewStyleChangeHelper", e);
        return;
    L13:
        throw e;
    }

    public final void p(@Nullable AttributeSet r2) {
        if (r2 != null) goto L9;
        return;
    L9:
        q(r2);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.a.d("ViewStyleChangeHelper", e);
    }

    public final void s(@NotNull AttributeSet r3, @NotNull Context r4, @NotNull int[] r5, @NotNull Function1<? super TypedArray, Unit> r6) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        Intrinsics.checkNotNullParameter(r6, "block");
        TypedArray r7 = r4.obtainStyledAttributes(r3, r5);     // Catch: Throwable -> L13
        r6.invoke(r7);     // Catch: Throwable -> L11
        if (r7 == null) goto L29;
        r7.recycle();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.a.d("ViewStyleChangeHelper", e);
        return;
    L29:
        return;
    L11:
        th = th;
    L15:
        if (r7 != null) goto L27;
    L20:
        throw th;
    L27:
        r7.recycle();     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.a.d("ViewStyleChangeHelper", e);
    L13:
        th = th;
        r7 = null;
        goto L15
    }
}
