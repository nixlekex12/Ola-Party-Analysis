package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private g(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static g a(@NonNull View r8) {
        int r0 = R.id.pk_explain_content_img_ly;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.pk_explain_content_img_ly);
        if (r4 == null) goto L13;
        r0 = R.id.pk_explain_content_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.pk_explain_content_tv);
        if (r5 == null) goto L13;
        r0 = R.id.pk_explain_title_index_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.pk_explain_title_index_tv);
        if (r6 == null) goto L13;
        r0 = R.id.pk_explain_title_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.pk_explain_title_tv);
        if (r7 == null) goto L13;
        return new g((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_explain_item, r3, false);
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
