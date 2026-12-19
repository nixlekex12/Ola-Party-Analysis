package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class w2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    private w2(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static w2 a(@NonNull View r3) {
        int r0 = R.id.llPostBtn;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r3, R.id.llPostBtn);
        if (r1 == null) goto L9;
        r0 = R.id.tvPostBtn;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvPostBtn);
        if (r2 == null) goto L9;
        return new w2(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_bbs_tag_no_data, r2);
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
