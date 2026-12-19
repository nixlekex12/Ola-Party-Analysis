package com.yy.hiyo.module.homepage.noactionuser.likeme;

import com.yy.base.utils.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final String a(List<RoomTabItem> r4) {
        Iterator<RoomTabItem> r5 = r4.iterator();
        String r0 = "";
    L4:
        if (r5.hasNext() == false) goto L6;
        r0 = r0 + r5.next().owner + '#';
        goto L4
    L6:
        return r0;
    }

    public final void b(@NotNull RoomTabItem r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "interested_anchor_icon_click").p("anchor_uid", String.valueOf(r4.owner)));
    }

    public final void c(@NotNull RoomTabItem r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "interested_anchor_btn_click").p("anchor_uid", String.valueOf(r4.owner)));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "interested_list_null_click"));
    }

    public final void e(@NotNull List<RoomTabItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "items");
        if (r.f(r5) == true) goto L5;
        String r0 = a(r5);
        int r6 = r5.size();
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "interested_list_show").p("anchor_uid", r0).p("num", String.valueOf(r6)));
        return;
    L5:
        r0 = "";
        r6 = 0;
        goto L6
    }
}
