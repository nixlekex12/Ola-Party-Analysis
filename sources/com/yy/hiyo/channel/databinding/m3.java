package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class m3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final SimpleTitleBar g;

    private m3(@NonNull View r1, @NonNull YYRelativeLayout r2, @NonNull YYRelativeLayout r3, @NonNull YYTextView r4, @NonNull CommonStatusLayout r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static m3 a(@NonNull View r9) {
        int r0 = R.id.choose_bg_rl;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r9, R.id.choose_bg_rl);
        if (r4 == null) goto L15;
        r0 = R.id.default_bg_rl;
        YYRelativeLayout r5 = (YYRelativeLayout) androidx.viewbinding.b.a(r9, R.id.default_bg_rl);
        if (r5 == null) goto L15;
        r0 = R.id.in_review_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.in_review_tv);
        if (r6 == null) goto L15;
        r0 = R.id.loadingStatus;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.loadingStatus);
        if (r7 == null) goto L15;
        r0 = R.id.title_bar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.title_bar);
        if (r8 == null) goto L15;
        return new m3(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_group_chat_bg_page, r2);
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
