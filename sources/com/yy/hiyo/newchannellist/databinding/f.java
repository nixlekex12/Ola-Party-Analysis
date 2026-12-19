package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.FixCrashViewFlipper;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundedImageView b;

    @NonNull
    public final FixCrashViewFlipper c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView f;

    private f(@NonNull YYConstraintLayout r1, @NonNull RoundedImageView r2, @NonNull FixCrashViewFlipper r3, @NonNull TextView r4, @NonNull TextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static f a(@NonNull View r8) {
        int r0 = R.id.coverView;
        RoundedImageView r4 = (RoundedImageView) androidx.viewbinding.b.a(r8, R.id.coverView);
        if (r4 == null) goto L13;
        r0 = R.id.flipper;
        FixCrashViewFlipper r5 = (FixCrashViewFlipper) androidx.viewbinding.b.a(r8, R.id.flipper);
        if (r5 == null) goto L13;
        r0 = R.id.jumpBtn;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r8, R.id.jumpBtn);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        TextView r7 = (TextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new f((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_activity_list_holder, r3, false);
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
