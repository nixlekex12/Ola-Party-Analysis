package com.yy.socialplatform.platform.snapchat;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.snapchat.kit.sdk.SnapCreative;
import com.snapchat.kit.sdk.creative.api.SnapCreativeKitCompletionCallback;
import com.snapchat.kit.sdk.creative.api.SnapCreativeKitSendError;
import com.snapchat.kit.sdk.creative.media.SnapMediaFactory;
import com.snapchat.kit.sdk.creative.models.SnapContent;
import com.snapchat.kit.sdk.creative.models.SnapLiveCameraContent;
import com.snapchat.kit.sdk.creative.models.SnapPhotoContent;
import com.snapchat.kit.sdk.creative.models.SnapVideoContent;
import com.yy.base.logger.m;
import com.yy.socialplatformbase.ShareClient;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    @NotNull
    private final String a;

    public static final class a implements SnapCreativeKitCompletionCallback {
        final /* synthetic */ i a;
        final /* synthetic */ k b;
        final /* synthetic */ ShareData c;

        a(i r1, k r2, ShareData r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.snapchat.kit.sdk.creative.api.SnapCreativeKitCompletionCallback
        public void onSendFailed(@Nullable SnapCreativeKitSendError r6) {
            String r0 = i.a(this.a);
            StringBuilder r1 = new StringBuilder();
            r1.append("share fail: ");
            if (r6 == null) goto L5;
            String r3 = r6.name();
        L6:
            r1.append(r3);
            m.b(r0, r1.toString(), new Object[0]);
            k r2 = this.b;
            if (r2 == null) goto L15;
            ShareData r4 = this.c;
            StringBuilder r5 = new StringBuilder();
            r5.append("share fail: ");
            if (r6 == null) goto L12;
            String r7 = r6.name();
            if (r7 == null) goto L12;
        L13:
            r5.append(r7);
            r2.b(r4, new Exception(r5.toString()));
            return;
        L12:
            r7 = "";
            goto L13
        L15:
            return;
        L5:
            r3 = null;
            goto L6
        }

        @Override // com.snapchat.kit.sdk.creative.api.SnapCreativeKitCompletionCallback
        public void onSendSuccess() {
            k r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(this.c);
            return;
        }
    }

    public i() {
        this.a = "SnapchatShareManager";
    }

    public static final /* synthetic */ String a(i r0) {
        return r0.a;
    }

    public final void b(@NotNull Context r8, @NotNull ShareData r9, @Nullable k r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        if (r9.isSystemShare == false) goto L5;
        ShareClient.instance.startSystemShare(r8, r9);
        return;
    L5:
        a r0 = new a(this, r10, r9);
        SnapContent r11 = null;
        int r1 = r9.getType();
        boolean r3 = true;
        if (r1 == 0) goto L62;
        if (r1 != 1) goto L9;
        SnapMediaFactory r2 = SnapCreative.getMediaFactory(r8);
        SnapContent r5 = new SnapPhotoContent(r2.getSnapPhotoFromFile(new File(r9.getImgPath())));     // Catch: Exception -> L59
        String r12 = r9.getText();     // Catch: Exception -> L57
        if (r12 != null) goto L42;
    L45:
        boolean r13 = true;
    L46:
        if (r13 == true) goto L48;
        r5.setCaptionText(r9.getTitle());     // Catch: Exception -> L57
    L48:
        String r14 = r9.getGotoUrl();     // Catch: Exception -> L57
        if (r14 != null) goto L51;
    L54:
        if (r3 == true) goto L56;
        r5.setAttachmentUrl(r9.getGotoUrl());     // Catch: Exception -> L57
    L56:
        r11 = r5;
    L79:
        if (r11 == null) goto L96;
        SnapCreative.getApi(r8).sendWithCompletionHandler(r11, r0);     // Catch: Exception -> L82
        return;
    L82:
        e = move-exception;
        m.c(this.a, "share error", e, new Object[0]);
        return;
    L96:
        return;
    L51:
        if (r14.length() == 0) goto L54;
        r3 = false;
        goto L54
    L42:
        if (r12.length() == 0) goto L45;
        r13 = false;
    L57:
        e = e;
        r11 = r5;
    L60:
        m.c(this.a, "share error", e, new Object[0]);
    L61:
        r0.onSendFailed(SnapCreativeKitSendError.SNAPCHAT_CANNOT_SHARE_CONTENT);
    L59:
        e = e;
        goto L60
    L9:
        if (r1 == 2) goto L62;
        if (r1 != 3) goto L79;
        SnapMediaFactory r4 = SnapCreative.getMediaFactory(r8);
        r5 = new SnapVideoContent(r4.getSnapVideoFromFile(new File(r9.getVideoPath())));     // Catch: Exception -> L35
        String r15 = r9.getTitle();     // Catch: Exception -> L33
        if (r15 != null) goto L18;
    L21:
        boolean r16 = true;
    L22:
        if (r16 == true) goto L24;
        r5.setCaptionText(r9.getTitle());     // Catch: Exception -> L33
    L24:
        String r17 = r9.getGotoUrl();     // Catch: Exception -> L33
        if (r17 != null) goto L27;
    L30:
        if (r3 == true) goto L56;
        r5.setAttachmentUrl(r9.getGotoUrl());     // Catch: Exception -> L33
        goto L56
    L27:
        if (r17.length() == 0) goto L30;
        r3 = false;
        goto L30
    L18:
        if (r15.length() == 0) goto L21;
        r16 = false;
    L33:
        e = e;
        r11 = r5;
    L36:
        m.c(this.a, "share error", e, new Object[0]);
    L35:
        e = e;
    L62:
        r11 = new SnapLiveCameraContent();
        String r6 = r9.getTitle();
        if (r6 != null) goto L65;
    L68:
        boolean r7 = true;
    L69:
        if (r7 == true) goto L71;
        r11.setCaptionText(r9.getTitle());
    L71:
        String r18 = r9.getGotoUrl();
        if (r18 != null) goto L74;
    L77:
        if (r3 == true) goto L79;
        r11.setAttachmentUrl(r9.getGotoUrl());
        goto L79
    L74:
        if (r18.length() == 0) goto L77;
        r3 = false;
        goto L77
    L65:
        if (r6.length() == 0) goto L68;
        r7 = false;
        goto L69
    }
}
