package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static e a(@NonNull View r8) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r8, R.id.actAward);
        if (r4 == null) goto L13;
        r0 = R.id.coverView;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.coverView);
        if (r5 == null) goto L13;
        r0 = R.id.descText;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.descText);
        if (r6 == null) goto L13;
        r0 = R.id.startEndTime;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.startEndTime);
        if (r7 == null) goto L13;
        return new e((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_item_activity_list, r3, false);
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
