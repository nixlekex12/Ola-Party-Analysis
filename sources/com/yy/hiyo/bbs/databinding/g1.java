package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.widget.ScreenWidthImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final ScreenWidthImageView d;

    @NonNull
    public final YYTextView f;

    private g1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull ScreenWidthImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static g1 a(@NonNull View r8) {
        int r0 = R.id.mPhotoPreviewBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.mPhotoPreviewBack);
        if (r4 == null) goto L13;
        r0 = R.id.mPhotoPreviewDelete;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.mPhotoPreviewDelete);
        if (r5 == null) goto L13;
        r0 = R.id.mPhotoPreviewImage;
        ScreenWidthImageView r6 = (ScreenWidthImageView) androidx.viewbinding.b.a(r8, R.id.mPhotoPreviewImage);
        if (r6 == null) goto L13;
        r0 = R.id.mPhotoPreviewTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.mPhotoPreviewTitle);
        if (r7 == null) goto L13;
        return new g1((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_photo_preview, r3, false);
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
