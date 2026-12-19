package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final MyTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final MyTextView d;

    private p(@NonNull YYRelativeLayout r1, @NonNull MyTextView r2, @NonNull YYImageView r3, @NonNull MyTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static p a(@NonNull View r4) {
        int r0 = R.id.list_item_details;
        MyTextView r1 = (MyTextView) androidx.viewbinding.b.a(r4, R.id.list_item_details);
        if (r1 == null) goto L11;
        r0 = R.id.list_item_icon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.list_item_icon);
        if (r2 == null) goto L11;
        r0 = R.id.list_item_name;
        MyTextView r3 = (MyTextView) androidx.viewbinding.b.a(r4, R.id.list_item_name);
        if (r3 == null) goto L11;
        return new p((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.filepicker_list_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
