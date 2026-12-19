package com.yy.appbase.ui.dialog;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import com.facebook.ads.AdError;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class j0 extends com.yy.framework.core.ui.dialog.frame.YYDialog.a implements DatePicker.OnDateChangedListener, View.OnClickListener {
    private final HDatePicker c;
    private ArrayList<NumberPicker> d;
    private YYTextView f;
    private YYTextView g;
    private a h;
    private boolean i;

    public interface a extends DatePickerDialog.OnDateSetListener {
        void onCancel();
    }

    public j0(Context r9, int r10, @Nullable a r11) {
        this(r9, r10, r11, null, AdError.SERVER_ERROR_CODE, 0, 1);
    }

    private j0(@NonNull Context r1, @StyleRes int r2, @Nullable a r3, @Nullable Calendar r4, int r5, int r6, int r7) {
        super(r1, f(r1, r2));
        this.i = false;
        Context r8 = getContext();
        this.h = r3;
        View r9 = LayoutInflater.from(r8).inflate(R.layout.okdate_picker_dialog, null);
        setView(r9);
        if (r4 == null) goto L5;
        r5 = r4.get(1);
        r6 = r4.get(2);
        r7 = r4.get(5);
    L5:
        HDatePicker r10 = (HDatePicker) r9.findViewById(R.id.date_picker);
        this.c = r10;
        this.f = (YYTextView) r9.findViewById(R.id.date_picker_ok);
        this.g = (YYTextView) r9.findViewById(R.id.date_picker_cancel);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        r10.init(r5, r6, r7, this);
        d();
        i(x0.b(R.color.date_packer_ok));
        k(x0.d(R.dimen.dialog_data_pick_topmargin), x0.d(R.dimen.dialog_data_pick_leftmargin));
    }

    private void d() {
        this.d = new ArrayList();
        int r1 = 0;
        LinearLayout r0 = (LinearLayout) ((LinearLayout) this.c.getChildAt(0)).getChildAt(0);     // Catch: Exception -> L9
    L5:
        if (r1 >= r0.getChildCount()) goto L8;
        NumberPicker r2 = (NumberPicker) r0.getChildAt(r1);     // Catch: Exception -> L9
        this.d.add(r1, r2);     // Catch: Exception -> L9
        r1 = r1 + 1;
        goto L5
    L8:
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("OkDatePickerDialog", e);
    }

    @StyleRes
    @SuppressLint({"ResourceType"})
    static int f(@NonNull Context r0, @StyleRes int r1) {
        if (r1 != 0) goto L5;
        return 3;
    L5:
        return r1;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        dismiss();
    }

    public DatePicker e() {
        return this.c;
    }

    public void g(boolean r1) {
        this.i = r1;
    }

    public void h(boolean r2) {
        YYTextView r0 = this.g;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void i(int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.d.size()) goto L13;
        NumberPicker r1 = this.d.get(r0);
        Field r2 = NumberPicker.class.getDeclaredField("mSelectionDivider");     // Catch: IllegalAccessException -> L8 Throwable -> L10
        r2.setAccessible(true);     // Catch: IllegalAccessException -> L8 Throwable -> L10
        r2.set(r1, new ColorDrawable(r5));     // Catch: IllegalAccessException -> L8 Throwable -> L10
    L12:
        r0 = r0 + 1;
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    }

    public void j(String r4) {
        Date r0 = com.yy.base.utils.m.g(r4, "yyyy-MM-dd");
        if (r0 != null) goto L5;
        r0 = com.yy.base.utils.m.g(r4, "yyyy - MM - dd");
    L5:
        Calendar r5 = Calendar.getInstance();
        if (r5 == null) goto L10;
        if (r0 == null) goto L11;
        r5.setTime(r0);
        int r1 = r5.get(1);
        int r2 = r5.get(2);
        int r6 = r5.get(5);
        this.c.init(r1, r2, r6, this);
        return;
    L11:
        return;
    }

    @SuppressLint({"ResourceAsColor"})
    public void k(int r6, int r7) {
        Iterator<NumberPicker> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        NumberPicker r1 = r0.next();
        if (r1 == null) goto L4;
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) r1.getLayoutParams();
        r2.setMargins(0, r6, 0, r6 / 2);
        r2.setMarginStart(r7);
        r2.setMarginEnd(r7);
        r1.setLayoutParams(r2);
        goto L4
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        int r6 = r5.getId();
        if (r6 != R.id.date_picker_ok) goto L13;
        if (this.h == null) goto L18;
        this.c.clearFocus();
        int r7 = this.c.getMonth() + 1;
        if (com.yy.base.utils.m.a(this.c.getYear() + "-" + r7 + "-" + this.c.getDayOfMonth()) == true) goto L9;
    L11:
        a r0 = this.h;
        HDatePicker r1 = this.c;
        r0.onDateSet(r1, r1.getYear(), r7, this.c.getDayOfMonth());
        goto L18
    L9:
        if (this.i == true) goto L11;
        ToastUtils.q(getContext(), x0.k(R.string.toast_after_now), 0);
    L18:
        cancel();
        return;
    L13:
        if (r6 != R.id.date_picker_cancel) goto L18;
        if (r6 != R.id.date_picker_ok) goto L18;
        if (this.h == null) goto L18;
        this.c.clearFocus();
        this.h.onCancel();
        goto L18
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker r1, int r2, int r3, int r4) {
        this.c.init(r2, r3, r4, this);
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle r4) {
        super.onRestoreInstanceState(r4);
        int r0 = r4.getInt("y");
        int r1 = r4.getInt("MMMM");
        int r5 = r4.getInt("d");
        this.c.init(r0, r1, r5, this);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle r0 = super.onSaveInstanceState();
        r0.putInt("y", this.c.getYear());
        r0.putInt("MMMM", this.c.getMonth());
        r0.putInt("d", this.c.getDayOfMonth());
        return r0;
    }
}
