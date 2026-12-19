package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private v(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static v a(@NonNull View r9) {
        int r0 = R.id.agreeBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.agreeBtn);
        if (r4 == null) goto L15;
        r0 = R.id.disagreeBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.disagreeBtn);
        if (r5 == null) goto L15;
        r0 = R.id.noticeHintTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.noticeHintTv);
        if (r6 == null) goto L15;
        r0 = R.id.noticeTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.noticeTv);
        if (r7 == null) goto L15;
        r0 = R.id.titleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r8 == null) goto L15;
        return new v(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_app_policy, r2);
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
