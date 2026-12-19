package tv.athena.live.component.business.activitybar.webview;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    public static String a(String r2, String r3, String r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L11:
        tv.athena.live.utils.a.g("UrlParser", "params error url:" + r2 + " key:" + r3 + " value:" + r4);
        return r2;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        Uri.Builder r5 = Uri.parse(r2).buildUpon();
        r5.appendQueryParameter(r3, r4);
        return r5.build().toString();
    }
}
