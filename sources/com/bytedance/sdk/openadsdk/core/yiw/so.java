package com.bytedance.sdk.openadsdk.core.yiw;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    @NonNull
    public static yiw pvs(@NonNull View r3, @NonNull Set<Wyp> r4) {
        AdSession r5 = pvs(CreativeType.VIDEO, r4, Owner.NATIVE);
        return new Mxy(r5, AdEvents.createAdEvents(r5), r3, MediaEvents.createMediaEvents(r5));
    }

    public static yiw pvs(WebView r6) {
        Partner r0 = NB.pvs();
        if (r0 == null) goto L7;
        AdSessionContext r1 = AdSessionContext.createHtmlAdSessionContext(r0, r6, "", "");
        AdSession r2 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), r1);
        return new yiw(r2, AdEvents.createAdEvents(r2), r6);
    L7:
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession pvs(CreativeType r3, Set<Wyp> r4, Owner r5) {
        List<VerificationScriptResource> r6 = pvs(r4);
        if (r6.isEmpty() == false) goto L5;
        Ju.icD("verificationScriptResources is empty");
    L5:
        Partner r0 = NB.pvs();
        if (r0 != null) goto L9;
        return null;
    L9:
        AdSessionContext r7 = AdSessionContext.createNativeAdSessionContext(r0, NB.icD(), r6, "", "");
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r3, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, r5, false), r7);
    }

    private static List<VerificationScriptResource> pvs(Set<Wyp> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<Wyp> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        Wyp r1 = r5.next();
        if (TextUtils.isEmpty(r1.pvs()) == false) goto L9;
    L13:
        VerificationScriptResource r2 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r1.vG());     // Catch: Throwable -> L15
    L12:
        r0.add(r2);     // Catch: Throwable -> L15
        goto L4
    L9:
        if (TextUtils.isEmpty(r1.icD()) == true) goto L13;
        r2 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r1.pvs(), r1.vG(), r1.icD());     // Catch: Throwable -> L15
        goto L12
    L16:
        return r0;
    }
}
