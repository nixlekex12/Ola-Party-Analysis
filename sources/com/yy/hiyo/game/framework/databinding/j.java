package com.yy.hiyo.game.framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final CommonStatusLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private j(@NonNull CommonStatusLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j a(@NonNull View r9) {
        int r0 = R.id.iv_close;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_close);
        if (r4 == null) goto L15;
        r0 = R.id.iv_game_image;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_game_image);
        if (r5 == null) goto L15;
        r0 = R.id.rv_share_list;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rv_share_list);
        if (r6 == null) goto L15;
        r0 = R.id.tv_button;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_button);
        if (r7 == null) goto L15;
        r0 = R.id.tv_title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_title);
        if (r8 == null) goto L15;
        return new j((CommonStatusLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_game_image_share, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CommonStatusLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
