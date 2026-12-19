package com.yy.hiyo.channel.module.roomrecordpage.historyrecord;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import net.ihago.channel.srv.mgr.HistoryChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final f b;

    @NotNull
    private final com.yy.weight.utils.a c;

    public a(@NotNull YYRecyclerView r6) {
        Intrinsics.checkNotNullParameter(r6, "recyclerView");
        this.a = r6;
        RecyclerView.Adapter r0 = r6.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        this.b = (f) r0;
        com.yy.weight.utils.a r1 = new com.yy.weight.utils.a(0, 1, null);
        this.c = r1;
        r1.q(r6, this);
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r3, boolean r4, long r5) {
        boolean r6 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r6 == true) goto L9;
        return;
    L9:
        if ((this.b.s().get(r3) instanceof HistoryChannel) == false) goto L19;
        Object r7 = this.b.s().get(r3);
        Intrinsics.f(r7, "null cannot be cast to non-null type net.ihago.channel.srv.mgr.HistoryChannel");
        HistoryChannel r8 = (HistoryChannel) r7;
        if (r8.plugin_info.__isDefaultInstance() == true) goto L15;
        Integer r9 = r8.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r9, "data.plugin_info.type");
        if (r9.intValue() <= 1) goto L15;
        Object r10 = r8.onlines;
    L16:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "me_tab_morerecord_room_show").p("room_type", "2").p("history_row_num", String.valueOf(r3)).p("me_online_numbers", r10.toString()).p("room_id", r8.cid).p("gid", r8.plugin_info.pid));
        return;
    L15:
        r10 = r8.top_onlines;
        goto L16
    L19:
        return;
    L5:
        if (r3 >= this.b.s().size()) goto L7;
        r6 = true;
        goto L7
    }
}
