package com.bytedance.sdk.component.NB;

import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@ATSApi("img_service")
public interface bNS {
    @ATSMethod(1)
    Wyp pvs(String r1);

    @ATSMethod(6)
    InputStream pvs(String r1, String r2);

    @ATSMethod(8)
    boolean pvs(String r1, String r2, String r3);
}
