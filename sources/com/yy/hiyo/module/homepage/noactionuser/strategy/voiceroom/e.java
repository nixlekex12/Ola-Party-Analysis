package com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.v;
import com.yy.hiyo.module.homepage.noactionuser.NoActionUserActiveStatic;
import com.yy.hiyo.module.homepage.noactionuser.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements com.yy.hiyo.module.homepage.noactionuser.c {

    @NotNull
    public static final a c = null;

    @Nullable
    private static e d;

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.e a;
    private i b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            e r0 = e.c();
            if (r0 != null) goto L6;
            e r1 = new e(r2);
            e.d(r1);
            return r1;
        L6:
            return r0;
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        this.a = r2;
    }

    public static final /* synthetic */ e c() {
        return d;
    }

    public static final /* synthetic */ void d(e r0) {
        d = r0;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void a() {
        com.yy.hiyo.module.homepage.noactionuser.c.a.a(this);
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void b() {
        i r3 = null;
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        v r0 = v.r();
        int r1 = com.yy.framework.core.d.OPEN_LIKE_ME_LIST;
        i r2 = this.b;
        if (r2 != null) goto L5;
        Intrinsics.x("voiceRoom");
    L6:
        r0.b(r1, r3.c());
        NoActionUserActiveStatic.a.b("", "", "", "", NoActionUserActiveStatic.WindowType.VOICE_ROOM);
        return;
    L5:
        r3 = r2;
        goto L6
    }

    public void e(@NotNull i r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        this.b = r10;
        d r0 = new d(r10, this, this.a.getContext(), null, 0, 24, null);
        if (this.a.b(r0) == false) goto L6;
        NoActionUserActiveStatic.a.d("", "", "", "", NoActionUserActiveStatic.WindowType.VOICE_ROOM);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void u1() {
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        NoActionUserActiveStatic.a.c("", "", "", "", NoActionUserActiveStatic.WindowType.VOICE_ROOM);
    }
}
