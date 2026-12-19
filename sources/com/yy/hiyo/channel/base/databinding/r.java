package com.yy.hiyo.channel.base.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    private r(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull YYRecyclerView r4, @NonNull SmartRefreshLayout r5, @NonNull YYImageView r6, @NonNull YYView r7, @NonNull YYImageView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static r a(@NonNull View r12) {
        int r0 = R.id.inviteList;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.inviteList);
        if (r4 == null) goto L21;
        r0 = R.id.inviteListSRL;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.inviteListSRL);
        if (r5 == null) goto L21;
        r0 = R.id.inviteRoomList;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.inviteRoomList);
        if (r6 == null) goto L21;
        r0 = R.id.inviteRoomListSRL;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.inviteRoomListSRL);
        if (r7 == null) goto L21;
        r0 = R.id.navUserListBackIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.navUserListBackIv);
        if (r8 == null) goto L21;
        r0 = R.id.navUserListLine;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r12, R.id.navUserListLine);
        if (r9 == null) goto L21;
        r0 = R.id.navUserListSearchIv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.navUserListSearchIv);
        if (r10 == null) goto L21;
        r0 = R.id.navUserListTitleTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.navUserListTitleTv);
        if (r11 == null) goto L21;
        return new r(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
