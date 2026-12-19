package com.yy.hiyo.channel.base.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYTextView i;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull CircleImageView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static e a(@NonNull View r11) {
        int r0 = R.id.avatarContainer;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.avatarContainer);
        if (r4 == null) goto L19;
        r0 = R.id.ivAvatar1;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar1);
        if (r5 == null) goto L19;
        r0 = R.id.ivAvatar2;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar2);
        if (r6 == null) goto L19;
        r0 = R.id.ivAvatar3;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar3);
        if (r7 == null) goto L19;
        r0 = R.id.ivAvatar4;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar4);
        if (r8 == null) goto L19;
        r0 = R.id.ivAvatar5;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.ivAvatar5);
        if (r9 == null) goto L19;
        r0 = R.id.tvJoinCount;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvJoinCount);
        if (r10 == null) goto L19;
        return new e((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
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
