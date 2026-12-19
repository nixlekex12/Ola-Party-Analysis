package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final ViewStub n;

    private c(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYLinearLayout r8, @NonNull YYSvgaImageView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull RecycleImageView r12, @NonNull ViewStub r13) {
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
    public static c a(@NonNull View r15) {
        int r0 = R.id.cancelMatchIv;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.cancelMatchIv);
        if (r2 == null) goto L29;
        r0 = R.id.changeRoomIv;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.changeRoomIv);
        if (r3 == null) goto L29;
        r0 = R.id.closeGameIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.closeGameIv);
        if (r4 == null) goto L29;
        r0 = R.id.gameActivityIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.gameActivityIv);
        if (r5 == null) goto L29;
        r0 = R.id.gameGiftSettingsIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.gameGiftSettingsIv);
        if (r6 == null) goto L29;
        r0 = R.id.matchIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.matchIv);
        if (r7 == null) goto L29;
        r0 = R.id.matchLayout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.matchLayout);
        if (r8 == null) goto L29;
        r0 = R.id.matchSvga;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.matchSvga);
        if (r9 == null) goto L29;
        r0 = R.id.nameTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.nameTv);
        if (r10 == null) goto L29;
        r0 = R.id.quickMatchTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.quickMatchTv);
        if (r11 == null) goto L29;
        r0 = R.id.shareIv;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.shareIv);
        if (r12 == null) goto L29;
        r0 = R.id.vs_family_party;
        ViewStub r13 = (ViewStub) androidx.viewbinding.b.a(r15, R.id.vs_family_party);
        if (r13 == null) goto L29;
        return new c(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_operation, r2);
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
