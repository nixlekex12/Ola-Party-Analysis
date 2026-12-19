package com.yy.appbase.push;

import androidx.core.app.NotificationCompat;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    @Nullable
    private NotificationCompat.d a;

    @Nullable
    private NotificationCompat.d b;

    public n() {
    }

    @Nullable
    public final NotificationCompat.d a() {
        return this.a;
    }

    @Nullable
    public final NotificationCompat.d b() {
        return this.b;
    }

    public final void c(@Nullable NotificationCompat.d r1) {
        this.a = r1;
    }

    public final void d(@Nullable NotificationCompat.d r1) {
        this.b = r1;
    }
}
