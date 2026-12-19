package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.camera.camera.VideoCropView;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final VideoCropView d;

    private r(@NonNull YYRelativeLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull VideoCropView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r a(@NonNull View r4) {
        int r0 = R.id.tv_cancel;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_cancel);
        if (r1 == null) goto L11;
        r0 = R.id.tv_chose;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_chose);
        if (r2 == null) goto L11;
        r0 = R.id.vcvVideoCrop;
        VideoCropView r3 = (VideoCropView) androidx.viewbinding.b.a(r4, R.id.vcvVideoCrop);
        if (r3 == null) goto L11;
        return new r((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_video_crop, r3, false);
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
