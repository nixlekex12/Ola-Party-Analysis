package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    private j(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static j a(@NonNull View r3) {
        int r0 = R.id.mIvIcon;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r3, R.id.mIvIcon);
        if (r1 == null) goto L9;
        r0 = R.id.mIvWinCrown;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.mIvWinCrown);
        if (r2 == null) goto L9;
        return new j(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.game_result_user_info_with_state_layout, r2);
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
