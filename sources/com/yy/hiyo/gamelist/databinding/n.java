package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final FocusTouchRecyclerView d;

    @NonNull
    public final CustomViewFlipper f;

    @NonNull
    public final YYRelativeLayout g;

    private n(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull RoundImageView r3, @NonNull FocusTouchRecyclerView r4, @NonNull CustomViewFlipper r5, @NonNull YYRelativeLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static n a(@NonNull View r9) {
        int r0 = R.id.mIvCover;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.mIvCover);
        if (r4 == null) goto L15;
        r0 = R.id.mIvListBg;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.mIvListBg);
        if (r5 == null) goto L15;
        r0 = R.id.mRv;
        FocusTouchRecyclerView r6 = (FocusTouchRecyclerView) androidx.viewbinding.b.a(r9, R.id.mRv);
        if (r6 == null) goto L15;
        r0 = R.id.mTitleFlipper;
        CustomViewFlipper r7 = (CustomViewFlipper) androidx.viewbinding.b.a(r9, R.id.mTitleFlipper);
        if (r7 == null) goto L15;
        r0 = R.id.title_layout;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r9, R.id.title_layout);
        if (r8 == null) goto L15;
        return new n((YYRelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.home_ruby_game_module_content_layout, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
