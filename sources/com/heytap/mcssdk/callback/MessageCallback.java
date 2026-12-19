package com.heytap.mcssdk.callback;

import android.content.Context;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.SptDataMessage;

/* JADX INFO: loaded from: classes3.dex */
public interface MessageCallback {
    void processMessage(Context r1, AppMessage r2);

    void processMessage(Context r1, CommandMessage r2);

    void processMessage(Context r1, SptDataMessage r2);
}
