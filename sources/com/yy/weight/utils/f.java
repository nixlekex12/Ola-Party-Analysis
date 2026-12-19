package com.yy.weight.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.span.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    @NotNull
    public static final a e = null;

    @Nullable
    private Context a;

    @Nullable
    private Resources b;
    private int c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ f a;
        final /* synthetic */ SpannableStringBuilder b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.base.callback.a<SpannableStringBuilder> e;
        final /* synthetic */ boolean f;

        b(f r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a<SpannableStringBuilder> r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r9) {
            Intrinsics.checkNotNullParameter(r9, "e");
            f r1 = this.a;
            f.f(r1, null, this.b, this.c, this.d, r1.j(), this.e);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r15) {
            Intrinsics.checkNotNullParameter(r15, "bitmap");
            if (this.f == false) goto L5;
            f.e(this.a, r15, this.b, this.c, this.d, this.e);
            return;
        L5:
            f r7 = this.a;
            f.f(r7, r15, this.b, this.c, this.d, r7.j(), this.e);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    static {
        e = new a(null);
    }

    public f() {
        this.c = w0.d(18.0f);
        this.d = R.drawable.icon_default_photo;
    }

    public f(@NotNull Context r2, @NotNull Resources r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "res");
        this.c = w0.d(18.0f);
        this.d = R.drawable.icon_default_photo;
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(Bitmap r0, f r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a r5) {
        h(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void b(Bitmap r0, f r1, Bitmap r2, SpannableStringBuilder r3, int r4, int r5, com.yy.base.callback.a r6) {
        i(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void c(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void d(SpannableStringBuilder r0) {
        p(r0);
    }

    public static final /* synthetic */ void e(f r0, Bitmap r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a r5) {
        r0.g(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void f(f r0, Bitmap r1, SpannableStringBuilder r2, int r3, int r4, int r5, com.yy.base.callback.a r6) {
        r0.v(r1, r2, r3, r4, r5, r6);
    }

    private final void g(final Bitmap r9, final SpannableStringBuilder r10, final int r11, final int r12, final com.yy.base.callback.a<SpannableStringBuilder> r13) {
        u.q(new d(r9, this, r10, r11, r12, r13));
    }

    private static final void h(final Bitmap r9, final f r10, final SpannableStringBuilder r11, final int r12, final int r13, final com.yy.base.callback.a r14) {
        Intrinsics.checkNotNullParameter(r9, "$bitmap");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$tips");
        Intrinsics.checkNotNullParameter(r14, "$callback");
        final Bitmap r2 = com.yy.base.utils.e.d(r9);
        u.W(new e(r2, r10, r9, r11, r12, r13, r14));
    }

    private static final void i(Bitmap r7, f r8, Bitmap r9, SpannableStringBuilder r10, int r11, int r12, com.yy.base.callback.a r13) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$bitmap");
        Intrinsics.checkNotNullParameter(r10, "$tips");
        Intrinsics.checkNotNullParameter(r13, "$callback");
        int r5 = r8.d;
        if (r7 != null) goto L5;
        Bitmap r1 = r9;
    L6:
        r8.v(r1, r10, r11, r12, r5, r13);
        return;
    L5:
        r1 = r7;
        goto L6
    }

    private final void k(SpannableStringBuilder r10, int r11, int r12, String r13, boolean r14, com.yy.base.callback.a<SpannableStringBuilder> r15) {
        Context r0 = this.a;
        if (r0 == null) goto L10;
        if (this.b == null) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append(r13);
        int r16 = this.c;
        r1.append(x1.v(r16, r16, false));
        String r17 = r1.toString();
        b r8 = new b(this, r10, r11, r12, r15, r14);
        int r18 = this.c;
        g.I(r0, r17, r8, r18, r18);
        return;
    L10:
        if (com.yy.base.g.f == true) goto L14;
        r15.onResponse(r10);
        return;
    L14:
        throw new IllegalArgumentException("error context == null or res == null");
    }

    public static /* synthetic */ void n(f r6, String r7, SpannableStringBuilder r8, String r9, TextView r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = false;
    L6:
        r6.m(r7, r8, r9, r10, r5);
        return;
    L5:
        r5 = r11;
        goto L6
    }

    private static final void o(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r0, "$textView");
        Intrinsics.checkNotNullParameter(r1, "$spannableString");
        r0.setText(r1);
    }

    private static final void p(SpannableStringBuilder r0) {
    }

    public static /* synthetic */ void s(f r7, String r8, String r9, SpannableStringBuilder r10, String r11, int r12, int r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r11 = "";
    L5:
        String r4 = r11;
        if ((r14 & 16) == 0) goto L8;
        int r5 = 0;
    L10:
        if ((r14 & 32) == 0) goto L12;
        int r6 = 0;
    L13:
        r7.q(r8, r9, r10, r4, r5, r6);
        return;
    L12:
        r6 = r13;
        goto L13
    L8:
        r5 = r12;
        goto L10
    }

    private final void v(Bitmap r3, SpannableStringBuilder r4, int r5, int r6, int r7, com.yy.base.callback.a<SpannableStringBuilder> r8) {
        if (r3 == null) goto L4;
        Drawable r9 = new BitmapDrawable(this.b, r3);
    L5:
        int r10 = this.c;
        r9.setBounds(0, 0, r10, r10);
        r4.setSpan(new h(r9, 2, 0.0f), r5, r6, 1);
        r8.onResponse(r4);
        return;
    L4:
        r9 = x0.e(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            ResourceUt…iconResourceId)\n        }");
        goto L5
    }

    public final int j() {
        return this.d;
    }

    public final void l(@NotNull String r9, @NotNull SpannableStringBuilder r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "key");
        Intrinsics.checkNotNullParameter(r10, "spannableString");
        if (TextUtils.isEmpty(r9) == false) goto L5;
        return;
    L5:
        String r1 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r4 = kotlin.text.h.h0(r1, r9, 0, false, 6, null);
        if (r4 >= 0) goto L8;
        return;
    L8:
        v(null, r10, r4, r4 + r9.length(), r11, new c());
    }

    public final void m(@NotNull String r12, @NotNull final SpannableStringBuilder r13, @NotNull String r14, @NotNull final TextView r15, boolean r16) {
        Intrinsics.checkNotNullParameter(r12, "key");
        Intrinsics.checkNotNullParameter(r13, "spannableString");
        Intrinsics.checkNotNullParameter(r14, "value");
        Intrinsics.checkNotNullParameter(r15, "textView");
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return;
    L5:
        String r3 = r13.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "spannableString.toString()");
        int r2 = kotlin.text.h.h0(r3, r12, 0, false, 6, null);
        if (r2 >= 0) goto L8;
        return;
    L8:
        k(r13, r2, r12.length() + r2, r14, r16, new com.yy.weight.utils.b(r15, r13));
    }

    public final void q(@NotNull String r8, @NotNull String r9, @NotNull SpannableStringBuilder r10, @NotNull String r11, int r12, int r13) {
        Intrinsics.checkNotNullParameter(r8, "replace");
        Intrinsics.checkNotNullParameter(r9, "value");
        Intrinsics.checkNotNullParameter(r10, "spannableString");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.COLOR);
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L34;
        String r1 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r0 = kotlin.text.h.h0(r1, r8, 0, false, 6, null);
        if (r0 >= 0) goto L10;
        return;
    L10:
        r10.replace(r0, r8.length() + r0, r9);
        if (r11.length() <= 0) goto L13;
        boolean r14 = true;
    L15:
        if (r14 == false) goto L17;
        r10.setSpan(new ForegroundColorSpan(i.e(r11)), r0, r9.length() + r0, 17);
    L17:
        if (r12 <= 0) goto L19;
        r10.setSpan(new AbsoluteSizeSpan(r12, true), r0, r9.length() + r0, 17);
    L19:
        if (r13 <= 0) goto L33;
        if (r13 != 1) goto L22;
        StyleSpan r15 = new StyleSpan(1);
    L30:
        r10.setSpan(r15, r0, r9.length() + r0, 17);
        return;
    L22:
        if (r13 != 2) goto L24;
        StyleSpan r16 = new StyleSpan(2);
    L28:
        r15 = r16;
        goto L30
    L24:
        if (r13 == 3) goto L26;
        r15 = new StyleSpan(0);
        goto L30
    L26:
        r16 = new StyleSpan(3);
        goto L28
    L33:
        return;
    L13:
        r14 = false;
        goto L15
    }

    public final void r(@NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull SpannableStringBuilder r14) {
        Intrinsics.checkNotNullParameter(r11, "replace");
        Intrinsics.checkNotNullParameter(r12, "value");
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullParameter(r14, "spannableString");
        s(this, r11, r12, r14, r13, 0, 0, 32, null);
    }

    @RequiresApi
    public final void t(@NotNull String r8, @NotNull String r9, @NotNull Typeface r10, @NotNull SpannableStringBuilder r11) {
        Intrinsics.checkNotNullParameter(r8, "replace");
        Intrinsics.checkNotNullParameter(r9, "value");
        Intrinsics.checkNotNullParameter(r10, "type");
        Intrinsics.checkNotNullParameter(r11, "spannableString");
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L13;
        String r1 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r0 = kotlin.text.h.h0(r1, r8, 0, false, 6, null);
        if (r0 >= 0) goto L10;
        return;
    L10:
        r11.replace(r0, r8.length() + r0, r9);
        r11.setSpan(new TypefaceSpan(r10), r0, r9.length() + r0, 17);
        return;
    }

    public final void u(int r1) {
        this.c = r1;
    }
}
