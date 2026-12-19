package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYButton f;

    @NonNull
    public final YYImageView g;

    private n(@NonNull View r1, @NonNull YYEditText r2, @NonNull YYPlaceHolderView r3, @NonNull YYImageView r4, @NonNull YYButton r5, @NonNull YYImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static n a(@NonNull View r9) {
        int r0 = R.id.postContentEditTv;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r9, R.id.postContentEditTv);
        if (r4 == null) goto L15;
        r0 = R.id.screenVideoHolder;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r9, R.id.screenVideoHolder);
        if (r5 == null) goto L15;
        r0 = R.id.screenVideoPreviewCloseIv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.screenVideoPreviewCloseIv);
        if (r6 == null) goto L15;
        r0 = R.id.videoPostBtn;
        YYButton r7 = (YYButton) androidx.viewbinding.b.a(r9, R.id.videoPostBtn);
        if (r7 == null) goto L15;
        r0 = R.id.videoSaveLocalIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.videoSaveLocalIv);
        if (r8 == null) goto L15;
        return new n(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_screen_record_layout, r2);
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
