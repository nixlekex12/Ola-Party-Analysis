package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private d(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d a(@NonNull View r10) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.ivAvatar);
        if (r4 == null) goto L17;
        r0 = R.id.ivAvatarFrame;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivAvatarFrame);
        if (r5 == null) goto L17;
        r0 = R.id.ivGroupCount;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivGroupCount);
        if (r6 == null) goto L17;
        r0 = R.id.tvApplyBtn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvApplyBtn);
        if (r7 == null) goto L17;
        r0 = R.id.tvGroupCount;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvGroupCount);
        if (r8 == null) goto L17;
        r0 = R.id.tvGroupName;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvGroupName);
        if (r9 == null) goto L17;
        return new d((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_group_item_recommen, r3, false);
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
