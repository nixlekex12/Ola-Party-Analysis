package com.yy.hiyo.tools.revenue.actweb;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends o {

    @NotNull
    private final String e;

    @SourceDebugExtension
    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;

        @NotNull
        private String d;
        private com.yy.appbase.callback.e e;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "0";
            this.d = "";
        }

        @NotNull
        public final f a() {
            String r1 = this.a;
            String r2 = this.b;
            String r3 = this.c;
            String r4 = this.d;
            com.yy.appbase.callback.e r0 = this.e;
            if (r0 != null) goto L6;
            Intrinsics.x("viewInstantiateListener");
            r0 = null;
        L6:
            return new f(r1, r2, r3, r4, r0);
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
            this.b = r2;
            return this;
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "jumpUrl");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "tittle");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a f(@NotNull com.yy.appbase.callback.e r2) {
            Intrinsics.checkNotNullParameter(r2, "viewInstantiateListener");
            this.e = r2;
            return this;
        }
    }

    public f(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull com.yy.appbase.callback.e r6) {
        Intrinsics.checkNotNullParameter(r2, "tittle");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r4, "tabType");
        Intrinsics.checkNotNullParameter(r5, "jumpUrl");
        Intrinsics.checkNotNullParameter(r6, "viewInstantiateListener");
        super(r2, r4, r5, r6);
        this.e = r3;
    }

    @NotNull
    public final String d() {
        return this.e;
    }
}
