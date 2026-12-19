package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private j(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYEditText r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j a(@NonNull View r9) {
        int r0 = R.id.ivClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivClose);
        if (r4 == null) goto L15;
        r0 = R.id.tvComplete;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvComplete);
        if (r5 == null) goto L15;
        r0 = R.id.tvEdit;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r9, R.id.tvEdit);
        if (r6 == null) goto L15;
        r0 = R.id.tvLimit;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvLimit);
        if (r7 == null) goto L15;
        r0 = R.id.tvTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTitle);
        if (r8 == null) goto L15;
        return new j((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party3d_edit_name_dialog, r3, false);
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
