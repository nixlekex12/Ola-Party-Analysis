package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.camera.album.views.MyEditText;
import com.yy.hiyo.camera.album.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final MyEditText b;

    @NonNull
    public final MyEditText c;

    @NonNull
    public final MyTextView d;

    private m(@NonNull YYLinearLayout r1, @NonNull MyEditText r2, @NonNull MyEditText r3, @NonNull MyTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static m a(@NonNull View r4) {
        int r0 = R.id.save_as_extension;
        MyEditText r1 = (MyEditText) androidx.viewbinding.b.a(r4, R.id.save_as_extension);
        if (r1 == null) goto L11;
        r0 = R.id.save_as_name;
        MyEditText r2 = (MyEditText) androidx.viewbinding.b.a(r4, R.id.save_as_name);
        if (r2 == null) goto L11;
        r0 = R.id.save_as_path;
        MyTextView r3 = (MyTextView) androidx.viewbinding.b.a(r4, R.id.save_as_path);
        if (r3 == null) goto L11;
        return new m((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_save_as, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
