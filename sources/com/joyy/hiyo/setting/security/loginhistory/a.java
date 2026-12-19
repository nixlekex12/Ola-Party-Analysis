package com.joyy.hiyo.setting.security.loginhistory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hido.setting.databinding.h;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.d;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountDevice;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class a extends BaseItemBinder.ViewHolder<AccountDevice> {

    @NotNull
    private final h b;

    public a(@NotNull ViewGroup r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
    }

    public /* synthetic */ a(ViewGroup r3, h r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L9;
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r4 = h.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r8 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r4 = h.c(r8, r3, false);
    L9:
        this(r3, r4);
    }

    public void s(@NotNull AccountDevice r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.b.c.setText(com.joyy.hiyo.setting.security.internal.a.b(r7));
        String r8 = d.a.b(new Date(r7.getLastLoginTimestamp() * ((long) 1000)), "yyyyMMdd HHmm");
        this.b.b.setText(x0.l(R.string.account_security_history_login_item_login_time, new Object[]{r8}));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AccountDevice r1) {
        s(r1);
    }
}
