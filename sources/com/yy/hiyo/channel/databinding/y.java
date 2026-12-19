package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private y(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static y a(@NonNull View r4) {
        int r0 = R.id.growthTv;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.growthTv);
        if (r1 == null) goto L11;
        r0 = R.id.numberTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.numberTv);
        if (r2 == null) goto L11;
        r0 = R.id.titleTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.titleTv);
        if (r3 == null) goto L11;
        return new y((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.end_page_detail_item, r3, false);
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
