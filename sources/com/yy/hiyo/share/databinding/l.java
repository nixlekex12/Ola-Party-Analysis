package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.share.hagoshare.selectpage.main.ui.SelectItemView;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SelectItemView c;

    @NonNull
    public final SelectItemView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final SimpleTitleBar g;

    private l(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull SelectItemView r3, @NonNull SelectItemView r4, @NonNull YYTextView r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static l a(@NonNull View r9) {
        int r0 = R.id.chatSessionListView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.chatSessionListView);
        if (r4 == null) goto L15;
        r0 = R.id.chooseChannelView;
        SelectItemView r5 = (SelectItemView) androidx.viewbinding.b.a(r9, R.id.chooseChannelView);
        if (r5 == null) goto L15;
        r0 = R.id.chooseFriendView;
        SelectItemView r6 = (SelectItemView) androidx.viewbinding.b.a(r9, R.id.chooseFriendView);
        if (r6 == null) goto L15;
        r0 = R.id.recentlySessionView;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.recentlySessionView);
        if (r7 == null) goto L15;
        r0 = R.id.topBarView;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.topBarView);
        if (r8 == null) goto L15;
        return new l((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_share_selector, r3, false);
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
