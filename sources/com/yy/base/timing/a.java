package com.yy.base.timing;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final C0843a b = null;
    private final boolean a;

    /* JADX INFO: renamed from: com.yy.base.timing.a$a, reason: collision with other inner class name */
    public static final class C0843a {
        private C0843a() {
        }

        public /* synthetic */ C0843a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C0843a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "label");
        this("TimingLogger", r2);
    }

    public a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "label");
        this.a = l.F();
    }

    public final void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "splitLabel");
    }

    public final void b() {
    }
}
