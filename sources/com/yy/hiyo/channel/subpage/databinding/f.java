package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private f(@NonNull View r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static f a(@NonNull View r4) {
        int r0 = R.id.ivAvatar;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.ivAvatar);
        if (r1 == null) goto L11;
        r0 = R.id.tvMember;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvMember);
        if (r2 == null) goto L11;
        r0 = R.id.tvName;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvName);
        if (r3 == null) goto L11;
        return new f(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_drawer_gruop_module, r2);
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
