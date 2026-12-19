package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCRelativeLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RCRelativeLayout c;

    @NonNull
    public final GameDownloadingView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final HeadFrameImageView j;

    @NonNull
    public final YYView k;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull RCRelativeLayout r3, @NonNull GameDownloadingView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull HeadFrameImageView r9, @NonNull YYView r10) {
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
    }

    @NonNull
    public static e a(@NonNull View r11) {
        YYConstraintLayout r2 = (YYConstraintLayout) r11;
        int r0 = R.id.download_view_container;
        RCRelativeLayout r3 = (RCRelativeLayout) androidx.viewbinding.b.a(r11, R.id.download_view_container);
        if (r3 == null) goto L21;
        r0 = R.id.game_download_view;
        GameDownloadingView r4 = (GameDownloadingView) androidx.viewbinding.b.a(r11, R.id.game_download_view);
        if (r4 == null) goto L21;
        r0 = R.id.invite_icon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.invite_icon);
        if (r5 == null) goto L21;
        r0 = R.id.invite_join;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.invite_join);
        if (r6 == null) goto L21;
        r0 = R.id.invite_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.invite_text);
        if (r7 == null) goto L21;
        r0 = R.id.itemBg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r11, R.id.itemBg);
        if (r8 == null) goto L21;
        r0 = R.id.iv_user_avatar;
        HeadFrameImageView r9 = (HeadFrameImageView) androidx.viewbinding.b.a(r11, R.id.iv_user_avatar);
        if (r9 == null) goto L21;
        r0 = R.id.right_line;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r11, R.id.right_line);
        if (r10 == null) goto L21;
        return new e(r2, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_item_game_invite_receive, r3, false);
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
