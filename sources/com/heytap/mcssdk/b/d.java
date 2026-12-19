package com.heytap.mcssdk.b;

import android.content.Context;
import com.heytap.mcssdk.callback.MessageCallback;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.mode.SptDataMessage;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {
    public d() {
    }

    @Override // com.heytap.mcssdk.b.c
    public final void a(Context r3, Message r4, MessageCallback r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getType() != 4103) goto L10;
        SptDataMessage r6 = (SptDataMessage) r4;
        if (r5 == null) goto L11;
        r5.processMessage(r3, r6);
        return;
    L11:
        return;
    }
}
