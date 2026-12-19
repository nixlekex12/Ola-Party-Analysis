package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private n(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static n a(@NonNull View r10) {
        int r0 = R.id.headerIcon;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.headerIcon);
        if (r4 == null) goto L17;
        r0 = R.id.nickname;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.nickname);
        if (r5 == null) goto L17;
        r0 = R.id.onlineIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.onlineIcon);
        if (r6 == null) goto L17;
        r0 = R.id.onlineTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.onlineTv);
        if (r7 == null) goto L17;
        r0 = R.id.statusTxt;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.statusTxt);
        if (r8 == null) goto L17;
        r0 = R.id.userVid;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.userVid);
        if (r9 == null) goto L17;
        return new n((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_search_list_item_room, r3, false);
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
