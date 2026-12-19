package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hido.setting.databinding.d0;
import com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityServiceKt;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.security.setting.BindItem;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SetSecurityPasswordItemView extends YYLinearLayout {

    @NotNull
    private final d0 a;

    @JvmOverloads
    public SetSecurityPasswordItemView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        d0 r7 = d0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Set…ItemViewBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = d0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ SetSecurityPasswordItemView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull BindItem r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.a.c.setImageDrawable(AccountSecurityServiceKt.f(r6.getType()));
        this.a.b.setText(AccountSecurityServiceKt.i(r6.getType()));
        boolean r1 = true;
        if (r6.getAvatar().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        CircleImageView r2 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.icon");
        com.yy.weight.extensions.k.q(r2, r6.getAvatar(), 36, 36);
        CircleImageView r3 = this.a.d;
    L9:
        r3.setImageDrawable(AccountSecurityServiceKt.f(r6.getType()));
        if (r6.getUserName().length() > 0) goto L13;
        r1 = false;
    L13:
        if (r1 == false) goto L17;
        YYTextView r4 = this.a.b;
        String r7 = r6.getUserName();
    L15:
        r4.setText(r7);
        return;
    L17:
        if (r6.getType() != LoginTypeData.PHONE) goto L19;
        r4 = this.a.b;
        r7 = r6.getPhoneNum();
        goto L15
    L19:
        r4 = this.a.b;
        r7 = AccountSecurityServiceKt.i(r6.getType());
        goto L15
    L8:
        r3 = this.a.c;
        goto L9
    L5:
        r0 = false;
        goto L6
    }
}
