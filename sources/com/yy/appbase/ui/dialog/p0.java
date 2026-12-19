package com.yy.appbase.ui.dialog;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class p0 extends com.yy.framework.core.ui.dialog.frame.YYDialog.a implements DatePicker.OnDateChangedListener, View.OnClickListener {

    @NotNull
    private final com.yy.appbase.databinding.a c;

    @NotNull
    private ArrayList<NumberPicker> d;

    @Nullable
    private final a f;
    private boolean g;

    public interface a extends DatePickerDialog.OnDateSetListener {
        void onCancel();
    }

    public p0(@NotNull Context r3, @Nullable a r4, @NotNull Calendar r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "calendar");
        super(r3, R.style.AppTheme_Picker);
        this.d = new ArrayList();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "getContext()");
        this.f = r4;
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.appbase.databinding.a r8 = com.yy.appbase.databinding.a.c(r7);     // Catch: Exception -> L5
    L7:
        this.c = r8;
        setView(r8.b());
        e();
        r8.c.setOnClickListener(this);
        r8.b.setOnClickListener(this);
        int r9 = r5.get(1);
        int r0 = r5.get(2);
        int r10 = r5.get(5);
        r8.d.init(r9, r0, r10, this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.appbase.databinding.a.c(r11);
        goto L7
    }

    public /* synthetic */ p0(Context r1, a r2, Calendar r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance()");
    L5:
        this(r1, r2, r3);
    }

    private final void d() {
        this.d.clear();
        int r1 = 0;
        View r0 = this.c.d.getChildAt(0);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.LinearLayout");
        View r2 = ((LinearLayout) r0).getChildAt(0);
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout r3 = (LinearLayout) r2;
        int r4 = r3.getChildCount();
    L3:
        if (r1 >= r4) goto L5;
        View r5 = r3.getChildAt(r1);
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.NumberPicker");
        ArrayList<NumberPicker> r6 = this.d;
        r6.add(r1, (NumberPicker) r5);
        r1 = r1 + 1;
        goto L3
    }

    private final void e() {
        d();
        j(CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(Double.valueOf(7.5d)).intValue());
    }

    private final void j(int r8, int r9) {
        Iterator<T> r0 = this.d.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L17;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        NumberPicker r5 = (NumberPicker) r3;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r7 = (LinearLayout.LayoutParams) r6;
        m(r7);
        r7.setMargins(0, r8, 0, r8);
        if (k(r2) == false) goto L11;
        int r10 = 0;
    L13:
        if (l(this, r2) == false) goto L15;
        int r11 = 0;
    L16:
        r7.setMarginStart(r10);
        r7.setMarginEnd(r11);
        r5.setLayoutParams(r7);
        r2 = r4;
        goto L4
    L15:
        r11 = r9;
        goto L16
    L11:
        r10 = r9;
        goto L13
    }

    private static final boolean k(int r0) {
        if (r0 != 0) goto L4;
        return true;
    L4:
        return false;
    }

    private static final boolean l(p0 r1, int r2) {
        if ((r1.d.size() - 1) == r2) goto L7;
        return false;
    L7:
        return true;
    }

    private final void m(LinearLayout.LayoutParams r2) {
        r2.width = CommonExtensionsKt.d(73).intValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }

    public final void f(boolean r1) {
        this.g = r1;
    }

    public final void g(long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r3);
        int r4 = r0.get(1);
        int r5 = r0.get(2);
        int r1 = r0.get(5);
        this.c.d.init(r4, r5, r1, this);
    }

    public final void h(long r2) {
        this.c.d.setMaxDate(r2);
    }

    public final void i(long r2) {
        this.c.d.setMinDate(r2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "v");
        int r6 = r5.getId();
        if (r6 != R.id.btnOk) goto L14;
        if (this.f == null) goto L12;
        this.c.d.clearFocus();
        int r7 = this.c.d.getMonth() + 1;
        StringBuilder r0 = new StringBuilder();
        r0.append(this.c.d.getYear());
        r0.append('-');
        r0.append(r7);
        r0.append('-');
        r0.append(this.c.d.getDayOfMonth());
        if (com.yy.base.utils.m.a(r0.toString()) == true) goto L9;
    L11:
        a r1 = this.f;
        DatePicker r2 = this.c.d;
        r1.onDateSet(r2, r2.getYear(), r7, this.c.d.getDayOfMonth());
        goto L12
    L9:
        if (this.g == true) goto L11;
        ToastUtils.q(getContext(), x0.k(R.string.toast_after_now), 0);
    L12:
        dismiss();
        return;
    L14:
        if (r6 == R.id.btnCancel) goto L16;
        return;
    L16:
        if (this.f == null) goto L18;
        this.c.d.clearFocus();
        this.f.onCancel();
    L18:
        cancel();
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(@NotNull DatePicker r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.c.d.init(r3, r4, r5, this);
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(@NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r4, "savedInstanceState");
        super.onRestoreInstanceState(r4);
        int r0 = r4.getInt("y");
        int r1 = r4.getInt("MMMM");
        int r5 = r4.getInt("d");
        this.c.d.init(r0, r1, r5, this);
    }

    @Override // android.app.Dialog
    @NotNull
    public Bundle onSaveInstanceState() {
        Bundle r0 = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(r0, "super.onSaveInstanceState()");
        r0.putInt("y", this.c.d.getYear());
        r0.putInt("MMMM", this.c.d.getMonth());
        r0.putInt("d", this.c.d.getDayOfMonth());
        return r0;
    }
}
