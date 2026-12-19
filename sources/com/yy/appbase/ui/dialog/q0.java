package com.yy.appbase.ui.dialog;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class q0 extends com.yy.framework.core.ui.dialog.frame.YYDialog.a implements View.OnClickListener, TimePicker.OnTimeChangedListener {

    @NotNull
    private final com.yy.appbase.databinding.c c;

    @NotNull
    private ArrayList<NumberPicker> d;

    @Nullable
    private final a f;

    public interface a extends TimePickerDialog.OnTimeSetListener {
        void onCancel();
    }

    public q0(@NotNull Context r3, @Nullable a r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, R.style.AppTheme_Picker);
        this.d = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "getContext()");
        this.f = r4;
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.appbase.databinding.c r9 = com.yy.appbase.databinding.c.c(r8);     // Catch: Exception -> L5
    L7:
        this.c = r9;
        setView(r9.b());
        e();
        f(false);
        r9.c.setOnClickListener(this);
        r9.b.setOnClickListener(this);
        r9.d.setCurrentHour(Integer.valueOf(r5));
        r9.d.setCurrentMinute(Integer.valueOf(r6));
        r9.d.setOnTimeChangedListener(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.appbase.databinding.c.c(r10);
        goto L7
    }

    private final void d() {
        this.d.clear();
        Resources r0 = Resources.getSystem();
        int r1 = r0.getIdentifier("amPm", "id", "android");
        int r4 = r0.getIdentifier("hour", "id", "android");
        int r2 = r0.getIdentifier("minute", "id", "android");
        NumberPicker r3 = (NumberPicker) this.c.d.findViewById(r1);
        if (r3 == null) goto L5;
        this.d.add(r3);
    L5:
        NumberPicker r5 = (NumberPicker) this.c.d.findViewById(r4);
        if (r5 == null) goto L8;
        this.d.add(r5);
    L8:
        NumberPicker r6 = (NumberPicker) this.c.d.findViewById(r2);
        if (r6 == null) goto L12;
        this.d.add(r6);
        return;
    }

    private final void e() {
        d();
        g(CommonExtensionsKt.d(20).intValue(), CommonExtensionsKt.d(0).intValue());
    }

    private final void g(int r8, int r9) {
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
        r7.setMargins(0, r8, 0, r8);
        if (h(r2) == false) goto L11;
        int r10 = 0;
    L13:
        if (i(this, r2) == false) goto L15;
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

    private static final boolean h(int r0) {
        if (r0 != 0) goto L4;
        return true;
    L4:
        return false;
    }

    private static final boolean i(q0 r1, int r2) {
        if ((r1.d.size() - 1) == r2) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }

    public final void f(boolean r2) {
        this.c.d.setIs24HourView(Boolean.valueOf(r2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "v");
        int r6 = r5.getId();
        if (r6 != R.id.btnOk) goto L9;
        if (this.f == null) goto L7;
        this.c.d.clearFocus();
        a r7 = this.f;
        TimePicker r0 = this.c.d;
        Integer r1 = r0.getCurrentHour();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.timePicker.currentHour");
        int r2 = r1.intValue();
        Integer r3 = this.c.d.getCurrentMinute();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.timePicker.currentMinute");
        r7.onTimeSet(r0, r2, r3.intValue());
    L7:
        dismiss();
        return;
    L9:
        if (r6 == R.id.btnCancel) goto L11;
        return;
    L11:
        if (this.f == null) goto L13;
        this.c.d.clearFocus();
        this.f.onCancel();
    L13:
        cancel();
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(@Nullable TimePicker r1, int r2, int r3) {
        this.c.d.setCurrentHour(Integer.valueOf(r2));
        this.c.d.setCurrentMinute(Integer.valueOf(r3));
    }
}
