package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;
import com.yy.hiyo.login.phone.windows.NoteContentEditText;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final PhoneCodeItem d;

    @NonNull
    public final PhoneNumberItem f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final NoteContentEditText h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final SimpleTitleBar k;

    private q(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull Barrier r3, @NonNull PhoneCodeItem r4, @NonNull PhoneNumberItem r5, @NonNull YYImageView r6, @NonNull NoteContentEditText r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull SimpleTitleBar r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static q a(@NonNull View r13) {
        int r0 = R.id.btn_query;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.btn_query);
        if (r4 == null) goto L23;
        r0 = R.id.btn_query_barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r13, R.id.btn_query_barrier);
        if (r5 == null) goto L23;
        r0 = R.id.phoneCodeItem;
        PhoneCodeItem r6 = (PhoneCodeItem) androidx.viewbinding.b.a(r13, R.id.phoneCodeItem);
        if (r6 == null) goto L23;
        r0 = R.id.phoneNumItem;
        PhoneNumberItem r7 = (PhoneNumberItem) androidx.viewbinding.b.a(r13, R.id.phoneNumItem);
        if (r7 == null) goto L23;
        r0 = R.id.query_icon;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.query_icon);
        if (r8 == null) goto L23;
        r0 = R.id.query_number;
        NoteContentEditText r9 = (NoteContentEditText) androidx.viewbinding.b.a(r13, R.id.query_number);
        if (r9 == null) goto L23;
        r0 = R.id.subtitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.subtitle);
        if (r10 == null) goto L23;
        r0 = R.id.title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.title);
        if (r11 == null) goto L23;
        r0 = R.id.titleBar;
        SimpleTitleBar r12 = (SimpleTitleBar) androidx.viewbinding.b.a(r13, R.id.titleBar);
        if (r12 == null) goto L23;
        return new q((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_search, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
