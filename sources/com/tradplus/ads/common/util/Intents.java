package com.tradplus.ads.common.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.common.Preconditions;
import com.tradplus.ads.common.TPBrowser;
import com.tradplus.ads.common.UrlAction;
import com.tradplus.ads.exceptions.IntentNotResolvableException;
import com.tradplus.ads.exceptions.UrlParseException;

/* JADX INFO: loaded from: classes4.dex */
public class Intents {
    private Intents() {
    }

    @Deprecated
    public static boolean canHandleApplicationUrl(Context r0, Uri r1) {
        return false;
    }

    @Deprecated
    public static boolean canHandleApplicationUrl(Context r0, Uri r1, boolean r2) {
        return false;
    }

    public static boolean deviceCanHandleIntent(Context r0, Intent r1) {
        return false;
    }

    public static Uri getPlayStoreUri(Intent r2) {
        Preconditions.checkNotNull(r2);
        return Uri.parse("market://details?id=" + r2.getPackage());
    }

    public static Intent getStartActivityIntent(Context r1, Class r2, Bundle r3) {
        Intent r0 = new Intent(r1, r2);
        if ((r1 instanceof Activity) == true) goto L5;
        r0.addFlags(268435456);
    L5:
        if (r3 == null) goto L7;
        r0.putExtras(r3);
    L7:
        return r0;
    }

    public static Intent intentForNativeBrowserScheme(Uri r2) {
        Preconditions.checkNotNull(r2);
        if (UrlAction.OPEN_NATIVE_BROWSER.shouldTryHandlingUrl(r2) == false) goto L17;
        if ("navigate".equals(r2.getHost()) == false) goto L15;
        String r3 = r2.getQueryParameter(RemoteMessageConst.Notification.URL);     // Catch: UnsupportedOperationException -> L12
        if (r3 == null) goto L11;
        return new Intent("android.intent.action.VIEW", Uri.parse(r3));
    L11:
        throw new UrlParseException("URL missing 'url' query parameter.");
    L12:
        LogUtil.show("Could not handle url: " + r2);
        throw new UrlParseException("Passed-in URL did not create a hierarchical URI.");
    L15:
        throw new UrlParseException("URL missing 'navigate' host parameter.");
    L17:
        throw new UrlParseException("URL does not have tpnativebrowser:// scheme.");
    }

    public static Intent intentForShareTweet(Uri r5) {
        if (UrlAction.HANDLE_SHARE_TWEET.shouldTryHandlingUrl(r5) == false) goto L18;
        String r0 = r5.getQueryParameter("screen_name");     // Catch: UnsupportedOperationException -> L15
        String r6 = r5.getQueryParameter("tweet_id");     // Catch: UnsupportedOperationException -> L15
        if (TextUtils.isEmpty(r0) == true) goto L14;
        if (TextUtils.isEmpty(r6) == true) goto L12;
        String r7 = String.format("Check out @%s's Tweet: %s", new Object[]{r0, String.format("https://twitter.com/%s/status/%s", new Object[]{r0, r6})});
        Intent r1 = new Intent("android.intent.action.SEND");
        r1.setType("text/plain");
        r1.putExtra("android.intent.extra.SUBJECT", r7);
        r1.putExtra("android.intent.extra.TEXT", r7);
        return r1;
    L12:
        throw new UrlParseException("URL missing non-empty 'tweet_id' query parameter.");
    L14:
        throw new UrlParseException("URL missing non-empty 'screen_name' query parameter.");
    L15:
        LogUtil.show("Could not handle url: " + r5);
        throw new UrlParseException("Passed-in URL did not create a hierarchical URI.");
    L18:
        throw new UrlParseException("URL does not have tpshare://tweet? format.");
    }

    public static void launchActionViewIntent(Context r2, Uri r3, String r4) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        Intent r0 = new Intent("android.intent.action.VIEW", r3);
        if ((r2 instanceof Activity) == true) goto L5;
        r0.addFlags(268435456);
    L5:
        launchIntentForUserClick(r2, r0, r4);
    }

    public static void launchApplicationIntent(Context r2, Intent r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        if (deviceCanHandleIntent(r2, r3) == false) goto L8;
        String r0 = "Unable to open intent: " + r3;
        if ((r2 instanceof Activity) == true) goto L7;
        r3.addFlags(268435456);
    L7:
        launchIntentForUserClick(r2, r3, r0);
        return;
    L8:
        String r1 = r3.getStringExtra("browser_fallback_url");
        if (TextUtils.isEmpty(r1) == true) goto L11;
        Uri r4 = Uri.parse(r1);
        String r5 = r4.getScheme();
        if ("http".equalsIgnoreCase(r5) == false) goto L19;
    L20:
        showTPBrowserForUrl(r2, r4, null);
        return;
    L19:
        if ("https".equalsIgnoreCase(r5) == true) goto L20;
    L13:
        launchApplicationUrl(r2, r4);
        return;
    L11:
        if ("market".equalsIgnoreCase(r3.getScheme()) == true) goto L15;
        r4 = getPlayStoreUri(r3);
        goto L13
    L15:
        throw new IntentNotResolvableException("Device could not handle neither intent nor market url.\nIntent: " + r3.toString());
    }

    public static void launchApplicationUrl(Context r2, Uri r3) {
        Intent r0 = new Intent("android.intent.action.VIEW", r3);
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        if (deviceCanHandleIntent(r2, r0) == false) goto L7;
        launchApplicationIntent(r2, r0);
        return;
    L7:
        throw new IntentNotResolvableException("Could not handle application specific action: " + r3 + "\n\tYou may be running in the emulator or another device which does not have the required application.");
    }

    public static void launchIntentForUserClick(Context r0, Intent r1, String r2) {
        Preconditions.NoThrow.checkNotNull(r0);
        Preconditions.NoThrow.checkNotNull(r1);
        startActivity(r0, r1);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
    }

    public static void showTPBrowserForUrl(Context r3, Uri r4, String r5) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        LogUtil.show("Final URI to show in browser: " + r4);
        Bundle r0 = new Bundle();
        r0.putString("URL", r4.toString());
        if (TextUtils.isEmpty(r5) == true) goto L5;
        r0.putString("tp-dsp-creative-id", r5);
    L5:
        launchIntentForUserClick(r3, getStartActivityIntent(r3, TPBrowser.class, r0), "Could not show TPBrowser for url: " + r4 + "\n\tPerhaps you forgot to declare TPBrowser in your Android manifest file.");
    }

    public static void startActivity(Context r1, Intent r2) {
        Preconditions.checkNotNull(r1);
        Preconditions.checkNotNull(r2);
        if ((r1 instanceof Activity) == true) goto L10;
        r2.addFlags(268435456);
    L10:
        r1.startActivity(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
    }
}
