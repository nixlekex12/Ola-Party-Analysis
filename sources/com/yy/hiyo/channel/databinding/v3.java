package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.component.setting.theme.ui.ChannelThemeTabPage;

/* JADX INFO: loaded from: classes7.dex */
public final class v3 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final ChannelThemeTabPage b;

    @NonNull
    public final SimpleTitleBar c;

    private v3(@NonNull YYFrameLayout r1, @NonNull ChannelThemeTabPage r2, @NonNull SimpleTitleBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static v3 a(@NonNull View r3) {
        int r0 = R.id.themeTabView;
        ChannelThemeTabPage r1 = (ChannelThemeTabPage) androidx.viewbinding.b.a(r3, R.id.themeTabView);
        if (r1 == null) goto L9;
        r0 = R.id.title_bar;
        SimpleTitleBar r2 = (SimpleTitleBar) androidx.viewbinding.b.a(r3, R.id.title_bar);
        if (r2 == null) goto L9;
        return new v3((YYFrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_mine_theme, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
