package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final SmartRefreshLayout n;

    private x(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull CircleImageView r4, @NonNull YYTextView r5, @NonNull YYLinearLayout r6, @NonNull YYConstraintLayout r7, @NonNull CommonStatusLayout r8, @NonNull YYImageView r9, @NonNull YYRecyclerView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull SmartRefreshLayout r13) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static x a(@NonNull View r15) {
        int r0 = R.id.join_queue_btn;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.join_queue_btn);
        if (r2 == null) goto L29;
        r0 = R.id.join_queue_manager_auto_btn;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.join_queue_manager_auto_btn);
        if (r3 == null) goto L29;
        r0 = R.id.join_queue_send_gift_avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.join_queue_send_gift_avatar);
        if (r4 == null) goto L29;
        r0 = R.id.join_queue_send_gift_avatar_c;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.join_queue_send_gift_avatar_c);
        if (r5 == null) goto L29;
        r0 = R.id.join_queue_send_gift_ly;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.join_queue_send_gift_ly);
        if (r6 == null) goto L29;
        r0 = R.id.join_queue_waiting_btn;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.join_queue_waiting_btn);
        if (r7 == null) goto L29;
        r0 = R.id.loading_status;
        CommonStatusLayout r8 = (CommonStatusLayout) androidx.viewbinding.b.a(r15, R.id.loading_status);
        if (r8 == null) goto L29;
        r0 = R.id.queue_help_iv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.queue_help_iv);
        if (r9 == null) goto L29;
        r0 = R.id.queue_rev;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.queue_rev);
        if (r10 == null) goto L29;
        r0 = R.id.queue_size_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_size_tv);
        if (r11 == null) goto L29;
        r0 = R.id.queue_tips_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.queue_tips_tv);
        if (r12 == null) goto L29;
        r0 = R.id.refresh_layout;
        SmartRefreshLayout r13 = (SmartRefreshLayout) androidx.viewbinding.b.a(r15, R.id.refresh_layout);
        if (r13 == null) goto L29;
        return new x(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pick_me_queue_panel, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
