package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private v(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.closeImg;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.closeImg);
        if (r1 == null) goto L11;
        r0 = R.id.selectRecy;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.selectRecy);
        if (r2 == null) goto L11;
        r0 = R.id.titleTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.titleTv);
        if (r3 == null) goto L11;
        return new v((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_color_panel, r3, false);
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
