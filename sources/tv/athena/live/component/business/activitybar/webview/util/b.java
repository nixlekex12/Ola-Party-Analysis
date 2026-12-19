package tv.athena.live.component.business.activitybar.webview.util;

import com.google.gson.e;
import com.google.gson.f;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    public static e a;

    static {
        a = new f().c().b();
    }

    public static String a(Object r2) {
        return a.u(r2);
    L4:
        th = move-exception;
        tv.athena.live.utils.a.d("JsonParser", "wangsong", th);
        return "{}";
    }
}
