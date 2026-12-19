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
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final MyEditText b;

    @NonNull
    public final MyTextView c;

    @NonNull
    public final MyEditText d;

    @NonNull
    public final MyTextView f;

    private l(@NonNull YYLinearLayout r1, @NonNull MyEditText r2, @NonNull MyTextView r3, @NonNull MyEditText r4, @NonNull MyTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l a(@NonNull View r8) {
        int r0 = R.id.rename_item_extension;
        MyEditText r4 = (MyEditText) androidx.viewbinding.b.a(r8, R.id.rename_item_extension);
        if (r4 == null) goto L13;
        r0 = R.id.rename_item_extension_label;
        MyTextView r5 = (MyTextView) androidx.viewbinding.b.a(r8, R.id.rename_item_extension_label);
        if (r5 == null) goto L13;
        r0 = R.id.rename_item_name;
        MyEditText r6 = (MyEditText) androidx.viewbinding.b.a(r8, R.id.rename_item_name);
        if (r6 == null) goto L13;
        r0 = R.id.rename_item_path;
        MyTextView r7 = (MyTextView) androidx.viewbinding.b.a(r8, R.id.rename_item_path);
        if (r7 == null) goto L13;
        return new l((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_rename_item, r3, false);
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
