package com.yy.hiyo.gamelist.home.data.parse;

import com.live.party.R;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.gamelist.home.adapter.item.room.ChannelSpecialDataCenter;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.room.api.rrec.GhpModuleType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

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

    public q() {
        ChannelLabelBox.a.l();
    }

    public static /* synthetic */ void a(TabStatic r0, AModuleData r1, Ref$LongRef r2) {
        d(r0, r1, r2);
    }

    private static final void d(TabStatic r3, AModuleData r4, Ref$LongRef r5) {
        Intrinsics.checkNotNullParameter(r3, "$tabStatic");
        Intrinsics.checkNotNullParameter(r4, "$homeItem");
        Intrinsics.checkNotNullParameter(r5, "$moduleLimit");
        ChannelSpecialDataCenter.a r0 = ChannelSpecialDataCenter.j;
        Long r1 = r3.TID;
        Intrinsics.checkNotNullExpressionValue(r1, "tabStatic.TID");
        r0.j(r1.longValue()).U(r4, (int) r3.SpecialCEType.longValue(), r5.element);
    }

    public final void b(@NotNull AModuleData r3, @NotNull TabStatic r4) {
        Intrinsics.checkNotNullParameter(r3, "moduleData");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        if (r4.TabType != TabTypeEnum.TabChannelSpecialEnt) goto L13;
        int r5 = (int) r4.SpecialCEType.longValue();
        if (r5 != GhpModuleType.GHP_MODULE_TYPE_Live.getValue()) goto L9;
        r3.hasMore = true;
        r3.bottomMoreText = com.yy.base.utils.x0.k(R.string.home_module_bottom_more_tip_live);
        StringBuilder r6 = new StringBuilder();
        r6.append(com.yy.base.env.a.a());
        String r0 = "channel/channelList?top_type=1";
    L7:
        r6.append(r0);
        r3.jumpUri = r6.toString();
    L11:
        com.yy.base.logger.m.l("ChannelSpecialModuleParser", "parse bottomMoreText: " + r3.bottomMoreText + ", jumpUri: " + r3.jumpUri, new Object[0]);
        return;
    L9:
        if (r5 != GhpModuleType.GHP_MODULE_TYPE_RECOM.getValue()) goto L11;
        r3.hasMore = true;
        r3.bottomMoreText = com.yy.base.utils.x0.k(R.string.home_module_bottom_more_tip_party);
        r6 = new StringBuilder();
        r6.append(com.yy.base.env.a.a());
        r0 = "channel/channelList?top_type=0";
        goto L7
    }

    public final void c(@NotNull final AModuleData r3, @NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r4, @NotNull final TabStatic r5, @NotNull Tab r6) {
        Intrinsics.checkNotNullParameter(r3, "homeItem");
        Intrinsics.checkNotNullParameter(r4, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Intrinsics.checkNotNullParameter(r6, "tab");
        com.yy.base.logger.m.l("ChannelSpecialModuleParser", "parse tid: " + r5.TID + ", uiType: " + r5.UIType + ", column: " + r5.MaxColumn + ", title: " + r3.title + ", desc: " + r3.desc + "moduleType: " + r5.SpecialCEType, new Object[0]);
        final Ref$LongRef r7 = new Ref$LongRef();
        if ((r3 instanceof GridHorizonModuleData) == false) goto L5;
        GridHorizonModuleData r8 = (GridHorizonModuleData) r3;
        r8.setColumn((int) r5.MaxColumn.longValue());
        long r0 = r8.getRow() * r8.getColumn();
    L6:
        r7.element = r0;
        com.yy.base.taskexecutor.u.W(new p(r5, r3, r7));
        return;
    L5:
        Long r9 = r5.MaxColumn;
        Intrinsics.checkNotNullExpressionValue(r9, "tabStatic.MaxColumn");
        r0 = r9.longValue();
        goto L6
    }
}
