package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class u5 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYTextView d;

    private u5(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull YYRelativeLayout r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static u5 a(@NonNull View r4) {
        int r0 = R.id.vsrpu_image;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.vsrpu_image);
        if (r1 == null) goto L11;
        r0 = R.id.vsrpu_image_layout;
        YYRelativeLayout r2 = (YYRelativeLayout) androidx.viewbinding.b.a(r4, R.id.vsrpu_image_layout);
        if (r2 == null) goto L11;
        r0 = R.id.vsrpu_text;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.vsrpu_text);
        if (r3 == null) goto L11;
        return new u5((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile_unlock, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
