package com.yy.hiyo.user.profile.medal;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.user.base.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.growth.srv.influence.UpLevelInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends k {

    @NotNull
    public static final C2413a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.medal.a$a, reason: collision with other inner class name */
    public static final class C2413a {
        private C2413a() {
        }

        public /* synthetic */ C2413a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2413a(null);
    }

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    private final void tO(UpLevelInfo r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        c r0 = new c(r2);
        this.mDialogLinkManager.x(r0);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        UpLevelInfo r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = e.D;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L16;
        Object r5 = r4.obj;
        if ((r5 instanceof UpLevelInfo) == false) goto L14;
        r0 = (UpLevelInfo) r5;
    L14:
        tO(r0);
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
