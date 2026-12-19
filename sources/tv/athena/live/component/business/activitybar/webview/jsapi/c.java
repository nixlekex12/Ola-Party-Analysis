package tv.athena.live.component.business.activitybar.webview.jsapi;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import tv.athena.live.api.activitybar.service.IJsApiModule;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c {
    private static Map<String, IJsApiModule> a;
    public static final c b = null;

    static {
        b = new c();
        a = new ConcurrentHashMap();
    }

    private c() {
    }

    public final void a() {
        Iterator<Map.Entry<String, IJsApiModule>> r0 = a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Map.Entry<String, IJsApiModule> r1 = r0.next();
        if (r1 == null) goto L4;
        IJsApiModule r2 = r1.getValue();
        if (r2 == null) goto L4;
        r2.release();
        goto L4
    L10:
        a.clear();
    }
}
