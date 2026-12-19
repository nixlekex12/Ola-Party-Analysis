package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class j2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final CommonStatusLayout g;

    @NonNull
    public final YYView h;

    private j2(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull YYEditText r4, @NonNull YYRecyclerView r5, @NonNull CommonStatusLayout r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static j2 a(@NonNull View r10) {
        int r0 = R.id.backView;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.backView);
        if (r4 == null) goto L17;
        r0 = R.id.clearView;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.clearView);
        if (r5 == null) goto L17;
        r0 = R.id.inputView;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r10, R.id.inputView);
        if (r6 == null) goto L17;
        r0 = R.id.roomListView;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.roomListView);
        if (r7 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r8 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r8 == null) goto L17;
        r0 = R.id.topBgView;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.topBgView);
        if (r9 == null) goto L17;
        return new j2((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j2 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static j2 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_search_page, r3, false);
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
