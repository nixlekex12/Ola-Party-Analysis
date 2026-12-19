package com.yy.hiyo.channel.creator.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CommonPickerListView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private a(@NonNull YYConstraintLayout r1, @NonNull CommonPickerListView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a a(@NonNull View r4) {
        int r0 = R.id.pickerLevel;
        CommonPickerListView r1 = (CommonPickerListView) b.a(r4, R.id.pickerLevel);
        if (r1 == null) goto L11;
        r0 = R.id.tvConfirm;
        YYTextView r2 = (YYTextView) b.a(r4, R.id.tvConfirm);
        if (r2 == null) goto L11;
        r0 = R.id.tv_title;
        YYTextView r3 = (YYTextView) b.a(r4, R.id.tv_title);
        if (r3 == null) goto L11;
        return new a((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_picker_panel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
