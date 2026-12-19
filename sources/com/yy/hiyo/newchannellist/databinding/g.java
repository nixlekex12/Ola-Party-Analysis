package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RoundedImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private g(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RoundedImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static g a(@NonNull View r9) {
        int r0 = R.id.btnBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.btnBg);
        if (r4 == null) goto L15;
        r0 = R.id.coverView;
        RoundedImageView r5 = (RoundedImageView) androidx.viewbinding.b.a(r9, R.id.coverView);
        if (r5 == null) goto L15;
        r0 = R.id.imgArrow;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.imgArrow);
        if (r6 == null) goto L15;
        r0 = R.id.tvJump;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvJump);
        if (r7 == null) goto L15;
        r0 = R.id.tvRoomName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvRoomName);
        if (r8 == null) goto L15;
        return new g((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_banner, r3, false);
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
