package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static c a(@NonNull View r10) {
        int r0 = R.id.closeImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.closeImg);
        if (r4 == null) goto L17;
        r0 = R.id.diyImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.diyImg);
        if (r5 == null) goto L17;
        r0 = R.id.privateTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.privateTv);
        if (r6 == null) goto L17;
        r0 = R.id.publicTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.publicTv);
        if (r7 == null) goto L17;
        r0 = R.id.rulesRecy;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.rulesRecy);
        if (r8 == null) goto L17;
        r0 = R.id.titleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.titleTv);
        if (r9 == null) goto L17;
        return new c((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_diy_upload, r3, false);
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
