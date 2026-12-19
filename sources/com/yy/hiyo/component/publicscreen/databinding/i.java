package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYThemeConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final Space c;

    @NonNull
    public final YYThemeTextView d;

    private i(@NonNull YYThemeConstraintLayout r1, @NonNull CircleImageView r2, @NonNull Space r3, @NonNull YYThemeTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i a(@NonNull View r4) {
        int r0 = R.id.iv_c_head;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.iv_c_head);
        if (r1 == null) goto L11;
        r0 = R.id.sp;
        Space r2 = (Space) androidx.viewbinding.b.a(r4, R.id.sp);
        if (r2 == null) goto L11;
        r0 = R.id.tv_c_text;
        YYThemeTextView r3 = (YYThemeTextView) androidx.viewbinding.b.a(r4, R.id.tv_c_text);
        if (r3 == null) goto L11;
        return new i((YYThemeConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_follow_thanks_msg, r3, false);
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
