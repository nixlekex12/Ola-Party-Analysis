package com.yy.hiyo.growth.notify;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class NotifyTestData {
    private final long notifyTime;

    public NotifyTestData(long r1) {
        this.notifyTime = r1;
    }

    public static /* synthetic */ NotifyTestData copy$default(NotifyTestData r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.notifyTime;
    L6:
        return r0.copy(r1);
    }

    public final long component1() {
        return this.notifyTime;
    }

    @NotNull
    public final NotifyTestData copy(long r2) {
        return new NotifyTestData(r2);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof NotifyTestData) == true) goto L9;
        return false;
    L9:
        if (this.notifyTime == ((NotifyTestData) r8).notifyTime) goto L11;
        return false;
    L11:
        return true;
    }

    public final long getNotifyTime() {
        return this.notifyTime;
    }

    public int hashCode() {
        return b.a(this.notifyTime);
    }

    @NotNull
    public String toString() {
        return "NotifyTestData(notifyTime=" + this.notifyTime + ')';
    }
}
