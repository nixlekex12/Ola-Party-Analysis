package com.joyy.hiyo.setting.security.devicemanage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountDevice;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class AddDeviceItem extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.f a;
    private boolean b;

    @JvmOverloads
    public AddDeviceItem(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.f r7 = com.joyy.hido.setting.databinding.f.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…hAddItemBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.f.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ AddDeviceItem(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(AccountDevice r0, AddDeviceItem r1, Function2 r2, View r3) {
        jc(r0, r1, r2, r3);
    }

    private static final void jc(AccountDevice r2, AddDeviceItem r3, Function2 r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$onSelectChanged");
        m.l("AccountSecurity.DeviceManageAddTrustDevicePanel", "onSelect: " + r2, new Object[0]);
        r3.lc(r3.b ^ true);
        r4.invoke(r2, Boolean.valueOf(r3.b));
    }

    public final void hc(@NotNull final AccountDevice r8, @NotNull final Function2<? super AccountDevice, ? super Boolean, Unit> r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r9, "onSelectChanged");
        lc(false);
        this.a.d.setText(com.joyy.hiyo.setting.security.internal.a.b(r8));
        String r1 = com.yy.base.utils.d.a.b(new Date(r8.getLastLoginTimestamp() * ((long) 1000)), "yyyyMMdd HHmm");
        this.a.b.setText(x0.l(R.string.account_security_history_login_item_login_time, new Object[]{r1}));
        setOnClickListener(new a(r8, this, r9));
    }

    public final void lc(boolean r2) {
        this.b = r2;
        RecycleImageView r0 = this.a.c;
        if (r2 == false) goto L5;
        int r3 = R.drawable.ic_security_question_selected;
    L6:
        r0.setImageResource(r3);
        return;
    L5:
        r3 = R.drawable.ic_security_question_unselected;
        goto L6
    }
}
