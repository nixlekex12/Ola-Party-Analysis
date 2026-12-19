package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private d(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d a(@NonNull View r4) {
        int r0 = R.id.ivClose;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.ivClose);
        if (r1 == null) goto L11;
        r0 = R.id.tvContent;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvContent);
        if (r2 == null) goto L11;
        r0 = R.id.tvTitle;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvTitle);
        if (r3 == null) goto L11;
        return new d((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_whatsapp_notice_dialog, r3, false);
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
