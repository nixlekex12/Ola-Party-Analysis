package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.views.MyAppCompatCheckbox;
import com.yy.hiyo.camera.album.views.MyCompatRadioButton;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final MyAppCompatCheckbox b;

    @NonNull
    public final RadioGroup c;

    @NonNull
    public final MyCompatRadioButton d;

    @NonNull
    public final MyCompatRadioButton f;

    @NonNull
    public final MyCompatRadioButton g;

    @NonNull
    public final MyCompatRadioButton h;

    @NonNull
    public final MyTextView i;

    private g(@NonNull YYLinearLayout r1, @NonNull MyAppCompatCheckbox r2, @NonNull RadioGroup r3, @NonNull MyCompatRadioButton r4, @NonNull MyCompatRadioButton r5, @NonNull MyCompatRadioButton r6, @NonNull MyCompatRadioButton r7, @NonNull MyTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static g a(@NonNull View r11) {
        int r0 = R.id.conflict_dialog_apply_to_all;
        MyAppCompatCheckbox r4 = (MyAppCompatCheckbox) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_apply_to_all);
        if (r4 == null) goto L19;
        r0 = R.id.conflict_dialog_radio_group;
        RadioGroup r5 = (RadioGroup) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_radio_group);
        if (r5 == null) goto L19;
        r0 = R.id.conflict_dialog_radio_keep_both;
        MyCompatRadioButton r6 = (MyCompatRadioButton) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_radio_keep_both);
        if (r6 == null) goto L19;
        r0 = R.id.conflict_dialog_radio_merge;
        MyCompatRadioButton r7 = (MyCompatRadioButton) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_radio_merge);
        if (r7 == null) goto L19;
        r0 = R.id.conflict_dialog_radio_overwrite;
        MyCompatRadioButton r8 = (MyCompatRadioButton) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_radio_overwrite);
        if (r8 == null) goto L19;
        r0 = R.id.conflict_dialog_radio_skip;
        MyCompatRadioButton r9 = (MyCompatRadioButton) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_radio_skip);
        if (r9 == null) goto L19;
        r0 = R.id.conflict_dialog_title;
        MyTextView r10 = (MyTextView) androidx.viewbinding.b.a(r11, R.id.conflict_dialog_title);
        if (r10 == null) goto L19;
        return new g((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_file_conflict, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
