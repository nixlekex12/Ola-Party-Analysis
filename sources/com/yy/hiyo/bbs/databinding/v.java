package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RoundedImageView d;

    @NonNull
    public final RoundedImageView f;

    @NonNull
    public final RoundedImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private v(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull CircleImageView r3, @NonNull RoundedImageView r4, @NonNull RoundedImageView r5, @NonNull RoundedImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static v a(@NonNull View r11) {
        int r0 = R.id.mAlbumLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.mAlbumLayout);
        if (r4 == null) goto L19;
        r0 = R.id.mHeader;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.mHeader);
        if (r5 == null) goto L19;
        r0 = R.id.mImageFirst;
        RoundedImageView r6 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.mImageFirst);
        if (r6 == null) goto L19;
        r0 = R.id.mImageSecond;
        RoundedImageView r7 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.mImageSecond);
        if (r7 == null) goto L19;
        r0 = R.id.mImageThird;
        RoundedImageView r8 = (RoundedImageView) androidx.viewbinding.b.a(r11, R.id.mImageThird);
        if (r8 == null) goto L19;
        r0 = R.id.mLocation;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mLocation);
        if (r9 == null) goto L19;
        r0 = R.id.mNick;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mNick);
        if (r10 == null) goto L19;
        return new v((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_bbs_location_b, r3, false);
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
