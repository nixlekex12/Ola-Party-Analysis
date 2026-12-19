package com.yy.hiyo.mixmodule.oss.google;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.proto.p0;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.oss.api.upload.GoogleTokenInfo;
import net.ihago.oss.api.upload.Provider;
import net.ihago.oss.api.upload.UploadTokenForAppReq;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GoogleStsProviderV2 implements com.yy.hiyo.mixmodule.oss.a<GoogleTokenInfo> {
    public GoogleStsProviderV2() {
    }

    private final String b() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 == null) goto L8;
        Locale r1 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r1, "US");
        String r2 = r0.toUpperCase(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toUpperCase(locale)");
        if (r2 == null) goto L8;
        return r2;
    L8:
        return "";
    }

    @Override // com.yy.hiyo.mixmodule.oss.a
    public void a(@Nullable final com.yy.hiyo.mixmodule.oss.c<GoogleTokenInfo> r3, @Nullable String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4 != null) goto L6;
    L9:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        r3.onFail(-6, "file path is null");
        return;
    L13:
        UploadTokenForAppReq r5 = new UploadTokenForAppReq.Builder().local_file_path(r4).provider(Integer.valueOf(Provider.PROVIDER_GOOGLE.getValue())).reg_country_code(b()).method("POST").build();
        net.ihago.oss.api.upload.a r1 = (net.ihago.oss.api.upload.a) p0.a.a(net.ihago.oss.api.upload.a.class);
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r5).a().a(new GoogleStsProviderV2$send$1(r3)).a(new GoogleStsProviderV2$send$2(r3));
        return;
    L6:
        if (r4.length() == 0) goto L9;
        r0 = false;
        goto L10
    }
}
