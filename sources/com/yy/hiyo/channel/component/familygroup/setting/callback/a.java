package com.yy.hiyo.channel.component.familygroup.setting.callback;

import com.yy.appbase.data.n;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.proto.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a extends g0 {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.callback.a$a, reason: collision with other inner class name */
    public static final class C1285a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, boolean r1, r.d r2, int r3, com.yy.base.callback.a r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L6;
            r4 = null;
        L6:
            r0.Om(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
        }
    }

    void M7(long r1);

    void Om(boolean r1, @NotNull r.d r2, int r3, @Nullable com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r4);

    void Z();

    void aw(int r1, boolean r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void lM(boolean r1, @NotNull r.d r2, int r3, @Nullable com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r4);

    void onBack();

    void p2(int r1, boolean r2, @NotNull FamilyMemberItemData r3);

    void rI();

    @NotNull
    String x();
}
