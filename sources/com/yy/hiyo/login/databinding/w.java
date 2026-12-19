package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYImageButton c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final c h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final SimpleTitleBar k;

    @NonNull
    public final RecycleImageView l;

    private w(@NonNull ConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYImageButton r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull c r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull SimpleTitleBar r10, @NonNull RecycleImageView r11) {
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
        this.l = r11;
    }

    @NonNull
    public static w a(@NonNull View r14) {
        int r0 = R.id.avatar;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r14, R.id.avatar);
        if (r4 == null) goto L25;
        r0 = R.id.check_privacy_btn;
        YYImageButton r5 = (YYImageButton) androidx.viewbinding.b.a(r14, R.id.check_privacy_btn);
        if (r5 == null) goto L25;
        r0 = R.id.login_btn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.login_btn);
        if (r6 == null) goto L25;
        r0 = R.id.more_accounts_btn;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.more_accounts_btn);
        if (r7 == null) goto L25;
        r0 = R.id.name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.name);
        if (r8 == null) goto L25;
        r0 = R.id.phoneBottomLayout;
        View r1 = androidx.viewbinding.b.a(r14, R.id.phoneBottomLayout);
        if (r1 == null) goto L25;
        c r9 = c.a(r1);
        r0 = R.id.privacy;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.privacy);
        if (r10 == null) goto L25;
        r0 = R.id.title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.title);
        if (r11 == null) goto L25;
        r0 = R.id.titleBar;
        SimpleTitleBar r12 = (SimpleTitleBar) androidx.viewbinding.b.a(r14, R.id.titleBar);
        if (r12 == null) goto L25;
        r0 = R.id.typeIcon;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.typeIcon);
        if (r13 == null) goto L25;
        return new w((ConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_login_one_tap, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
