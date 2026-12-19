package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final ImageListView c;

    @NonNull
    public final View d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final ActStatusView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull ImageListView r3, @NonNull View r4, @NonNull RoundImageView r5, @NonNull ActStatusView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static b a(@NonNull View r12) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.actAward);
        if (r4 == null) goto L21;
        r0 = R.id.avatarListView;
        ImageListView r5 = (ImageListView) androidx.viewbinding.b.a(r12, R.id.avatarListView);
        if (r5 == null) goto L21;
        r0 = R.id.guideline;
        View r6 = androidx.viewbinding.b.a(r12, R.id.guideline);
        if (r6 == null) goto L21;
        r0 = R.id.ivCover;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.ivCover);
        if (r7 == null) goto L21;
        r0 = R.id.statusView;
        ActStatusView r8 = (ActStatusView) androidx.viewbinding.b.a(r12, R.id.statusView);
        if (r8 == null) goto L21;
        r0 = R.id.topic;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.topic);
        if (r9 == null) goto L21;
        r0 = R.id.tvBookNum;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvBookNum);
        if (r10 == null) goto L21;
        r0 = R.id.tvTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTitle);
        if (r11 == null) goto L21;
        return new b((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.discover_item_act, r3, false);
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
