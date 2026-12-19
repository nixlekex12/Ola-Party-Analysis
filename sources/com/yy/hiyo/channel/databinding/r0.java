package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class r0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private r0(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r0 a(@NonNull View r4) {
        int r0 = R.id.ownerAvatarView;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ownerAvatarView);
        if (r1 == null) goto L11;
        r0 = R.id.roomNameView;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.roomNameView);
        if (r2 == null) goto L11;
        r0 = R.id.vidView;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.vidView);
        if (r3 == null) goto L11;
        return new r0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_search, r3, false);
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
