package com.yy.hiyo.login.relogin;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.hiyo.login.privacy.AppPolicyExtendKt;
import com.yy.weight.span.IChainSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class OneTapLoginWindow$initBottomPolicyView$4 extends Lambda implements Function1<IChainSpan, Unit> {
    final /* synthetic */ boolean $isUpgradePolicy;

    OneTapLoginWindow$initBottomPolicyView$4(boolean r1) {
        this.$isUpgradePolicy = r1;
        super(1);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$0();
    }

    private static final void invoke$lambda$0() {
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.S1(), "");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IChainSpan r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull IChainSpan r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        if (this.$isUpgradePolicy == false) goto L6;
        r2.append(".").d().append(AppPolicyExtendKt.a(new e0()));
        return;
    }
}
