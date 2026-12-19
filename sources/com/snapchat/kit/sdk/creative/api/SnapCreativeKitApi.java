package com.snapchat.kit.sdk.creative.api;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.creative.b.a;
import com.snapchat.kit.sdk.creative.b.c;
import com.snapchat.kit.sdk.creative.models.SnapContent;
import com.snapchat.kit.sdk.util.SnapUtils;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
public class SnapCreativeKitApi {

    @NonNull
    private final String mClientId;

    @NonNull
    private final Context mContext;

    @NonNull
    private final a mEventFactory;

    @NonNull
    private final MetricQueue<ServerEvent> mEventQueue;

    @NonNull
    private c mOpMetricsManager;

    @Nullable
    private String mRedirectUrl;

    @Inject
    SnapCreativeKitApi(Context r1, @Named String r2, @Nullable @Named String r3, c r4, MetricQueue<ServerEvent> r5, a r6) {
        this.mContext = r1;
        this.mClientId = r2;
        this.mRedirectUrl = r3;
        this.mOpMetricsManager = r4;
        this.mEventQueue = r5;
        this.mEventFactory = r6;
    }

    public void send(@NonNull SnapContent r2) {
        sendWithCompletionHandler(r2, null);
    }

    public void sendWithCompletionHandler(@NonNull SnapContent r11, @Nullable SnapCreativeKitCompletionCallback r12) {
        long r0 = System.currentTimeMillis();
        com.snapchat.kit.sdk.creative.a.a r2 = new com.snapchat.kit.sdk.creative.a.a(this.mClientId, r11);
        PackageManager r13 = this.mContext.getPackageManager();
        if (SnapUtils.isSnapchatInstalled(r13, "com.snapchat.android") == true) goto L8;
        Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse(String.format("https://play.google.com/store/apps/details?id=%s", new Object[]{"com.snapchat.android"})));
        r1.setFlags(268435456);
        this.mContext.startActivity(r1);
        this.mOpMetricsManager.a("sendToPlayStore", 1);
        if (r12 == null) goto L20;
        r12.onSendFailed(SnapCreativeKitSendError.SNAPCHAT_NOT_INSTALLED);
        return;
    L20:
        return;
    L8:
        this.mOpMetricsManager.a("sendIntentToApp", 1);
        Intent r3 = r2.a(this.mContext);
        r3.setPackage("com.snapchat.android");
        r3.putExtra("CLIENT_ID", this.mClientId);
        r3.putExtra("KIT_VERSION", "1.6.1");
        r3.putExtra("KIT_VERSION_CODE", 40);
        r3.putExtra("deep_link_intent", true);
        if (TextUtils.isEmpty(this.mRedirectUrl) == true) goto L11;
        r3.putExtra("KIT_REDIRECT_URL", this.mRedirectUrl);
    L11:
        r3.putExtra("RESULT_INTENT", PendingIntent.getBroadcast(this.mContext, 17, new Intent(), 1073741824));
        r3.setFlags(335544320);
        if (r3.resolveActivity(r13) == null) goto L16;
        this.mEventQueue.push(this.mEventFactory.a());
        this.mContext.startActivity(r3);
        this.mOpMetricsManager.b("sendLatency", System.currentTimeMillis() - r0);
        if (r12 == null) goto L21;
        r12.onSendSuccess();
        return;
    L21:
        return;
    L16:
        this.mOpMetricsManager.a("cannotShareContent", 1);
        Toast.makeText(this.mContext, R.string.snap_connect_snap_error_cannot_share_content, 0).show();
        if (r12 == null) goto L23;
        r12.onSendFailed(SnapCreativeKitSendError.SNAPCHAT_CANNOT_SHARE_CONTENT);
        return;
    }
}
