package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final SimpleTitleBar g;

    private d2(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static d2 a(@NonNull View r9) {
        int r0 = R.id.cameraIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.cameraIv);
        if (r4 == null) goto L15;
        r0 = R.id.channelCoverIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.channelCoverIv);
        if (r5 == null) goto L15;
        r0 = R.id.channelNameCl;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.channelNameCl);
        if (r6 == null) goto L15;
        r0 = R.id.channelNameTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.channelNameTv);
        if (r7 == null) goto L15;
        r0 = R.id.titleBar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.titleBar);
        if (r8 == null) goto L15;
        return new d2((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_profile_edit_page, r3, false);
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
