package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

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
    public final YYTextView j;

    private d(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static d a(@NonNull View r12) {
        int r0 = R.id.beanQuestionImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.beanQuestionImg);
        if (r4 == null) goto L21;
        r0 = R.id.tvCharismaLabel;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvCharismaLabel);
        if (r5 == null) goto L21;
        r0 = R.id.tvCharismaNum;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvCharismaNum);
        if (r6 == null) goto L21;
        r0 = R.id.tvGiftSendNum;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvGiftSendNum);
        if (r7 == null) goto L21;
        r0 = R.id.tvGiftSendNumLabel;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvGiftSendNumLabel);
        if (r8 == null) goto L21;
        r0 = R.id.tv_live_data_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_live_data_title);
        if (r9 == null) goto L21;
        r0 = R.id.tvTodayBeanLabel;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTodayBeanLabel);
        if (r10 == null) goto L21;
        r0 = R.id.tvTodayBeanNum;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTodayBeanNum);
        if (r11 == null) goto L21;
        return new d(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_drawer_party_data_layout, r2);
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
