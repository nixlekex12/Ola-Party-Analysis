package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.im.ui.widget.ImTimeTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final HeadFrameImageView c;

    @NonNull
    public final ImTimeTextView d;

    @NonNull
    public final YYTextView f;

    private d0(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull HeadFrameImageView r3, @NonNull ImTimeTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d0 a(@NonNull View r8) {
        int r0 = R.id.content;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r8, R.id.content);
        if (r4 == null) goto L13;
        r0 = R.id.iv_user_avatar;
        HeadFrameImageView r5 = (HeadFrameImageView) androidx.viewbinding.b.a(r8, R.id.iv_user_avatar);
        if (r5 == null) goto L13;
        r0 = R.id.tv_time;
        ImTimeTextView r6 = (ImTimeTextView) androidx.viewbinding.b.a(r8, R.id.tv_time);
        if (r6 == null) goto L13;
        r0 = R.id.tv_txt_msg;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_txt_msg);
        if (r7 == null) goto L13;
        return new d0((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_im_game_result_received, r3, false);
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
