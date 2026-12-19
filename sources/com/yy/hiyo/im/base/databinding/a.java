package com.yy.hiyo.im.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    private a(@NonNull View r1, @NonNull YYTextView r2, @NonNull RoundImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r8) {
        int r0 = R.id.postContentTv;
        YYTextView r4 = (YYTextView) b.a(r8, R.id.postContentTv);
        if (r4 == null) goto L13;
        r0 = R.id.postImageIv;
        RoundImageView r5 = (RoundImageView) b.a(r8, R.id.postImageIv);
        if (r5 == null) goto L13;
        r0 = R.id.postImagePlayIv;
        YYImageView r6 = (YYImageView) b.a(r8, R.id.postImagePlayIv);
        if (r6 == null) goto L13;
        r0 = R.id.postTimeTv;
        YYTextView r7 = (YYTextView) b.a(r8, R.id.postTimeTv);
        if (r7 == null) goto L13;
        return new a(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_mini_postview, r2);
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
