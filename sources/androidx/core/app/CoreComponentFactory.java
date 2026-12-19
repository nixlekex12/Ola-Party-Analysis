package androidx.core.app;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class CoreComponentFactory extends AppComponentFactory {

    @RestrictTo
    public interface a {
        Object getWrapper();
    }

    public CoreComponentFactory() {
    }

    static <T> T a(T r1) {
        if ((r1 instanceof a) == false) goto L7;
        T r0 = (T) ((a) r1).getWrapper();
        if (r0 == null) goto L7;
        return r0;
    L7:
        return r1;
    }

    @NonNull
    public Activity instantiateActivity(@NonNull ClassLoader r1, @NonNull String r2, @Nullable Intent r3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Activity) a(super.instantiateActivity(r1, r2, r3));
    }

    @NonNull
    public Application instantiateApplication(@NonNull ClassLoader r1, @NonNull String r2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Application) a(super.instantiateApplication(r1, r2));
    }

    @NonNull
    public ContentProvider instantiateProvider(@NonNull ClassLoader r1, @NonNull String r2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (ContentProvider) a(super.instantiateProvider(r1, r2));
    }

    @NonNull
    public BroadcastReceiver instantiateReceiver(@NonNull ClassLoader r1, @NonNull String r2, @Nullable Intent r3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (BroadcastReceiver) a(super.instantiateReceiver(r1, r2, r3));
    }

    @NonNull
    public Service instantiateService(@NonNull ClassLoader r1, @NonNull String r2, @Nullable Intent r3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Service) a(super.instantiateService(r1, r2, r3));
    }
}
