package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final CommonPostListView b;

    private f2(@NonNull YYFrameLayout r1, @NonNull CommonPostListView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static f2 a(@NonNull View r2) {
        CommonPostListView r1 = (CommonPostListView) androidx.viewbinding.b.a(r2, R.id.postListView);
        if (r1 == null) goto L7;
        return new f2((YYFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.postListView)));
    }

    @NonNull
    public static f2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_topic_post_list_page, r3, false);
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
