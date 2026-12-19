package com.appsflyer;

import com.google.firebase.messaging.FirebaseMessagingService;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingServiceListener extends FirebaseMessagingService {
    public FirebaseMessagingServiceListener() {
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String r3) {
        AppsFlyerLib.getInstance().updateServerUninstallToken(getApplicationContext(), r3);
    }
}
