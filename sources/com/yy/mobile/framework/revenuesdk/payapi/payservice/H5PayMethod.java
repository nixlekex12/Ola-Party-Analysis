package com.yy.mobile.framework.revenuesdk.payapi.payservice;

import android.app.Activity;
import android.content.Context;
import com.yy.mobile.framework.revenuesdk.baseapi.log.b;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.h;
import com.yy.mobile.framework.revenuesdk.payapi.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class H5PayMethod extends DefaultPayMethod {

    @NotNull
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public H5PayMethod() {
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean doHangJob(@NotNull Context r1, @NotNull String r2, @NotNull PurchaseInfo r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "productId");
        Intrinsics.checkNotNullParameter(r3, "info");
        b.e("H5PayMethod", "doHangJob be invoked but nothing could be done in H5PayMethod", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean isSupported(@Nullable Context r3) {
        b.e("H5PayMethod", "isSupported be invoked but nothing could be done in H5PayMethod", new Object[0]);
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod
    public void requestPay(@Nullable Activity r1, long r2, @Nullable h r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("H5PayMethod", "requestPay be invoked but nothing could be done in H5PayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestPay(@Nullable Activity r1, long r2, @Nullable String r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("H5PayMethod", "requestPay be invoked but nothing could be done in H5PayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestSubscription(@Nullable Activity r1, long r2, @Nullable String r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("H5PayMethod", "requestSubscription be invoked but nothing could be done in H5PayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }
}
