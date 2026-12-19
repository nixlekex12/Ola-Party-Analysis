package com.yy.hiyo.user.profile;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.user.profile.bean.ModelData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class t1 extends com.yy.framework.core.k {

    @NotNull
    public static final a b = null;

    @Nullable
    private ProfileChannelsWindow a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<ModelData> {
        b() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ModelData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable ModelData r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    static {
        b = new a(null);
    }

    public t1(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L25;
        Object r7 = r6.obj;
        if ((r7 instanceof com.yy.hiyo.user.profile.b) == false) goto L12;
        com.yy.hiyo.user.profile.b r8 = (com.yy.hiyo.user.profile.b) r7;
    L13:
        if (r8 == null) goto L23;
        r1 r3 = r8.a();
        if (r3 != null) goto L17;
        r3 = r1.e.a(r8.b());
    L17:
        ModelData r4 = r3.h(new b());
        ProfileChannelsWindow r5 = this.a;
        if (r5 == null) goto L20;
        this.mWindowMgr.p(false, r5);
    L20:
        Context r9 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "environment.context");
        ProfileChannelsWindow r1 = new ProfileChannelsWindow(r9, this);
        this.a = r1;
        r1.setUid(r8.b());
        this.mWindowMgr.r(this.a, true);
        ProfileChannelsWindow r10 = this.a;
        if (r10 == null) goto L26;
        r10.Ac(r4);
        return;
    L26:
        return;
    L23:
        com.yy.base.logger.m.d("ProfileChannelsController", "open profile error", new Object[0]);
        return;
    L12:
        r8 = null;
        goto L13
    L25:
        return;
    L5:
        if (r6.what != com.yy.hiyo.user.base.e.K) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }

    public final void tO() {
        ProfileChannelsWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }
}
