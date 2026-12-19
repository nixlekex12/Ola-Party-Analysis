package com.yy.base.event.kvo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.core.h;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.yy.base.event.core.c {
    private final transient HashMap<String, com.yy.base.event.kvo.helper.b.a> mKvoValues;

    public e() {
        this.mKvoValues = com.yy.base.event.kvo.helper.b.e(getClass());
    }

    @Override // com.yy.base.event.core.c
    protected h buildEventReceiverList(com.yy.base.event.core.a r2) {
        return new d(r2, this);
    }

    public com.yy.base.event.kvo.helper.b.a declaredKvoField(String r2) {
        return this.mKvoValues.get(r2);
    }

    public void notifyKvoEvent(@NonNull String r3) {
        com.yy.base.event.kvo.helper.b.a r0 = declaredKvoField(r3);
        if (r0 != null) goto L10;
        return;
    L10:
        Object r1 = r0.a.get(this);     // Catch: IllegalAccessException -> L7
        b r4 = b.l(this, r3);     // Catch: IllegalAccessException -> L7
        r4.s(r1);     // Catch: IllegalAccessException -> L7
        r4.r(r1);     // Catch: IllegalAccessException -> L7
        notifyEvent(r4);     // Catch: IllegalAccessException -> L7
        return;
    L7:
        e = move-exception;
        m.d("KvoEvent", "get field value failed : " + e.toString(), new Object[0]);
    }

    public void notifyKvoEvent(@NonNull String r3, @Nullable Object r4) {
        com.yy.base.event.kvo.helper.b.a r0 = declaredKvoField(r3);
        if (r0 != null) goto L10;
        return;
    L10:
        Field r1 = r0.a;     // Catch: IllegalAccessException -> L7
        Object r2 = r1.get(this);     // Catch: IllegalAccessException -> L7
        r1.set(this, r4);     // Catch: IllegalAccessException -> L7
        b r5 = b.l(this, r3);     // Catch: IllegalAccessException -> L7
        r5.s(r2);     // Catch: IllegalAccessException -> L7
        r5.r(r4);     // Catch: IllegalAccessException -> L7
        notifyEvent(r5);     // Catch: IllegalAccessException -> L7
        return;
    L7:
        e = move-exception;
        m.d("KvoEvent", "get field value failed : " + e.toString(), new Object[0]);
    }

    public void setValue(@NonNull String r7, @Nullable Object r8) {
        Object r0 = null;
        com.yy.base.event.kvo.helper.b.a r1 = declaredKvoField(r7);     // Catch: Exception -> L14
        if (r1 != null) goto L6;
        return;
    L6:
        Field r2 = r1.a;     // Catch: Exception -> L14
        r0 = r2.get(this);     // Catch: Exception -> L14
        if (r0 != null) goto L11;
        if (r8 == null) goto L26;
    L12:
        r2.set(this, r8);     // Catch: Exception -> L14
        b r3 = b.l(this, r7);     // Catch: Exception -> L14
        r3.s(r0);     // Catch: Exception -> L14
        r3.r(r8);     // Catch: Exception -> L14
        notifyEvent(r3);     // Catch: Exception -> L14
        return;
    L26:
        return;
    L11:
        if (r0.equals(r8) == false) goto L12;
        return;
    L14:
        e = move-exception;
        m.c("KvoEvent", "notify kvo event failed:", e, new Object[0]);
        if (g.f == false) goto L30;
        boolean r4 = d1.g("pageautoswitch", false);
        boolean r5 = d1.g("pageautovoiceswitch", false);
        if (r4 == true) goto L31;
        if (r5 == true) goto L32;
        StringBuilder r6 = new StringBuilder();
        r6.append("exception when setValue, key: ");
        r6.append(r7);
        r6.append(", oldValue");
        if (r0 != null) goto L23;
        String r9 = "null";
    L24:
        r6.append(r9);
        r6.append(", newValue");
        r6.append(r8);
        r6.append(", error: ");
        r6.append(e.toString());
        throw new RuntimeException(r6.toString(), e);
    L23:
        r9 = r0.toString();
        goto L24
    L32:
        return;
    L31:
        return;
    }
}
