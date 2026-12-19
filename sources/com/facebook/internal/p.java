package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class p extends e1 {

    @NotNull
    public static final a s = null;
    private static final String t = null;
    private boolean r;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final p a(@NotNull Context r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r5, "expectedRedirectUrl");
            e1.s(r3);
            return new p(r3, r4, r5, null);
        }
    }

    static {
        s = new a(null);
        t = p.class.getName();
    }

    private p(Context r1, String r2, String r3) {
        super(r1, r2);
        A(r3);
    }

    public /* synthetic */ p(Context r1, String r2, String r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static /* synthetic */ void E(p r0) {
        F(r0);
    }

    private static final void F(p r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        super.cancel();
    }

    @Override // com.facebook.internal.e1, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView r0 = r();
        if (u() == true) goto L5;
    L15:
        super.cancel();
        return;
    L5:
        if (t() == true) goto L15;
        if (r0 == null) goto L15;
        if (r0.isShown() == false) goto L15;
        if (this.r == false) goto L13;
        return;
    L13:
        this.r = true;
        r0.loadUrl(Intrinsics.o("javascript:", "(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();"));
        new Handler(Looper.getMainLooper()).postDelayed(new o(this), 1500);
    }

    @Override // com.facebook.internal.e1
    @NotNull
    public Bundle w(@Nullable String r4) {
        Uri r5 = Uri.parse(r4);
        z0 r0 = z0.a;
        Bundle r6 = z0.q0(r5.getQuery());
        String r1 = r6.getString("bridge_args");
        r6.remove("bridge_args");
        if (z0.e0(r1) == false) goto L18;
    L8:
        String r2 = r6.getString("method_results");
        r6.remove("method_results");
        if (z0.e0(r2) == false) goto L16;
    L14:
        r6.remove("version");
        r6.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", q0.x());
        return r6;
    L16:
        r6.putBundle("com.facebook.platform.protocol.RESULT_ARGS", c.a(new JSONObject(r2)));     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        z0 r3 = z0.a;
        z0.m0(t, "Unable to parse bridge_args JSON", e);
        goto L14
    L18:
        r6.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", c.a(new JSONObject(r1)));     // Catch: JSONException -> L6
    L6:
        e = move-exception;
        z0 r7 = z0.a;
        z0.m0(t, "Unable to parse bridge_args JSON", e);
        goto L8
    }
}
