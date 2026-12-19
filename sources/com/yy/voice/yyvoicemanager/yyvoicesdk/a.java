package com.yy.voice.yyvoicemanager.yyvoicesdk;

import com.yy.base.logger.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.ILogDelegate;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements ILogDelegate {

    @NotNull
    public static final C2721a a = null;

    /* JADX INFO: renamed from: com.yy.voice.yyvoicemanager.yyvoicesdk.a$a, reason: collision with other inner class name */
    public static final class C2721a {
        private C2721a() {
        }

        public /* synthetic */ C2721a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2721a(null);
    }

    public a() {
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void d(@Nullable String r1, @Nullable String r2) {
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void d(@Nullable String r1, @Nullable String r2, @Nullable Throwable r3) {
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void e(@Nullable String r3, @Nullable String r4) {
        m.d("AthLog" + r3, "format:" + r4, new Object[0]);
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void e(@Nullable String r3, @Nullable String r4, @Nullable Throwable r5) {
        m.c("AthLog" + r3, r4, r5, new Object[0]);
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void i(@Nullable String r3, @Nullable String r4) {
        m.l("AthLog" + r3, r4, new Object[0]);
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void v(@Nullable String r1, @Nullable String r2) {
    }

    @Override // tv.athena.live.api.ILogDelegate
    public void w(@Nullable String r3, @Nullable String r4) {
        m.w("AthLog" + r3, r4, new Object[0]);
    }
}
