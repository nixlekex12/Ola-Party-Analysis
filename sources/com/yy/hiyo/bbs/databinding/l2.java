package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    private l2(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l2 a(@NonNull View r8) {
        int r0 = R.id.channelName;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.channelName);
        if (r4 == null) goto L13;
        r0 = R.id.channelTag;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.channelTag);
        if (r5 == null) goto L13;
        r0 = R.id.connectBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.connectBtn);
        if (r6 == null) goto L13;
        r0 = R.id.goBtn;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.goBtn);
        if (r7 == null) goto L13;
        return new l2((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.tag_link_chanel_item, r3, false);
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
