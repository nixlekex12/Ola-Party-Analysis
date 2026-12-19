package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.camera.camera.NewCropImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final LoadingStatusLayout b;

    @NonNull
    public final NewCropImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private i(@NonNull YYConstraintLayout r1, @NonNull LoadingStatusLayout r2, @NonNull NewCropImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static i a(@NonNull View r8) {
        int r0 = R.id.lv_loading;
        LoadingStatusLayout r4 = (LoadingStatusLayout) androidx.viewbinding.b.a(r8, R.id.lv_loading);
        if (r4 == null) goto L13;
        r0 = R.id.nciv_crop;
        NewCropImageView r5 = (NewCropImageView) androidx.viewbinding.b.a(r8, R.id.nciv_crop);
        if (r5 == null) goto L13;
        r0 = R.id.tv_cancel;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_cancel);
        if (r6 == null) goto L13;
        r0 = R.id.tv_select;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_select);
        if (r7 == null) goto L13;
        return new i((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_game_image_crop, r3, false);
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
