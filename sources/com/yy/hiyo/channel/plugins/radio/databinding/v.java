package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final View f;

    @NonNull
    public final View g;

    private v(@NonNull YYRelativeLayout r1, @NonNull View r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull View r5, @NonNull View r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static v a(@NonNull View r8) {
        int r0 = R.id.vrcgo_close;
        View r3 = androidx.viewbinding.b.a(r8, R.id.vrcgo_close);
        if (r3 == null) goto L15;
        r0 = R.id.vrcgo_name;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.vrcgo_name);
        if (r4 == null) goto L15;
        r0 = R.id.vrcgo_setting;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.vrcgo_setting);
        if (r5 == null) goto L15;
        r0 = R.id.vrcgo_share;
        View r6 = androidx.viewbinding.b.a(r8, R.id.vrcgo_share);
        if (r6 == null) goto L15;
        r0 = R.id.vrcgo_volume;
        View r7 = androidx.viewbinding.b.a(r8, R.id.vrcgo_volume);
        if (r7 == null) goto L15;
        return new v((YYRelativeLayout) r8, r3, r4, r5, r6, r7);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_radio_cloud_game_operation, r3, false);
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
