package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.ycloud.api.common.BaseVideoView;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final BaseVideoView b;

    private o(@NonNull View r1, @NonNull BaseVideoView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static o a(@NonNull View r2) {
        BaseVideoView r1 = (BaseVideoView) androidx.viewbinding.b.a(r2, R.id.previewVideo);
        if (r1 == null) goto L7;
        return new o(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.previewVideo)));
    }

    @NonNull
    public static o b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_video_edit_preview, r2);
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
