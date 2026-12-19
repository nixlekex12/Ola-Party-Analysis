package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYView g;

    private j(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYEditText r4, @NonNull CommonStatusLayout r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j a(@NonNull View r9) {
        int r0 = R.id.back;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.back);
        if (r4 == null) goto L15;
        r0 = R.id.bbsTagSearchContent;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.bbsTagSearchContent);
        if (r5 == null) goto L15;
        r0 = R.id.bbsTagSearchInput;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r9, R.id.bbsTagSearchInput);
        if (r6 == null) goto L15;
        r0 = R.id.bbsTagSearchStatusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.bbsTagSearchStatusLayout);
        if (r7 == null) goto L15;
        r0 = R.id.tv_divider;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.tv_divider);
        if (r8 == null) goto L15;
        return new j((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_tag_search, r3, false);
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
