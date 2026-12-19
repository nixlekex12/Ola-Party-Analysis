package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class PasswordPage extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.w a;

    @NotNull
    private final kotlin.j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PasswordPage a;

        public a(PasswordPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PasswordPage.uc(this.a);
        }
    }

    @JvmOverloads
    public PasswordPage(@NotNull final Context r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.w r9 = com.joyy.hido.setting.databinding.w.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Acc…tySetPwdBinding::inflate)");
        this.a = r9;
        this.b = kotlin.k.b(new PasswordPage$shakeAnim$2(r6));
        PasswordBlockView r0 = r9.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pwdEditText0");
        PasswordBlockView r3 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.pwdEditText1");
        xc("0-1", r0, r3);
        PasswordBlockView r1 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pwdEditText1");
        PasswordBlockView r4 = r9.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.pwdEditText2");
        xc("1-2", r1, r4);
        PasswordBlockView r5 = r9.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.pwdEditText2");
        PasswordBlockView r10 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.pwdEditText3");
        xc("2-3", r5, r10);
        PasswordBlockView r11 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.pwdEditText3");
        PasswordBlockView r12 = r9.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.pwdEditText4");
        xc("3-4", r11, r12);
        PasswordBlockView r13 = r9.h;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.pwdEditText4");
        PasswordBlockView r14 = r9.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.pwdEditText5");
        xc("4-5", r13, r14);
        Iterator<PasswordBlockView> r15 = wc().iterator();
    L9:
        if (r15.hasNext() == false) goto L11;
        PasswordBlockView r16 = r15.next();
        r16.setInputEnable(false);
        r16.setOnOverlapClick(new PasswordPage$1$1(this));
        goto L9
    L11:
        this.a.c.setInputEnable(true);
        postDelayed(new a(this), 500);
        setOnClickListener(new i(r6));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r17 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r9 = com.joyy.hido.setting.databinding.w.c(r17, this, true);
        goto L7
    }

    public /* synthetic */ PasswordPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final boolean Ac(String r4, PasswordBlockView r5, final PasswordBlockView r6, PasswordPage r7, View r8, int r9, KeyEvent r10) {
        Intrinsics.checkNotNullParameter(r4, "$tag");
        Intrinsics.checkNotNullParameter(r5, "$nextEditText");
        Intrinsics.checkNotNullParameter(r6, "$editText");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", r4 + ", right, onEditKeyListener: " + r5.hashCode() + ", " + r9 + ", " + r10, new Object[0]);
        if (r9 == 67) goto L5;
    L16:
        return false;
    L5:
        if (r10.getAction() != 0) goto L16;
        Editable r11 = r5.getText();
        if (r11 == null) goto L9;
        Integer r12 = Integer.valueOf(r11.length());
    L11:
        if (CommonExtensionsKt.o(r12) != 0) goto L16;
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", r4 + ", right, onKey: delete, view " + r8.hashCode() + ", block " + r5.hashCode(), new Object[0]);
        Editable r13 = r6.getText();
        if (r13 == null) goto L15;
        r13.clear();
    L15:
        r5.setInputEnable(false);
        r6.setInputEnable(true);
        r7.post(new l(r6));
        goto L16
    L9:
        r12 = null;
        goto L11
    }

    private static final void Bc(PasswordBlockView r1) {
        Intrinsics.checkNotNullParameter(r1, "$editText");
        r1.mc();
    }

    private final void Cc() {
        Iterator<PasswordBlockView> r0 = wc().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        PasswordBlockView r1 = r0.next();
        if (r1.getInputEnable() == false) goto L4;
        r1.mc();
        goto L4
    }

    public static /* synthetic */ void gc(View r0) {
        setFindPwdVisible$lambda$6(r0);
    }

    private final String getPwd() {
        return kotlin.sequences.k.v(kotlin.sequences.k.x(wc(), AnonymousClass1.INSTANCE), "", null, null, 0, null, null, 62, null);
    }

    private final Animation getShakeAnim() {
        return (Animation) this.b.getValue();
    }

    public static /* synthetic */ void hc(Context r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ boolean jc(String r0, PasswordBlockView r1, PasswordBlockView r2, PasswordPage r3, View r4, int r5, KeyEvent r6) {
        return Ac(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void lc(PasswordBlockView r0) {
        Bc(r0);
    }

    private static final void mc(Context r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        com.yy.base.utils.a0.a((Activity) r0);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.w pc(PasswordPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ String qc(PasswordPage r0) {
        return r0.getPwd();
    }

    private static final void setFindPwdVisible$lambda$6(View r2) {
        ((com.joyy.hiyo.setting.security.password.b) ServiceManagerProxy.getService(com.joyy.hiyo.setting.security.password.b.class)).Cs();
        com.joyy.hiyo.setting.a.b("securitypassword_verify_pg_forget_click", null, 2, null);
    }

    public static final /* synthetic */ void uc(PasswordPage r0) {
        r0.Cc();
    }

    private final Sequence<PasswordBlockView> wc() {
        LinearLayoutCompat r0 = this.a.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pwdLayout");
        return kotlin.sequences.k.y(com.yy.weight.extensions.l.b(r0), PasswordPage$allEditBlock$1.INSTANCE);
    }

    private final void xc(final String r2, final PasswordBlockView r3, final PasswordBlockView r4) {
        r3.lc(new PasswordPage$chainEditText$1(r2, r3, r4));
        r4.setOnEditKeyListener(new k(r2, r4, r3, this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setFindPwdVisible(boolean r4) {
        YYTextView r0 = this.a.b;
        int r2 = 8;
        r0.setPaintFlags(r0.getPaintFlags() | 8);
        YYTextView r1 = this.a.b;
        if (r4 == false) goto L5;
        r2 = 0;
    L5:
        r1.setVisibility(r2);
        this.a.b.setOnClickListener(new j());
    }

    public final void setNext(@NotNull final Function1<? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "next");
        this.a.i.lc(new C39711(this, r3));
    }

    public final void setPwdErrorTips(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "tips");
        com.yy.base.logger.m.l("AccountSecurity.PasswordPage", "setPwdErrorTips: " + r5, new Object[0]);
        TextView r0 = this.a.j;
        if (r5.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        int r3 = 0;
    L9:
        r0.setVisibility(r3);
        this.a.j.setText(r5);
        if (r5.length() <= 0) goto L12;
        boolean r6 = true;
    L13:
        if (r6 == false) goto L26;
        Iterator<PasswordBlockView> r7 = wc().iterator();
    L16:
        if (r7.hasNext() == false) goto L21;
        PasswordBlockView r1 = r7.next();
        Editable r4 = r1.getText();
        if (r4 == null) goto L20;
        r4.clear();
    L20:
        r1.setInputEnable(false);
        goto L16
    L21:
        this.a.c.setInputEnable(true);
        this.a.c.mc();
        this.a.j.startAnimation(getShakeAnim());
        return;
    L26:
        return;
    L12:
        r6 = false;
        goto L13
    L8:
        r3 = 4;
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    public final void setTips(int r2) {
        this.a.l.setText(x0.k(r2));
    }
}
