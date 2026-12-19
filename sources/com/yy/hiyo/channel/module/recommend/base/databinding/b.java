package com.yy.hiyo.channel.module.recommend.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private b(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b a(@NonNull View r4) {
        int r0 = R.id.ivFlag;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.ivFlag);
        if (r1 == null) goto L11;
        r0 = R.id.staticImg;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.staticImg);
        if (r2 == null) goto L11;
        r0 = R.id.tvName;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvName);
        if (r3 == null) goto L11;
        return new b((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_global_nation, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
