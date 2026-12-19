package com.yy.hiyo.emotion.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final ViewStub c;

    @NonNull
    public final DotProgressBar d;

    private b(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull ViewStub r3, @NonNull DotProgressBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b a(@NonNull View r4) {
        int r0 = R.id.mCustomEmijoRcv;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.mCustomEmijoRcv);
        if (r1 == null) goto L11;
        r0 = R.id.mEmojiEmptyView;
        ViewStub r2 = (ViewStub) androidx.viewbinding.b.a(r4, R.id.mEmojiEmptyView);
        if (r2 == null) goto L11;
        r0 = R.id.mEmojiLoadingView;
        DotProgressBar r3 = (DotProgressBar) androidx.viewbinding.b.a(r4, R.id.mEmojiLoadingView);
        if (r3 == null) goto L11;
        return new b(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_custom_emoji_page, r2);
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
