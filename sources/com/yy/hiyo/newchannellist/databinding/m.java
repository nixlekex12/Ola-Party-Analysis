package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final ImageListView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final Space f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull ImageListView r3, @NonNull YYTextView r4, @NonNull Space r5, @NonNull RoundImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static m a(@NonNull View r12) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r12, R.id.actAward);
        if (r4 == null) goto L21;
        r0 = R.id.avatarList;
        ImageListView r5 = (ImageListView) androidx.viewbinding.b.a(r12, R.id.avatarList);
        if (r5 == null) goto L21;
        r0 = R.id.bookCount;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.bookCount);
        if (r6 == null) goto L21;
        r0 = R.id.bookCountGuideLine;
        Space r7 = (Space) androidx.viewbinding.b.a(r12, R.id.bookCountGuideLine);
        if (r7 == null) goto L21;
        r0 = R.id.cover;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.cover);
        if (r8 == null) goto L21;
        r0 = R.id.enterBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.enterBtn);
        if (r9 == null) goto L21;
        r0 = R.id.event_name;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.event_name);
        if (r10 == null) goto L21;
        r0 = R.id.status;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.status);
        if (r11 == null) goto L21;
        return new m((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_my_event, r3, false);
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
