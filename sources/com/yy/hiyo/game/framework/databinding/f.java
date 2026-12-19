package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final InheritedSeekBar d;

    @NonNull
    public final InheritedSeekBar f;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull InheritedSeekBar r4, @NonNull InheritedSeekBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static f a(@NonNull View r8) {
        int r0 = R.id.beauty_eye_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.beauty_eye_iv);
        if (r4 == null) goto L13;
        r0 = R.id.beauty_settings_iv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.beauty_settings_iv);
        if (r5 == null) goto L13;
        r0 = R.id.beautySettingsSeekBar;
        InheritedSeekBar r6 = (InheritedSeekBar) androidx.viewbinding.b.a(r8, R.id.beautySettingsSeekBar);
        if (r6 == null) goto L13;
        r0 = R.id.beautyThinFaceSeekBar;
        InheritedSeekBar r7 = (InheritedSeekBar) androidx.viewbinding.b.a(r8, R.id.beautyThinFaceSeekBar);
        if (r7 == null) goto L13;
        return new f((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ar_effect_beauty_pannel, r3, false);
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
