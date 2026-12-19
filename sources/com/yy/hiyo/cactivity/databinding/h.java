package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.hiyo.cactivity.base.view.BookStatusView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final Space c;

    @NonNull
    public final BookStatusView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final ActStatusView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    private h(@NonNull YYConstraintLayout r3, @NonNull YYPlaceHolderView r4, @NonNull Space r5, @NonNull BookStatusView r6, @NonNull YYView r7, @NonNull YYLinearLayout r8, @NonNull YYLinearLayout r9, @NonNull YYImageView r10, @NonNull RoundImageView r11, @NonNull YYImageView r12, @NonNull RoundImageView r13, @NonNull YYTextView r14, @NonNull ActStatusView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20) {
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
    }

    @NonNull
    public static h a(@NonNull View r22) {
        int r1 = R.id.actAward;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r22, R.id.actAward);
        if (r5 == null) goto L39;
        r1 = R.id.bookMargin;
        Space r6 = (Space) androidx.viewbinding.b.a(r22, R.id.bookMargin);
        if (r6 == null) goto L39;
        r1 = R.id.btnBook;
        BookStatusView r7 = (BookStatusView) androidx.viewbinding.b.a(r22, R.id.btnBook);
        if (r7 == null) goto L39;
        r1 = R.id.btnCancel;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r22, R.id.btnCancel);
        if (r8 == null) goto L39;
        r1 = R.id.btnEnterRoom;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r22, R.id.btnEnterRoom);
        if (r9 == null) goto L39;
        r1 = R.id.btnShare;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r22, R.id.btnShare);
        if (r10 == null) goto L39;
        r1 = R.id.ivCancel;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.ivCancel);
        if (r11 == null) goto L39;
        r1 = R.id.ivCover;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r22, R.id.ivCover);
        if (r12 == null) goto L39;
        r1 = R.id.ivMember;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.ivMember);
        if (r13 == null) goto L39;
        r1 = R.id.ivRoomCover;
        RoundImageView r14 = (RoundImageView) androidx.viewbinding.b.a(r22, R.id.ivRoomCover);
        if (r14 == null) goto L39;
        r1 = R.id.statusEnded;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.statusEnded);
        if (r15 == null) goto L39;
        r1 = R.id.statusView;
        ActStatusView r16 = (ActStatusView) androidx.viewbinding.b.a(r22, R.id.statusView);
        if (r16 == null) goto L39;
        r1 = R.id.tvBookNum;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvBookNum);
        if (r17 == null) goto L39;
        r1 = R.id.tvMember;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvMember);
        if (r18 == null) goto L39;
        r1 = R.id.tvRoomName;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvRoomName);
        if (r19 == null) goto L39;
        r1 = R.id.tvTheme;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvTheme);
        if (r20 == null) goto L39;
        r1 = R.id.tvTitle;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.tvTitle);
        if (r21 == null) goto L39;
        return new h((YYConstraintLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_act_item, r3, false);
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
