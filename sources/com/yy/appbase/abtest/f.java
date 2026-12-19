package com.yy.appbase.abtest;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    @JvmField
    @NotNull
    protected String a;

    @JvmField
    @NotNull
    protected final ConcurrentHashMap<String, a> b;

    protected static final class a {

        @NotNull
        private final j<?> a;

        public a(@NotNull j<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "config");
            this.a = r2;
        }

        @NotNull
        public final j<?> a() {
            return this.a;
        }
    }

    public f() {
        this.a = "BaseABDefine";
        this.b = new ConcurrentHashMap();
    }

    public void a(@Nullable j<?> r4) {
        if (r4 == null) goto L5;
        ConcurrentHashMap<String, a> r0 = this.b;
        String r1 = r4.getTestId();
        Intrinsics.checkNotNullExpressionValue(r1, "config.getTestId()");
        r0.put(r1, new a(r4));
        return;
    }

    protected final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
    }
}
