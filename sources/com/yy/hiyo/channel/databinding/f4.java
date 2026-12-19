package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class f4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private f4(@NonNull View r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static f4 a(@NonNull View r9) {
        int r0 = R.id.bgTopView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.bgTopView);
        if (r4 == null) goto L15;
        r0 = R.id.game_load_page;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.game_load_page);
        if (r5 == null) goto L15;
        r0 = R.id.game_load_pure_page;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r9, R.id.game_load_pure_page);
        if (r6 == null) goto L15;
        r0 = R.id.retryTipTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.retryTipTv);
        if (r7 == null) goto L15;
        r0 = R.id.retryTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.retryTv);
        if (r8 == null) goto L15;
        return new f4(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_retry_party3d, r2);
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
