package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import com.live.party.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = null;

    @Nullable
    private Long selectedItem;

    static {
        CREATOR = new AnonymousClass2();
    }

    public SingleDateSelector() {
    }

    static /* synthetic */ void access$000(SingleDateSelector r0) {
        r0.clearSelection();
    }

    static /* synthetic */ Long access$102(SingleDateSelector r0, Long r1) {
        r0.selectedItem = r1;
        return r1;
    }

    private void clearSelection() {
        this.selectedItem = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(Context r3) {
        return MaterialAttributes.resolveOrThrow(r3, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultTitleResId() {
        return R.string.mtrl_picker_date_header_title;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<Long> getSelectedDays() {
        ArrayList r0 = new ArrayList();
        Long r1 = this.selectedItem;
        if (r1 == null) goto L5;
        r0.add(r1);
    L5:
        return r0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<androidx.core.util.d<Long, Long>> getSelectedRanges() {
        return new ArrayList();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @Nullable
    public Long getSelection() {
        return this.selectedItem;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @Nullable
    public /* bridge */ /* synthetic */ Long getSelection() {
        return getSelection();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public String getSelectionDisplayString(@NonNull Context r5) {
        Resources r6 = r5.getResources();
        Long r0 = this.selectedItem;
        if (r0 != null) goto L7;
        return r6.getString(R.string.mtrl_picker_date_header_unselected);
    L7:
        return r6.getString(R.string.mtrl_picker_date_header_selected, new Object[]{DateStrings.getYearMonthDay(r0.longValue())});
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        if (this.selectedItem == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View onCreateTextInputView(@NonNull LayoutInflater r8, @Nullable ViewGroup r9, @Nullable Bundle r10, final CalendarConstraints r11, @NonNull final OnSelectionChangedListener<Long> r12) {
        View r13 = r8.inflate(R.layout.mtrl_picker_text_input_date, r9, false);
        final TextInputLayout r4 = (TextInputLayout) r13.findViewById(R.id.mtrl_picker_text_input_date);
        EditText r14 = r4.getEditText();
        if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters() == false) goto L5;
        r14.setInputType(17);
    L5:
        final SimpleDateFormat r3 = UtcDates.getTextInputFormat();
        final String r2 = UtcDates.getTextInputHint(r13.getResources(), r3);
        r4.setPlaceholderText(r2);
        Long r15 = this.selectedItem;
        if (r15 == null) goto L8;
        r14.setText(r3.format(r15));
    L8:
        r14.addTextChangedListener(new AnonymousClass1(this, r2, r3, r4, r11, r12));
        ViewUtils.requestFocusAndShowKeyboard(r14);
        return r13;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long r1) {
        this.selectedItem = Long.valueOf(r1);
    }

    /* JADX INFO: renamed from: setSelection, reason: avoid collision after fix types in other method */
    public void setSelection2(@Nullable Long r3) {
        if (r3 != null) goto L4;
        Long r4 = null;
    L5:
        this.selectedItem = r4;
        return;
    L4:
        r4 = Long.valueOf(UtcDates.canonicalYearMonthDay(r3.longValue()));
        goto L5
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public /* bridge */ /* synthetic */ void setSelection(@Nullable Long r1) {
        setSelection2(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeValue(this.selectedItem);
    }
}
