package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYThemeConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private d(@NonNull YYThemeConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.ivHead;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.ivHead);
        if (r4 == null) goto L13;
        r0 = R.id.tvBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvBtn);
        if (r5 == null) goto L13;
        r0 = R.id.tvContent;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvContent);
        if (r6 == null) goto L13;
        r0 = R.id.tvNick;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvNick);
        if (r7 == null) goto L13;
        return new d((YYThemeConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.join_invite_view_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYThemeConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
