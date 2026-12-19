package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    private q1(@NonNull View r1, @NonNull YYImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static q1 a(@NonNull View r2) {
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r2, R.id.backIv);
        if (r1 == null) goto L7;
        return new q1(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.backIv)));
    }

    @NonNull
    public static q1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_back_btn_party3d, r2);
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
