package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.rangebar.RangeSeekBar;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RangeSeekBar c;

    @NonNull
    public final YYButton d;

    @NonNull
    public final CheckBox f;

    @NonNull
    public final FlexboxLayout g;

    @NonNull
    public final RadioButton h;

    @NonNull
    public final RadioButton i;

    @NonNull
    public final RadioGroup j;

    @NonNull
    public final RadioButton k;

    @NonNull
    public final Switch l;

    @NonNull
    public final YYFrameLayout m;

    private a(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RangeSeekBar r3, @NonNull YYButton r4, @NonNull CheckBox r5, @NonNull FlexboxLayout r6, @NonNull RadioButton r7, @NonNull RadioButton r8, @NonNull RadioGroup r9, @NonNull RadioButton r10, @NonNull Switch r11, @NonNull YYFrameLayout r12) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
    }

    @NonNull
    public static a a(@NonNull View r15) {
        int r0 = R.id.ageRange;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.ageRange);
        if (r4 == null) goto L27;
        r0 = R.id.ageRangeSeekBar;
        RangeSeekBar r5 = (RangeSeekBar) androidx.viewbinding.b.a(r15, R.id.ageRangeSeekBar);
        if (r5 == null) goto L27;
        r0 = R.id.confirm;
        YYButton r6 = (YYButton) androidx.viewbinding.b.a(r15, R.id.confirm);
        if (r6 == null) goto L27;
        r0 = R.id.gameAllCheckbox;
        CheckBox r7 = (CheckBox) androidx.viewbinding.b.a(r15, R.id.gameAllCheckbox);
        if (r7 == null) goto L27;
        r0 = R.id.gameContainer;
        FlexboxLayout r8 = (FlexboxLayout) androidx.viewbinding.b.a(r15, R.id.gameContainer);
        if (r8 == null) goto L27;
        r0 = R.id.genderAll;
        RadioButton r9 = (RadioButton) androidx.viewbinding.b.a(r15, R.id.genderAll);
        if (r9 == null) goto L27;
        r0 = R.id.genderFemale;
        RadioButton r10 = (RadioButton) androidx.viewbinding.b.a(r15, R.id.genderFemale);
        if (r10 == null) goto L27;
        r0 = R.id.genderGroup;
        RadioGroup r11 = (RadioGroup) androidx.viewbinding.b.a(r15, R.id.genderGroup);
        if (r11 == null) goto L27;
        r0 = R.id.genderMale;
        RadioButton r12 = (RadioButton) androidx.viewbinding.b.a(r15, R.id.genderMale);
        if (r12 == null) goto L27;
        r0 = R.id.nearbySwitch;
        Switch r13 = (Switch) androidx.viewbinding.b.a(r15, R.id.nearbySwitch);
        if (r13 == null) goto L27;
        r0 = R.id.nearbySwitchContainer;
        YYFrameLayout r14 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.nearbySwitchContainer);
        if (r14 == null) goto L27;
        return new a((YYLinearLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_room_game_filter, r3, false);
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
