package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.collection.b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.InlineMe;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(@Nullable Collection<?> r0) {
        if (r0 != null) goto L6;
        return true;
    L6:
        return r0.isEmpty();
    }

    @NonNull
    @Deprecated
    @InlineMe
    @KeepForSdk
    public static <T> List<T> listOf() {
        return Collections.emptyList();
    }

    @NonNull
    @Deprecated
    @InlineMe
    @KeepForSdk
    public static <T> List<T> listOf(@NonNull T r0) {
        return Collections.singletonList(r0);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@NonNull T... r2) {
        int r0 = r2.length;
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L9;
        return Collections.unmodifiableList(Arrays.asList(r2));
    L9:
        return Collections.singletonList(r2[0]);
    L11:
        return Collections.emptyList();
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K r2, @NonNull V r3, @NonNull K r4, @NonNull V r5, @NonNull K r6, @NonNull V r7) {
        Map r0 = zza(3, false);
        r0.put(r2, r3);
        r0.put(r4, r5);
        r0.put(r6, r7);
        return Collections.unmodifiableMap(r0);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@NonNull K r2, @NonNull V r3, @NonNull K r4, @NonNull V r5, @NonNull K r6, @NonNull V r7, @NonNull K r8, @NonNull V r9, @NonNull K r10, @NonNull V r11, @NonNull K r12, @NonNull V r13) {
        Map r0 = zza(6, false);
        r0.put(r2, r3);
        r0.put(r4, r5);
        r0.put(r6, r7);
        r0.put(r8, r9);
        r0.put(r10, r11);
        r0.put(r12, r13);
        return Collections.unmodifiableMap(r0);
    }

    @NonNull
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@NonNull K[] r4, @NonNull V[] r5) {
        int r0 = r4.length;
        int r1 = r5.length;
        if (r0 != r1) goto L18;
        if (r0 == 0) goto L16;
        int r2 = 0;
        if (r0 == 1) goto L14;
        Map r3 = zza(r0, false);
    L9:
        if (r2 >= r4.length) goto L12;
        r3.put(r4[r2], r5[r2]);
        r2 = r2 + 1;
        goto L9
    L12:
        return Collections.unmodifiableMap(r3);
    L14:
        return Collections.singletonMap(r4[0], r5[0]);
    L16:
        return Collections.emptyMap();
    L18:
        throw new IllegalArgumentException("Key and values array lengths not equal: " + r0 + " != " + r1);
    }

    @NonNull
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int r1) {
        if (r1 != 0) goto L5;
        return new b();
    L5:
        return zzb(r1, true);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T r2, @NonNull T r3, @NonNull T r4) {
        Set r0 = zzb(3, false);
        r0.add(r2);
        r0.add(r3);
        r0.add(r4);
        return Collections.unmodifiableSet(r0);
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@NonNull T... r6) {
        int r0 = r6.length;
        if (r0 == 0) goto L23;
        if (r0 == 1) goto L21;
        if (r0 != 2) goto L9;
        T r1 = r6[0];
        T r7 = r6[1];
        Set r2 = zzb(2, false);
        r2.add(r1);
        r2.add(r7);
        return Collections.unmodifiableSet(r2);
    L9:
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L14;
        Set r3 = zzb(r0, false);
        Collections.addAll(r3, r6);
        return Collections.unmodifiableSet(r3);
    L14:
        T r4 = r6[0];
        T r5 = r6[1];
        T r8 = r6[2];
        T r9 = r6[3];
        Set r10 = zzb(4, false);
        r10.add(r4);
        r10.add(r5);
        r10.add(r8);
        r10.add(r9);
        return Collections.unmodifiableSet(r10);
    L17:
        return setOf(r6[0], r6[1], r6[2]);
    L21:
        return Collections.singleton(r6[0]);
    L23:
        return Collections.emptySet();
    }

    private static Map zza(int r1, boolean r2) {
        if (r1 > 256) goto L6;
        return new a(r1);
    L6:
        return new HashMap(r1, 1.0f);
    }

    private static Set zzb(int r2, boolean r3) {
        if (true == r3) goto L5;
        int r1 = 256;
    L6:
        if (r2 <= r1) goto L13;
        if (true == r3) goto L10;
        float r4 = 1.0f;
    L12:
        return new HashSet(r2, r4);
    L10:
        r4 = 0.75f;
        goto L12
    L13:
        return new b(r2);
    L5:
        r1 = TJ.FLAG_FORCESSE3;
        goto L6
    }
}
