package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.h;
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
public class RangeDateSelector implements DateSelector<androidx.core.util.d<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = null;
    private final String invalidRangeEndError;
    private String invalidRangeStartError;

    @Nullable
    private Long proposedTextEnd;

    @Nullable
    private Long proposedTextStart;

    @Nullable
    private Long selectedEndItem;

    @Nullable
    private Long selectedStartItem;

    static {
        CREATOR = new AnonymousClass3();
    }

    public RangeDateSelector() {
        this.invalidRangeEndError = " ";
    }

    static /* synthetic */ Long access$002(RangeDateSelector r0, Long r1) {
        r0.proposedTextStart = r1;
        return r1;
    }

    static /* synthetic */ void access$100(RangeDateSelector r0, TextInputLayout r1, TextInputLayout r2, OnSelectionChangedListener r3) {
        r0.updateIfValidTextProposal(r1, r2, r3);
    }

    static /* synthetic */ Long access$202(RangeDateSelector r0, Long r1) {
        r0.proposedTextEnd = r1;
        return r1;
    }

    static /* synthetic */ Long access$302(RangeDateSelector r0, Long r1) {
        r0.selectedStartItem = r1;
        return r1;
    }

    static /* synthetic */ Long access$402(RangeDateSelector r0, Long r1) {
        r0.selectedEndItem = r1;
        return r1;
    }

    private void clearInvalidRange(@NonNull TextInputLayout r4, @NonNull TextInputLayout r5) {
        if (r4.getError() == null) goto L8;
        if (this.invalidRangeStartError.contentEquals(r4.getError()) == false) goto L8;
        r4.setError(null);
    L8:
        if (r5.getError() != null) goto L10;
        return;
    L10:
        if (" ".contentEquals(r5.getError()) == false) goto L14;
        r5.setError(null);
        return;
    }

    private boolean isValidRange(long r2, long r4) {
        if (r2 > r4) goto L5;
        return true;
    L5:
        return false;
    }

    private void setInvalidRange(@NonNull TextInputLayout r2, @NonNull TextInputLayout r3) {
        r2.setError(this.invalidRangeStartError);
        r3.setError(" ");
    }

    private void updateIfValidTextProposal(@NonNull TextInputLayout r5, @NonNull TextInputLayout r6, @NonNull OnSelectionChangedListener<androidx.core.util.d<Long, Long>> r7) {
        Long r0 = this.proposedTextStart;
        if (r0 != null) goto L5;
    L12:
        clearInvalidRange(r5, r6);
        r7.onIncompleteSelectionChanged();
        return;
    L5:
        if (this.proposedTextEnd == null) goto L12;
        if (isValidRange(r0.longValue(), this.proposedTextEnd.longValue()) == false) goto L10;
        this.selectedStartItem = this.proposedTextStart;
        this.selectedEndItem = this.proposedTextEnd;
        r7.onSelectionChanged(getSelection());
        return;
    L10:
        setInvalidRange(r5, r6);
        r7.onIncompleteSelectionChanged();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(@NonNull Context r4) {
        Resources r0 = r4.getResources();
        DisplayMetrics r1 = r0.getDisplayMetrics();
        int r2 = r0.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis);
        if (Math.min(r1.widthPixels, r1.heightPixels) <= r2) goto L5;
        int r3 = R.attr.materialCalendarTheme;
    L7:
        return MaterialAttributes.resolveOrThrow(r4, r3, MaterialDatePicker.class.getCanonicalName());
    L5:
        r3 = R.attr.materialCalendarFullscreenTheme;
        goto L7
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultTitleResId() {
        return R.string.mtrl_picker_range_header_title;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<Long> getSelectedDays() {
        ArrayList r0 = new ArrayList();
        Long r1 = this.selectedStartItem;
        if (r1 == null) goto L5;
        r0.add(r1);
    L5:
        Long r2 = this.selectedEndItem;
        if (r2 == null) goto L8;
        r0.add(r2);
    L8:
        return r0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public Collection<androidx.core.util.d<Long, Long>> getSelectedRanges() {
        if (this.selectedStartItem == null) goto L10;
        if (this.selectedEndItem == null) goto L10;
        ArrayList r0 = new ArrayList();
        r0.add(new androidx.core.util.d(this.selectedStartItem, this.selectedEndItem));
        return r0;
    L10:
        return new ArrayList();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public androidx.core.util.d<Long, Long> getSelection() {
        return new androidx.core.util.d(this.selectedStartItem, this.selectedEndItem);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public /* bridge */ /* synthetic */ androidx.core.util.d<Long, Long> getSelection() {
        return getSelection();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @NonNull
    public String getSelectionDisplayString(@NonNull Context r7) {
        Resources r8 = r7.getResources();
        Long r0 = this.selectedStartItem;
        if (r0 == null) goto L5;
    L8:
        Long r1 = this.selectedEndItem;
        if (r1 == null) goto L11;
        if (r0 == null) goto L14;
        androidx.core.util.d<String, String> r2 = DateStrings.getDateRangeString(r0, r1);
        return r8.getString(R.string.mtrl_picker_range_header_selected, new Object[]{r2.a, r2.b});
    L14:
        return r8.getString(R.string.mtrl_picker_range_header_only_end_selected, new Object[]{DateStrings.getDateString(r1.longValue())});
    L11:
        return r8.getString(R.string.mtrl_picker_range_header_only_start_selected, new Object[]{DateStrings.getDateString(r0.longValue())});
    L5:
        if (this.selectedEndItem != null) goto L8;
        return r8.getString(R.string.mtrl_picker_range_header_unselected);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        Long r0 = this.selectedStartItem;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (this.selectedEndItem == null) goto L9;
        if (isValidRange(r0.longValue(), this.selectedEndItem.longValue()) == false) goto L9;
        return true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View onCreateTextInputView(@NonNull LayoutInflater r18, @Nullable ViewGroup r19, @Nullable Bundle r20, final CalendarConstraints r21, @NonNull final OnSelectionChangedListener<androidx.core.util.d<Long, Long>> r22) {
        View r10 = r18.inflate(R.layout.mtrl_picker_text_input_date_range, r19, false);
        final TextInputLayout r11 = (TextInputLayout) r10.findViewById(R.id.mtrl_picker_text_input_range_start);
        final TextInputLayout r12 = (TextInputLayout) r10.findViewById(R.id.mtrl_picker_text_input_range_end);
        EditText r13 = r11.getEditText();
        EditText r14 = r12.getEditText();
        if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters() == false) goto L5;
        r13.setInputType(17);
        r14.setInputType(17);
    L5:
        this.invalidRangeStartError = r10.getResources().getString(R.string.mtrl_picker_invalid_range);
        final SimpleDateFormat r15 = UtcDates.getTextInputFormat();
        Long r0 = this.selectedStartItem;
        if (r0 == null) goto L8;
        r13.setText(r15.format(r0));
        this.proposedTextStart = this.selectedStartItem;
    L8:
        Long r1 = this.selectedEndItem;
        if (r1 == null) goto L11;
        r14.setText(r15.format(r1));
        this.proposedTextEnd = this.selectedEndItem;
    L11:
        final String r8 = UtcDates.getTextInputHint(r10.getResources(), r15);
        r11.setPlaceholderText(r8);
        r12.setPlaceholderText(r8);
        r13.addTextChangedListener(new AnonymousClass1(this, r8, r15, r11, r21, r11, r12, r22));
        r14.addTextChangedListener(new AnonymousClass2(this, r8, r15, r12, r21, r11, r12, r22));
        ViewUtils.requestFocusAndShowKeyboard(r13);
        return r10;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long r3) {
        Long r0 = this.selectedStartItem;
        if (r0 != null) goto L6;
    L4:
        this.selectedStartItem = Long.valueOf(r3);
        return;
    L6:
        if (this.selectedEndItem == null) goto L8;
    L10:
        this.selectedEndItem = null;
        goto L4
    L8:
        if (isValidRange(r0.longValue(), r3) == false) goto L10;
        this.selectedEndItem = Long.valueOf(r3);
    }

    /* JADX INFO: renamed from: setSelection, reason: avoid collision after fix types in other method */
    public void setSelection2(@NonNull androidx.core.util.d<Long, Long> r5) {
        Long r0 = r5.a;
        if (r0 != null) goto L5;
    L7:
        Long r1 = r5.a;
        Long r2 = null;
        if (r1 != null) goto L10;
        Long r3 = null;
    L11:
        this.selectedStartItem = r3;
        Long r6 = r5.b;
        if (r6 == null) goto L15;
        r2 = Long.valueOf(UtcDates.canonicalYearMonthDay(r6.longValue()));
    L15:
        this.selectedEndItem = r2;
        return;
    L10:
        r3 = Long.valueOf(UtcDates.canonicalYearMonthDay(r1.longValue()));
        goto L11
    L5:
        if (r5.b == null) goto L7;
        h.a(isValidRange(r0.longValue(), r5.b.longValue()));
        goto L7
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public /* bridge */ /* synthetic */ void setSelection(@NonNull androidx.core.util.d<Long, Long> r1) {
        setSelection2(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeValue(this.selectedStartItem);
        r1.writeValue(this.selectedEndItem);
    }
}
