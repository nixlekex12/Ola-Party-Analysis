package com.yy.hiyo.gamelist.statistics;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final void a(com.yy.hiyo.gamelist.base.bean.d r3, List<b> r4) {
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == false) goto L8;
        Iterator r5 = ((com.yy.hiyo.gamelist.home.adapter.item.g) r3).getList().iterator();
    L6:
        if (r5.hasNext() == false) goto L14;
        AItemData r0 = (AItemData) r5.next();
        a.a(r0, r4);
        goto L6
    L14:
        return;
    L8:
        b r6 = b(r3);
        if (r6 == null) goto L13;
        r4.add(r6);
        return;
    }

    private final b b(com.yy.hiyo.gamelist.base.bean.d r19) {
        String r2 = null;
        if (r19.getItemType() != 10000) goto L6;
        return null;
    L6:
        if ((r19 instanceof AItemData) == true) goto L8;
        return null;
    L8:
        AModuleData r1 = c(r19);
        if (com.yy.base.g.f == false) goto L33;
        if (r1 == null) goto L12;
        int r3 = r1.moduleIndex;
    L14:
        if (r3 != 0) goto L16;
    L17:
        StringBuilder r4 = new StringBuilder();
        r4.append("generateReportItem index is 0, item index=");
        AItemData r7 = (AItemData) r19;
        r4.append(r7.itemIndex);
        r4.append(", module index=");
        if (r1 == null) goto L20;
        Integer r8 = Integer.valueOf(r1.moduleIndex);
    L21:
        r4.append(r8);
        r4.append(", moduleTitle=");
        if (r1 == null) goto L24;
        String r9 = r1.title;
    L25:
        r4.append(r9);
        r4.append(", itemType=");
        r4.append(r7.getItemType());
        r4.append(",  class=");
        r4.append(r19.getClass().getSimpleName());
        r4.append(", ");
        m.b("GameListReportModel", r4.toString(), new Object[0]);
    L26:
        AItemData r5 = (AItemData) r19;
        if (r5.contentId != null) goto L33;
        StringBuilder r10 = new StringBuilder();
        r10.append("generateReportItem contentId is null, moduleTitle=");
        if (r1 == null) goto L31;
        String r11 = r1.title;
    L32:
        r10.append(r11);
        r10.append(", itemType=");
        r10.append(r5.getItemType());
        r10.append(", class=");
        r10.append(r19.getClass().getSimpleName());
        m.b("GameListReportModel", r10.toString(), new Object[0]);
        goto L33
    L31:
        r11 = null;
        goto L32
    L24:
        r9 = null;
        goto L25
    L20:
        r8 = null;
        goto L21
    L16:
        if (((AItemData) r19).itemIndex != 0) goto L26;
    L12:
        r3 = -1;
    L33:
        AItemData r6 = (AItemData) r19;
        String r12 = r6.contentId;
        if (r12 != null) goto L36;
        String r13 = "";
    L37:
        if (r1 == null) goto L39;
        r2 = r1.moduleId;
    L39:
        if (r2 != null) goto L41;
        String r14 = "";
    L42:
        if (r1 == null) goto L44;
        long r15 = r1.tabId;
    L45:
        if (r1 == null) goto L47;
        int r16 = r1.pageLevel;
    L48:
        int r17 = d(r19);
        if (r1 == null) goto L51;
        int r18 = r1.moduleIndex;
    L52:
        int r110 = r6.itemIndex;
        String r0 = r6.getStatisticsValue("mode");
        if (r0 != null) goto L55;
        String r111 = "";
    L56:
        String r20 = r6.getStatisticsValue("sub_mode");
        if (r20 != null) goto L59;
        String r112 = "";
    L61:
        return new b(r13, r14, r15, r16, r17, r18, r110, r111, r112);
    L59:
        r112 = r20;
        goto L61
    L55:
        r111 = r0;
        goto L56
    L51:
        r18 = 0;
        goto L52
    L47:
        r16 = 1;
        goto L48
    L44:
        r15 = 0;
        goto L45
    L41:
        r14 = r2;
        goto L42
    L36:
        r13 = r12;
        goto L37
    }

    private final AModuleData c(com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof AModuleData) == false) goto L7;
        return (AModuleData) r2;
    L7:
        if ((r2 instanceof AItemData) == true) goto L9;
        return null;
    L9:
        return ((AItemData) r2).moduleData;
    }

    private final int d(com.yy.hiyo.gamelist.base.bean.d r3) {
        if ((r3 instanceof AGameItemData) == false) goto L10;
        GameInfo r4 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(((AGameItemData) r3).getGid());
        if (r4 != null) goto L7;
        return 2;
    L7:
        if (r4.isGoldMode() == false) goto L12;
        return 1;
    L12:
        return 2;
    L10:
        return 2;
    }

    private final String g(String r4) {
        if (p1.E(r4) == false) goto L10;
        return null;
    L10:
        return URLEncoder.encode(r4, "UTF-8");
    L7:
        e = move-exception;
        m.l("GameListReportModel", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return null;
    }

    public final void e(@Nullable com.yy.hiyo.gamelist.base.bean.d r10, @Nullable Map<String, String> r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        int r2 = 0;
        if ((r10 instanceof AModuleData) == false) goto L9;
        m.l("GameListReportModel", "reportContentClick, but is module " + r10, new Object[0]);
        return;
    L9:
        if ((r10 instanceof AItemData) == true) goto L11;
        return;
    L11:
        AModuleData r0 = c(r10);
        String r4 = null;
        if (com.yy.base.g.f == false) goto L22;
        StringBuilder r3 = new StringBuilder();
        r3.append("reportContentClick: ");
        AItemData r5 = (AItemData) r10;
        r3.append(r5.contentId);
        r3.append('-');
        if (r0 == null) goto L16;
        String r7 = r0.moduleId;
    L17:
        r3.append(r7);
        r3.append('-');
        if (r0 == null) goto L20;
        Integer r8 = Integer.valueOf(r0.moduleIndex);
    L21:
        r3.append(r8);
        r3.append('-');
        r3.append(r5.itemIndex);
        m.b("GameListReportModel", r3.toString(), new Object[0]);
        goto L22
    L20:
        r8 = null;
        goto L21
    L16:
        r7 = null;
    L22:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "content_click");
        AItemData r6 = (AItemData) r10;
        String r9 = r6.contentId;
        String r12 = "";
        if (r9 != null) goto L25;
        r9 = "";
    L25:
        com.yy.yylite.commonbase.hiido.a r13 = r1.p("gid", r9);
        if (r0 == null) goto L28;
        long r14 = r0.tabId;
    L29:
        com.yy.yylite.commonbase.hiido.a r15 = r13.p("number_module_id", String.valueOf(r14));
        if (r0 == null) goto L32;
        r4 = r0.moduleId;
    L32:
        if (r4 == null) goto L35;
        r12 = r4;
    L35:
        com.yy.yylite.commonbase.hiido.a r16 = r15.p("module_id", r12);
        if (r0 == null) goto L38;
        int r17 = r0.pageLevel;
    L39:
        com.yy.yylite.commonbase.hiido.a r18 = r16.p("page_level", String.valueOf(r17)).p("if_coin", String.valueOf(d(r10)));
        if (r0 == null) goto L42;
        r2 = r0.moduleIndex;
    L42:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("module_row", String.valueOf(r2)).p("index_in_module", String.valueOf(r6.itemIndex));
        r19.q(r11);
        com.yy.yylite.commonbase.hiido.i.O(r19);
        return;
    L38:
        r17 = 1;
        goto L39
    L28:
        r14 = 0;
        goto L29
    }

    public final void f(@NotNull List<? extends com.yy.hiyo.gamelist.base.bean.d> r6) {
        Intrinsics.checkNotNullParameter(r6, "itemList");
        ArrayList r0 = new ArrayList();
        Iterator r7 = r.e0(r6).iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        com.yy.hiyo.gamelist.base.bean.d r1 = (com.yy.hiyo.gamelist.base.bean.d) r7.next();
        if ((r1 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == true) goto L7;
        a.a(r1, r0);
        goto L4
    L7:
        Iterator r2 = ((com.yy.hiyo.gamelist.home.adapter.item.g) r1).getList().iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        a.a((AItemData) r2.next(), r0);
        goto L9
    L13:
        if (r0.isEmpty() == false) goto L15;
        return;
    L15:
        StringBuilder r8 = new StringBuilder();
        int r3 = 0;
        Iterator r4 = r0.iterator();
    L17:
        if (r4.hasNext() == false) goto L25;
        Object r5 = r4.next();
        int r9 = r3 + 1;
        if (r3 >= 0) goto L21;
        r.v();
    L21:
        r8.append(((b) r5).a());
        if (r3 == (r0.size() - 1)) goto L24;
        r8.append("$");
    L24:
        r3 = r9;
        goto L17
    L25:
        boolean r10 = com.yy.base.g.a;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("function_id", "content_show");
        String r12 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "sb.toString()");
        com.yy.yylite.commonbase.hiido.i.O(r11.p("content_show", g(r12)));
    }
}
