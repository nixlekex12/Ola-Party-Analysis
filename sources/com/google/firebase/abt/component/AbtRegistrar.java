package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.BuildConfig;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    public AbtRegistrar() {
    }

    public static /* synthetic */ AbtComponent a(ComponentContainer r0) {
        return lambda$getComponents$0(r0);
    }

    private static /* synthetic */ AbtComponent lambda$getComponents$0(ComponentContainer r3) {
        return new AbtComponent((Context) r3.get(Context.class), r3.getProvider(AnalyticsConnector.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.builder(AbtComponent.class).add(Dependency.required(Context.class)).add(Dependency.optionalProvider(AnalyticsConnector.class)).factory(new a()).build(), LibraryVersionComponent.create("fire-abt", BuildConfig.VERSION_NAME)});
    }
}
