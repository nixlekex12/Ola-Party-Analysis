package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements d {
    public c() {
    }

    public static List<Message> a(Context r4, Intent r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r0 = 4096;
        r0 = Integer.parseInt(CryptoUtil.desDecrypt(r5.getStringExtra("type")));     // Catch: Exception -> L8
    L10:
        LogUtil.d("MessageParser--getMessageByIntent--type:" + r0);
        ArrayList r1 = new ArrayList();
        Iterator<d> r2 = PushManager.getInstance().getParsers().iterator();
    L12:
        if (r2.hasNext() == false) goto L18;
        d r3 = r2.next();
        if (r3 == null) goto L12;
        Message r6 = r3.a(r4, r0, r5);
        if (r6 == null) goto L12;
        r1.add(r6);
        goto L12
    L18:
        return r1;
    L8:
        e = move-exception;
        LogUtil.e("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
        goto L10
    }

    public abstract Message a(Intent r1);
}
