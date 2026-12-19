package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class f3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    private f3(@NonNull View r1, @NonNull RoundImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static f3 a(@NonNull View r2) {
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r2, R.id.rivCover);
        if (r1 == null) goto L7;
        return new f3(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.rivCover)));
    }

    @NonNull
    public static f3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_image_video, r2);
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
