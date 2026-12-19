package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    private a(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a a(@NonNull View r10) {
        int r0 = R.id.queue_tips_close_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.queue_tips_close_iv);
        if (r4 == null) goto L17;
        r0 = R.id.queue_tips_content1_iv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.queue_tips_content1_iv);
        if (r5 == null) goto L17;
        r0 = R.id.queue_tips_content1_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.queue_tips_content1_tv);
        if (r6 == null) goto L17;
        r0 = R.id.queue_tips_content2;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.queue_tips_content2);
        if (r7 == null) goto L17;
        r0 = R.id.queue_tips_content2_iv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.queue_tips_content2_iv);
        if (r8 == null) goto L17;
        r0 = R.id.queue_tips_top_title_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.queue_tips_top_title_tv);
        if (r9 == null) goto L17;
        return new a((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_channel_tools_waiting_seat_intro, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
