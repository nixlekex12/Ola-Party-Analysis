package com.yy.hiyo.search.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final CommonStatusLayout f;

    private a(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYRelativeLayout r4, @NonNull CommonStatusLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r8) {
        int r0 = R.id.fakeInput;
        YYTextView r4 = (YYTextView) b.a(r8, R.id.fakeInput);
        if (r4 == null) goto L13;
        r0 = R.id.iv_back;
        YYImageView r5 = (YYImageView) b.a(r8, R.id.iv_back);
        if (r5 == null) goto L13;
        r0 = R.id.rl_search;
        YYRelativeLayout r6 = (YYRelativeLayout) b.a(r8, R.id.rl_search);
        if (r6 == null) goto L13;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) b.a(r8, R.id.statusLayout);
        if (r7 == null) goto L13;
        return new a((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_search_aab_loading_window, r3, false);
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
