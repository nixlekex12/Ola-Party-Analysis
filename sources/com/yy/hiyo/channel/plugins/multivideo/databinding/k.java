package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final Switch c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private k(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull Switch r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static k a(@NonNull View r8) {
        int r0 = R.id.csl_status;
        CommonStatusLayout r4 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.csl_status);
        if (r4 == null) goto L13;
        r0 = R.id.muteAllMicSwitch;
        Switch r5 = (Switch) androidx.viewbinding.b.a(r8, R.id.muteAllMicSwitch);
        if (r5 == null) goto L13;
        r0 = R.id.tvKtvMuteAllMic;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvKtvMuteAllMic);
        if (r6 == null) goto L13;
        r0 = R.id.tvKtvMuteMicTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvKtvMuteMicTitle);
        if (r7 == null) goto L13;
        return new k(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_video_ktv_mute_mic_channel, r2);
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
