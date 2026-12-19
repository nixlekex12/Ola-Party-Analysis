package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.BiConsumer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigGetParameterHandler {
    static final Pattern FALSE_REGEX = null;

    @VisibleForTesting
    public static final Charset FRC_BYTE_ARRAY_ENCODING = null;
    static final Pattern TRUE_REGEX = null;
    private final ConfigCacheClient activatedConfigsCache;
    private final ConfigCacheClient defaultConfigsCache;
    private final Executor executor;
    private final Set<BiConsumer<String, ConfigContainer>> listeners;

    static {
        FRC_BYTE_ARRAY_ENCODING = Charset.forName("UTF-8");
        TRUE_REGEX = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        FALSE_REGEX = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public ConfigGetParameterHandler(Executor r2, ConfigCacheClient r3, ConfigCacheClient r4) {
        this.listeners = new HashSet();
        this.executor = r2;
        this.activatedConfigsCache = r3;
        this.defaultConfigsCache = r4;
    }

    public static /* synthetic */ void a(BiConsumer r0, String r1, ConfigContainer r2) {
        lambda$callListeners$0(r0, r1, r2);
    }

    private void callListeners(final String r6, final ConfigContainer r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        Set<BiConsumer<String, ConfigContainer>> r0 = this.listeners;
        monitor-enter(r0);
        Iterator<BiConsumer<String, ConfigContainer>> r1 = this.listeners.iterator();     // Catch: Throwable -> L12
    L8:
        if (r1.hasNext() == false) goto L10;
        final BiConsumer<String, ConfigContainer> r2 = r1.next();     // Catch: Throwable -> L12
        this.executor.execute(new h(r2, r6, r7));     // Catch: Throwable -> L12
        goto L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static ConfigContainer getConfigsFromCache(ConfigCacheClient r0) {
        return r0.getBlocking();
    }

    @Nullable
    private static Double getDoubleFromCache(ConfigCacheClient r1, String r2) {
        ConfigContainer r3 = getConfigsFromCache(r1);
        if (r3 != null) goto L8;
        return null;
    L8:
        return Double.valueOf(r3.getConfigs().getDouble(r2));
    L7:
        return null;
    }

    private static Set<String> getKeySetFromCache(ConfigCacheClient r2) {
        HashSet r0 = new HashSet();
        ConfigContainer r3 = getConfigsFromCache(r2);
        if (r3 != null) goto L5;
        return r0;
    L5:
        Iterator<String> r4 = r3.getConfigs().keys();
    L7:
        if (r4.hasNext() == false) goto L9;
        r0.add(r4.next());
        goto L7
    L9:
        return r0;
    }

    private static TreeSet<String> getKeysByPrefix(String r3, ConfigContainer r4) {
        TreeSet<String> r0 = new TreeSet();
        Iterator<String> r5 = r4.getConfigs().keys();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r1 = r5.next();
        if (r1.startsWith(r3) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    @Nullable
    private static Long getLongFromCache(ConfigCacheClient r1, String r2) {
        ConfigContainer r3 = getConfigsFromCache(r1);
        if (r3 != null) goto L8;
        return null;
    L8:
        return Long.valueOf(r3.getConfigs().getLong(r2));
    L7:
        return null;
    }

    @Nullable
    private static String getStringFromCache(ConfigCacheClient r1, String r2) {
        ConfigContainer r3 = getConfigsFromCache(r1);
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.getConfigs().getString(r2);
    L7:
        return null;
    }

    private static /* synthetic */ void lambda$callListeners$0(BiConsumer r0, String r1, ConfigContainer r2) {
        r0.accept(r1, r2);
    }

    private static void logParameterValueDoesNotExist(String r2, String r3) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", new Object[]{r3, r2}));
    }

    public void addListener(BiConsumer<String, ConfigContainer> r3) {
        Set<BiConsumer<String, ConfigContainer>> r0 = this.listeners;
        monitor-enter(r0);
        this.listeners.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public Map<String, FirebaseRemoteConfigValue> getAll() {
        HashSet r0 = new HashSet();
        r0.addAll(getKeySetFromCache(this.activatedConfigsCache));
        r0.addAll(getKeySetFromCache(this.defaultConfigsCache));
        HashMap r1 = new HashMap();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r3 = (String) r2.next();
        r1.put(r3, getValue(r3));
        goto L4
    L6:
        return r1;
    }

    public boolean getBoolean(String r5) {
        String r0 = getStringFromCache(this.activatedConfigsCache, r5);
        if (r0 != null) goto L5;
    L12:
        String r1 = getStringFromCache(this.defaultConfigsCache, r5);
        if (r1 != null) goto L15;
    L20:
        logParameterValueDoesNotExist(r5, "Boolean");
        return false;
    L15:
        if (TRUE_REGEX.matcher(r1).matches() == false) goto L18;
        return true;
    L18:
        if (FALSE_REGEX.matcher(r1).matches() == false) goto L20;
        return false;
    L5:
        if (TRUE_REGEX.matcher(r0).matches() == false) goto L9;
        callListeners(r5, getConfigsFromCache(this.activatedConfigsCache));
        return true;
    L9:
        if (FALSE_REGEX.matcher(r0).matches() == false) goto L12;
        callListeners(r5, getConfigsFromCache(this.activatedConfigsCache));
        return false;
    }

    public byte[] getByteArray(String r3) {
        String r0 = getStringFromCache(this.activatedConfigsCache, r3);
        if (r0 == null) goto L6;
        callListeners(r3, getConfigsFromCache(this.activatedConfigsCache));
        return r0.getBytes(FRC_BYTE_ARRAY_ENCODING);
    L6:
        String r1 = getStringFromCache(this.defaultConfigsCache, r3);
        if (r1 != null) goto L9;
        logParameterValueDoesNotExist(r3, "ByteArray");
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_BYTE_ARRAY;
    L9:
        return r1.getBytes(FRC_BYTE_ARRAY_ENCODING);
    }

    public double getDouble(String r3) {
        Double r0 = getDoubleFromCache(this.activatedConfigsCache, r3);
        if (r0 == null) goto L6;
        callListeners(r3, getConfigsFromCache(this.activatedConfigsCache));
        return r0.doubleValue();
    L6:
        Double r1 = getDoubleFromCache(this.defaultConfigsCache, r3);
        if (r1 != null) goto L9;
        logParameterValueDoesNotExist(r3, "Double");
        return 0.0d;
    L9:
        return r1.doubleValue();
    }

    public Set<String> getKeysByPrefix(String r3) {
        if (r3 != null) goto L4;
        r3 = "";
    L4:
        TreeSet r0 = new TreeSet();
        ConfigContainer r1 = getConfigsFromCache(this.activatedConfigsCache);
        if (r1 == null) goto L7;
        r0.addAll(getKeysByPrefix(r3, r1));
    L7:
        ConfigContainer r2 = getConfigsFromCache(this.defaultConfigsCache);
        if (r2 == null) goto L10;
        r0.addAll(getKeysByPrefix(r3, r2));
    L10:
        return r0;
    }

    public long getLong(String r3) {
        Long r0 = getLongFromCache(this.activatedConfigsCache, r3);
        if (r0 == null) goto L6;
        callListeners(r3, getConfigsFromCache(this.activatedConfigsCache));
        return r0.longValue();
    L6:
        Long r1 = getLongFromCache(this.defaultConfigsCache, r3);
        if (r1 != null) goto L9;
        logParameterValueDoesNotExist(r3, "Long");
        return 0;
    L9:
        return r1.longValue();
    }

    public String getString(String r3) {
        String r0 = getStringFromCache(this.activatedConfigsCache, r3);
        if (r0 == null) goto L6;
        callListeners(r3, getConfigsFromCache(this.activatedConfigsCache));
        return r0;
    L6:
        String r1 = getStringFromCache(this.defaultConfigsCache, r3);
        if (r1 == null) goto L9;
        return r1;
    L9:
        logParameterValueDoesNotExist(r3, "String");
        return "";
    }

    public FirebaseRemoteConfigValue getValue(String r3) {
        String r0 = getStringFromCache(this.activatedConfigsCache, r3);
        if (r0 == null) goto L6;
        callListeners(r3, getConfigsFromCache(this.activatedConfigsCache));
        return new FirebaseRemoteConfigValueImpl(r0, 2);
    L6:
        String r1 = getStringFromCache(this.defaultConfigsCache, r3);
        if (r1 != null) goto L9;
        logParameterValueDoesNotExist(r3, "FirebaseRemoteConfigValue");
        return new FirebaseRemoteConfigValueImpl("", 0);
    L9:
        return new FirebaseRemoteConfigValueImpl(r1, 1);
    }
}
