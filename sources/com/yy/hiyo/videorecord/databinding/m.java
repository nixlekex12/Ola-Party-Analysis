package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final InheritedSeekBar c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final DotProgressBar h;

    private m(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull InheritedSeekBar r3, @NonNull RecycleImageView r4, @NonNull YYView r5, @NonNull YYTextView r6, @NonNull DotProgressBar r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static m a(@NonNull View r10) {
        int r0 = R.id.filterRecyclerView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.filterRecyclerView);
        if (r4 == null) goto L17;
        r0 = R.id.filterSb;
        InheritedSeekBar r5 = (InheritedSeekBar) androidx.viewbinding.b.a(r10, R.id.filterSb);
        if (r5 == null) goto L17;
        r0 = R.id.filterUnableIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.filterUnableIcon);
        if (r6 == null) goto L17;
        r0 = R.id.filterUnableSeek;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r10, R.id.filterUnableSeek);
        if (r7 == null) goto L17;
        r0 = R.id.loadFailedTextView;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.loadFailedTextView);
        if (r8 == null) goto L17;
        r0 = R.id.loadingView;
        DotProgressBar r9 = (DotProgressBar) androidx.viewbinding.b.a(r10, R.id.loadingView);
        if (r9 == null) goto L17;
        return new m(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_record_filter_panel, r2);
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
