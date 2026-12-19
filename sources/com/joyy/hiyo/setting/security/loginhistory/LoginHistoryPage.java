package com.joyy.hiyo.setting.security.loginhistory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.joyy.hido.setting.databinding.i;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.login.security.setting.AccountDevice;
import com.yy.hiyo.login.security.setting.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class LoginHistoryPage extends YYFrameLayout {

    @NotNull
    private final i a;

    @JvmOverloads
    public LoginHistoryPage(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i r7 = i.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…oginPageBinding::inflate)");
        this.a = r7;
        final ArrayList r8 = new ArrayList();
        final f r0 = new f(r8);
        CommonExtensionsKt.s(r0, AccountDevice.class, AnonymousClass1.INSTANCE);
        r7.b.setAdapter(r0);
        r7.c.setNoDataCallback(new c(this, r8, r0));
        lc(r8, r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = i.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(LoginHistoryPage r0, List r1, f r2) {
        hc(r0, r1, r2);
    }

    private static final void hc(LoginHistoryPage r1, List r2, f r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "$adapter");
        r1.lc(r2, r3);
    }

    public static final /* synthetic */ i jc(LoginHistoryPage r0) {
        return r0.a;
    }

    private final void lc(final List<AccountDevice> r3, final f r4) {
        ((e) ServiceManagerProxy.getService(e.class)).cI(new LoginHistoryPage$requestData$1(r3, r4), new LoginHistoryPage$requestData$2(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
