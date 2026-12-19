package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.widget.DressGenderView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final DressGenderView b;

    @NonNull
    public final DressGenderView c;

    private q(@NonNull YYLinearLayout r1, @NonNull DressGenderView r2, @NonNull DressGenderView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static q a(@NonNull View r3) {
        int r0 = R.id.femaleView;
        DressGenderView r1 = (DressGenderView) androidx.viewbinding.b.a(r3, R.id.femaleView);
        if (r1 == null) goto L9;
        r0 = R.id.maleView;
        DressGenderView r2 = (DressGenderView) androidx.viewbinding.b.a(r3, R.id.maleView);
        if (r2 == null) goto L9;
        return new q((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_menu_item_gender_holder, r3, false);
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
