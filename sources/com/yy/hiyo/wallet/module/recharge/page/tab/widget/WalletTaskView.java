package com.yy.hiyo.wallet.module.recharge.page.tab.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.databinding.v0;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WalletTaskView extends YYConstraintLayout {

    @NotNull
    private final v0 d;

    public static final class a implements g.d {
        final /* synthetic */ WalletTaskView a;
        final /* synthetic */ SpannableStringBuilder b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.base.callback.a<SpannableStringBuilder> e;

        a(WalletTaskView r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a<SpannableStringBuilder> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r9) {
            Intrinsics.checkNotNullParameter(r9, "e");
            WalletTaskView.t3(this.a, null, this.b, this.c, this.d, R.drawable.icon_diamond, this.e);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r9) {
            Intrinsics.checkNotNullParameter(r9, "bitmap");
            WalletTaskView.t3(this.a, r9, this.b, this.c, this.d, R.drawable.icon_diamond, this.e);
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

    public WalletTaskView(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        v0 r7 = v0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …askGuideBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.wallet_shape_bg_task);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = v0.c(r8, this, true);
        goto L7
    }

    public WalletTaskView(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        v0 r8 = v0.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context, …askGuideBinding::inflate)");
        this.d = r8;
        setBackgroundResource(R.drawable.wallet_shape_bg_task);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = v0.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(com.yy.hiyo.wallet.module.recharge.bean.a r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        w3(r0, r1, r2);
    }

    public static final /* synthetic */ void t3(WalletTaskView r0, Bitmap r1, SpannableStringBuilder r2, int r3, int r4, int r5, com.yy.base.callback.a r6) {
        r0.z3(r1, r2, r3, r4, r5, r6);
    }

    private final void u3(SpannableStringBuilder r10, int r11, int r12, String r13, com.yy.base.callback.a<SpannableStringBuilder> r14) {
        Context r0 = getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append(r13);
        int r15 = com.yy.appbase.f.u;
        r1.append(x1.v(r15, r15, false));
        g.I(r0, r1.toString(), new a(this, r10, r11, r12, r14), r15, r15);
    }

    private final void v3(String r14, final SpannableStringBuilder r15, String r16, final TextView r17) {
        if (TextUtils.isEmpty(r14) == false) goto L5;
        return;
    L5:
        String r1 = r15.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r9 = h.h0(r1, r14, 0, false, 6, null);
        if (r9 >= 0) goto L8;
        return;
    L8:
        u3(r15, r9, r9 + r14.length(), r16, new f(r17, r15));
    }

    private static final void w3(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r0, "$textView");
        Intrinsics.checkNotNullParameter(r1, "$spannableString");
        r0.setText(r1);
    }

    private static final void y3(com.yy.hiyo.wallet.module.recharge.bean.a r1, View r2) {
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L7;
        i0 r4 = (i0) r3.U(i0.class);
        if (r4 == null) goto L7;
        r4.nO(r1.c());
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129186").p("function_id", "my_wallet_jump_click"));
    }

    private final void z3(Bitmap r3, SpannableStringBuilder r4, int r5, int r6, int r7, com.yy.base.callback.a<SpannableStringBuilder> r8) {
        if (r3 == null) goto L4;
        Drawable r9 = new BitmapDrawable(this.d.d.getResources(), r3);
    L5:
        int r10 = com.yy.appbase.f.u;
        r9.setBounds(0, 0, r10, r10);
        r4.setSpan(new com.yy.weight.span.h(r9, 2, 0.0f), r5, r6, 1);
        r8.onResponse(r4);
        return;
    L4:
        r9 = x0.e(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            ResourceUt…iconResourceId)\n        }");
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@Nullable final com.yy.hiyo.wallet.module.recharge.bean.a r6) {
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        com.yy.weight.extensions.k.Y(this);
    L11:
        if (r6 == null) goto L20;
        String r3 = r6.c();
        if (r3 == null) goto L20;
        if (r3.length() <= 0) goto L17;
        boolean r4 = true;
    L18:
        if (r4 != true) goto L20;
        boolean r5 = true;
    L21:
        if (r5 == false) goto L23;
        YYImageView r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mIvRightArrow");
        com.yy.weight.extensions.k.Y(r7);
        setOnClickListener(new e(r6));
    L23:
        Map<String, String> r8 = null;
        if (r6 == null) goto L26;
        String r9 = r6.b();
    L27:
        SpannableStringBuilder r10 = new SpannableStringBuilder(r9);
        if (r6 == null) goto L30;
        r8 = r6.a();
    L30:
        if (r8 != null) goto L32;
    L35:
        if (r0 == true) goto L40;
        Intrinsics.e(r6);
        Iterator<Map.Entry<String, String>> r11 = r6.a().entrySet().iterator();
    L38:
        if (r11.hasNext() == false) goto L40;
        Map.Entry<String, String> r1 = r11.next();
        String r12 = '{' + r1.getKey() + '}';
        String r13 = r1.getValue();
        YYTextView r14 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.mTvContent");
        v3(r12, r10, r13, r14);
    L40:
        this.d.d.setText(r10);
        return;
    L32:
        if (r8.isEmpty() == true) goto L35;
        r0 = false;
        goto L35
    L26:
        r9 = null;
        goto L27
    L17:
        r4 = false;
    L20:
        r5 = false;
        goto L21
    L10:
        com.yy.weight.extensions.k.E(this);
        goto L11
    L5:
        if (r6.d() != true) goto L7;
        r2 = true;
        goto L8
    }
}
