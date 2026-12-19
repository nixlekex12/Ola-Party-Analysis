package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.familyparty.panel.widget.PartyCreateTimeSettingLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYEditText c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final PartyCreateTimeSettingLayout j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private b0(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYEditText r3, @NonNull YYEditText r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYLinearLayout r8, @NonNull PartyCreateTimeSettingLayout r9, @NonNull YYRecyclerView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static b0 a(@NonNull View r15) {
        int r0 = R.id.label_notify_all_member;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.label_notify_all_member);
        if (r2 == null) goto L29;
        r0 = R.id.mEtDescInput;
        YYEditText r3 = (YYEditText) androidx.viewbinding.b.a(r15, R.id.mEtDescInput);
        if (r3 == null) goto L29;
        r0 = R.id.mEtNameInput;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r15, R.id.mEtNameInput);
        if (r4 == null) goto L29;
        r0 = R.id.mIvBtnNotifyAllMembers;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.mIvBtnNotifyAllMembers);
        if (r5 == null) goto L29;
        r0 = R.id.mIvEmptyRoom;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.mIvEmptyRoom);
        if (r6 == null) goto L29;
        r0 = R.id.mLayoutInfoInput;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.mLayoutInfoInput);
        if (r7 == null) goto L29;
        r0 = R.id.mLayoutRoomChoose;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.mLayoutRoomChoose);
        if (r8 == null) goto L29;
        r0 = R.id.mLayoutTimeInput;
        PartyCreateTimeSettingLayout r9 = (PartyCreateTimeSettingLayout) androidx.viewbinding.b.a(r15, R.id.mLayoutTimeInput);
        if (r9 == null) goto L29;
        r0 = R.id.mRvRoomList;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.mRvRoomList);
        if (r10 == null) goto L29;
        r0 = R.id.mTvBtnInit;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvBtnInit);
        if (r11 == null) goto L29;
        r0 = R.id.mTvDescInputLimit;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvDescInputLimit);
        if (r12 == null) goto L29;
        r0 = R.id.mTvRoomChoose;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvRoomChoose);
        if (r13 == null) goto L29;
        return new b0(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.family_party_activity_configure_layout, r2);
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
