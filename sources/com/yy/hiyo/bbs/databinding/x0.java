package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private x0(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static x0 a(@NonNull View r6) {
        YYRelativeLayout r2 = (YYRelativeLayout) r6;
        int r0 = R.id.musicBarrageHeader;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r6, R.id.musicBarrageHeader);
        if (r3 == null) goto L11;
        r0 = R.id.musicBarrageNumber;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.musicBarrageNumber);
        if (r4 == null) goto L11;
        r0 = R.id.musicBarrageTips;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.musicBarrageTips);
        if (r5 == null) goto L11;
        return new x0(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ktv_music_barrage, r3, false);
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
