package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.Space;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.databinding.r;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.weight.edit.FixEditTextView;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class DiyGiftInputView extends YYConstraintLayout {

    @NotNull
    private final r d;
    private boolean f;
    private int g;

    @Nullable
    private Function1<? super String, Unit> h;

    @Nullable
    private i i;
    private float j;

    public static final class a implements TextWatcher {
        final /* synthetic */ DiyGiftInputView a;

        a(DiyGiftInputView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            DiyGiftInputView.w3(this.a);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ DiyGiftInputView a;

        b(DiyGiftInputView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.d("DiyGiftInputView", "setBgUrl error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L8;
            i r0 = DiyGiftInputView.t3(this.a);
            if (r0 == null) goto L7;
            r0.e(r3);
        L7:
            DiyGiftInputView r1 = this.a;
            DiyGiftInputView.v3(r1, r3, r1.getText());
            return;
        L8:
            m.d("DiyGiftInputView", "setBgUrl load svga error!", new Object[0]);
        }
    }

    @JvmOverloads
    public DiyGiftInputView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        r r8 = r.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tContentBinding::inflate)");
        this.d = r8;
        this.g = 70;
        if (p1.k("zh", SystemUtils.f()) == false) goto L10;
        this.g = 30;
    L10:
        InputFilter r9 = p1.i();
        r8.i.setFilters(new InputFilter[]{r9, new InputFilter.LengthFilter(this.g)});
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = r.b(r10, this);
        goto L7
    }

    private final void B3() {
        a r0 = new a(this);
        FixEditTextView r1 = this.d.i;
        r1.addTextChangedListener(r0);
        r1.setInputType(131072);
        r1.setHorizontallyScrolling(false);
        r1.setSingleLine(false);
        k.k(this.d.c, 0, new DiyGiftInputView$initListener$2(this), 1, null);
    }

    private final void C3() {
        i r0 = this.i;
        if (r0 == null) goto L28;
        String r3 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r1 = r0.b();
    L8:
        if (r1 == null) goto L28;
        i r2 = this.i;
        if (r2 == null) goto L13;
        z r4 = r2.a();
    L14:
        if (r4 == null) goto L17;
        i r5 = this.i;
        Intrinsics.e(r5);
        z r6 = r5.a();
        Intrinsics.e(r6);
        H3(r6, getText());
        return;
    L17:
        i r7 = this.i;
        if (r7 == null) goto L22;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r8 = r7.b();
        if (r8 == null) goto L22;
        r3 = r8.c();
    L22:
        String r9 = r3;
        if (TextUtils.isEmpty(r9) == false) goto L26;
        m.d("DiyGiftInputView", "updatePartKeys svga error!", new Object[0]);
        return;
    L26:
        Intrinsics.e(r9);
        com.yy.appbase.resource.file.e r10 = new com.yy.appbase.resource.file.e(r9, "", null, -1, null, 16, null);
        this.d.d.setLoops(0);
        ResPersistUtils.l(this.d.d, ResPersistUtils.Dir.GIFT_SVGA, r10, new b(this));
        return;
    L13:
        r4 = null;
        goto L14
    L7:
        r1 = null;
    L28:
        m.d("DiyGiftInputView", "updatePartKeys error!", new Object[0]);
    }

    private final void D3(final z r14, final String r15) {
        final SVGADynamicEntity r7 = new SVGADynamicEntity();
        i r0 = this.i;
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r1 = r0.b();
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        final String r6 = r2;
        final Ref$BooleanRef r8 = new Ref$BooleanRef();
        com.yy.appbase.user.c.a.a(com.yy.appbase.account.b.n(), new DiyGiftInputView$setAllSVGADrawable$1(this, r8, r15, r14, r7, r6));
        if (r8.element == false) goto L11;
        this.d.d.setImageDrawable(new com.opensource.svgaplayer.h(r14, r7));
    L11:
        this.d.d.G(r14.w() - 1, false);
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void H3(z r14, String r15) {
        i r0 = this.i;
        String r1 = null;
        if (r0 == null) goto L7;
        List<String> r2 = r0.c();
        if (r2 == null) goto L7;
        Boolean r3 = Boolean.valueOf(r2.contains("diy_text"));
    L9:
        if (com.yy.appbase.extension.a.a(r3) == true) goto L12;
        return;
    L12:
        if ((this.d.d.getDrawable() instanceof com.opensource.svgaplayer.h) == false) goto L22;
        i r4 = this.i;
        if (r4 == null) goto L18;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r5 = r4.b();
        if (r5 == null) goto L18;
        r1 = r5.a();
    L18:
        String r8 = r1;
        Drawable r6 = this.d.d.getDrawable();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.opensource.svgaplayer.SVGADrawable");
        com.opensource.svgaplayer.h r7 = (com.opensource.svgaplayer.h) r6;
        if (TextUtils.isEmpty(r15) == false) goto L21;
        r15 = x0.k(R.string.diy_gift_panel_text_hint);
    L21:
        String r9 = r15;
        SVGADynamicEntity r10 = r7.e();
        Intrinsics.checkNotNullExpressionValue(r9, "realText");
        com.yy.weight.extensions.b.f(r14, r10, r9, "diy_text", null, 12.0f, r8, null, 0.0f, CrashConfig.DEFAULT_MAX_NO_OF_LINES, null);
        this.d.d.setImageDrawable(r7);
        this.d.d.invalidate();
        return;
    L22:
        D3(r14, r15);
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void J3(int r3) {
        if ((this.d.c.getTag() instanceof Integer) == true) goto L5;
    L7:
        this.d.c.setTag(Integer.valueOf(r3));
        this.d.c.setImageResource(r3);
        return;
    L5:
        if (Intrinsics.c(this.d.c.getTag(), Integer.valueOf(r3)) == false) goto L7;
    }

    @SuppressLint({"SetTextI18n"})
    private final void K3() {
        Editable r0 = this.d.i.getText();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
    L7:
        y3(r1);
        i r2 = this.i;
        if (r2 == null) goto L13;
        z r3 = r2.a();
        if (r3 == null) goto L14;
        H3(r3, r1);
        return;
    L14:
        return;
    L13:
        return;
    L6:
        r1 = "";
        goto L7
    }

    private final float getLimitNickWidth() {
        float r0 = this.j;
        if (r0 <= 0.0f) goto L6;
        return r0;
    L6:
        if (this.d.d.getWidth() <= 0) goto L8;
        float r1 = w0.k(this.d.d.getWidth());
    L9:
        float r2 = (r1 * 20.0f) / 72.0f;
        this.j = r2;
        return r2;
    L8:
        r1 = 331.0f;
        goto L9
    }

    public static final /* synthetic */ float r3(DiyGiftInputView r0) {
        return r0.getLimitNickWidth();
    }

    public static final /* synthetic */ Function1 s3(DiyGiftInputView r0) {
        return r0.h;
    }

    public static final /* synthetic */ i t3(DiyGiftInputView r0) {
        return r0.i;
    }

    public static final /* synthetic */ r u3(DiyGiftInputView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void v3(DiyGiftInputView r0, z r1, String r2) {
        r0.D3(r1, r2);
    }

    public static final /* synthetic */ void w3(DiyGiftInputView r0) {
        r0.K3();
    }

    @SuppressLint({"SetTextI18n"})
    private final void y3(String r7) {
        if (r7.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        YYTextView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.diyGiftContentLimitTv");
        k.E(r1);
        J3(R.drawable.icon_diy_gift_input_logo_default);
    L15:
        if (r7.length() != this.g) goto L17;
        YYTextView r2 = this.d.f;
        int r3 = com.yy.base.utils.i.e("#FF6166");
    L18:
        r2.setTextColor(r3);
        YYTextView r4 = this.d.f;
        StringBuilder r5 = new StringBuilder();
        r5.append(r7.length());
        r5.append('/');
        r5.append(this.g);
        r4.setText(r5.toString());
        if (this.f == false) goto L22;
        this.f = false;
        z3();
        return;
    L22:
        return;
    L17:
        r2 = this.d.f;
        r3 = x0.b(R.color.color_99ffffff);
        goto L18
    L10:
        if (r7.length() != this.g) goto L12;
        YYTextView r6 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.diyGiftContentLimitTv");
        k.Y(r6);
        YYTextView r8 = this.d.f;
        int r9 = com.yy.base.utils.i.e("#FF6166");
    L13:
        r8.setTextColor(r9);
        J3(R.drawable.icon_diy_gift_input_logo);
        goto L15
    L12:
        YYTextView r10 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.diyGiftContentLimitTv");
        k.Y(r10);
        r8 = this.d.f;
        r9 = x0.b(R.color.color_white_50);
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    private final void z3() {
        if (this.f == false) goto L5;
        YYConstraintLayout r0 = this.d.h;
        int r1 = R.drawable.bg_color_ff6166_4dp;
    L6:
        r0.setBackgroundResource(r1);
        return;
    L5:
        r0 = this.d.h;
        r1 = R.color.color_black_4D;
        goto L6
    }

    @NotNull
    public final EditText getEditText() {
        FixEditTextView r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.diyGiftContentTv");
        return r0;
    }

    @NotNull
    public final String getText() {
        Editable r0 = this.d.i.getText();
        if (r0 == null) goto L8;
        String r1 = r0.toString();
        if (r1 == null) goto L8;
        String r2 = kotlin.text.h.f1(r1).toString();
        if (r2 == null) goto L8;
        return r2;
    L8:
        return "";
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setInputViewVisible(boolean r3) {
        if (r3 == false) goto L5;
        Space r4 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.diyGiftContentSpace");
        k.Y(r4);
        YYConstraintLayout r5 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.diyGiftContentTextLy");
        k.Y(r5);
        return;
    L5:
        Space r6 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.diyGiftContentSpace");
        k.E(r6);
        YYConstraintLayout r7 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.diyGiftContentTextLy");
        k.E(r7);
    }

    public final void setLimitStyle(boolean r1) {
        this.f = r1;
        z3();
    }

    public final void setOnInputButtonClick(@NotNull Function1<? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.h = r2;
    }

    public final void setPropsPart(@NotNull GetPropsPartsResult.PropsPart r10) {
        Intrinsics.checkNotNullParameter(r10, "part");
        i r0 = this.i;
        if (r0 == null) goto L5;
        GetPropsPartsResult.PropsPart r1 = r0.d();
    L6:
        boolean r2 = false;
        if (Intrinsics.c(r1, r10) == false) goto L10;
        m.l("DiyGiftInputView", "setPropsPart return!", new Object[0]);
        return;
    L10:
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.d r3 = com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g.e(r10.getExpand());
        if (r3 == null) goto L13;
        String r4 = r3.b();
    L14:
        if (r4 != null) goto L16;
    L17:
        r2 = true;
    L18:
        if (r2 == true) goto L23;
        if (r3 == null) goto L23;
        String r5 = r3.b();
        if (r5 == null) goto L23;
        List r6 = kotlin.text.h.J0(r5, new String[]{"#"}, false, 0, 6, null);
    L24:
        this.i = new i(r10, r3, r6, null);
        C3();
        com.yy.base.imageloader.g.C(this.d.b, r10.getImg(), 331, 331);
        return;
    L23:
        r6 = null;
        goto L24
    L16:
        if (r4.length() != 0) goto L18;
    L13:
        r4 = null;
        goto L14
    L5:
        r1 = null;
        goto L6
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.d.i.setText(r2);
        y3(r2);
        C3();
    }
}
