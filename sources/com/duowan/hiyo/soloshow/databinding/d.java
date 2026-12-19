package com.duowan.hiyo.soloshow.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYConstraintLayout p;

    @NonNull
    public final RecycleImageView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYConstraintLayout s;

    @NonNull
    public final RecycleImageView t;

    @NonNull
    public final YYConstraintLayout u;

    @NonNull
    public final YYTextView v;

    private d(@NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYConstraintLayout r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYConstraintLayout r10, @NonNull RecycleImageView r11, @NonNull YYTextView r12, @NonNull YYConstraintLayout r13, @NonNull RecycleImageView r14, @NonNull YYTextView r15, @NonNull RecycleImageView r16, @NonNull YYConstraintLayout r17, @NonNull RecycleImageView r18, @NonNull YYTextView r19, @NonNull YYConstraintLayout r20, @NonNull RecycleImageView r21, @NonNull YYConstraintLayout r22, @NonNull YYTextView r23) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
    }

    @NonNull
    public static d a(@NonNull View r25) {
        int r1 = R.id.backIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.backIv);
        if (r5 == null) goto L43;
        r1 = R.id.content;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.content);
        if (r6 == null) goto L43;
        YYConstraintLayout r7 = (YYConstraintLayout) r25;
        r1 = R.id.soloShowSwitch;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.soloShowSwitch);
        if (r8 == null) goto L43;
        r1 = R.id.subContent;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.subContent);
        if (r9 == null) goto L43;
        r1 = R.id.syncAvatarContent;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.syncAvatarContent);
        if (r10 == null) goto L43;
        r1 = R.id.syncAvatarLy;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.syncAvatarLy);
        if (r11 == null) goto L43;
        r1 = R.id.syncAvatarSwitch;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.syncAvatarSwitch);
        if (r12 == null) goto L43;
        r1 = R.id.syncPersonalProfileContent;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.syncPersonalProfileContent);
        if (r13 == null) goto L43;
        r1 = R.id.syncPersonalProfileLy;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.syncPersonalProfileLy);
        if (r14 == null) goto L43;
        r1 = R.id.syncPersonalProfileSwitch;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.syncPersonalProfileSwitch);
        if (r15 == null) goto L43;
        r1 = R.id.syncProfileCardContent;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.syncProfileCardContent);
        if (r16 == null) goto L43;
        r1 = R.id.syncProfileCardDs;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.syncProfileCardDs);
        if (r17 == null) goto L43;
        r1 = R.id.syncProfileCardLy;
        YYConstraintLayout r18 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.syncProfileCardLy);
        if (r18 == null) goto L43;
        r1 = R.id.syncProfileCardSwitch;
        RecycleImageView r19 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.syncProfileCardSwitch);
        if (r19 == null) goto L43;
        r1 = R.id.syncRoomShowContent;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.syncRoomShowContent);
        if (r20 == null) goto L43;
        r1 = R.id.syncRoomShowLy;
        YYConstraintLayout r21 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.syncRoomShowLy);
        if (r21 == null) goto L43;
        r1 = R.id.syncRoomShowSwitch;
        RecycleImageView r22 = (RecycleImageView) androidx.viewbinding.b.a(r25, R.id.syncRoomShowSwitch);
        if (r22 == null) goto L43;
        r1 = R.id.syncSoloShowLy;
        YYConstraintLayout r23 = (YYConstraintLayout) androidx.viewbinding.b.a(r25, R.id.syncSoloShowLy);
        if (r23 == null) goto L43;
        r1 = R.id.title;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r25, R.id.title);
        if (r24 == null) goto L43;
        return new d(r7, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r25.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_solo_show_setting_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
