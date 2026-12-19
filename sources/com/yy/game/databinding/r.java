package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.game.gamemodule.cloudgame.widget.DragView;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final DragView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    private r(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull DragView r3, @NonNull YYFrameLayout r4, @NonNull YYConstraintLayout r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYImageView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static r a(@NonNull View r12) {
        int r0 = R.id.clCollapseBar;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.clCollapseBar);
        if (r4 == null) goto L21;
        r0 = R.id.clDragContainer;
        DragView r5 = (DragView) androidx.viewbinding.b.a(r12, R.id.clDragContainer);
        if (r5 == null) goto L21;
        r0 = R.id.clFloat;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r12, R.id.clFloat);
        if (r6 == null) goto L21;
        r0 = R.id.clSpreadBar;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.clSpreadBar);
        if (r7 == null) goto L21;
        r0 = R.id.ivArrowLeft;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivArrowLeft);
        if (r8 == null) goto L21;
        r0 = R.id.ivCollapse;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivCollapse);
        if (r9 == null) goto L21;
        r0 = R.id.ivExitGame;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivExitGame);
        if (r10 == null) goto L21;
        r0 = R.id.ivResolution;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivResolution);
        if (r11 == null) goto L21;
        return new r(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_cloud_game_function_container, r2);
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
