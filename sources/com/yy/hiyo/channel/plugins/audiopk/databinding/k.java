package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamLeftView;
import com.yy.hiyo.channel.plugins.audiopk.pk.start.PkTeamRightView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final Space h;

    @NonNull
    public final Space i;

    @NonNull
    public final Space j;

    @NonNull
    public final PkTeamLeftView k;

    @NonNull
    public final PkTeamRightView l;

    private k(@NonNull View r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull Space r7, @NonNull Space r8, @NonNull Space r9, @NonNull PkTeamLeftView r10, @NonNull PkTeamRightView r11) {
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
    }

    @NonNull
    public static k a(@NonNull View r14) {
        int r0 = R.id.bg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r14, R.id.bg);
        if (r4 == null) goto L25;
        r0 = R.id.countDownIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.countDownIcon);
        if (r5 == null) goto L25;
        r0 = R.id.iconK;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iconK);
        if (r6 == null) goto L25;
        r0 = R.id.iconLight;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iconLight);
        if (r7 == null) goto L25;
        r0 = R.id.iconP;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iconP);
        if (r8 == null) goto L25;
        r0 = R.id.pkCenterPosition;
        Space r9 = (Space) androidx.viewbinding.b.a(r14, R.id.pkCenterPosition);
        if (r9 == null) goto L25;
        r0 = R.id.pkCenterPositionK;
        Space r10 = (Space) androidx.viewbinding.b.a(r14, R.id.pkCenterPositionK);
        if (r10 == null) goto L25;
        r0 = R.id.pkCenterPositionP;
        Space r11 = (Space) androidx.viewbinding.b.a(r14, R.id.pkCenterPositionP);
        if (r11 == null) goto L25;
        r0 = R.id.teamLeft;
        PkTeamLeftView r12 = (PkTeamLeftView) androidx.viewbinding.b.a(r14, R.id.teamLeft);
        if (r12 == null) goto L25;
        r0 = R.id.teamRight;
        PkTeamRightView r13 = (PkTeamRightView) androidx.viewbinding.b.a(r14, R.id.teamRight);
        if (r13 == null) goto L25;
        return new k(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_audio_pk_start_anim, r2);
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
