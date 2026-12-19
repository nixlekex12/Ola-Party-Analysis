package com.yy.appbase.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m<T> {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T> l<T> a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            return new l(r2, r4);
        }

        @NotNull
        public final <T> n<T> b(T r2) {
            return new n(r2);
        }
    }

    static {
        a = new a(null);
    }

    private m() {
    }

    public /* synthetic */ m(DefaultConstructorMarker r1) {
        this();
    }
}
