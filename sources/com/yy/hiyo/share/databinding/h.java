package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    private h(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.civAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.civAvatar);
        if (r4 == null) goto L13;
        r0 = R.id.tvName;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvName);
        if (r5 == null) goto L13;
        r0 = R.id.tvPkNum;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvPkNum);
        if (r6 == null) goto L13;
        r0 = R.id.viewBg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.viewBg);
        if (r7 == null) goto L13;
        return new h(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_share_card_host, r2);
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
