package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.CPUserListView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final CPUserListView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final Space l;

    @NonNull
    public final YYConstraintLayout m;

    private b(@NonNull YYFrameLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYPlaceHolderView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull CPUserListView r8, @NonNull YYTextView r9, @NonNull YYView r10, @NonNull Space r11, @NonNull YYConstraintLayout r12) {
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
    }

    @NonNull
    public static b a(@NonNull View r15) {
        int r0 = R.id.cpDialogBottomLy;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.cpDialogBottomLy);
        if (r4 == null) goto L27;
        r0 = R.id.cpDialogCloseIv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.cpDialogCloseIv);
        if (r5 == null) goto L27;
        r0 = R.id.cpDialogLevelContent;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.cpDialogLevelContent);
        if (r6 == null) goto L27;
        r0 = R.id.cpDialogLevelInfoTab;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.cpDialogLevelInfoTab);
        if (r7 == null) goto L27;
        r0 = R.id.cpDialogLevelInfoTabLine;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r15, R.id.cpDialogLevelInfoTabLine);
        if (r8 == null) goto L27;
        r0 = R.id.cpDialogSendGiftBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.cpDialogSendGiftBtn);
        if (r9 == null) goto L27;
        r0 = R.id.cpDialogSendGiftContent;
        CPUserListView r10 = (CPUserListView) androidx.viewbinding.b.a(r15, R.id.cpDialogSendGiftContent);
        if (r10 == null) goto L27;
        r0 = R.id.cpDialogSendGiftTab;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.cpDialogSendGiftTab);
        if (r11 == null) goto L27;
        r0 = R.id.cpDialogSendGiftTabLine;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r15, R.id.cpDialogSendGiftTabLine);
        if (r12 == null) goto L27;
        r0 = R.id.cpDialogTabCenterS;
        Space r13 = (Space) androidx.viewbinding.b.a(r15, R.id.cpDialogTabCenterS);
        if (r13 == null) goto L27;
        r0 = R.id.cpDialogTopLy;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.cpDialogTopLy);
        if (r14 == null) goto L27;
        return new b((YYFrameLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pickme_cp_desc_intro, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
