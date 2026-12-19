package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private c3(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static c3 a(@NonNull View r4) {
        int r0 = R.id.newTagContainer;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r4, R.id.newTagContainer);
        if (r1 == null) goto L11;
        r0 = R.id.newTagDescTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.newTagDescTv);
        if (r2 == null) goto L11;
        r0 = R.id.newTagNameTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.newTagNameTv);
        if (r3 == null) goto L11;
        return new c3(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_detail_tag_new_style, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
