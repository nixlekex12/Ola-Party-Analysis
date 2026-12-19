package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.hiyo.camera.album.views.MyEditText;
import com.yy.hiyo.camera.album.views.MySwitchCompat;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final MyTextView c;

    @NonNull
    public final MySwitchCompat d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final MySwitchCompat g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final MyTextView i;

    @NonNull
    public final MyEditText j;

    @NonNull
    public final MySwitchCompat k;

    @NonNull
    public final YYRelativeLayout l;

    @NonNull
    public final MySwitchCompat m;

    @NonNull
    public final YYRelativeLayout n;

    @NonNull
    public final MySwitchCompat o;

    @NonNull
    public final YYRelativeLayout p;

    private n(@NonNull YYScrollView r1, @NonNull YYRelativeLayout r2, @NonNull MyTextView r3, @NonNull MySwitchCompat r4, @NonNull YYRelativeLayout r5, @NonNull MySwitchCompat r6, @NonNull YYRelativeLayout r7, @NonNull MyTextView r8, @NonNull MyEditText r9, @NonNull MySwitchCompat r10, @NonNull YYRelativeLayout r11, @NonNull MySwitchCompat r12, @NonNull YYRelativeLayout r13, @NonNull MySwitchCompat r14, @NonNull YYRelativeLayout r15) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static n a(@NonNull View r19) {
        int r1 = R.id.animation_holder;
        YYRelativeLayout r5 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.animation_holder);
        if (r5 == null) goto L33;
        r1 = R.id.animation_value;
        MyTextView r6 = (MyTextView) androidx.viewbinding.b.a(r19, R.id.animation_value);
        if (r6 == null) goto L33;
        r1 = R.id.include_gifs;
        MySwitchCompat r7 = (MySwitchCompat) androidx.viewbinding.b.a(r19, R.id.include_gifs);
        if (r7 == null) goto L33;
        r1 = R.id.include_gifs_holder;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.include_gifs_holder);
        if (r8 == null) goto L33;
        r1 = R.id.include_videos;
        MySwitchCompat r9 = (MySwitchCompat) androidx.viewbinding.b.a(r19, R.id.include_videos);
        if (r9 == null) goto L33;
        r1 = R.id.include_videos_holder;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.include_videos_holder);
        if (r10 == null) goto L33;
        r1 = R.id.interval_label;
        MyTextView r11 = (MyTextView) androidx.viewbinding.b.a(r19, R.id.interval_label);
        if (r11 == null) goto L33;
        r1 = R.id.interval_value;
        MyEditText r12 = (MyEditText) androidx.viewbinding.b.a(r19, R.id.interval_value);
        if (r12 == null) goto L33;
        r1 = R.id.loop_slideshow;
        MySwitchCompat r13 = (MySwitchCompat) androidx.viewbinding.b.a(r19, R.id.loop_slideshow);
        if (r13 == null) goto L33;
        r1 = R.id.loop_slideshow_holder;
        YYRelativeLayout r14 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.loop_slideshow_holder);
        if (r14 == null) goto L33;
        r1 = R.id.move_backwards;
        MySwitchCompat r15 = (MySwitchCompat) androidx.viewbinding.b.a(r19, R.id.move_backwards);
        if (r15 == null) goto L33;
        r1 = R.id.move_backwards_holder;
        YYRelativeLayout r16 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.move_backwards_holder);
        if (r16 == null) goto L33;
        r1 = R.id.random_order;
        MySwitchCompat r17 = (MySwitchCompat) androidx.viewbinding.b.a(r19, R.id.random_order);
        if (r17 == null) goto L33;
        r1 = R.id.random_order_holder;
        YYRelativeLayout r18 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.random_order_holder);
        if (r18 == null) goto L33;
        return new n((YYScrollView) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_slideshow, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
