package com.yy.hiyo.channel.module.family;

import com.yy.appbase.common.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.IsAlmostDisbandRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class FamilyCommonPresent extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    public static final class a implements e<IsAlmostDisbandRes> {
        a() {
        }

        public void a(@Nullable IsAlmostDisbandRes r3) {
            if (r3 == null) goto L7;
            Boolean r0 = r3.will_disband;
            Intrinsics.checkNotNullExpressionValue(r0, "it.will_disband");
            if (r0.booleanValue() == false) goto L8;
            c0 r1 = ServiceManagerProxy.d();
            Intrinsics.e(r1);
            ((i0) r1.U(i0.class)).nO(r3.url);
            return;
        L8:
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(IsAlmostDisbandRes r1) {
            a(r1);
        }
    }

    public FamilyCommonPresent() {
    }

    public final void jf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        getChannel().E3().j9(r3, new a());
    }
}
