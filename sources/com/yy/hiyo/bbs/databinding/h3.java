package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.bbs.widget.PostTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class h3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final PostTextView b;

    private h3(@NonNull View r1, @NonNull PostTextView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static h3 a(@NonNull View r2) {
        PostTextView r1 = (PostTextView) androidx.viewbinding.b.a(r2, R.id.contentTv);
        if (r1 == null) goto L7;
        return new h3(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.contentTv)));
    }

    @NonNull
    public static h3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_post_text, r2);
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
