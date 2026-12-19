package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public interface IThunderCustomServiceChannel {
    int initChannel(ThunderCustomServiceChannelReceiver r1);

    int registerServiceName(String r1);

    int subscribeBroadcast(String r1);

    int uninitChannel();

    int unregisterServiceName(String r1);

    int unsubscribeBroadcast(String r1);
}
