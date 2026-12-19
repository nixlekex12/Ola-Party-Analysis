package com.joyy.hiyo.setting.security.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.login.security.setting.BindItem;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class OtherBindStatusView extends YYLinearLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.o a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            r0[LoginTypeData.GOOGLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[LoginTypeData.FACEBOOK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[LoginTypeData.TIKTOK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @JvmOverloads
    public OtherBindStatusView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.o r7 = com.joyy.hido.setting.databinding.o.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…ndStatusBinding::inflate)");
        this.a = r7;
        this.b = kotlin.k.b(OtherBindStatusView$service$2.INSTANCE);
        this.c = kotlin.k.b(OtherBindStatusView$uiService$2.INSTANCE);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.o.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ OtherBindStatusView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void A(final BindItem r3) {
        ((com.yy.hiyo.login.security.setting.c) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.c.class)).Mg(r3, new OtherBindStatusView$requestUserInfo$1(this, r3));
    }

    private static final void B(OtherBindStatusView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Context r2 = r0.getContext();
        if ((r2 instanceof Activity) == false) goto L5;
        Activity r3 = (Activity) r2;
    L6:
        if (r3 == null) goto L9;
        r3.onBackPressed();
        return;
    L9:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void C(OtherBindStatusView r0, BindItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        if (r0.getService().M().getHasBindPhone() == false) goto L5;
        r0.getUiService().jo(r1);
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("thirdparty_unbind_click").p("thirdparty_type", com.joyy.hiyo.setting.a.d(r1.getType()));
        Intrinsics.checkNotNullExpressionValue(r3, "obtain()\n               ….toHiidoThirdpartyType())");
        com.yy.appbase.extensions.e.b(r3);
        return;
    L5:
        r0.D();
        goto L6
    }

    private final void D() {
        String r1 = x0.k(R.string.tips_security_account_other_unbind_dialog_msg);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…_other_unbind_dialog_msg)");
        String r2 = x0.k(R.string.tips_security_account_other_unbind_dialog_btn_bind);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_…r_unbind_dialog_btn_bind)");
        Function0<Unit> r3 = new OtherBindStatusView$showBindPhoneDialog$dialog$1(this);
        String r4 = x0.k(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.cancel)");
        u r9 = new u(r1, r2, r3, r4, new OtherBindStatusView$showBindPhoneDialog$dialog$2(this), false, 32, null);
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r9.e(r0);
    }

    private final com.yy.hiyo.login.security.setting.c getService() {
        return (com.yy.hiyo.login.security.setting.c) this.b.getValue();
    }

    private final com.yy.hiyo.login.security.setting.d getUiService() {
        return (com.yy.hiyo.login.security.setting.d) this.c.getValue();
    }

    public static /* synthetic */ void r(OtherBindStatusView r0, BindItem r1, View r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void s(OtherBindStatusView r0, View r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.o u(OtherBindStatusView r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.login.security.setting.d z(OtherBindStatusView r0) {
        return r0.getUiService();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull final BindItem r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        this.a.f.setLeftTitle(r11.getTitle());
        this.a.f.setNavOnClickListener(new v(this));
        this.a.b.setOnClickListener(new w(this, r11));
        int r0 = a.a[r11.getType().ordinal()];
        if (r0 != 1) goto L5;
        com.yy.hiyo.dyres.inner.d r1 = com.joyy.hido.setting.a.b;
    L12:
        if (r1 == null) goto L14;
        DyResLoader.a.f(this.a.c, r1);
    L14:
        A(r11);
        this.a.b.setActivated(false);
        float r2 = 24;
        this.a.b.setText(IChainSpan.DefaultImpls.a(ChainSpan.b.c(ChainSpan.h, null, 1, null), x0.e(R.drawable.icon_unbind_other_account), com.yy.weight.span.d.a(w0.d(r2), w0.d(r2)), com.yy.weight.span.c.f(), false, 8, null).d().append(x0.k(R.string.tips_security_account_other_unbind)).l());
        return;
    L5:
        if (r0 != 2) goto L7;
        r1 = com.joyy.hido.setting.a.a;
        goto L12
    L7:
        if (r0 == 3) goto L9;
        r1 = null;
        goto L12
    L9:
        r1 = com.joyy.hido.setting.a.d;
        goto L12
    }
}
