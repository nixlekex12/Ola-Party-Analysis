package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final RelativeLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final h c;

    @NonNull
    public final i d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final h g;

    @NonNull
    public final PhoneNumberItem h;

    @NonNull
    public final TextView i;

    @NonNull
    public final View j;

    @NonNull
    public final ScrollView k;

    @NonNull
    public final TextView l;

    @NonNull
    public final TextView m;

    @NonNull
    public final k n;

    private j(@NonNull RelativeLayout r1, @NonNull View r2, @NonNull h r3, @NonNull i r4, @NonNull YYTextView r5, @NonNull h r6, @NonNull PhoneNumberItem r7, @NonNull TextView r8, @NonNull View r9, @NonNull ScrollView r10, @NonNull TextView r11, @NonNull TextView r12, @NonNull k r13) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static j a(@NonNull View r15) {
        int r0 = R.id.bottomSpace;
        View r3 = androidx.viewbinding.b.a(r15, R.id.bottomSpace);
        if (r3 == null) goto L29;
        r0 = R.id.cityLayout;
        View r1 = androidx.viewbinding.b.a(r15, R.id.cityLayout);
        if (r1 == null) goto L29;
        h r4 = h.a(r1);
        r0 = R.id.emailLayout;
        View r2 = androidx.viewbinding.b.a(r15, R.id.emailLayout);
        if (r2 == null) goto L29;
        i r5 = i.a(r2);
        r0 = R.id.nextBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.nextBtn);
        if (r6 == null) goto L29;
        r0 = R.id.phoneModelLayout;
        View r7 = androidx.viewbinding.b.a(r15, R.id.phoneModelLayout);
        if (r7 == null) goto L29;
        h r8 = h.a(r7);
        r0 = R.id.phoneNumItem;
        PhoneNumberItem r9 = (PhoneNumberItem) androidx.viewbinding.b.a(r15, R.id.phoneNumItem);
        if (r9 == null) goto L29;
        r0 = R.id.phoneNumLabel;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r15, R.id.phoneNumLabel);
        if (r10 == null) goto L29;
        r0 = R.id.phoneNumline;
        View r11 = androidx.viewbinding.b.a(r15, R.id.phoneNumline);
        if (r11 == null) goto L29;
        r0 = R.id.scrollview;
        ScrollView r12 = (ScrollView) androidx.viewbinding.b.a(r15, R.id.scrollview);
        if (r12 == null) goto L29;
        r0 = R.id.subTitle;
        TextView r13 = (TextView) androidx.viewbinding.b.a(r15, R.id.subTitle);
        if (r13 == null) goto L29;
        r0 = R.id.title;
        TextView r14 = (TextView) androidx.viewbinding.b.a(r15, R.id.title);
        if (r14 == null) goto L29;
        r0 = R.id.vidLayout;
        View r16 = androidx.viewbinding.b.a(r15, R.id.vidLayout);
        if (r16 == null) goto L29;
        RelativeLayout r17 = (RelativeLayout) r15;
        return new j(r17, r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, k.a(r16));
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others_step_one, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public RelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
