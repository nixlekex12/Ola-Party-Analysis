package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final ImageView c;

    @NonNull
    public final View d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final FrameLayout g;

    @NonNull
    public final YYRelativeLayout h;

    private w(@NonNull YYRelativeLayout r1, @NonNull ImageView r2, @NonNull ImageView r3, @NonNull View r4, @NonNull YYTextView r5, @NonNull FrameLayout r6, @NonNull YYRelativeLayout r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static w a(@NonNull View r10) {
        int r0 = R.id.vergi_back_image;
        ImageView r4 = (ImageView) androidx.viewbinding.b.a(r10, R.id.vergi_back_image);
        if (r4 == null) goto L15;
        r0 = R.id.vergi_front_image;
        ImageView r5 = (ImageView) androidx.viewbinding.b.a(r10, R.id.vergi_front_image);
        if (r5 == null) goto L15;
        r0 = R.id.vergi_line;
        View r6 = androidx.viewbinding.b.a(r10, R.id.vergi_line);
        if (r6 == null) goto L15;
        r0 = R.id.vergi_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.vergi_text);
        if (r7 == null) goto L15;
        r0 = R.id.vergi_video_container;
        FrameLayout r8 = (FrameLayout) androidx.viewbinding.b.a(r10, R.id.vergi_video_container);
        if (r8 == null) goto L15;
        YYRelativeLayout r9 = (YYRelativeLayout) r10;
        return new w(r9, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_enter_room_guide_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
