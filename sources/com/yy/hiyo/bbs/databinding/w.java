package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundedImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private w(@NonNull YYConstraintLayout r1, @NonNull RoundedImageView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static w a(@NonNull View r8) {
        int r0 = R.id.mBbsCover;
        RoundedImageView r4 = (RoundedImageView) androidx.viewbinding.b.a(r8, R.id.mBbsCover);
        if (r4 == null) goto L13;
        r0 = R.id.mHeader;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.mHeader);
        if (r5 == null) goto L13;
        r0 = R.id.mLocation;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.mLocation);
        if (r6 == null) goto L13;
        r0 = R.id.mNick;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.mNick);
        if (r7 == null) goto L13;
        return new w((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_bbs_location_c, r3, false);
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
