package com.yy.im.recharge.paylevel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.span.h;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends YYLinearLayout {

    @Nullable
    private final Context a;

    @Nullable
    private final b.a b;
    private YYTextView c;

    public static final class a implements g.d {
        final /* synthetic */ e a;
        final /* synthetic */ SpannableStringBuilder b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.base.callback.a<SpannableStringBuilder> e;

        a(e r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a<SpannableStringBuilder> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r9) {
            Intrinsics.checkNotNullParameter(r9, "e");
            e.u(this.a, null, this.b, this.c, this.d, R.drawable.img_received_failed, this.e);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r9) {
            Intrinsics.checkNotNullParameter(r9, "bitmap");
            e.u(this.a, r9, this.b, this.c, this.d, R.drawable.img_received_failed, this.e);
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

    public e(@Nullable Context r1, @Nullable b.a r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        initView();
    }

    private static final void A(e r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$spannableString");
        YYTextView r3 = r0.c;
        if (r3 != null) goto L5;
        Intrinsics.x("mTextView");
        r3 = null;
    L5:
        r3.setText(r1);
    }

    private static final void B(e r0, com.yy.im.recharge.bean.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$description");
        b.a r3 = r0.b;
        if (r3 == null) goto L6;
        r3.a(r1.b());
        return;
    }

    private final void C(Bitmap r3, SpannableStringBuilder r4, int r5, int r6, int r7, com.yy.base.callback.a<SpannableStringBuilder> r8) {
        if (r3 == null) goto L7;
        YYTextView r0 = this.c;
        if (r0 != null) goto L6;
        Intrinsics.x("mTextView");
        r0 = null;
    L6:
        Drawable r9 = new BitmapDrawable(r0.getResources(), r3);
    L8:
        int r10 = f.u;
        r9.setBounds(0, 0, r10, r10);
        r4.setSpan(new h(r9, 2, 0.0f), r5, r6, 1);
        r8.onResponse(r4);
        return;
    L7:
        r9 = x0.e(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            ResourceUt…iconResourceId)\n        }");
        goto L8
    }

    private final void initView() {
        YYTextView r0 = new YYTextView(this.a);
        this.c = r0;
        addView(r0, -1, -2);
        YYTextView r1 = this.c;
        YYTextView r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mTextView");
        r1 = null;
    L5:
        r1.setGravity(16);
        YYTextView r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("mTextView");
        r3 = null;
    L8:
        r3.setPadding(w0.d(15.0f), w0.d(2.0f), w0.d(15.0f), w0.d(2.0f));
        YYTextView r4 = this.c;
        if (r4 != null) goto L11;
        Intrinsics.x("mTextView");
        r4 = null;
    L11:
        r4.setBackgroundColor(i.e("#fff4da"));
        YYTextView r5 = this.c;
        if (r5 != null) goto L14;
        Intrinsics.x("mTextView");
    L15:
        r2.setTextColor(x0.b(R.color.black));
        return;
    L14:
        r2 = r5;
        goto L15
    }

    public static /* synthetic */ void r(e r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        A(r0, r1, r2);
    }

    public static /* synthetic */ void s(e r0, com.yy.im.recharge.bean.b r1, View r2) {
        B(r0, r1, r2);
    }

    public static final /* synthetic */ void u(e r0, Bitmap r1, SpannableStringBuilder r2, int r3, int r4, int r5, com.yy.base.callback.a r6) {
        r0.C(r1, r2, r3, r4, r5, r6);
    }

    private final void z(SpannableStringBuilder r9, int r10, int r11, String r12, com.yy.base.callback.a<SpannableStringBuilder> r13) {
        g.H(this.a, r12, new a(this, r9, r10, r11, r13));
    }

    @Nullable
    public final b.a getMCallback() {
        return this.b;
    }

    @Nullable
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull final com.yy.im.recharge.bean.b r12) {
        Intrinsics.checkNotNullParameter(r12, "description");
        final SpannableStringBuilder r7 = new SpannableStringBuilder(r12.a());
        if ((!r12.d().isEmpty()) == false) goto L16;
        Iterator<com.yy.im.recharge.bean.a> r0 = r12.d().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        com.yy.im.recharge.bean.a r8 = r0.next();
        String r9 = r8.b();
        String r10 = r8.c();
        if (TextUtils.isEmpty(r9) == true) goto L6;
        if (TextUtils.isEmpty(r10) == true) goto L6;
        int r1 = kotlin.text.h.h0(r7, r9, 0, false, 6, null);
        if (r1 < 0) goto L6;
        r7.replace(r1, r9.length() + r1, r10);
        r7.setSpan(new ForegroundColorSpan(i.e(r8.a())), r1, r10.length() + r1, 17);
    L16:
        Iterator<Map.Entry<String, String>> r2 = r12.c().entrySet().iterator();
    L18:
        if (r2.hasNext() == false) goto L26;
        Map.Entry<String, String> r3 = r2.next();
        String r11 = r3.getKey();
        String r13 = r3.getValue();
        if (TextUtils.isEmpty(r11) == true) goto L18;
        int r4 = kotlin.text.h.h0(r7, r11, 0, false, 6, null);
        if (r4 < 0) goto L18;
        z(r7, r4, r4 + r11.length(), r13, new c(this, r7));
        goto L18
    L26:
        YYTextView r5 = this.c;
        if (r5 != null) goto L29;
        Intrinsics.x("mTextView");
        r5 = null;
    L29:
        r5.setText(r7);
        setOnClickListener(new d(this, r12));
    }
}
