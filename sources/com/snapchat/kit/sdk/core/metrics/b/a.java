package com.snapchat.kit.sdk.core.metrics.b;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.snapchat.kit.sdk.core.metrics.c;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final Type a = null;
    private final e b;

    static {
        a = new AnonymousClass1().getType();
    }

    @Inject
    a(e r1) {
        this.b = r1;
    }

    @NonNull
    private static <T extends Message> List<c<T>> a(@NonNull ProtoAdapter<T> r4, @NonNull List<c<String>> r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator<c<String>> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        c<String> r1 = r6.next();
        String r2 = r1.c();
        if (r2 == null) goto L4;
        r0.add(new c(r4.decode(Base64.decode(r2, 0)), r1.b()));     // Catch: Exception -> L11
        goto L4
    L12:
        return r0;
    }

    @NonNull
    private static <T extends Message> List<c<String>> b(@NonNull List<c<T>> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<c<T>> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        c<T> r1 = r5.next();
        r0.add(new c(Base64.encodeToString(r1.c().encode(), 0), r1.b()));     // Catch: Exception -> L8
        goto L4
    L9:
        return r0;
    }

    @Nullable
    @WorkerThread
    public <T extends Message> String a(List<c<T>> r3) {
        return this.b.v(b(r3), a);
    L4:
        return null;
    }

    @Nullable
    @WorkerThread
    public <T extends Message> List<c<T>> a(@NonNull ProtoAdapter<T> r4, String r5) {
        List r6 = (List) this.b.m(r5, a);     // Catch: JsonParseException -> L8
        if (r6 != null) goto L6;
        return null;
    L6:
        return a(r4, r6);
    L8:
        return null;
    }
}
