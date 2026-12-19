package com.yy.hiyo.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static f a(@NonNull View r8) {
        int r0 = R.id.divide;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.divide);
        if (r4 == null) goto L13;
        r0 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.ivAvatar);
        if (r5 == null) goto L13;
        r0 = R.id.roomTag;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.roomTag);
        if (r6 == null) goto L13;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvName);
        if (r7 == null) goto L13;
        return new f((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_search_rec_voice_room_item, r3, false);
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
