package com.yy.hiyo.channel.base.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonPickerListView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private v(@NonNull View r1, @NonNull CommonPickerListView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static v a(@NonNull View r8) {
        int r0 = R.id.timeListView;
        CommonPickerListView r4 = (CommonPickerListView) androidx.viewbinding.b.a(r8, R.id.timeListView);
        if (r4 == null) goto L13;
        r0 = R.id.timePickCancelTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.timePickCancelTv);
        if (r5 == null) goto L13;
        r0 = R.id.timePickOkTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.timePickOkTv);
        if (r6 == null) goto L13;
        r0 = R.id.timePickTitleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.timePickTitleTv);
        if (r7 == null) goto L13;
        return new v(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
