package com.yy.appbase.abtest;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AbTestHttpDelegate implements com.yy.abtest.http.c {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.abtest.http.e {
        private final int a;

        @NotNull
        private final String b;

        public b(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.abtest.http.e
        @NotNull
        public String getBody() {
            return this.b;
        }
    }

    static {
        a = new a(null);
    }

    public AbTestHttpDelegate() {
    }

    @Override // com.yy.abtest.http.c
    public void a(@NotNull com.yy.abtest.http.d r2, @Nullable final com.yy.abtest.http.b r3) {
        Intrinsics.checkNotNullParameter(r2, "request");
        HttpUtil.get().url(r2.getUrl()).execute(new AbTestHttpDelegate$get$1(r3));
    }
}
