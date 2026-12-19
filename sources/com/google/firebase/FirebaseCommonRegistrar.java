package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.platforminfo.KotlinDetector;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public FirebaseCommonRegistrar() {
    }

    public static /* synthetic */ String a(Context r0) {
        return lambda$getComponents$3(r0);
    }

    public static /* synthetic */ String b(Context r0) {
        return lambda$getComponents$0(r0);
    }

    public static /* synthetic */ String c(Context r0) {
        return lambda$getComponents$1(r0);
    }

    public static /* synthetic */ String d(Context r0) {
        return lambda$getComponents$2(r0);
    }

    private static /* synthetic */ String lambda$getComponents$0(Context r0) {
        ApplicationInfo r1 = r0.getApplicationInfo();
        if (r1 != null) goto L5;
        return "";
    L5:
        return String.valueOf(r1.targetSdkVersion);
    }

    private static /* synthetic */ String lambda$getComponents$1(Context r2) {
        ApplicationInfo r3 = r2.getApplicationInfo();
        if (r3 != null) goto L5;
        return "";
    L5:
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        return "";
    L7:
        return String.valueOf(r3.minSdkVersion);
    }

    private static /* synthetic */ String lambda$getComponents$2(Context r3) {
        int r0 = Build.VERSION.SDK_INT;
        if (r3.getPackageManager().hasSystemFeature("android.hardware.type.television") == false) goto L7;
        return "tv";
    L7:
        if (r3.getPackageManager().hasSystemFeature("android.hardware.type.watch") == false) goto L11;
        return "watch";
    L11:
        if (r0 < 23) goto L17;
        if (r3.getPackageManager().hasSystemFeature("android.hardware.type.automotive") == false) goto L17;
        return "auto";
    L17:
        if (r0 >= 26) goto L19;
        return "";
    L19:
        if (r3.getPackageManager().hasSystemFeature("android.hardware.type.embedded") == false) goto L24;
        return "embedded";
    L24:
        return "";
    }

    private static /* synthetic */ String lambda$getComponents$3(Context r1) {
        String r2 = r1.getPackageManager().getInstallerPackageName(r1.getPackageName());
        if (r2 != null) goto L7;
        return "";
    L7:
        return safeValue(r2);
    }

    private static String safeValue(String r2) {
        return r2.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        ArrayList r0 = new ArrayList();
        r0.add(DefaultUserAgentPublisher.component());
        r0.add(DefaultHeartBeatController.component());
        r0.add(LibraryVersionComponent.create("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        r0.add(LibraryVersionComponent.create("fire-core", BuildConfig.VERSION_NAME));
        r0.add(LibraryVersionComponent.create("device-name", safeValue(Build.PRODUCT)));
        r0.add(LibraryVersionComponent.create("device-model", safeValue(Build.DEVICE)));
        r0.add(LibraryVersionComponent.create("device-brand", safeValue(Build.BRAND)));
        r0.add(LibraryVersionComponent.fromContext("android-target-sdk", new c()));
        r0.add(LibraryVersionComponent.fromContext("android-min-sdk", new d()));
        r0.add(LibraryVersionComponent.fromContext("android-platform", new e()));
        r0.add(LibraryVersionComponent.fromContext("android-installer", new f()));
        String r1 = KotlinDetector.detectVersion();
        if (r1 == null) goto L5;
        r0.add(LibraryVersionComponent.create("kotlin", r1));
    L5:
        return r0;
    }
}
