package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;
import com.yy.hiyo.login.phone.views.PhoneNumberItem;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final LinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final PhoneCodeItem c;

    @NonNull
    public final PhoneNumberItem d;

    @NonNull
    public final View f;

    private l(@NonNull LinearLayout r1, @NonNull YYTextView r2, @NonNull PhoneCodeItem r3, @NonNull PhoneNumberItem r4, @NonNull View r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l a(@NonNull View r8) {
        int r0 = R.id.nextBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.nextBtn);
        if (r4 == null) goto L13;
        r0 = R.id.phoneCodeItem;
        PhoneCodeItem r5 = (PhoneCodeItem) androidx.viewbinding.b.a(r8, R.id.phoneCodeItem);
        if (r5 == null) goto L13;
        r0 = R.id.phoneNumItem;
        PhoneNumberItem r6 = (PhoneNumberItem) androidx.viewbinding.b.a(r8, R.id.phoneNumItem);
        if (r6 == null) goto L13;
        r0 = R.id.space;
        View r7 = androidx.viewbinding.b.a(r8, R.id.space);
        if (r7 == null) goto L13;
        return new l((LinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others_step_three, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public LinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
