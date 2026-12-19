package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.record.common.mtv.lyric.widget.ClipLyricView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final ClipLyricView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYRelativeLayout g;

    private e(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull ClipLyricView r4, @NonNull YYTextView r5, @NonNull YYRelativeLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e a(@NonNull View r9) {
        int r0 = R.id.clipLyricClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.clipLyricClose);
        if (r4 == null) goto L15;
        r0 = R.id.clipLyricConfirm;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.clipLyricConfirm);
        if (r5 == null) goto L15;
        r0 = R.id.clipLyricView;
        ClipLyricView r6 = (ClipLyricView) androidx.viewbinding.b.a(r9, R.id.clipLyricView);
        if (r6 == null) goto L15;
        r0 = R.id.songName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.songName);
        if (r7 == null) goto L15;
        r0 = R.id.title_layout;
        YYRelativeLayout r8 = (YYRelativeLayout) androidx.viewbinding.b.a(r9, R.id.title_layout);
        if (r8 == null) goto L15;
        return new e((YYRelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_clip_lyric_panel, r3, false);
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
