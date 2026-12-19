package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class c3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final RecycleImageView c;

    private c3(@NonNull YYConstraintLayout r1, @NonNull HeadFrameImageView r2, @NonNull RecycleImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c3 a(@NonNull View r3) {
        int r0 = R.id.img_avtor;
        HeadFrameImageView r1 = (HeadFrameImageView) androidx.viewbinding.b.a(r3, R.id.img_avtor);
        if (r1 == null) goto L9;
        r0 = R.id.imgTopRight;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.imgTopRight);
        if (r2 == null) goto L9;
        return new c3((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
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
