package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYSvgaImageView g;

    private r(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYLinearLayout r3, @NonNull YYConstraintLayout r4, @NonNull YYRecyclerView r5, @NonNull YYSvgaImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static r a(@NonNull View r9) {
        int r0 = R.id.bgTitle;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.bgTitle);
        if (r4 == null) goto L13;
        r0 = R.id.game_list_container;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.game_list_container);
        if (r5 == null) goto L13;
        YYConstraintLayout r6 = (YYConstraintLayout) r9;
        r0 = R.id.rv_list;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rv_list);
        if (r7 == null) goto L13;
        r0 = R.id.svgaBg;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.svgaBg);
        if (r8 == null) goto L13;
        return new r(r6, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_type_page, r3, false);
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
