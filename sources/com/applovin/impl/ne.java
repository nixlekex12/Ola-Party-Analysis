package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ne extends Activity implements AppLovinCommunicatorSubscriber {
    protected List<String> communicatorTopics;

    public ne() {
        this.communicatorTopics = new ArrayList();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return getClass().getSimpleName();
    }

    protected abstract com.applovin.impl.sdk.k getSdk();

    @Override // android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        if (getSdk() != null) goto L5;
    L7:
        List<String> r3 = this.communicatorTopics;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.size() <= 0) goto L14;
        AppLovinCommunicator.getInstance(this).subscribe(this, this.communicatorTopics);
        return;
    L14:
        return;
    L5:
        if (zp.c(getSdk()) == true) goto L7;
        setTheme(R.style.com_applovin_mediation_MaxDebuggerActivity_Theme_Live);
        goto L7
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        List<String> r0 = this.communicatorTopics;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L9;
        AppLovinCommunicator.getInstance(this).unsubscribe(this, this.communicatorTopics);
        return;
    }

    public void onMessageReceived(AppLovinCommunicatorMessage r1) {
    }
}
