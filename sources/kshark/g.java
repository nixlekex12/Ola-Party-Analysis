package kshark;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.lang.reflect.Field;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g {
    public static final /* synthetic */ String a() {
        return d();
    }

    public static final /* synthetic */ int b() {
        return e();
    }

    public static final /* synthetic */ String c() {
        return f();
    }

    private static final String d() {
        Object r0 = Class.forName("android.os.Build").getDeclaredField("MANUFACTURER").get(null);     // Catch: Exception -> L7
        if (r0 == null) goto L6;
        return (String) r0;
    L6:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L7
    L7:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }

    private static final int e() {
        Object r0 = Class.forName("android.os.Build$VERSION").getDeclaredField("SDK_INT").get(null);     // Catch: Exception -> L7
        if (r0 == null) goto L6;
        return ((Integer) r0).intValue();
    L6:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L7
    L7:
        return -1;
    }

    private static final String f() {
        Field r0 = Class.forName("leakcanary.internal.InternalLeakCanary").getDeclaredField("version");     // Catch: Exception -> L7
        r0.setAccessible(true);     // Catch: Exception -> L7
        Object r1 = r0.get(null);     // Catch: Exception -> L7
        if (r1 == null) goto L6;
        return (String) r1;
    L6:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L7
    L7:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }
}
