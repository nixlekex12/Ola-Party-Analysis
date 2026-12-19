package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes6.dex */
public final class r2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final YYToolBar h;

    @NonNull
    public final YYTextView i;

    private r2(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull CommonStatusLayout r4, @NonNull YYRecyclerView r5, @NonNull YYFrameLayout r6, @NonNull YYToolBar r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static r2 a(@NonNull View r11) {
        int r0 = R.id.btnPost;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btnPost);
        if (r4 == null) goto L19;
        r0 = R.id.searchBtn;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.searchBtn);
        if (r5 == null) goto L19;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r11, R.id.statusLayout);
        if (r6 == null) goto L19;
        r0 = R.id.tabLayout;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.tabLayout);
        if (r7 == null) goto L19;
        r0 = R.id.tabPageContainer;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.tabPageContainer);
        if (r8 == null) goto L19;
        r0 = R.id.titleBar;
        YYToolBar r9 = (YYToolBar) androidx.viewbinding.b.a(r11, R.id.titleBar);
        if (r9 == null) goto L19;
        r0 = R.id.tvSelectTag;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvSelectTag);
        if (r10 == null) goto L19;
        return new r2((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.topic_square_add_guide_page, r3, false);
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
