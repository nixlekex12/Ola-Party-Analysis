package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;

/* JADX INFO: loaded from: classes6.dex */
public final class o3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CommonPostListView c;

    @NonNull
    public final SimpleTitleBar d;

    private o3(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull CommonPostListView r3, @NonNull SimpleTitleBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o3 a(@NonNull View r4) {
        int r0 = R.id.musicMasterDivider;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.musicMasterDivider);
        if (r1 == null) goto L11;
        r0 = R.id.musicMasterList;
        CommonPostListView r2 = (CommonPostListView) androidx.viewbinding.b.a(r4, R.id.musicMasterList);
        if (r2 == null) goto L11;
        r0 = R.id.musicMasterTitleBar;
        SimpleTitleBar r3 = (SimpleTitleBar) androidx.viewbinding.b.a(r4, R.id.musicMasterTitleBar);
        if (r3 == null) goto L11;
        return new o3((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static o3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_music_master, r3, false);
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
