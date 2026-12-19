package org.chromium.net.impl;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.concurrent.Executor;
import org.chromium.net.d0;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CronetEngineBase extends org.chromium.net.g {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Idempotency {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestPriority {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamPriority {
    }

    public CronetEngineBase() {
    }

    @Override // org.chromium.net.g, org.chromium.net.d
    public /* bridge */ /* synthetic */ d0.a e(String r1, d0.b r2, Executor r3) {
        return h(r1, r2, r3);
    }

    @Override // org.chromium.net.g
    public org.chromium.net.h.a h(String r2, d0.b r3, Executor r4) {
        return new m(r2, r3, r4, this);
    }

    protected abstract UrlRequestBase i(String r1, d0.b r2, Executor r3, int r4, Collection<Object> r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, boolean r11, int r12, @Nullable org.chromium.net.x.a r13, int r14);
}
