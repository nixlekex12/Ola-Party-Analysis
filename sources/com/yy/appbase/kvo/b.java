package com.yy.appbase.kvo;

import com.yy.appbase.extensions.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final UserInfoKS a(long r2) {
            UserInfoKS r0 = new UserInfoKS();
            f.j(r0);
            r0.uid = r2;
            return r0;
        }
    }

    static {
        a = new a(null);
    }
}
