package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYTextView c;

    private j(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static j a(@NonNull View r3) {
        int r0 = R.id.csl_status;
        CommonStatusLayout r1 = (CommonStatusLayout) androidx.viewbinding.b.a(r3, R.id.csl_status);
        if (r1 == null) goto L9;
        r0 = R.id.tvVideoMicDialogTitle;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvVideoMicDialogTitle);
        if (r2 == null) goto L9;
        return new j(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_video_avatar_dialog_channel, r2);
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
