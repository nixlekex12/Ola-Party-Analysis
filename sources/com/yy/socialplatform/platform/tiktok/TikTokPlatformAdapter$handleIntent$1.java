package com.yy.socialplatform.platform.tiktok;

import android.content.Intent;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.model.BaseReq;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;
import com.google.android.gms.location.LocationRequest;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TikTokPlatformAdapter$handleIntent$1 implements IApiEventHandler {
    final /* synthetic */ TikTokPlatformAdapter a;
    final /* synthetic */ i b;

    TikTokPlatformAdapter$handleIntent$1(TikTokPlatformAdapter r1, i r2) {
        this.a = r1;
        this.b = r2;
    }

    public static final /* synthetic */ String a(TikTokPlatformAdapter$handleIntent$1 r0, Authorization.Response r1) {
        return r0.b(r1);
    }

    private final String b(Authorization.Response r3) {
        return "Authorization.Response { errorCode: " + r3.errorCode + ", errorMsg: " + r3.errorMsg + ", state: " + r3.state + ", authCode: " + r3.authCode + ", extras " + r3.extras + '}';
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onErrorIntent(@Nullable Intent r4) {
        m.d("FTLoginTikTok.TikTokPlatformAdapter", "onErrorIntent " + r4, new Object[0]);
        TikTokPlatformAdapter.C(this.a);
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 108;
        r0.c = "tiktok onErrorIntent " + r4;
        i r5 = this.b;
        if (r5 == null) goto L6;
        r5.a(r0);
        return;
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onReq(@Nullable BaseReq r3) {
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "onReq " + r3, new Object[0]);
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onResp(@Nullable final BaseResp r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onResp isSuccess ");
        String r1 = null;
        if (r6 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r6.isSuccess());
    L6:
        r0.append(r2);
        r0.append(", isCancel ");
        if (r6 == null) goto L9;
        Boolean r3 = Boolean.valueOf(r6.isCancel());
    L10:
        r0.append(r3);
        r0.append(", errorCode ");
        if (r6 == null) goto L13;
        Integer r4 = Integer.valueOf(r6.errorCode);
    L14:
        r0.append(r4);
        r0.append(", errorMsg ");
        if (r6 == null) goto L17;
        String r5 = r6.errorMsg;
    L18:
        r0.append(r5);
        m.l("FTLoginTikTok.TikTokPlatformAdapter", r0.toString(), new Object[0]);
        TikTokPlatformAdapter.C(this.a);
        if ((r6 instanceof Authorization.Response) == false) goto L33;
        Authorization.Response r7 = (Authorization.Response) r6;
        if (r7.isSuccess() == false) goto L26;
        if (CommonExtensionsKt.k(r7.authCode) == false) goto L26;
        m.l("FTLoginTikTok.TikTokPlatformAdapter", "onResp success, " + b(r7), new Object[0]);
        TikTokPlatformAdapter r8 = this.a;
        String r9 = r7.authCode;
        Intrinsics.checkNotNullExpressionValue(r9, "resp.authCode");
        final i r10 = this.b;
        TikTokPlatformAdapter.F(r8, r9, new TikTokPlatformAdapter$handleIntent$1$onResp$1(r10, this, r6));
        return;
    L26:
        if (r7.isCancel() == false) goto L30;
        i r11 = this.b;
        if (r11 == null) goto L45;
        r11.onCancel();
        return;
    L45:
        return;
    L30:
        LoginErrorResult r12 = new LoginErrorResult();
        r12.a = 108;
        r12.c = "tiktok resp invalid, " + b(r7);
        i r13 = this.b;
        if (r13 == null) goto L47;
        r13.a(r12);
        return;
    L47:
        return;
    L33:
        LoginErrorResult r14 = new LoginErrorResult();
        r14.a = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
        StringBuilder r15 = new StringBuilder();
        r15.append("invalid resp type, ");
        if (r6 == null) goto L36;
        Integer r16 = Integer.valueOf(r6.errorCode);
    L37:
        r15.append(r16);
        r15.append(", ");
        if (r6 == null) goto L40;
        r1 = r6.errorMsg;
    L40:
        r15.append(r1);
        r14.c = r15.toString();
        i r17 = this.b;
        if (r17 == null) goto L49;
        r17.a(r14);
        return;
    L49:
        return;
    L36:
        r16 = null;
        goto L37
    L17:
        r5 = null;
        goto L18
    L13:
        r4 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }
}
