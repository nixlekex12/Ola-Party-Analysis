package com.hiyo.grace.components;

import com.hago.kmmbase.g;
import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.o0;
import com.hiyo.grace.v1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public class b implements v1 {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public b() {
    }

    @Override // com.hiyo.grace.v1
    public boolean enableRetry(@NotNull Grace r3, long r4, @Nullable Throwable r6, @Nullable Request.c r7) {
        Intrinsics.checkNotNullParameter(r3, "grace");
        g r5 = r3.r();
        if (r5 == null) goto L6;
        r5.i("DefaultRetryStrategy", "code " + r4 + " group " + r7 + " e " + r6);
    L6:
        return o0.a.e(r6);
    }

    @Override // com.hiyo.grace.v1
    @Nullable
    public String getBackUpUrl(@Nullable String r1, @Nullable Request.c r2) {
        return null;
    }

    @Override // com.hiyo.grace.v1
    public int retryTimes() {
        return 1;
    }

    @Override // com.hiyo.grace.v1
    public boolean useBackupHostInLastRetry() {
        return v1.a.a(this);
    }
}
