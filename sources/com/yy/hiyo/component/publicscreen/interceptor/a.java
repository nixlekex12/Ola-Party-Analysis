package com.yy.hiyo.component.publicscreen.interceptor;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.publicscreen.FamilyChannelRecDiamondMsg;
import com.yy.hiyo.channel.cbase.publicscreen.callback.b;
import com.yy.hiyo.channel.cbase.publicscreen.callback.f;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCommonClickMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyGetLuckyBagMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyLuckBagMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyUpgradeMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f {

    @NotNull
    public static final C1792a b = null;

    @Nullable
    private final b a;

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.interceptor.a$a, reason: collision with other inner class name */
    public static final class C1792a {
        private C1792a() {
        }

        public /* synthetic */ C1792a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1792a(null);
    }

    public a(@Nullable b r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.f
    public boolean a(@NotNull BaseImMsg r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        m.l("FamilyMsgInterceptor", "type:" + r8 + ", msg:" + r7, new Object[0]);
        if ((r7 instanceof PureTextMsg) == false) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        boolean r4 = true;
    L18:
        if (r4 == false) goto L20;
        boolean r5 = true;
    L21:
        if (r5 == false) goto L23;
        boolean r6 = true;
    L24:
        if (r6 == true) goto L26;
        return true;
    L26:
        if (r8 != 2) goto L33;
        if (com.yy.appbase.account.b.n() == r7.getFrom()) goto L33;
        b r9 = this.a;
        if (r9 == null) goto L33;
        r9.a(r7);
    L33:
        if ((r7 instanceof FamilyCommonClickMsg) == true) goto L35;
        return false;
    L35:
        if (((FamilyCommonClickMsg) r7).isImportant() == false) goto L42;
        b r10 = this.a;
        if (r10 == null) goto L43;
        r10.b();
        return false;
    L43:
        return false;
    L42:
        return false;
    L23:
        r6 = r7 instanceof FamilyCommonClickMsg;
        goto L24
    L20:
        r5 = r7 instanceof FamilyCallMsg;
        goto L21
    L17:
        r4 = r7 instanceof FamilyUpgradeMsg;
        goto L18
    L14:
        r3 = r7 instanceof FamilyGetLuckyBagMsg;
        goto L15
    L11:
        r2 = r7 instanceof FamilyLuckBagMsg;
        goto L12
    L8:
        r1 = r7 instanceof FamilyChannelRecDiamondMsg;
        goto L9
    L5:
        r0 = r7 instanceof PlanTicketMsg;
        goto L6
    }
}
