package com.yy.hiyo.cactivity.base.view;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final void a(@NotNull YYPlaceHolderView r3, boolean r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r4 == false) goto L14;
        View r6 = r3.getContentView();
        if ((r6 instanceof RecycleImageView) == false) goto L7;
        RecycleImageView r7 = (RecycleImageView) r6;
    L8:
        if (r7 != null) goto L10;
        r7 = new RecycleImageView(r3.getContext());
    L10:
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        if (r0 != null) goto L13;
        r0 = new ViewGroup.LayoutParams(r3.getWidth(), r3.getHeight());
    L13:
        r0.width = r3.getWidth();
        r0.height = r3.getHeight();
        r7.setLayoutParams(r0);
        r7.setRotationY(r3.getResources().getInteger(R.integer.locale_rotate_icon));
        k.r(r7, r5);
        r3.c(r7);
        k.Y(r3);
        return;
    L7:
        r7 = null;
        goto L8
    L14:
        k.E(r3);
    }

    public static /* synthetic */ void b(YYPlaceHolderView r0, boolean r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = R.drawable.ca_icon_award;
    L5:
        a(r0, r1, r2);
    }
}
