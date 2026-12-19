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
public final class r1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYToolBar f;

    @NonNull
    public final YYView g;

    private r1(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4, @NonNull YYToolBar r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static r1 a(@NonNull View r9) {
        int r0 = R.id.black__addIv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.black__addIv);
        if (r4 == null) goto L15;
        r0 = R.id.black_data;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.black_data);
        if (r5 == null) goto L15;
        r0 = R.id.black_statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.black_statusLayout);
        if (r6 == null) goto L15;
        r0 = R.id.black_toolBar;
        YYToolBar r7 = (YYToolBar) androidx.viewbinding.b.a(r9, R.id.black_toolBar);
        if (r7 == null) goto L15;
        r0 = R.id.divider;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.divider);
        if (r8 == null) goto L15;
        return new r1((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_black_list, r3, false);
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
