package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.CircleProgressView;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CircleProgressView c;

    private m(@NonNull View r1, @NonNull YYImageView r2, @NonNull CircleProgressView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static m a(@NonNull View r3) {
        int r0 = R.id.matching_progress_center_iv;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.matching_progress_center_iv);
        if (r1 == null) goto L9;
        r0 = R.id.progress_bar;
        CircleProgressView r2 = (CircleProgressView) androidx.viewbinding.b.a(r3, R.id.progress_bar);
        if (r2 == null) goto L9;
        return new m(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_audio_pk_double_view, r2);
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
