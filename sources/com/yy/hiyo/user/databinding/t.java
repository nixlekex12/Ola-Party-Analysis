package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SimpleTitleBar c;

    private t(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull SimpleTitleBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static t a(@NonNull View r3) {
        int r0 = R.id.channel_list;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.channel_list);
        if (r1 == null) goto L9;
        r0 = R.id.stb_title;
        SimpleTitleBar r2 = (SimpleTitleBar) androidx.viewbinding.b.a(r3, R.id.stb_title);
        if (r2 == null) goto L9;
        return new t((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_profile_channel_list, r3, false);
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
