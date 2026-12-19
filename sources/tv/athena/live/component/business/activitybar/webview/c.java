package tv.athena.live.component.business.activitybar.webview;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    public static String a(String r3, Map<String, String> r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return "";
    L6:
        if (r4 != null) goto L8;
    L17:
        return r3;
    L8:
        if (r4.size() == 0) goto L17;
        tv.athena.live.utils.a.f("WebViewUrlCommonParams", "webview input url:" + r3);
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L12:
        if (r5.hasNext() == false) goto L16;
        Map.Entry<String, String> r0 = r5.next();
        if (r0 == null) goto L12;
        r3 = b.a(r3, r0.getKey(), r0.getValue());
        goto L12
    L16:
        tv.athena.live.utils.a.f("WebViewUrlCommonParams", "webview final url:" + r3);
        goto L17
    }
}
