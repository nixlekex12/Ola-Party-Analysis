package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYProgressBar c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private b(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYProgressBar r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static b a(@NonNull View r9) {
        int r0 = R.id.iv_avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.iv_avatar);
        if (r4 == null) goto L15;
        r0 = R.id.pb_countdown;
        YYProgressBar r5 = (YYProgressBar) androidx.viewbinding.b.a(r9, R.id.pb_countdown);
        if (r5 == null) goto L15;
        r0 = R.id.song_info_container;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.song_info_container);
        if (r6 == null) goto L15;
        r0 = R.id.tv_singer_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_singer_name);
        if (r7 == null) goto L15;
        r0 = R.id.tv_song_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_song_name);
        if (r8 == null) goto L15;
        return new b(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_3d_end_view, r2);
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
