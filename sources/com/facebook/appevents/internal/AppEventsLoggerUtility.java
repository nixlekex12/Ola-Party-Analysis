package com.facebook.appevents.internal;

import android.content.Context;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AppEventsLoggerUtility {

    @NotNull
    public static final AppEventsLoggerUtility a = null;

    @NotNull
    private static final Map<GraphAPIActivityType, String> b = null;

    @Metadata
    public static final enum GraphAPIActivityType extends Enum<GraphAPIActivityType> {
        private static final /* synthetic */ GraphAPIActivityType[] $VALUES = null;
        public static final GraphAPIActivityType CUSTOM_APP_EVENTS = null;
        public static final GraphAPIActivityType MOBILE_INSTALL_EVENT = null;

        private static final /* synthetic */ GraphAPIActivityType[] $values() {
            return new GraphAPIActivityType[]{MOBILE_INSTALL_EVENT, CUSTOM_APP_EVENTS};
        }

        static {
            MOBILE_INSTALL_EVENT = new GraphAPIActivityType("MOBILE_INSTALL_EVENT", 0);
            CUSTOM_APP_EVENTS = new GraphAPIActivityType("CUSTOM_APP_EVENTS", 1);
            $VALUES = $values();
        }

        private GraphAPIActivityType(String r1, int r2) {
            super(r1, r2);
        }

        public static GraphAPIActivityType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (GraphAPIActivityType) Enum.valueOf(GraphAPIActivityType.class, r1);
        }

        public static GraphAPIActivityType[] values() {
            GraphAPIActivityType[] r0 = $VALUES;
            return (GraphAPIActivityType[]) Arrays.copyOf(r0, r0.length);
        }
    }

    static {
        a = new AppEventsLoggerUtility();
        b = j0.j(new Pair[]{o.a(GraphAPIActivityType.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), o.a(GraphAPIActivityType.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS")});
    }

    private AppEventsLoggerUtility() {
    }

    @JvmStatic
    @NotNull
    public static final JSONObject a(@NotNull GraphAPIActivityType r2, @Nullable com.facebook.internal.b r3, @Nullable String r4, boolean r5, @NotNull Context r6) throws JSONException {
        Intrinsics.checkNotNullParameter(r2, "activityType");
        Intrinsics.checkNotNullParameter(r6, "context");
        JSONObject r0 = new JSONObject();
        r0.put("event", b.get(r2));
        String r7 = AppEventsLogger.b.d();
        if (r7 == null) goto L5;
        r0.put("app_user_id", r7);
    L5:
        z0.F0(r0, r3, r4, r5, r6);
        z0.G0(r0, r6);     // Catch: Exception -> L8
    L10:
        JSONObject r8 = z0.D();
        if (r8 == null) goto L16;
        Iterator<String> r9 = r8.keys();
    L14:
        if (r9.hasNext() == false) goto L16;
        String r10 = r9.next();
        r0.put(r10, r8.get(r10));
    L16:
        r0.put("application_package_name", r6.getPackageName());
        return r0;
    L8:
        e = move-exception;
        n0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", new Object[]{e.toString()});
        goto L10
    }
}
