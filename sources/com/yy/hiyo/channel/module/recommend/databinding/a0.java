package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.module.recommend.v2.widget.BigCardView;
import com.yy.hiyo.channel.module.recommend.v2.widget.SmallCardView;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final BigCardView b;

    @NonNull
    public final SmallCardView c;

    @NonNull
    public final SmallCardView d;

    private a0(@NonNull YYConstraintLayout r1, @NonNull BigCardView r2, @NonNull SmallCardView r3, @NonNull SmallCardView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a0 a(@NonNull View r4) {
        int r0 = R.id.bigCardView;
        BigCardView r1 = (BigCardView) androidx.viewbinding.b.a(r4, R.id.bigCardView);
        if (r1 == null) goto L11;
        r0 = R.id.smallCardView1;
        SmallCardView r2 = (SmallCardView) androidx.viewbinding.b.a(r4, R.id.smallCardView1);
        if (r2 == null) goto L11;
        r0 = R.id.smallCardView2;
        SmallCardView r3 = (SmallCardView) androidx.viewbinding.b.a(r4, R.id.smallCardView2);
        if (r3 == null) goto L11;
        return new a0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_official_recommend, r3, false);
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
