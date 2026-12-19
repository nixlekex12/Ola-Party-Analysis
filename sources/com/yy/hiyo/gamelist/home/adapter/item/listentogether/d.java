package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.listentogether.a> {

    public static final class a implements Function1<ListenTogetherItemData, Unit> {
        a() {
        }

        public void a(@NotNull ListenTogetherItemData r3) {
            Intrinsics.checkNotNullParameter(r3, "it");
            EnterParam.b r4 = EnterParam.of(r3.getCid());
            int r0 = EnterParam.e.n;
            EnterParam r5 = r4.Z(r0).o0("JOIN_GROUP_FROM", Integer.valueOf(r0)).e0(false).V();
            Message r1 = Message.obtain();
            r1.what = com.yy.appbase.a.d.f;
            r1.obj = r5;
            v.r().v(r1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListenTogetherItemData r1) {
            a(r1);
            return Unit.a;
        }
    }

    public d() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.item.listentogether.a h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        a r6 = new a();
        View r7 = X2CUtils.inflate(r4.getContext(), R.layout.home_item_listen_together, r4, false);
        com.yy.hiyo.channel.base.hiido.a.a.o(1);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView");
        return new c(r7, r6);
    }
}
