package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.RadiusCardView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class i3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final RadiusCardView f;

    private i3(@NonNull View r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYFrameLayout r4, @NonNull RadiusCardView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static i3 a(@NonNull View r8) {
        int r0 = R.id.timeTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.timeTv);
        if (r4 == null) goto L13;
        r0 = R.id.videoCacheIV;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.videoCacheIV);
        if (r5 == null) goto L13;
        r0 = R.id.videoIv;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.videoIv);
        if (r6 == null) goto L13;
        r0 = R.id.videoPlaceholder;
        RadiusCardView r7 = (RadiusCardView) androidx.viewbinding.b.a(r8, R.id.videoPlaceholder);
        if (r7 == null) goto L13;
        return new i3(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_video, r2);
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
