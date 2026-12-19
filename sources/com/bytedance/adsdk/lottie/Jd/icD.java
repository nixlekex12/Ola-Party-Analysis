package com.bytedance.adsdk.lottie.Jd;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class icD implements sUS {
    public icD() {
    }

    @Override // com.bytedance.adsdk.lottie.Jd.sUS
    public Jd pvs(String r2) throws IOException {
        HttpURLConnection r3 = (HttpURLConnection) new URL(r2).openConnection();
        r3.setRequestMethod("GET");
        r3.connect();
        return new pvs(r3);
    }
}
