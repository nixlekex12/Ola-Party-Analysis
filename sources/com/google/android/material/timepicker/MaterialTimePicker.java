package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.c;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.live.party.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class MaterialTimePicker extends c {

    @Nullable
    private TimePickerPresenter activePresenter;
    private final Set<DialogInterface.OnCancelListener> cancelListeners;

    @DrawableRes
    private int clockIcon;
    private final Set<DialogInterface.OnDismissListener> dismissListeners;
    private int inputMode;

    @DrawableRes
    private int keyboardIcon;
    private MaterialButton modeButton;
    private final Set<View.OnClickListener> negativeButtonListeners;
    private final Set<View.OnClickListener> positiveButtonListeners;
    private ViewStub textInputStub;
    private LinearLayout textInputView;
    private TimeModel time;

    @Nullable
    private TimePickerClockPresenter timePickerClockPresenter;

    @Nullable
    private TimePickerTextInputPresenter timePickerTextInputPresenter;
    private TimePickerView timePickerView;
    private int titleResId;
    private String titleText;

    public static final class Builder {
        private int inputMode;
        private TimeModel time;
        private CharSequence titleText;
        private int titleTextResId;

        public Builder() {
            this.time = new TimeModel();
            this.titleTextResId = 0;
        }

        static /* synthetic */ TimeModel access$000(Builder r0) {
            return r0.time;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0.inputMode;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0.titleTextResId;
        }

        static /* synthetic */ CharSequence access$300(Builder r0) {
            return r0.titleText;
        }

        @NonNull
        public MaterialTimePicker build() {
            return MaterialTimePicker.access$1000(this);
        }

        @NonNull
        public Builder setHour(@IntRange int r2) {
            this.time.setHourOfDay(r2);
            return this;
        }

        @NonNull
        public Builder setInputMode(int r1) {
            this.inputMode = r1;
            return this;
        }

        @NonNull
        public Builder setMinute(@IntRange int r2) {
            this.time.setMinute(r2);
            return this;
        }

        @NonNull
        public Builder setTimeFormat(int r4) {
            TimeModel r0 = this.time;
            int r1 = r0.hour;
            int r2 = r0.minute;
            TimeModel r3 = new TimeModel(r4);
            this.time = r3;
            r3.setMinute(r2);
            this.time.setHourOfDay(r1);
            return this;
        }

        @NonNull
        public Builder setTitleText(@StringRes int r1) {
            this.titleTextResId = r1;
            return this;
        }

        @NonNull
        public Builder setTitleText(@Nullable CharSequence r1) {
            this.titleText = r1;
            return this;
        }
    }

    public MaterialTimePicker() {
        this.positiveButtonListeners = new LinkedHashSet();
        this.negativeButtonListeners = new LinkedHashSet();
        this.cancelListeners = new LinkedHashSet();
        this.dismissListeners = new LinkedHashSet();
        this.titleResId = 0;
        this.inputMode = 0;
    }

    static /* synthetic */ MaterialTimePicker access$1000(Builder r0) {
        return newInstance(r0);
    }

    static /* synthetic */ int access$400(MaterialTimePicker r0) {
        return r0.inputMode;
    }

    static /* synthetic */ int access$402(MaterialTimePicker r0, int r1) {
        r0.inputMode = r1;
        return r1;
    }

    static /* synthetic */ MaterialButton access$500(MaterialTimePicker r0) {
        return r0.modeButton;
    }

    static /* synthetic */ void access$600(MaterialTimePicker r0, MaterialButton r1) {
        r0.updateInputMode(r1);
    }

    static /* synthetic */ TimePickerTextInputPresenter access$700(MaterialTimePicker r0) {
        return r0.timePickerTextInputPresenter;
    }

    static /* synthetic */ Set access$800(MaterialTimePicker r0) {
        return r0.positiveButtonListeners;
    }

    static /* synthetic */ Set access$900(MaterialTimePicker r0) {
        return r0.negativeButtonListeners;
    }

    private Pair<Integer, Integer> dataForMode(int r4) {
        if (r4 == 0) goto L10;
        if (r4 != 1) goto L8;
        return new Pair(Integer.valueOf(this.clockIcon), Integer.valueOf(R.string.material_timepicker_clock_mode_description));
    L8:
        throw new IllegalArgumentException("no icon for mode: " + r4);
    L10:
        return new Pair(Integer.valueOf(this.keyboardIcon), Integer.valueOf(R.string.material_timepicker_text_input_mode_description));
    }

    private TimePickerPresenter initializeOrRetrieveActivePresenterForMode(int r3) {
        if (r3 != 0) goto L9;
        TimePickerClockPresenter r4 = this.timePickerClockPresenter;
        if (r4 != null) goto L6;
        r4 = new TimePickerClockPresenter(this.timePickerView, this.time);
    L6:
        this.timePickerClockPresenter = r4;
        return r4;
    L9:
        if (this.timePickerTextInputPresenter != null) goto L11;
        LinearLayout r5 = (LinearLayout) this.textInputStub.inflate();
        this.textInputView = r5;
        this.timePickerTextInputPresenter = new TimePickerTextInputPresenter(r5, this.time);
    L11:
        this.timePickerTextInputPresenter.clearCheck();
        return this.timePickerTextInputPresenter;
    }

    @NonNull
    private static MaterialTimePicker newInstance(@NonNull Builder r4) {
        MaterialTimePicker r0 = new MaterialTimePicker();
        Bundle r1 = new Bundle();
        r1.putParcelable("TIME_PICKER_TIME_MODEL", Builder.access$000(r4));
        r1.putInt("TIME_PICKER_INPUT_MODE", Builder.access$100(r4));
        r1.putInt("TIME_PICKER_TITLE_RES", Builder.access$200(r4));
        if (Builder.access$300(r4) == null) goto L5;
        r1.putString("TIME_PICKER_TITLE_TEXT", Builder.access$300(r4).toString());
    L5:
        r0.setArguments(r1);
        return r0;
    }

    private void restoreState(@Nullable Bundle r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        TimeModel r0 = (TimeModel) r3.getParcelable("TIME_PICKER_TIME_MODEL");
        this.time = r0;
        if (r0 != null) goto L7;
        this.time = new TimeModel();
    L7:
        this.inputMode = r3.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.titleResId = r3.getInt("TIME_PICKER_TITLE_RES", 0);
        this.titleText = r3.getString("TIME_PICKER_TITLE_TEXT");
    }

    private void updateInputMode(MaterialButton r3) {
        TimePickerPresenter r0 = this.activePresenter;
        if (r0 == null) goto L5;
        r0.hide();
    L5:
        TimePickerPresenter r1 = initializeOrRetrieveActivePresenterForMode(this.inputMode);
        this.activePresenter = r1;
        r1.show();
        this.activePresenter.invalidate();
        Pair<Integer, Integer> r2 = dataForMode(this.inputMode);
        r3.setIconResource(((Integer) r2.first).intValue());
        r3.setContentDescription(getResources().getString(((Integer) r2.second).intValue()));
    }

    public boolean addOnCancelListener(@NonNull DialogInterface.OnCancelListener r2) {
        return this.cancelListeners.add(r2);
    }

    public boolean addOnDismissListener(@NonNull DialogInterface.OnDismissListener r2) {
        return this.dismissListeners.add(r2);
    }

    public boolean addOnNegativeButtonClickListener(@NonNull View.OnClickListener r2) {
        return this.negativeButtonListeners.add(r2);
    }

    public boolean addOnPositiveButtonClickListener(@NonNull View.OnClickListener r2) {
        return this.positiveButtonListeners.add(r2);
    }

    public void clearOnCancelListeners() {
        this.cancelListeners.clear();
    }

    public void clearOnDismissListeners() {
        this.dismissListeners.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.negativeButtonListeners.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.positiveButtonListeners.clear();
    }

    @IntRange
    public int getHour() {
        return this.time.hour % 24;
    }

    public int getInputMode() {
        return this.inputMode;
    }

    @IntRange
    public int getMinute() {
        return this.time.minute;
    }

    @Nullable
    TimePickerClockPresenter getTimePickerClockPresenter() {
        return this.timePickerClockPresenter;
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface r3) {
        Iterator<DialogInterface.OnCancelListener> r0 = this.cancelListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onCancel(r3);
        goto L4
    L6:
        super.onCancel(r3);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        if (r1 != null) goto L5;
        r1 = getArguments();
    L5:
        restoreState(r1);
    }

    @Override // androidx.fragment.app.c
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle r9) {
        TypedValue r10 = MaterialAttributes.resolve(requireContext(), R.attr.materialTimePickerTheme);
        Context r1 = requireContext();
        if (r10 != null) goto L5;
        int r11 = 0;
    L6:
        Dialog r0 = new Dialog(r1, r11);
        Context r12 = r0.getContext();
        int r2 = MaterialAttributes.resolveOrThrow(r12, R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
        MaterialShapeDrawable r3 = new MaterialShapeDrawable(r12, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        TypedArray r4 = r12.obtainStyledAttributes(null, new int[]{R.attr.clockIcon, R.attr.keyboardIcon}, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        this.clockIcon = r4.getResourceId(0, 0);
        this.keyboardIcon = r4.getResourceId(1, 0);
        r4.recycle();
        r3.initializeElevationOverlay(r12);
        r3.setFillColor(ColorStateList.valueOf(r2));
        Window r13 = r0.getWindow();
        r13.setBackgroundDrawable(r3);
        r13.requestFeature(1);
        r13.setLayout(-2, -2);
        return r0;
    L5:
        r11 = r10.data;
        goto L6
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater r1, @Nullable ViewGroup r2, @Nullable Bundle r3) {
        ViewGroup r4 = (ViewGroup) r1.inflate(R.layout.material_timepicker_dialog, r2);
        TimePickerView r5 = (TimePickerView) r4.findViewById(R.id.material_timepicker_view);
        this.timePickerView = r5;
        r5.setOnDoubleTapListener(new AnonymousClass1(this));
        this.textInputStub = (ViewStub) r4.findViewById(R.id.material_textinput_timepicker);
        this.modeButton = (MaterialButton) r4.findViewById(R.id.material_timepicker_mode_button);
        TextView r6 = (TextView) r4.findViewById(R.id.header_title);
        if (TextUtils.isEmpty(this.titleText) == true) goto L5;
        r6.setText(this.titleText);
    L5:
        int r7 = this.titleResId;
        if (r7 == 0) goto L8;
        r6.setText(r7);
    L8:
        updateInputMode(this.modeButton);
        ((Button) r4.findViewById(R.id.material_timepicker_ok_button)).setOnClickListener(new AnonymousClass2(this));
        ((Button) r4.findViewById(R.id.material_timepicker_cancel_button)).setOnClickListener(new AnonymousClass3(this));
        this.modeButton.setOnClickListener(new AnonymousClass4(this));
        return r4;
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface r3) {
        Iterator<DialogInterface.OnDismissListener> r0 = this.dismissListeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onDismiss(r3);
        goto L4
    L6:
        ViewGroup r1 = (ViewGroup) getView();
        if (r1 == null) goto L9;
        r1.removeAllViews();
    L9:
        super.onDismiss(r3);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putParcelable("TIME_PICKER_TIME_MODEL", this.time);
        r3.putInt("TIME_PICKER_INPUT_MODE", this.inputMode);
        r3.putInt("TIME_PICKER_TITLE_RES", this.titleResId);
        r3.putString("TIME_PICKER_TITLE_TEXT", this.titleText);
    }

    public boolean removeOnCancelListener(@NonNull DialogInterface.OnCancelListener r2) {
        return this.cancelListeners.remove(r2);
    }

    public boolean removeOnDismissListener(@NonNull DialogInterface.OnDismissListener r2) {
        return this.dismissListeners.remove(r2);
    }

    public boolean removeOnNegativeButtonClickListener(@NonNull View.OnClickListener r2) {
        return this.negativeButtonListeners.remove(r2);
    }

    public boolean removeOnPositiveButtonClickListener(@NonNull View.OnClickListener r2) {
        return this.positiveButtonListeners.remove(r2);
    }
}
