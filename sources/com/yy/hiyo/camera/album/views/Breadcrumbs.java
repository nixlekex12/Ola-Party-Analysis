package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.e0;
import com.yy.hiyo.camera.album.extensions.u;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class Breadcrumbs extends YYLinearLayout implements View.OnClickListener {
    private int a;

    @NotNull
    private LayoutInflater b;
    private int c;

    @NotNull
    private String d;

    @Nullable
    private a f;

    public interface a {
        void a(int r1);
    }

    public Breadcrumbs(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        Object r4 = r2.getSystemService("layout_inflater");
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.b = (LayoutInflater) r4;
        this.c = ContextKt.l(r2).v();
        this.d = "";
        e0.g(this, new AnonymousClass1(this));
    }

    public static final /* synthetic */ void r(Breadcrumbs r0, int r1) {
        r0.a = r1;
    }

    private final void s(com.yy.hiyo.camera.album.models.b r5, boolean r6) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.d r0 = com.yy.hiyo.camera.databinding.d.c(r2);     // Catch: Exception -> L5
    L7:
        String r3 = r5.o();
        if (r6 == false) goto L11;
        r3 = "/ " + r3;
    L11:
        if (getChildCount() != 0) goto L13;
        Resources r7 = getResources();
        setBackground(r7.getDrawable(R.drawable.button_background));
        Drawable r4 = getBackground();
        Intrinsics.checkNotNullExpressionValue(r4, "background");
        u.a(r4, this.c);
        int r8 = (int) r7.getDimension(R.dimen.medium_margin);
        setPadding(r8, r8, r8, r8);
    L13:
        r0.b.setText(r3);
        r0.b.setTextColor(this.c);
        addView(r0.b());
        setOnClickListener(this);
        setTag(r5);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r9 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r0 = com.yy.hiyo.camera.databinding.d.c(r9);
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.camera.album.models.b getLastItem() {
        Object r0 = getChildAt(getChildCount() - 1).getTag();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.camera.album.models.FileDirItem");
        return (com.yy.hiyo.camera.album.models.b) r0;
    }

    @Nullable
    public final a getListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "v");
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        if (getChildAt(r1) == null) goto L11;
        if (Intrinsics.c(getChildAt(r1), r4) == false) goto L11;
        a r2 = this.f;
        if (r2 == null) goto L11;
        r2.a(r1);
    L11:
        r1 = r1 + 1;
        goto L3
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = getMeasuredWidth() - getPaddingRight();
        int r15 = (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop();
        int r16 = (this.a - getPaddingLeft()) - getPaddingRight();
        int r17 = getPaddingLeft();
        int r18 = getPaddingTop();
        int r0 = getChildCount();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L11;
        View r4 = getChildAt(r2);
        r4.measure(View.MeasureSpec.makeMeasureSpec(r16, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r15, Integer.MIN_VALUE));
        int r5 = r4.getMeasuredWidth();
        int r6 = r4.getMeasuredHeight();
        if ((r17 + r5) < r14) goto L7;
        r17 = getPaddingLeft();
        r18 = r18 + r3;
        r3 = 0;
    L7:
        int r7 = r5 + r17;
        r4.layout(r17, r18, r7, r18 + r6);
        if (r3 >= r6) goto L10;
        r3 = r6;
    L10:
        r2 = r2 + 1;
        r17 = r7;
        goto L3
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        int r0 = (this.a - getPaddingLeft()) - getPaddingRight();
        int r1 = getChildCount();
        int r2 = 1;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r3 >= r1) goto L8;
        View r6 = getChildAt(r3);
        measureChild(r6, r9, r10);
        r5 = r5 + r6.getMeasuredWidth();
        int r7 = r6.getMeasuredHeight();
        if ((r5 / r0) <= 0) goto L7;
        r2 = r2 + 1;
        r5 = r6.getMeasuredWidth();
    L7:
        r3 = r3 + 1;
        r4 = r7;
        goto L3
    L8:
        setMeasuredDimension(View.MeasureSpec.getSize(r9), (getPaddingTop() + getPaddingBottom()) + (r4 * r2));
    }

    public final void setBreadcrumb(@NotNull String r18) {
        Intrinsics.checkNotNullParameter(r18, "fullPath");
        this.d = r18;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        String r3 = c0.d(r18, r2);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        String r5 = Context_storageKt.p(r4, r18);
        removeAllViewsInLayout();
        List r1 = h.J0(r5, new String[]{"/"}, false, 0, 6, null);
        if (r1.isEmpty() == true) goto L13;
        ListIterator r6 = r1.listIterator(r1.size());
    L6:
        if (r6.hasPrevious() == false) goto L13;
        if (((String) r6.previous()).length() != 0) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == true) goto L6;
        List r8 = r.N0(r1, r6.nextIndex() + 1);
    L14:
        int r9 = r8.size();
        int r10 = 0;
    L15:
        if (r10 >= r9) goto L31;
        String r11 = (String) r8.get(r10);
        if (r10 <= 0) goto L20;
        r3 = r3 + r11 + '/';
    L20:
        if (r11.length() != 0) goto L22;
        boolean r12 = true;
    L23:
        if (r12 == true) goto L30;
        r3 = h.h1(r3, new char[]{'/'}) + '/';
        com.yy.hiyo.camera.album.models.b r13 = new com.yy.hiyo.camera.album.models.b(r3, r11, true, 0, 0, 0);
        if (r10 <= 0) goto L28;
        boolean r14 = true;
    L29:
        s(r13, r14);
        goto L30
    L28:
        r14 = false;
    L30:
        r10 = r10 + 1;
        goto L15
    L22:
        r12 = false;
        goto L23
    L31:
        return;
    L10:
        r7 = false;
    L13:
        r8 = r.m();
        goto L14
    }

    public final void setListener(@Nullable a r1) {
        this.f = r1;
    }

    public final void u() {
        removeView(getChildAt(getChildCount() - 1));
    }
}
