package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.i;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialComponentsViewInflater extends i {
    public MaterialComponentsViewInflater() {
    }

    @Override // androidx.appcompat.app.i
    @NonNull
    protected AppCompatAutoCompleteTextView createAutoCompleteTextView(@NonNull Context r2, @Nullable AttributeSet r3) {
        return new MaterialAutoCompleteTextView(r2, r3);
    }

    @Override // androidx.appcompat.app.i
    @NonNull
    protected AppCompatButton createButton(@NonNull Context r2, @NonNull AttributeSet r3) {
        return new MaterialButton(r2, r3);
    }

    @Override // androidx.appcompat.app.i
    @NonNull
    protected AppCompatCheckBox createCheckBox(Context r2, AttributeSet r3) {
        return new MaterialCheckBox(r2, r3);
    }

    @Override // androidx.appcompat.app.i
    @NonNull
    protected AppCompatRadioButton createRadioButton(Context r2, AttributeSet r3) {
        return new MaterialRadioButton(r2, r3);
    }

    @Override // androidx.appcompat.app.i
    @NonNull
    protected AppCompatTextView createTextView(Context r2, AttributeSet r3) {
        return new MaterialTextView(r2, r3);
    }
}
