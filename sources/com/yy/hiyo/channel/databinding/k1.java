package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class k1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final NinePatchImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final UserTagsLayout h;

    private k1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull NinePatchImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull UserTagsLayout r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static k1 a(@NonNull View r10) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.avatar);
        if (r4 == null) goto L17;
        r0 = R.id.barrageBgImg;
        NinePatchImageView r5 = (NinePatchImageView) androidx.viewbinding.b.a(r10, R.id.barrageBgImg);
        if (r5 == null) goto L17;
        r0 = R.id.dot;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.dot);
        if (r6 == null) goto L17;
        r0 = R.id.tvContent;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvContent);
        if (r7 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r8 == null) goto L17;
        r0 = R.id.userTagLayout;
        UserTagsLayout r9 = (UserTagsLayout) androidx.viewbinding.b.a(r10, R.id.userTagLayout);
        if (r9 == null) goto L17;
        return new k1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_barrage_view_old_style, r3, false);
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
