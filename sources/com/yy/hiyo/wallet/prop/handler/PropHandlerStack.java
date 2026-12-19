package com.yy.hiyo.wallet.prop.handler;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import java.util.Vector;

/* JADX INFO: loaded from: classes9.dex */
public class PropHandlerStack extends Vector<com.yy.hiyo.wallet.base.revenue.prop.e> {
    public PropHandlerStack() {
    }

    @Nullable
    public synchronized com.yy.hiyo.wallet.base.revenue.prop.e peek() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (isEmpty() == true) goto L6;
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = elementAt(size() - 1);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return null;
    }

    @Nullable
    public synchronized com.yy.hiyo.wallet.base.revenue.prop.e pop() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (isEmpty() == true) goto L6;
        int r0 = size();     // Catch: Throwable -> L19
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = peek();     // Catch: Throwable -> L19
        removeElementAt(r0 - 1);     // Catch: Throwable -> L19
        com.yy.hiyo.wallet.base.revenue.prop.e r2 = peek();     // Catch: Throwable -> L19
        Object[] r5 = new Object[2];     // Catch: Throwable -> L19
        if (r1 != null) goto L11;
        String r7 = "";
    L12:
        r5[0] = r7;     // Catch: Throwable -> L19
        if (r2 != null) goto L15;
        String r3 = "";
    L16:
        r5[1] = r3;     // Catch: Throwable -> L19
        m.l("FTGiftHandlerStack", "pop old top: %s, new top: %s", r5);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r1;
    L15:
        r3 = r2.a();     // Catch: Throwable -> L19
        goto L16
    L11:
        r7 = r1.a();     // Catch: Throwable -> L19
        goto L12
    L6:
        monitor-exit(this);
        return null;
    }

    public com.yy.hiyo.wallet.base.revenue.prop.e push(com.yy.hiyo.wallet.base.revenue.prop.e r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = peek();
        addElement(r4);
        Object[] r1 = new Object[2];
        if (r0 != null) goto L8;
        String r2 = "";
    L9:
        r1[0] = r2;
        r1[1] = r4.a();
        m.l("FTGiftHandlerStack", "push old top: %s, new top: %s", r1);
        return r4;
    L8:
        r2 = r0.a();
        goto L9
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.prop.e remove(String r8) {
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = null;
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return null;
    L6:
        if (isEmpty() == false) goto L8;
        return null;
    L8:
        int r0 = size();
        int r3 = 0;
    L10:
        if (r3 >= r0) goto L15;
        com.yy.hiyo.wallet.base.revenue.prop.e r5 = elementAt(r3);
        if (r8.equals(r5.a()) == true) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        r1 = r5;
    L16:
        if (r3 == (-1)) goto L18;
        removeElementAt(r3);
    L18:
        m.l("FTGiftHandlerStack", "remove: %s, index: %d", new Object[]{r8, Integer.valueOf(r3)});
        return r1;
    L15:
        r3 = -1;
        goto L16
    }

    public synchronized int search(com.yy.hiyo.wallet.base.revenue.prop.e r2) {
        monitor-enter(this);
        if (r2 != null) goto L18;
        monitor-exit(this);
        return -1;
    L18:
        int r3 = lastIndexOf(r2);     // Catch: Throwable -> L15
        if (r3 < 0) goto L13;
        int r0 = size() - r3;
        monitor-exit(this);
        return r0;
    L13:
        monitor-exit(this);
        return -1;
    L15:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized com.yy.hiyo.wallet.base.revenue.prop.e search(String r6) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(r6) == false) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (isEmpty() == false) goto L12;
        monitor-exit(this);
        return null;
    L12:
        int r0 = size();     // Catch: Throwable -> L21
        int r2 = 0;
    L13:
        if (r2 >= r0) goto L19;
        com.yy.hiyo.wallet.base.revenue.prop.e r3 = elementAt(r2);     // Catch: Throwable -> L21
        if (r6.equals(r3.a()) == true) goto L16;
        r2 = r2 + 1;
        goto L13
    L16:
        monitor-exit(this);
        return r3;
    L19:
        monitor-exit(this);
        return null;
    }
}
