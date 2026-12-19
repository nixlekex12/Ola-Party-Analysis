package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYButton c;

    private l(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYButton r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static l a(@NonNull View r3) {
        int r0 = R.id.bbsTagSearchNoDataTip;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.bbsTagSearchNoDataTip);
        if (r1 == null) goto L9;
        r0 = R.id.bbsTagSearchTagCreateBtn;
        YYButton r2 = (YYButton) androidx.viewbinding.b.a(r3, R.id.bbsTagSearchTagCreateBtn);
        if (r2 == null) goto L9;
        return new l((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_tag_search_no_data, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
