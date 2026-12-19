package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonPickerListView b;

    @NonNull
    public final CommonPickerListView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final CommonPickerListView h;

    private z(@NonNull View r1, @NonNull CommonPickerListView r2, @NonNull CommonPickerListView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull CommonPickerListView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static z a(@NonNull View r10) {
        int r0 = R.id.timeHourListView;
        CommonPickerListView r4 = (CommonPickerListView) androidx.viewbinding.b.a(r10, R.id.timeHourListView);
        if (r4 == null) goto L17;
        r0 = R.id.timeMinuteListView;
        CommonPickerListView r5 = (CommonPickerListView) androidx.viewbinding.b.a(r10, R.id.timeMinuteListView);
        if (r5 == null) goto L17;
        r0 = R.id.timePickCancelTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.timePickCancelTv);
        if (r6 == null) goto L17;
        r0 = R.id.timePickOkTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.timePickOkTv);
        if (r7 == null) goto L17;
        r0 = R.id.timePickTitleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.timePickTitleTv);
        if (r8 == null) goto L17;
        r0 = R.id.timeSecondListView;
        CommonPickerListView r9 = (CommonPickerListView) androidx.viewbinding.b.a(r10, R.id.timeSecondListView);
        if (r9 == null) goto L17;
        return new z(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vote_intro_timer, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
