package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class b4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private b4(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b4 a(@NonNull View r4) {
        int r0 = R.id.iv_img;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.iv_img);
        if (r1 == null) goto L11;
        r0 = R.id.tv_sub_title;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_sub_title);
        if (r2 == null) goto L11;
        r0 = R.id.tv_title;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_title);
        if (r3 == null) goto L11;
        return new b4(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_profile_drive_info, r2);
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
