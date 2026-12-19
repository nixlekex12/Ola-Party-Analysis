package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.im.ui.widget.ImTimeTextView;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes9.dex */
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final LoadingView d;

    @NonNull
    public final ImTimeTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private e0(@NonNull YYRelativeLayout r1, @NonNull YYLinearLayout r2, @NonNull YYImageView r3, @NonNull LoadingView r4, @NonNull ImTimeTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static e0 a(@NonNull View r10) {
        int r0 = R.id.content;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.content);
        if (r4 == null) goto L17;
        r0 = R.id.iv_error;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_error);
        if (r5 == null) goto L17;
        r0 = R.id.loading_view;
        LoadingView r6 = (LoadingView) androidx.viewbinding.b.a(r10, R.id.loading_view);
        if (r6 == null) goto L17;
        r0 = R.id.tv_time;
        ImTimeTextView r7 = (ImTimeTextView) androidx.viewbinding.b.a(r10, R.id.tv_time);
        if (r7 == null) goto L17;
        r0 = R.id.tv_txt_msg;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_txt_msg);
        if (r8 == null) goto L17;
        r0 = R.id.tv_violating_tips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_violating_tips);
        if (r9 == null) goto L17;
        return new e0((YYRelativeLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_im_game_result_sent, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
