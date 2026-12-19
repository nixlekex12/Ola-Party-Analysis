package com.yy.hiyo.gamelist.home.statistics;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q5;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bannergame.BannerGame;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.item.operategame.OperateGameSubItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData;
import com.yy.hiyo.gamelist.home.adapter.item.tag.TagItemData;
import com.yy.hiyo.gamelist.home.adapter.item.topgame.TopGameData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.mix.FlowModuleData;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.rec.srv.home.UserTag;

/* JADX INFO: loaded from: classes8.dex */
public class h extends b {
    public static final h f = null;
    private Map<AItemData, Long> c;
    private List<a> d;
    private int e;

    public interface a {
        void X3(AItemData r1, com.yy.yylite.commonbase.hiido.a r2);
    }

    static {
        f = new h();
    }

    public h() {
        this.c = new HashMap();
        this.d = new CopyOnWriteArrayList();
        this.e = -1;
    }

    private void B(List<? extends com.yy.hiyo.gamelist.home.statistics.a> r7) {
        if (r.f(r7) == true) goto L29;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
        boolean r2 = false;
    L6:
        if (r1 >= r7.size()) goto L19;
        com.yy.hiyo.gamelist.home.statistics.a r3 = r7.get(r1);
        if (r3 == null) goto L18;
        r0.append(r3.toString());
        if (r1 == (r7.size() - 1)) goto L13;
        r0.append("$");
    L13:
        if (r3.l == false) goto L16;
        I(r3.m);
    L16:
        if (r3.s == false) goto L18;
        r2 = true;
    L18:
        r1 = r1 + 1;
        goto L6
    L19:
        boolean r8 = com.yy.base.g.a;
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show");
        if (r2 == false) goto L22;
        String r4 = "1";
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("has_animate", r4).p("content_show", L(r0.toString())));
        return;
    L22:
        r4 = "0";
        goto L23
    }

    private void E(com.yy.hiyo.gamelist.home.adapter.module.e r6) {
        RecyclerView r7 = r6.getRecyclerView();
        RecyclerView.m r0 = r7.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L22;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = r1.findFirstCompletelyVisibleItemPosition();
        int r3 = r1.findLastCompletelyVisibleItemPosition();
        if (r2 < 0) goto L23;
        if (r3 < 0) goto L24;
        if (r3 < r2) goto L25;
        List<com.yy.hiyo.gamelist.base.bean.d> r4 = new ArrayList((r3 - r2) + 1);
    L9:
        if (r2 > r3) goto L16;
        List<com.yy.hiyo.gamelist.base.bean.d> r5 = i(r7.findViewHolderForLayoutPosition(r2));
        if (r5 == null) goto L15;
        if (r5.isEmpty() == true) goto L15;
        r4.addAll(r5);
    L15:
        r2 = r2 + 1;
        goto L9
    L16:
        A(r4);
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    }

    private void I(List<String> r4) {
        StringBuilder r0 = new StringBuilder();
        if (r4 == null) goto L8;
        Iterator<String> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        String r1 = r5.next();
        r0.append("");
        r0.append(r1);
        r0.append("#");
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_pg_label_show").p("label_id", r0.substring(0, r0.length() - 1)));
    }

    private String L(String r4) {
        if (p1.E(r4) == false) goto L11;
        return "null";
    L11:
        return URLEncoder.encode(r4, "UTF-8");
    L8:
        e = move-exception;
        m.l("FTHomePage.Hiddo HomeReportNew", "urlEncoderContent e=%s", new Object[]{e.toString()});
        return r4;
    }

    private List<com.yy.hiyo.gamelist.base.bean.d> i(RecyclerView.a0 r2) {
        if ((r2 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == true) goto L7;
        return Collections.emptyList();
    L7:
        if (c(r2.itemView) == false) goto L15;
        com.yy.hiyo.gamelist.base.bean.d r3 = ((com.yy.hiyo.gamelist.home.adapter.item.b) r2).w();
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == false) goto L13;
        return ((com.yy.hiyo.gamelist.home.adapter.item.g) r3).getList();
    L13:
        return Collections.singletonList(r3);
    L15:
        return Collections.emptyList();
    }

    private void j(com.yy.hiyo.gamelist.base.bean.d r3, List<com.yy.hiyo.gamelist.home.statistics.a> r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == false) goto L14;
        List r0 = ((com.yy.hiyo.gamelist.home.adapter.item.g) r3).getList();
        if (r0 == null) goto L18;
        if (r0.isEmpty() == true) goto L18;
        Iterator r1 = r0.iterator();
    L12:
        if (r1.hasNext() == false) goto L18;
        j((com.yy.hiyo.gamelist.base.bean.d) r1.next(), r4);
    L18:
        if ((r3 instanceof AItemData) == false) goto L22;
        this.c.remove(r3);
        return;
    L22:
        return;
    L14:
        HomeReportBeanNew r2 = l(r3);
        if (r2 == null) goto L18;
        r4.add(r2);
        goto L18
    }

    @Nullable
    private HomeReportBeanNew l(com.yy.hiyo.gamelist.base.bean.d r5) {
        if ((r5 instanceof AItemData) == true) goto L5;
        return null;
    L5:
        AItemData r0 = (AItemData) r5;
        HomeReportBeanNew r2 = new HomeReportBeanNew(r0);
        r2.s = r0.animating;
        if (p(r2, r5, s(r0), m(r0)) == false) goto L11;
        AModuleData r6 = q(r5);
        if (r6 == null) goto L10;
        r2.v = r6.pageLevel;
        r2.w = r6.moduleToken;
    L10:
        return r2;
    L11:
        return null;
    }

    private int m(AItemData r1) {
        if (r1 != null) goto L5;
        return 0;
    L5:
        return r1.moduleColumn + 1;
    }

    private String n(com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof AItemData) == true) goto L5;
        return "";
    L5:
        return ((AItemData) r2).contentId;
    }

    public static String o(AItemData r8) {
        StringBuilder r0 = new StringBuilder();
        androidx.collection.b r1 = new androidx.collection.b();
        boolean r3 = true;
        if ((r8 instanceof CommonGameCardItemData) == false) goto L18;
        int r2 = ((CommonGameCardItemData) r8).getUiType();
        if (r2 == 0) goto L15;
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L10;
    L14:
        String r4 = "5";
    L16:
        r1.add(r4);
        goto L18
    L10:
        if (r2 == 3) goto L14;
        if (r2 == 4) goto L14;
    L15:
        r4 = "1";
    L18:
        if ((r8 instanceof TopGameData) == false) goto L20;
        r1.add("2");
    L20:
        boolean r5 = r8 instanceof AGameItemData;
        if (r5 == true) goto L23;
    L25:
        boolean r6 = r8 instanceof BannerGame;
        int r7 = 0;
        if (r6 == false) goto L28;
    L31:
        if (r5 == false) goto L36;
        if (r3 == true) goto L36;
        if (r.e(((AGameItemData) r8).gameSvgaUrl) == true) goto L36;
        r1.add("3");
    L36:
        if (r6 == false) goto L43;
        r1.add("6");
        Map<String, com.yy.hiyo.gamelist.home.tag.m> r9 = ((BannerGame) r8).tag;
        if (r9 == null) goto L43;
        if (r9.isEmpty() == true) goto L43;
        r1.add("4");
    L43:
        if ((r8 instanceof FavoriteItemData) == false) goto L46;
        r1.add("7");
    L46:
        if (r1.isEmpty() == false) goto L48;
        r1.add("99");
    L48:
        int r10 = r1.size();
    L49:
        if (r7 >= r10) goto L54;
        if (r7 <= 0) goto L52;
        r0.append("~");
    L52:
        r0.append((String) r1.h(r7));
        r7 = r7 + 1;
        goto L49
    L54:
        return r0.toString();
    L28:
        if ((r8 instanceof FavoriteItemData) == true) goto L31;
        r3 = false;
        goto L31
    L23:
        if (((AGameItemData) r8).isEnableTagIcon() == false) goto L25;
        r1.add("4");
        goto L25
    }

    private boolean p(com.yy.hiyo.gamelist.home.statistics.a r7, com.yy.hiyo.gamelist.base.bean.d r8, int r9, int r10) {
        if (r8.getItemType() != 10000) goto L5;
        return false;
    L5:
        int r0 = v(r8);
        String r2 = n(r8);
        com.yy.hiyo.game.service.h r3 = (com.yy.hiyo.game.service.h) ServiceManagerProxy.getService(com.yy.hiyo.game.service.h.class);
        String r4 = "";
        if (r3 == null) goto L9;
        if (r2 == null) goto L9;
        String r5 = r3.ad(r2);
    L10:
        r7.b = r(r8);
        r7.d = r9;
        r7.e = r10;
        r7.c = r2;
        r7.f = com.yy.hiyo.gamelist.base.a.a.a();
        r7.g = r0;
        r7.h = r5;
        if ((r8 instanceof AItemData) == false) goto L21;
        AItemData r11 = (AItemData) r8;
        AModuleData r12 = r11.moduleData;
        if (r12 == null) goto L15;
        long r6 = r12.tabId;
    L16:
        r7.a = r6;
        r7.k = o(r11);
        String r13 = r11.recommendToken;
        if (r.e(r13) == true) goto L19;
        r7.t = r13;
    L19:
        r7.u = r11.gameOpenSource;
        goto L21
    L15:
        r6 = 0;
    L21:
        if ((r8 instanceof AGameItemData) == false) goto L28;
        UserTag r14 = ((AGameItemData) r8).getUserTag();
        if (r14 != null) goto L25;
        String r15 = "";
    L26:
        r7.i = r15;
        goto L28
    L25:
        r15 = r14.id;
    L28:
        if ((r8 instanceof FlowModuleData) == false) goto L40;
        List<AItemData> r16 = ((FlowModuleData) r8).itemList;
        if (r.f(r16) == true) goto L40;
        if ((r16.get(0) instanceof TagItemData) == false) goto L40;
        r7.l = true;
        r7.m = new ArrayList();
        Iterator<AItemData> r17 = r16.iterator();
    L35:
        if (r17.hasNext() == false) goto L40;
        AItemData r1 = r17.next();
        if ((r1 instanceof TagItemData) == false) goto L35;
        r7.m.add(((TagItemData) r1).tagId);
    L40:
        if ((r8 instanceof RoomItemData) == false) goto L50;
        RoomItemData r18 = (RoomItemData) r8;
        r7.n = "" + r18.pluginType;
        if (r18.isFollow == false) goto L44;
        String r19 = "1";
    L45:
        r7.o = r19;
        if (r.e(r18.entranceIconText) == true) goto L48;
        r4 = "room";
    L48:
        r7.p = r4;
        goto L50
    L44:
        r19 = "0";
    L50:
        if ((r8 instanceof OperateGameSubItemData) == false) goto L52;
        OperateGameSubItemData r20 = (OperateGameSubItemData) r8;
        r7.q = r20.getItemInfo().mode;
        r7.r = r20.getItemInfo().submode;
    L52:
        return true;
    L9:
        r5 = "";
        goto L10
    }

    private AModuleData q(com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof AModuleData) == false) goto L7;
        return (AModuleData) r2;
    L7:
        if ((r2 instanceof AItemData) == true) goto L9;
        return null;
    L9:
        return ((AItemData) r2).moduleData;
    }

    private String r(com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof ARowModuleData) == true) goto L5;
        AModuleData r3 = q(r2);
        if (r3 != null) goto L9;
        return "";
    L9:
        return r3.moduleId;
    L5:
        return ((ARowModuleData) r2).moduleId;
    }

    private int s(AItemData r2) {
        ARowModuleData r0 = q(r2);
        if (r0 == null) goto L7;
    L5:
        return (r0.startRow + r2.moduleRow) + 1;
    L7:
        if ((r2 instanceof ARowModuleData) == false) goto L9;
        r0 = (ARowModuleData) r2;
        goto L5
    L9:
        if (r2 != null) goto L11;
        return 0;
    L11:
        return r2.moduleRow + 1;
    }

    private void t(AItemData r3, com.yy.yylite.commonbase.hiido.a r4) {
        Iterator<a> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().X3(r3, r4);
        goto L4
    }

    private int v(com.yy.hiyo.gamelist.base.bean.d r3) {
        if ((r3 instanceof AGameItemData) == false) goto L10;
        GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(((AGameItemData) r3).getGid());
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

    private void z(String r12, String r13, int r14, int r15, String r16, int r17, int r18, String r19, AItemData r20, Map<String, String> r21) {
        boolean r2 = com.yy.base.g.a;
    L53:
        e = move-exception;
        m.c("FTHomePage.Hiddo HomeReportNew", "reportContentClick Exception=" + e.toString(), e, new Object[0]);
        return;
    L4:
        String r3 = "";
        if ((r20 instanceof AModuleData) == false) goto L8;
        long r4 = ((AModuleData) r20).tabId;     // Catch: Exception -> L53
    L7:
        String r5 = String.valueOf(r4);     // Catch: Exception -> L53
    L12:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("gid", r12);     // Catch: Exception -> L53
        String r7 = "1";
        if (r20.animating == false) goto L16;
        String r8 = "1";
    L17:
        com.yy.yylite.commonbase.hiido.a r9 = r6.p("has_animate", r8).p("module_id", r13).p("row_id", String.valueOf(r14)).p("line_id", String.valueOf(r15)).p("token", L(r16)).p("if_coin", String.valueOf(r17)).p("page_level", String.valueOf(r18)).p("model_token", r19);     // Catch: Exception -> L53
        if ((r20 instanceof AGameItemData) == true) goto L20;
    L22:
        String r10 = "";
    L23:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("icon_abtest", String.valueOf(r10));     // Catch: Exception -> L53
        if ((r20 instanceof TagItemData) == false) goto L26;
        String r22 = ((TagItemData) r20).tagId;     // Catch: Exception -> L53
    L27:
        com.yy.yylite.commonbase.hiido.a r23 = r11.p("label_id", r22).p("cube_type", o(r20)).p("number_module_id", r5);     // Catch: Exception -> L53
        if (HomeReportBeanNew.a(r20) == false) goto L30;
        String r24 = "1";
    L31:
        com.yy.yylite.commonbase.hiido.a r25 = r23.p("slide", r24).p("btn_type", r20.clickAction);     // Catch: Exception -> L53
        if ((r20 instanceof AGameItemData) == false) goto L38;
        UserTag r26 = ((AGameItemData) r20).getUserTag();     // Catch: Exception -> L53
        if (r26 != null) goto L36;
        String r27 = "";
    L37:
        r25.p("interesttag_id", r27);     // Catch: Exception -> L53
        goto L38
    L36:
        r27 = r26.id;     // Catch: Exception -> L53
    L38:
        r25.p("game_open_source", r20.gameOpenSource);     // Catch: Exception -> L53
        String r28 = r20.recommendToken;     // Catch: Exception -> L53
        if (r.e(r28) == true) goto L42;
        r25.p("new_algo_token", r28);     // Catch: Exception -> L53
    L42:
        if ((r20 instanceof RoomItemData) == false) goto L51;
        RoomItemData r29 = (RoomItemData) r20;     // Catch: Exception -> L53
        r25.p("room_plugin_type", "" + r29.pluginType);     // Catch: Exception -> L53
        if (r29.isFollow == true) goto L47;
        r7 = "0";
    L47:
        r25.p("room_follow", r7);     // Catch: Exception -> L53
        if (r.e(r29.entranceIconText) == true) goto L50;
        r3 = "room";
    L50:
        r25.p("room_tag_type", r3);     // Catch: Exception -> L53
    L51:
        r25.q(r21);     // Catch: Exception -> L53
        t(r20, r25);     // Catch: Exception -> L53
        com.yy.yylite.commonbase.hiido.i.O(r25);     // Catch: Exception -> L53
        return;
    L30:
        r24 = "0";
        goto L31
    L26:
        r22 = "";
        goto L27
    L20:
        if (((AGameItemData) r20).iconAbId == null) goto L22;
        r10 = ((AGameItemData) r20).iconAbId;     // Catch: Exception -> L53
        goto L23
    L16:
        r8 = "0";
        goto L17
    L8:
        AModuleData r30 = r20.moduleData;     // Catch: Exception -> L53
        if (r30 == null) goto L11;
        r4 = r30.tabId;     // Catch: Exception -> L53
        goto L7
    L11:
        r5 = "";
        goto L12
    }

    public void A(List<com.yy.hiyo.gamelist.base.bean.d> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L14;
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<com.yy.hiyo.gamelist.base.bean.d> r1 = r4.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        j(r1.next(), r0);
        goto L8
    L10:
        B(r0);
        com.yy.hiyo.gamelist.statistics.c.a.f(r4);
        return;
    }

    public void C(RecyclerView.a0 r2) {
        List<com.yy.hiyo.gamelist.base.bean.d> r3 = i(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L9;
        A(r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void D(RecyclerView r6) {
        RecyclerView.m r0 = r6.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L32;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r2 = r1.findFirstVisibleItemPosition();
        int r3 = r1.findLastVisibleItemPosition();
        if (r3 < 0) goto L41;
        if (r2 > r3) goto L42;
        if (r2 >= 0) goto L10;
        r2 = 0;
    L10:
        if (r2 > r3) goto L43;
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.module.e) == false) goto L15;
        E((com.yy.hiyo.gamelist.home.adapter.module.e) r4);
    L31:
        r2 = r2 + 1;
        goto L10
    L15:
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.module.banner.c) == false) goto L23;
        com.yy.hiyo.gamelist.home.adapter.module.banner.c r5 = (com.yy.hiyo.gamelist.home.adapter.module.banner.c) r4;
        int r7 = r5.S();
        BannerModuleItemData r8 = (BannerModuleItemData) r5.w();
        if (r7 < 0) goto L31;
        if (r7 >= r8.itemList.size()) goto L31;
        List<com.yy.hiyo.gamelist.base.bean.d> r9 = Collections.singletonList(r8.itemList.get(r7));
    L27:
        A(r9);
        goto L31
    L23:
        if ((r4 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L31;
        com.yy.hiyo.gamelist.base.bean.d r10 = ((com.yy.hiyo.gamelist.home.adapter.item.b) r4).w();
        if ((r10 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == false) goto L29;
        r9 = ((com.yy.hiyo.gamelist.home.adapter.item.g) r10).getList();
        goto L27
    L29:
        if (c(r4.itemView) == false) goto L31;
        r9 = Collections.singletonList(r10);
        goto L27
    L43:
        return;
    L42:
        return;
    L41:
        return;
    }

    public void F(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "reserve_pg_but_click").p("gid", r4));
    }

    public void G(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "reserve_svga_click").p("gid", r4));
    }

    public void H(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "reserve_pg_show").p("gid", r4));
    }

    public void J(AItemData r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((r4 instanceof AModuleData) == false) goto L6;
        return;
    L6:
        if (this.c.containsKey(r4) == true) goto L11;
        long r0 = System.currentTimeMillis();
        this.c.put(r4, Long.valueOf(r0));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void K(RecyclerView r5, boolean r6) {
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L27;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        if (r6 == false) goto L7;
        int r2 = r1.findFirstCompletelyVisibleItemPosition();
    L8:
        if (r6 == false) goto L10;
        int r7 = r1.findLastCompletelyVisibleItemPosition();
    L11:
        if (r2 > r7) goto L35;
        Object r3 = r5.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.module.e) == false) goto L16;
        com.yy.hiyo.gamelist.home.adapter.module.e r4 = (com.yy.hiyo.gamelist.home.adapter.module.e) r3;
        K(r4.getRecyclerView(), true);
        g.a.b(r4);
    L26:
        r2 = r2 + 1;
        goto L11
    L16:
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.module.banner.c) == false) goto L23;
        com.yy.hiyo.gamelist.home.adapter.module.banner.c r8 = (com.yy.hiyo.gamelist.home.adapter.module.banner.c) r3;
        int r9 = r8.S();
        BannerModuleItemData r10 = (BannerModuleItemData) r8.w();
        if (r9 < 0) goto L26;
        if (r10.itemList.size() <= r9) goto L26;
        AItemData r11 = r10.itemList.get(r9);
    L25:
        J(r11);
        goto L26
    L23:
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L26;
        r11 = ((com.yy.hiyo.gamelist.home.adapter.item.b) r3).w();
        goto L25
    L35:
        return;
    L10:
        r7 = r1.findLastVisibleItemPosition();
        goto L11
    L7:
        r2 = r1.findFirstVisibleItemPosition();
        goto L8
    }

    public void h(a r2) {
        this.d.add(r2);
    }

    public boolean k() {
        int r1 = -1;
        if (this.e != (-1)) goto L9;
        q5 r0 = (q5) UnifyConfig.INSTANCE.getConfigData(BssCode.HOME_CONFIG);
        if (r0 == null) goto L7;
        r1 = r0.b().optInt("fix_hiido_report", 1);
    L7:
        this.e = r1;
    L9:
        if (this.e == 1) goto L13;
        return false;
    L13:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u(AItemData r6) {
        if ((r6 instanceof AModuleData) == false) goto L14;
        ArrayList r0 = new ArrayList(((AModuleData) r6).itemList);
        ArrayList r7 = new ArrayList(r0.size());
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        Object r2 = r1.next();
        if ((r2 instanceof AModuleData) == true) goto L9;
        if ((r2 instanceof AItemData) == false) goto L6;
        r7.add((AItemData) r2);
        goto L6
    L9:
        u((AModuleData) r2);
        goto L6
    L13:
        A(r7);
        return;
    L14:
        if (r6 == 0) goto L35;
        long r3 = System.currentTimeMillis();
        Long r4 = this.c.get(r6);
        if (r4 != null) goto L18;
        return;
    L18:
        if (Math.abs(r3 - r4.longValue()) > 1000) goto L20;
    L24:
        this.c.remove(r6);
        return;
    L20:
        if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.item.g) == false) goto L22;
        List<com.yy.hiyo.gamelist.base.bean.d> r5 = ((com.yy.hiyo.gamelist.home.adapter.item.g) r6).getList();
    L23:
        A(r5);
        goto L24
    L22:
        r5 = Collections.singletonList(r6);
        goto L23
    }

    public void w(a r2) {
        this.d.remove(r2);
    }

    public void x(com.yy.hiyo.gamelist.base.bean.d r2) {
        y(r2, null);
    }

    public void y(com.yy.hiyo.gamelist.base.bean.d r17, Map<String, String> r18) {
        AModuleData r0 = q(r17);
        com.yy.hiyo.gamelist.statistics.c.a.e(r17, r18);
        if ((r17 instanceof AModuleData) == false) goto L27;
        AModuleData r12 = (AModuleData) r17;
        if (r12.hasMore() == false) goto L7;
    L19:
        if (r0 != null) goto L21;
        String r1 = "";
    L22:
        if (r0 != null) goto L24;
        String r2 = "";
    L25:
        g(r1, r2, r12.moreLocation, r18);
        String r3 = r0.moduleId;
    L39:
        com.yy.appbase.useractionstat.b.k(r3, "game", "game", "");
        return;
    L24:
        r2 = String.valueOf(r0.tabId);
        goto L25
    L21:
        r1 = r0.moduleId;
        goto L22
    L7:
        if (TextUtils.isEmpty(r12.bottomMoreText) == false) goto L19;
        if (p1.G(r12.clickAction) == false) goto L41;
        String r4 = r12.contentId;
        int r6 = v(r12);
        String r5 = r(r12);
        int r7 = s(r12);
        int r8 = m(r12);
        String r9 = com.yy.hiyo.gamelist.base.a.a.a();
        if (r0 != null) goto L14;
        int r10 = 1;
    L15:
        if (r0 != null) goto L17;
        String r11 = "";
    L18:
        z(r4, r5, r7, r8, r9, r6, r10, r11, r12, r18);
        r3 = r(r12);
        goto L39
    L17:
        r11 = r0.moduleToken;
        goto L18
    L14:
        r10 = r0.pageLevel;
        goto L15
    L41:
        return;
    L27:
        if ((r17 instanceof AItemData) == false) goto L42;
        AItemData r15 = (AItemData) r17;
        String r13 = r15.contentId;
        int r14 = v(r17);
        String r16 = r(r17);
        int r19 = s(r15);
        int r20 = m(r15);
        String r21 = com.yy.hiyo.gamelist.base.a.a.a();
        if (r0 != null) goto L31;
        int r22 = 1;
    L32:
        if (r0 != null) goto L34;
        String r23 = "";
    L35:
        z(r13, r16, r19, r20, r21, r14, r22, r23, r15, r18);
        AModuleData r24 = r15.moduleData;
        if (r24 == null) goto L38;
        g.a.a(r24);
    L38:
        r3 = r(r17);
        goto L39
    L34:
        r23 = r0.moduleToken;
        goto L35
    L31:
        r22 = r0.pageLevel;
        goto L32
    }
}
