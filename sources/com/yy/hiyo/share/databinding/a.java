package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final LoadingStatusLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final ViewStub g;

    @NonNull
    public final ViewStub h;

    private a(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull LoadingStatusLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull ViewStub r6, @NonNull ViewStub r7) {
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
        int r0 = R.id.ivClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivClose);
        if (r4 == null) goto L17;
        r0 = R.id.loadingLayout;
        LoadingStatusLayout r5 = (LoadingStatusLayout) androidx.viewbinding.b.a(r10, R.id.loadingLayout);
        if (r5 == null) goto L17;
        r0 = R.id.tvBtnShare;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvBtnShare);
        if (r6 == null) goto L17;
        r0 = R.id.tvTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTitle);
        if (r7 == null) goto L17;
        r0 = R.id.viewstub_share_couple;
        ViewStub r8 = (ViewStub) androidx.viewbinding.b.a(r10, R.id.viewstub_share_couple);
        if (r8 == null) goto L17;
        r0 = R.id.viewstub_share_single;
        ViewStub r9 = (ViewStub) androidx.viewbinding.b.a(r10, R.id.viewstub_share_single);
        if (r9 == null) goto L17;
        return new a((YYFrameLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_bbs_share, r3, false);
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
