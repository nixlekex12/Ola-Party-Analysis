package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private w(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static w a(@NonNull View r12) {
        int r0 = R.id.icon_edit;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.icon_edit);
        if (r4 == null) goto L21;
        r0 = R.id.re_invite_accept_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_invite_accept_tv);
        if (r5 == null) goto L21;
        r0 = R.id.re_invite_punish_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_invite_punish_tv);
        if (r6 == null) goto L21;
        r0 = R.id.re_invite_refuse_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_invite_refuse_tv);
        if (r7 == null) goto L21;
        r0 = R.id.re_invite_tips_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_invite_tips_tv);
        if (r8 == null) goto L21;
        r0 = R.id.re_invite_waiting_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_invite_waiting_tv);
        if (r9 == null) goto L21;
        r0 = R.id.re_other_invite_tips_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.re_other_invite_tips_tv);
        if (r10 == null) goto L21;
        r0 = R.id.viewBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewBg);
        if (r11 == null) goto L21;
        return new w(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_video_page_re_invite, r2);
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
