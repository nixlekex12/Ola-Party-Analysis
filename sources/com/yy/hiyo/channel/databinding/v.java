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
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYToolBar d;

    private v(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull CommonStatusLayout r3, @NonNull YYToolBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.categoryRv;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.categoryRv);
        if (r1 == null) goto L11;
        r0 = R.id.categoryStatusLayout;
        CommonStatusLayout r2 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.categoryStatusLayout);
        if (r2 == null) goto L11;
        r0 = R.id.categoryToolbar;
        YYToolBar r3 = (YYToolBar) androidx.viewbinding.b.a(r4, R.id.categoryToolbar);
        if (r3 == null) goto L11;
        return new v((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_window_setting_category, r3, false);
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
