package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private a4(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a4 a(@NonNull View r9) {
        int r0 = R.id.avatarRv;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.avatarRv);
        if (r4 == null) goto L15;
        r0 = R.id.inviteIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.inviteIv);
        if (r5 == null) goto L15;
        r0 = R.id.inviteTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.inviteTv);
        if (r6 == null) goto L15;
        r0 = R.id.onlineNumTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.onlineNumTv);
        if (r7 == null) goto L15;
        r0 = R.id.onlineTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.onlineTv);
        if (r8 == null) goto L15;
        return new a4(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party_online, r2);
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
