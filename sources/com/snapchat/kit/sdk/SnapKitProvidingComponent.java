package com.snapchat.kit.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.snap.kit.sdk.model.SnapKitStorySnapView;
import com.snapchat.kit.sdk.core.controller.LoginStateController;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.business.KitEventBaseFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.networking.AuthTokenManager;
import com.snapchat.kit.sdk.core.networking.ClientFactory;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
public interface SnapKitProvidingComponent {
    MetricQueue<ServerEvent> analyticsEventQueue();

    ClientFactory apiFactory();

    AuthTokenManager authTokenManager();

    @Named
    String clientId();

    Context context();

    com.google.gson.e gson();

    KitEventBaseFactory kitEventBaseFactory();

    LoginStateController logoutController();

    MetricQueue<OpMetric> operationalMetricsQueue();

    @Named
    String redirectUrl();

    SharedPreferences sharedPreferences();

    MetricQueue<SnapKitStorySnapView> snapViewEventQueue();
}
