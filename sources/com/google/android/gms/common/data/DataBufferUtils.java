package com.google.android.gms.common.data;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class DataBufferUtils {
    private DataBufferUtils() {
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeAndClose(@NonNull DataBuffer<E> r3) {
        ChangeNotifyingArrayList r0 = (ArrayList<T>) new ArrayList(r3.getCount());
        Iterator<E> r1 = r3.iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L8;
        r0.add(r1.next().freeze());     // Catch: Throwable -> L10
        goto L5
    L8:
        r3.close();
        return r0;
    L10:
        th = move-exception;
        r3.close();
        throw th;
    }

    public static boolean hasData(@NonNull DataBuffer<?> r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.getCount() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean hasNextPage(@NonNull DataBuffer<?> r1) {
        Bundle r2 = r1.getMetadata();
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.getString("next_page_token") == null) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean hasPrevPage(@NonNull DataBuffer<?> r1) {
        Bundle r2 = r1.getMetadata();
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.getString("prev_page_token") == null) goto L10;
        return true;
    L10:
        return false;
    }
}
