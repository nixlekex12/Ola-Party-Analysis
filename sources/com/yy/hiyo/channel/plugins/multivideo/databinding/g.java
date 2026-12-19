package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private g(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull YYImageView r3, @NonNull SmartRefreshLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static g a(@NonNull View r11) {
        int r0 = R.id.csl_status;
        CommonStatusLayout r4 = (CommonStatusLayout) androidx.viewbinding.b.a(r11, R.id.csl_status);
        if (r4 == null) goto L19;
        r0 = R.id.iv_drag_bar;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iv_drag_bar);
        if (r5 == null) goto L19;
        r0 = R.id.srl_rv;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r11, R.id.srl_rv);
        if (r6 == null) goto L19;
        r0 = R.id.tv_drag_page_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_drag_page_title);
        if (r7 == null) goto L19;
        r0 = R.id.tv_people_num;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_people_num);
        if (r8 == null) goto L19;
        r0 = R.id.tv_random_room_btn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_random_room_btn);
        if (r9 == null) goto L19;
        r0 = R.id.tvRefresh;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvRefresh);
        if (r10 == null) goto L19;
        return new g(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
