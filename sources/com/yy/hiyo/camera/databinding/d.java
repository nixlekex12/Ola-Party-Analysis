package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final MyTextView a;

    @NonNull
    public final MyTextView b;

    private d(@NonNull MyTextView r1, @NonNull MyTextView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static d a(@NonNull View r1) {
        if (r1 == null) goto L6;
        MyTextView r2 = (MyTextView) r1;
        return new d(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.breadcrumb_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public MyTextView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
