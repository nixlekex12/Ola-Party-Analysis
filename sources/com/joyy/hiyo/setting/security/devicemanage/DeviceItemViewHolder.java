package com.joyy.hiyo.setting.security.devicemanage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountDevice;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class DeviceItemViewHolder extends BaseItemBinder.ViewHolder<AccountDevice> {

    @NotNull
    private final com.joyy.hido.setting.databinding.e b;

    @NotNull
    private Function1<? super AccountDevice, Unit> c;

    public DeviceItemViewHolder(@NotNull ViewGroup r2, @NotNull com.joyy.hido.setting.databinding.e r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        this.c = DeviceItemViewHolder$onRemoveAuthClick$1.INSTANCE;
    }

    public /* synthetic */ DeviceItemViewHolder(ViewGroup r3, com.joyy.hido.setting.databinding.e r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L9;
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r4 = com.joyy.hido.setting.databinding.e.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r8 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r4 = com.joyy.hido.setting.databinding.e.c(r8, r3, false);
    L9:
        this(r3, r4);
    }

    public static /* synthetic */ void s(DeviceItemViewHolder r0, AccountDevice r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(DeviceItemViewHolder r0, AccountDevice r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.c.invoke(r1);
        com.joyy.hiyo.setting.a.b("device_unauthorization_button_click", null, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AccountDevice r1) {
        t(r1);
    }

    public void t(@NotNull final AccountDevice r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.b.d.setText(com.joyy.hiyo.setting.security.internal.a.b(r7));
        if (r7.getLastLoginTimestamp() <= 0) goto L5;
        String r0 = com.yy.base.utils.d.a.b(new Date(r7.getLastLoginTimestamp() * ((long) 1000)), "yyyyMMdd HHmm");
    L6:
        this.b.c.setText(x0.l(R.string.account_security_history_login_item_login_time, new Object[]{r0}));
        this.b.b.setOnClickListener(new b(this, r7));
        return;
    L5:
        r0 = x0.k(R.string.account_security_history_login_item_login_time_long_ago);
        goto L6
    }

    public final void v(@NotNull Function1<? super AccountDevice, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
