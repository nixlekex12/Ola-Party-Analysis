package com.yy.socialplatform.platform.instagram;

import android.content.Context;
import com.yy.socialplatformbase.ShareClient;
import com.yy.socialplatformbase.data.ShareData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public b() {
    }

    public void a(Context r5, ShareData r6) {
        if (r6.isSystemShare == false) goto L13;
        ShareClient r0 = ShareClient.instance;
        ArrayList<String> r1 = r0.getSupportShareTarget(r5, r6.systemSharePkgName, r6.getType());
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.size() <= 1) goto L10;
        r0.startSystemShare(r5, r6);
        return;
    L10:
        if (r1.size() != 1) goto L16;
        r0.startSystemShare(r5, r6, r1.get(0));
        return;
    L16:
        return;
    }
}
