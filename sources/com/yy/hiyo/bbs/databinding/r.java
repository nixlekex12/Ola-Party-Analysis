package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final ImageListViewPager b;

    @NonNull
    public final YYTextView c;

    private r(@NonNull YYRelativeLayout r1, @NonNull ImageListViewPager r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static r a(@NonNull View r3) {
        int r0 = R.id.imageListViewPager;
        ImageListViewPager r1 = (ImageListViewPager) androidx.viewbinding.b.a(r3, R.id.imageListViewPager);
        if (r1 == null) goto L9;
        r0 = R.id.tv_num;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_num);
        if (r2 == null) goto L9;
        return new r((YYRelativeLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.image_list_viewpager, r3, false);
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
