package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final InheritedSeekBar c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final InheritedSeekBar f;

    private f(@NonNull View r1, @NonNull YYTextView r2, @NonNull InheritedSeekBar r3, @NonNull YYTextView r4, @NonNull InheritedSeekBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static f a(@NonNull View r8) {
        int r0 = R.id.musicVName;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.musicVName);
        if (r4 == null) goto L13;
        r0 = R.id.musicVolume;
        InheritedSeekBar r5 = (InheritedSeekBar) androidx.viewbinding.b.a(r8, R.id.musicVolume);
        if (r5 == null) goto L13;
        r0 = R.id.videoVName;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.videoVName);
        if (r6 == null) goto L13;
        r0 = R.id.videoVolume;
        InheritedSeekBar r7 = (InheritedSeekBar) androidx.viewbinding.b.a(r8, R.id.videoVolume);
        if (r7 == null) goto L13;
        return new f(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_edit_volume_panel, r2);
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
