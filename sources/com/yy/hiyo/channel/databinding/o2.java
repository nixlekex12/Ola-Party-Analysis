package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class o2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYToolBar g;

    private o2(@NonNull YYLinearLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYRecyclerView r4, @NonNull CommonStatusLayout r5, @NonNull YYToolBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static o2 a(@NonNull View r9) {
        int r0 = R.id.divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.divider);
        if (r4 == null) goto L15;
        r0 = R.id.white_addIv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.white_addIv);
        if (r5 == null) goto L15;
        r0 = R.id.white_data;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.white_data);
        if (r6 == null) goto L15;
        r0 = R.id.white_statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.white_statusLayout);
        if (r7 == null) goto L15;
        r0 = R.id.white_toolBar;
        YYToolBar r8 = (YYToolBar) androidx.viewbinding.b.a(r9, R.id.white_toolBar);
        if (r8 == null) goto L15;
        return new o2((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_white_list, r3, false);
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
