package com.duowan.hiyo.soloshow.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.soloshow.page.button.ExpireTipBt;
import com.duowan.hiyo.soloshow.page.button.ExpireTipBtNew;
import com.duowan.hiyo.soloshow.page.button.SoloSwitchBt;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final ExpireTipBt n;

    @NonNull
    public final ExpireTipBtNew o;

    @NonNull
    public final YYFrameLayout p;

    @NonNull
    public final SoloSwitchBt q;

    private c(@NonNull View r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYConstraintLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11, @NonNull YYConstraintLayout r12, @NonNull YYTextView r13, @NonNull YYConstraintLayout r14, @NonNull ExpireTipBt r15, @NonNull ExpireTipBtNew r16, @NonNull YYFrameLayout r17, @NonNull SoloSwitchBt r18) {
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
    }

    @NonNull
    public static c a(@NonNull View r18) {
        int r0 = R.id.backIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.backIv);
        if (r2 == null) goto L35;
        r0 = R.id.btCustomAvatar;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.btCustomAvatar);
        if (r3 == null) goto L35;
        r0 = R.id.btToDressUp;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.btToDressUp);
        if (r4 == null) goto L35;
        r0 = R.id.btToDressUpNew;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.btToDressUpNew);
        if (r5 == null) goto L35;
        r0 = R.id.btToDressUpTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.btToDressUpTv);
        if (r6 == null) goto L35;
        r0 = R.id.btToPlay;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.btToPlay);
        if (r7 == null) goto L35;
        r0 = R.id.btnCreate3DParty;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.btnCreate3DParty);
        if (r8 == null) goto L35;
        r0 = R.id.btnCreate3DPartyTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.btnCreate3DPartyTv);
        if (r9 == null) goto L35;
        r0 = R.id.btnDiy;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.btnDiy);
        if (r10 == null) goto L35;
        r0 = R.id.changeDiy;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.changeDiy);
        if (r11 == null) goto L35;
        r0 = R.id.coverPageContainer;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.coverPageContainer);
        if (r12 == null) goto L35;
        r0 = R.id.expireBt;
        ExpireTipBt r13 = (ExpireTipBt) androidx.viewbinding.b.a(r18, R.id.expireBt);
        if (r13 == null) goto L35;
        r0 = R.id.expireBtNew;
        ExpireTipBtNew r14 = (ExpireTipBtNew) androidx.viewbinding.b.a(r18, R.id.expireBtNew);
        if (r14 == null) goto L35;
        r0 = R.id.gameContainer;
        YYFrameLayout r15 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.gameContainer);
        if (r15 == null) goto L35;
        r0 = R.id.soloSwitchBt;
        SoloSwitchBt r16 = (SoloSwitchBt) androidx.viewbinding.b.a(r18, R.id.soloSwitchBt);
        if (r16 == null) goto L35;
        return new c(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_solo_show_page, r2);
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
