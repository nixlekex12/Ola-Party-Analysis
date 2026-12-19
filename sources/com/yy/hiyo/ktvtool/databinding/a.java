package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final NiceImageView c;

    @NonNull
    public final KTVLyricView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private a(@NonNull View r1, @NonNull YYView r2, @NonNull NiceImageView r3, @NonNull KTVLyricView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r9) {
        int r0 = R.id.bg_avatar;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.bg_avatar);
        if (r4 == null) goto L15;
        r0 = R.id.iv_avatar;
        NiceImageView r5 = (NiceImageView) androidx.viewbinding.b.a(r9, R.id.iv_avatar);
        if (r5 == null) goto L15;
        r0 = R.id.ktv_lyric;
        KTVLyricView r6 = (KTVLyricView) androidx.viewbinding.b.a(r9, R.id.ktv_lyric);
        if (r6 == null) goto L15;
        r0 = R.id.tv_song_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_song_name);
        if (r7 == null) goto L15;
        r0 = R.id.tv_title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_title);
        if (r8 == null) goto L15;
        return new a(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_3d_collapse_panel_view, r2);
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
