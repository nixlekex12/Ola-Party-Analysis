package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class ic extends ea {

    @Nullable
    public final Map<String, String> A;

    @NotNull
    public final AtomicBoolean B;
    public final int y;
    public final int z;

    public ic(@NotNull String r12, @NotNull String r13, @Nullable ce r14, @Nullable String r15, int r16, int r17, @Nullable Map<String, String> r18, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r12, "requestType");
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r19, "requestContentType");
        super(r12, r13, r14, s4.a(s4.a, false, 1, null), null, r19, false, 64);
        this.y = r16;
        this.z = r17;
        this.A = r18;
        this.m = r15;
        this.B = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.ea
    @WorkerThread
    public void f() {
        super.f();
        Map<String, String> r0 = this.A;
        if (r0 == null) goto L14;
        Set<Map.Entry<String, String>> r1 = r0.entrySet();
        if (r1 == null) goto L20;
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L21;
        Map.Entry r3 = (Map.Entry) r2.next();
        if (this.i.containsKey(r3.getKey()) == true) goto L10;
        Map<String, String> r4 = this.i;
        Object r5 = r3.getKey();
        r4.put((String) r5, (String) r3.getValue());
        goto L10
    L21:
        return;
    L20:
        return;
    }
}
