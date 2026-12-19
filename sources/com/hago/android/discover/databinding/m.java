package com.hago.android.discover.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final ImageListView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    private m(@NonNull ConstraintLayout r1, @NonNull ImageListView r2, @NonNull RoundImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static m a(@NonNull View r8) {
        int r0 = R.id.avatarListView;
        ImageListView r4 = (ImageListView) androidx.viewbinding.b.a(r8, R.id.avatarListView);
        if (r4 == null) goto L13;
        r0 = R.id.backgroundIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.backgroundIv);
        if (r5 == null) goto L13;
        r0 = R.id.iconIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.iconIv);
        if (r6 == null) goto L13;
        r0 = R.id.titleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.titleTv);
        if (r7 == null) goto L13;
        return new m((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
