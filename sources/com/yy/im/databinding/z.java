package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.im.ui.widget.ComplexGameInviteCardLayout;
import com.yy.im.ui.widget.ImTimeTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final ComplexGameInviteCardLayout c;

    @NonNull
    public final ImTimeTextView d;

    private z(@NonNull YYConstraintLayout r1, @NonNull HeadFrameImageView r2, @NonNull ComplexGameInviteCardLayout r3, @NonNull ImTimeTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static z a(@NonNull View r4) {
        int r0 = R.id.iv_user_avatar;
        HeadFrameImageView r1 = (HeadFrameImageView) androidx.viewbinding.b.a(r4, R.id.iv_user_avatar);
        if (r1 == null) goto L11;
        r0 = R.id.mGameCard;
        ComplexGameInviteCardLayout r2 = (ComplexGameInviteCardLayout) androidx.viewbinding.b.a(r4, R.id.mGameCard);
        if (r2 == null) goto L11;
        r0 = R.id.tv_time;
        ImTimeTextView r3 = (ImTimeTextView) androidx.viewbinding.b.a(r4, R.id.tv_time);
        if (r3 == null) goto L11;
        return new z((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_im_item_game_card_left, r3, false);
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
