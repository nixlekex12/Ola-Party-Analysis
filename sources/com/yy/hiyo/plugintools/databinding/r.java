package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final HeadFrameImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private r(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull HeadFrameImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static r a(@NonNull View r10) {
        int r0 = R.id.bgImg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.bgImg);
        if (r4 == null) goto L17;
        r0 = R.id.closeImg;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.closeImg);
        if (r5 == null) goto L17;
        r0 = R.id.headImg;
        HeadFrameImageView r6 = (HeadFrameImageView) androidx.viewbinding.b.a(r10, R.id.headImg);
        if (r6 == null) goto L17;
        r0 = R.id.nickTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.nickTv);
        if (r7 == null) goto L17;
        r0 = R.id.titleTipsTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.titleTipsTv);
        if (r8 == null) goto L17;
        r0 = R.id.titleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.titleTv);
        if (r9 == null) goto L17;
        return new r((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_throw_thunder_result_dialog, r3, false);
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
