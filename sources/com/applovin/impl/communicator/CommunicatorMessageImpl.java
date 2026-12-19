package com.applovin.impl.communicator;

import android.content.Intent;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class CommunicatorMessageImpl extends Intent {
    private final String a;
    protected final Bundle data;
    protected final WeakReference<AppLovinCommunicatorPublisher> publisherRef;

    public CommunicatorMessageImpl(Bundle r1, String r2, AppLovinCommunicatorPublisher r3) {
        super(r2);
        this.a = UUID.randomUUID().toString();
        this.publisherRef = new WeakReference(r3);
        this.data = r1;
    }

    public static AppLovinCommunicatorMessage create(Bundle r1, String r2, AppLovinCommunicatorPublisher r3) {
        return new AppLovinCommunicatorMessage(r1, r2, r3);
    }

    public abstract Bundle getMessageData();

    public abstract String getPublisherId();

    public abstract String getTopic();

    public String getUniqueId() {
        return this.a;
    }

    @Override // android.content.Intent
    public String toString() {
        return "AppLovinCommunicatorMessage{publisherId=" + getPublisherId() + ", topic=" + getTopic() + "', uniqueId='" + this.a + "', data=" + this.data + '}';
    }
}
