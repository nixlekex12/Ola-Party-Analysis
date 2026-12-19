package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.component.AbtComponent;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    public RemoteConfigRegistrar() {
    }

    public static /* synthetic */ RemoteConfigComponent a(ComponentContainer r0) {
        return lambda$getComponents$0(r0);
    }

    private static /* synthetic */ RemoteConfigComponent lambda$getComponents$0(ComponentContainer r7) {
        return new RemoteConfigComponent((Context) r7.get(Context.class), (FirebaseApp) r7.get(FirebaseApp.class), (FirebaseInstallationsApi) r7.get(FirebaseInstallationsApi.class), ((AbtComponent) r7.get(AbtComponent.class)).get("frc"), r7.getProvider(AnalyticsConnector.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.builder(RemoteConfigComponent.class).add(Dependency.required(Context.class)).add(Dependency.required(FirebaseApp.class)).add(Dependency.required(FirebaseInstallationsApi.class)).add(Dependency.required(AbtComponent.class)).add(Dependency.optionalProvider(AnalyticsConnector.class)).factory(new n()).eagerInDefaultApp().build(), LibraryVersionComponent.create("fire-rc", BuildConfig.VERSION_NAME)});
    }
}
