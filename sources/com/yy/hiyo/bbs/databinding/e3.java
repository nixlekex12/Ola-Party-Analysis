package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.RadiusCardView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class e3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final RadiusCardView c;

    @NonNull
    public final YYTextView d;

    private e3(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull RadiusCardView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e3 a(@NonNull View r4) {
        int r0 = R.id.imageRv;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.imageRv);
        if (r1 == null) goto L11;
        r0 = R.id.imageSectionCardView;
        RadiusCardView r2 = (RadiusCardView) androidx.viewbinding.b.a(r4, R.id.imageSectionCardView);
        if (r2 == null) goto L11;
        r0 = R.id.postImageShadow;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.postImageShadow);
        if (r3 == null) goto L11;
        return new e3(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_image_v2, r2);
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
