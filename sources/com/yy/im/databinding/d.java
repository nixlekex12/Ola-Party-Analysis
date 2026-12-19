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
import com.yy.im.ui.widget.ImTimeTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final HeadFrameImageView b;

    @NonNull
    public final f c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final ImTimeTextView f;

    private d(@NonNull YYConstraintLayout r1, @NonNull HeadFrameImageView r2, @NonNull f r3, @NonNull YYTextView r4, @NonNull ImTimeTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.iv_user_avatar;
        HeadFrameImageView r4 = (HeadFrameImageView) androidx.viewbinding.b.a(r8, R.id.iv_user_avatar);
        if (r4 == null) goto L13;
        r0 = R.id.layoutCard;
        View r1 = androidx.viewbinding.b.a(r8, R.id.layoutCard);
        if (r1 == null) goto L13;
        f r5 = f.a(r1);
        r0 = R.id.tvTag;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTag);
        if (r6 == null) goto L13;
        r0 = R.id.tv_time;
        ImTimeTextView r7 = (ImTimeTextView) androidx.viewbinding.b.a(r8, R.id.tv_time);
        if (r7 == null) goto L13;
        return new d((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_item_game_invite_new_receive, r3, false);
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
