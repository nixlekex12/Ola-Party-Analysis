package com.yy.hiyo.im.session.recommend;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e6;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ImRecomType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    private final boolean d() {
        Calendar r0 = Calendar.getInstance();
        long r1 = d1.n("KEY_TIME_TO_ENTER_MBLL_FROM_DEEPLINK", 0);
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_SOCIAL_ROOM_RECOMMEND_GANG_UP_ICON);
        Boolean r5 = null;
        if ((r3 instanceof e6) == false) goto L5;
        e6 r4 = (e6) r3;
    L6:
        if (r4 == null) goto L8;
        r5 = Boolean.valueOf(r4.b());
    L8:
        m.l("GangupStrategy", "recommend enable gangup " + r5, new Object[0]);
        if (Intrinsics.c(r5, Boolean.TRUE) == true) goto L11;
        return false;
    L11:
        if (c() == true) goto L21;
        com.yy.hiyo.im.session.recommend.a r6 = com.yy.hiyo.im.session.recommend.a.a;
        if (r6.e(400) == false) goto L15;
    L18:
        return true;
    L15:
        if (com.yy.base.utils.m.s(r0, r1) == true) goto L18;
        if (r6.g() == true) goto L18;
        return false;
    L21:
        return false;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public boolean a() {
        return d();
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public void b() {
        d.a.a(this);
    }

    public boolean c() {
        return d.a.b(this);
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public int getType() {
        return ImRecomType.IM_RECOM_TYPE_GANG_UP.getValue();
    }
}
