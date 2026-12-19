package com.appsflyer.internal;

import android.graphics.Color;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1fSDK extends AFd1jSDK<Map<String, String>> {
    private String AFLogger$LogLevel;
    private final AFc1nSDK AFVersionDeclaration;
    private final UUID AppsFlyer2dXConversionCallback;
    private String afErrorLogForExcManagerOnly;

    @Nullable
    public AFa1zSDK afInfoLog;
    private final boolean afWarnLog;
    private String getLevel;

    public interface AFa1zSDK {
        void AFInAppEventParameterName(Map<String, String> r1);

        void AFKeystoreWrapper(String r1);
    }

    public AFd1fSDK(@NonNull AFb1bSDK r13, @NonNull UUID r14, @NonNull Uri r15) {
        boolean r6 = false;
        super(AFd1tSDK.AFKeystoreWrapper, new AFd1tSDK[]{AFd1tSDK.valueOf}, r13, r14.toString());
        this.AFVersionDeclaration = r13.valueOf();
        this.AppsFlyer2dXConversionCallback = r14;
        if (AFb1tSDK.valueOf(r15.getHost()) == false) goto L5;
    L37:
        this.afWarnLog = r6;
        return;
    L5:
        if (AFb1tSDK.valueOf(r15.getPath()) == true) goto L37;
        Object r16 = ((Class) AFb1oSDK.valueOf(ViewConfiguration.getScrollBarFadeDuration() >> 16, 37 - (Process.myTid() >> 22), (char) (ExpandableListView.getPackedPositionGroup(0) + 28810))).getMethod("AFKeystoreWrapper", null).invoke(((Class) AFb1oSDK.valueOf(Color.green(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 37, (char) (28810 - TextUtils.getOffsetBefore("", 0)))).getDeclaredConstructor(new Class[]{Uri.class, AFb1sSDK.class}).newInstance(new Object[]{r15, r13.onResponseErrorNative()}), null);     // Catch: Throwable -> L27
        boolean r0 = ((Boolean) ((Class) AFb1oSDK.valueOf(TextUtils.indexOf("", '0', 0) + 38, 51 - KeyEvent.keyCodeFromString(""), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 35786))).getMethod("AFKeystoreWrapper", null).invoke(r16, null)).booleanValue();     // Catch: Throwable -> L22
        r6 = ((Boolean) ((Class) AFb1oSDK.valueOf(TextUtils.indexOf("", '0', 0, 0) + 38, 50 - ExpandableListView.getPackedPositionChild(0), (char) (35786 - Gravity.getAbsoluteGravity(0, 0)))).getMethod("values", null).invoke(r16, null)).booleanValue();     // Catch: Throwable -> L17
        String[] r17 = r15.getPath().split("/");
        if (r0 == false) goto L37;
        if (r17.length != 3) goto L37;
        this.AFLogger$LogLevel = r17[1];
        this.afErrorLogForExcManagerOnly = r17[2];
        this.getLevel = r15.toString();
    L17:
        th = move-exception;
        Throwable r18 = th.getCause();
        if (r18 == null) goto L21;
        throw r18;
    L21:
        throw th;
    L22:
        th = move-exception;
        Throwable r19 = th.getCause();
        if (r19 == null) goto L26;
        throw r19;
    L26:
        throw th;
    L27:
        th = move-exception;
        Throwable r110 = th.getCause();
        if (r110 == null) goto L31;
        throw r110;
    L31:
        throw th;
    L32:
        th = move-exception;
        Throwable r111 = th.getCause();
        if (r111 == null) goto L36;
        throw r111;
    L36:
        throw th;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final long AFInAppEventType() {
        return 3000;
    }

    @Override // com.appsflyer.internal.AFd1jSDK, com.appsflyer.internal.AFd1wSDK
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        AFa1zSDK r0 = this.afInfoLog;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.AFKeystoreWrapper != AFc1bSDK.AFInAppEventType) goto L10;
        ResponseNetwork r1 = this.AFLogger;
        if (r1 == null) goto L10;
        r0.AFInAppEventParameterName((Map) r1.getBody());
        return;
    L10:
        Throwable r2 = AFLogger();
        String r3 = "Can't get OneLink data";
        if ((r2 instanceof ParsingException) == true) goto L13;
        String r4 = this.getLevel;
        if (r4 == null) goto L24;
        r3 = r4;
    L24:
        r0.AFKeystoreWrapper(r3);
        return;
    L13:
        if (((ParsingException) r2).getRawResponse().isSuccessful() == false) goto L16;
        r0.AFKeystoreWrapper("Can't parse one link data");
        return;
    L16:
        String r5 = this.getLevel;
        if (r5 == null) goto L19;
        r3 = r5;
    L19:
        r0.AFKeystoreWrapper(r3);
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean AFVersionDeclaration() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final boolean afDebugLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    @Nullable
    protected final AppsFlyerRequestListener afErrorLog() {
        return null;
    }

    public final boolean afErrorLogForExcManagerOnly() {
        return this.afWarnLog;
    }

    public final boolean getLevel() {
        if (TextUtils.isEmpty(this.AFLogger$LogLevel) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(this.afErrorLogForExcManagerOnly) == false) goto L7;
        return false;
    L7:
        if (this.AFLogger$LogLevel.equals("app") == true) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.appsflyer.internal.AFd1jSDK
    protected final AFc1rSDK<Map<String, String>> valueOf(@NonNull String r5) {
        return this.AFVersionDeclaration.values(this.AFLogger$LogLevel, this.afErrorLogForExcManagerOnly, this.AppsFlyer2dXConversionCallback, r5);
    }
}
