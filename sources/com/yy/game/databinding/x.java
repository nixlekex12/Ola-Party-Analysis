package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final NiceImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private x(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYLinearLayout r3, @NonNull NiceImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static x a(@NonNull View r9) {
        int r0 = R.id.btn_join;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.btn_join);
        if (r4 == null) goto L15;
        r0 = R.id.desc_layout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.desc_layout);
        if (r5 == null) goto L15;
        r0 = R.id.iv_group;
        NiceImageView r6 = (NiceImageView) androidx.viewbinding.b.a(r9, R.id.iv_group);
        if (r6 == null) goto L15;
        r0 = R.id.tv_desc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_desc);
        if (r7 == null) goto L15;
        r0 = R.id.tv_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_name);
        if (r8 == null) goto L15;
        return new x((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_rec_group, r3, false);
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
