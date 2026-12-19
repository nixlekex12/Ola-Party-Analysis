package com.yy.hiyo.module.keepalive;

import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends k {

    @NotNull
    public static final C2120a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.module.keepalive.a$a, reason: collision with other inner class name */
    public static final class C2120a {
        private C2120a() {
        }

        public /* synthetic */ C2120a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2120a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    private final void mn() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "dark_mode");
        r0.f("ifield", tO());
        i.M(r0);
    }

    private final int tO() {
        if ((this.mContext.getResources().getConfiguration().uiMode & 48) != 32) goto L5;
        return 1;
    L5:
        return 0;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = e.l;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        mn();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }
}
