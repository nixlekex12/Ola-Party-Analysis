package com.yy.hiyo.gamelist.home.data.parse;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bannergame.BannerGame;
import com.yy.hiyo.gamelist.home.adapter.item.discovery.DiscoveryItemData;
import com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData;
import com.yy.hiyo.gamelist.home.adapter.item.favourite.FavoriteModuleParser;
import com.yy.hiyo.gamelist.home.adapter.item.follower.FollowerOnlineModuleParser;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.item.pwf.PwfItemData;
import com.yy.hiyo.gamelist.home.adapter.item.quarter.QuarterItemData;
import com.yy.hiyo.gamelist.home.adapter.item.rank.RankItemData;
import com.yy.hiyo.gamelist.home.adapter.item.recommend.RecommendGameModuleParser;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomCategoryModuleParser;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomPartyItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.game.ChannelGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;
import com.yy.hiyo.gamelist.home.adapter.item.tag.TagItemData;
import com.yy.hiyo.gamelist.home.adapter.item.topgame.TopGameData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData;
import com.yy.hiyo.gamelist.home.adapter.module.coin.CoinActivityModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.coin.CoinBannerItemData;
import com.yy.hiyo.gamelist.home.adapter.module.coingradegame.CoinGradeModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonParser;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.mix.FlowModuleData;
import com.yy.hiyo.gamelist.home.nativead.NativeAdCache;
import com.yy.hiyo.gamelist.home.tag.GameCategoryListModuleParser;
import com.yy.hiyo.gamelist.home.tag.GameTagModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.rec.srv.home.ChannelInfo;
import net.ihago.rec.srv.home.ClientEntType;
import net.ihago.rec.srv.home.CoverUI;
import net.ihago.rec.srv.home.GameEntType;
import net.ihago.rec.srv.home.GameItemDynamic;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.ItemBanner;
import net.ihago.rec.srv.home.ItemChannelClientEnt;
import net.ihago.rec.srv.home.ItemClientEnt;
import net.ihago.rec.srv.home.ItemGame;
import net.ihago.rec.srv.home.ItemGameEnt;
import net.ihago.rec.srv.home.ItemReservation;
import net.ihago.rec.srv.home.ItemRoom;
import net.ihago.rec.srv.home.ItemType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class e0 implements i0<com.yy.hiyo.gamelist.home.data.u, List<AItemData>>, j0 {
    private final List<AItemData> a;
    private final com.yy.hiyo.gamelist.home.data.h0 b;
    private androidx.lifecycle.u<List<com.yy.hiyo.gamelist.home.tag.m>> c;
    private final ArrayList<k0> d;
    private com.yy.hiyo.gamelist.home.data.u e;

    class a extends RecyclerView.l {
        final /* synthetic */ LinearModuleItemData a;
        final /* synthetic */ e0 b;

        a(e0 r1, LinearModuleItemData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NonNull Rect r1, @NonNull View r2, @NonNull RecyclerView r3, @NonNull RecyclerView.x r4) {
            r1.set(0, 0, 0, 0);
            int r5 = r3.getChildLayoutPosition(r2);
            if (r5 != 0) goto L7;
            r1.left = AModuleData.DP_15;
            int r6 = AModuleData.DP_5;
        L5:
            r1.right = r6;
            if (com.yy.base.utils.e0.i() == false) goto L14;
            int r7 = r1.left;
            r1.left = r1.right;
            r1.right = r7;
            return;
        L14:
            return;
        L7:
            if (r5 != (this.a.itemList.size() - 1)) goto L9;
            r1.left = AModuleData.DP_5;
            r6 = AModuleData.DP_15;
            goto L5
        L9:
            r6 = AModuleData.DP_5;
            r1.left = r6;
            goto L5
        }
    }

    class b extends RecyclerView.l {
        private int a;
        final /* synthetic */ LinearModuleItemData b;
        final /* synthetic */ e0 c;

        b(e0 r1, LinearModuleItemData r2) {
            this.c = r1;
            this.b = r2;
            this.a = com.yy.base.utils.w0.d(3.5f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NonNull Rect r1, @NonNull View r2, @NonNull RecyclerView r3, @NonNull RecyclerView.x r4) {
            r1.set(0, 0, 0, 0);
            int r5 = r3.getChildLayoutPosition(r2);
            if (r5 != 0) goto L7;
            int r6 = AModuleData.DP_15;
            int r7 = this.a;
            r1.left = r6 - r7;
            int r8 = AModuleData.DP_5;
        L5:
            r1.right = r8 - r7;
            if (com.yy.base.utils.e0.i() == false) goto L14;
            int r9 = r1.left;
            r1.left = r1.right;
            r1.right = r9;
            return;
        L14:
            return;
        L7:
            if (r5 != (this.b.itemList.size() - 1)) goto L9;
            int r10 = AModuleData.DP_5;
            r7 = this.a;
            r1.left = r10 - r7;
            r8 = AModuleData.DP_15;
            goto L5
        L9:
            r8 = AModuleData.DP_5;
            r7 = this.a;
            r1.left = r8 - r7;
            goto L5
        }
    }

    class c implements com.yy.base.callback.a<com.yy.hiyo.coins.base.g> {
        final /* synthetic */ e0 a;

        c(e0 r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.coins.base.g r4) {
            com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "doSetGold onResponse!", new Object[0]);
            if (r4 == null) goto L6;
            r4.CL().setIsGoldCountry(true);
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.coins.base.g r1) {
            a(r1);
        }
    }

    public e0() {
        this.a = new CopyOnWriteArrayList();
        this.b = new com.yy.hiyo.gamelist.home.data.h0();
        this.d = new ArrayList(24);
        this.e = null;
        u();
    }

    private AItemData A(ItemChannelClientEnt r5) {
        RoomPartyItemData r0 = new RoomPartyItemData();
        ChannelInfo r1 = r5.channelInfo;
        ItemClientEnt r6 = r5.itemClientEnt;
        if (r1 == null) goto L5;
        r0.chanTagId = r1.ChanTagID.intValue();
        r0.cId = r1.ID;
        r0.cName = r1.Name;
        r0.owner = r1.Owner.longValue();
        r0.pCount = r1.PCount.intValue();
        r0.url = r1.URL;
        r0.femaleList = r1.Female_avatars;
        r0.maleList = r1.Male_avatars;
        r0.cCount = r1.CCount.intValue();
    L5:
        if (r6 == null) goto L10;
        r0.entType = r6.EntType.longValue();
        r0.bgColor = r6.BgColor;
        r0.bgUrl = r6.BgURL;
        r0.tId = r6.ID.longValue();
        r0.jumpUrl = r6.JumpURL;
        r0.tName = r6.Name;
        if (r6.CoverUIType.intValue() != CoverUI.COVERUIPICCOVER.getValue()) goto L10;
        r0.useNewStyle = true;
    L10:
        if (com.yy.base.utils.g.e() == false) goto L12;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "RoomPartyItemData:" + r0.toString(), new Object[0]);
    L12:
        return r0;
    }

    private AModuleData B(Map<Long, com.yy.hiyo.gamelist.home.data.t> r17, TabStatic r18, Tab r19) {
        CoinActivityModuleData r10 = new CoinActivityModuleData();
        b(r10, r18, r19);
        r10.column = 3;
        int r1 = (int) (r18.MaxRow.longValue() + 1);
        r10.row = r1;
        r10.supportSplit = false;
        int r12 = r10.column * r1;
        if (com.yy.base.utils.r.f(r19.Items) == true) goto L27;
        Iterator<Item> r13 = r19.Items.iterator();
        int r14 = 0;
    L6:
        if (r13.hasNext() == false) goto L17;
        Item r15 = r13.next();
        AItemData r0 = c(r17, r19, r18, r15, r10, r10.column);
        if (r0 == null) goto L14;
        r0.moduleData = r10;
        r0.contentId = r15.ContentId;
        r0.itemId = r15.ItemID;
        if (r14 >= r12) goto L12;
        r10.itemList.add(r0);
        int r2 = r10.column;
        r0.moduleRow = r14 / r2;
        int r3 = r14 % r2;
    L13:
        r0.moduleColumn = r3;
    L15:
        r14 = r14 + 1;
        goto L6
    L12:
        r10.moreList.add(r0);
        int r4 = r14 - r12;
        int r5 = r10.column;
        r0.moduleRow = r4 / r5;
        r3 = r4 % r5;
        goto L13
    L14:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseGridTab home item failed, item: %s", new Object[]{v(r15)});
        goto L15
    L17:
        if (r18.UIType.longValue() != TabUIType.TabUITypeGold_H5_Act.getValue()) goto L27;
        final ArrayList r6 = new ArrayList(r10.itemList.size());
        Iterator<AItemData> r7 = r10.itemList.iterator();
    L20:
        if (r7.hasNext() == false) goto L26;
        AItemData r8 = r7.next();
        if ((r8 instanceof CoinBannerItemData) == false) goto L20;
        GameInfo r9 = ((CoinBannerItemData) r8).buildGameInfo();
        if (r9 == null) goto L20;
        r6.add(r9);
        goto L20
    L26:
        ServiceManagerProxy.d().d(com.yy.hiyo.game.service.i.class, new b0(r6));
    L27:
        return r10;
    }

    private AItemData D(AModuleData r7, ItemClientEnt r8) {
        int r0 = com.yy.base.utils.r.p(r8.EntType);
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseEntItem type: %d", new Object[]{Integer.valueOf(r0)});
    L6:
        if (r0 != ClientEntType.ClientEntTypeDiscoverPeople.getValue()) goto L9;
        EntItemData r1 = new DiscoveryItemData();
    L18:
        if (r1 == null) goto L20;
        r1.moduleData = r7;
        r1.bgColor = r8.BgColor;
        r1.bgImgUrl = r8.BgURL;
        r1.title = r8.Name;
    L20:
        return r1;
    L9:
        if (r0 != ClientEntType.ClientEntTypePlayWithFriend.getValue()) goto L12;
        r1 = new PwfItemData();
        goto L18
    L12:
        if (r0 != ClientEntType.ClientEntTypeChannel.getValue()) goto L15;
        r1 = new FlipperEntry(20024);
        goto L18
    L15:
        if (r0 != ClientEntType.ClientEntTypeBBS.getValue()) goto L17;
        r1 = new FlipperEntry(20023);
        goto L18
    L17:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseEntItem unknown ent type: %d", new Object[]{Integer.valueOf(r0)});
        r1 = null;
        goto L18
    }

    private AItemData F(AModuleData r7, ItemGameEnt r8, int r9, TabStatic r10) {
        int r1 = 4;
        if (r9 != 1) goto L5;
    L25:
        AGameItemData r11 = new SingleItemData();
    L26:
        int r12 = r8.EntType.intValue();
        if (r12 != GameEntType.GameEntTypeSingle.getValue()) goto L30;
        String r13 = "hago://game/singleGame/centre";
    L33:
        if (r11 == null) goto L35;
        r11.moduleData = r7;
        r11.dataType = r1;
        r11.jumpUri = r13;
        r11.title = r8.Name;
        r11.squareCover = r8.SURL;
        r11.rectangleCover = r8.RURL;
        r11.bgColor = com.yy.base.utils.i.b(r8.BColor);
        r11.desc = r8.BDesc;
    L35:
        return r11;
    L30:
        if (r12 != GameEntType.GameEntTypeSameScreen.getValue()) goto L32;
        r1 = 5;
        r13 = "hago://game/sameScreen/centre";
        goto L33
    L32:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseGameItem unknown ent type: %d", new Object[]{Integer.valueOf(r12)});
        r13 = "";
        r1 = 0;
        goto L33
    L5:
        if (GridHorizonParser.n(r10) == true) goto L25;
        if (r9 != 2) goto L10;
    L24:
        r11 = new CommonGameCardItemData(0);
        goto L26
    L10:
        if (GridHorizonParser.l(r10) == true) goto L24;
        if (r9 != 3) goto L15;
    L23:
        r11 = new CommonGameCardItemData(2);
        goto L26
    L15:
        if (GridHorizonParser.o(r10) == true) goto L23;
        if (r9 != 4) goto L19;
    L22:
        r11 = new QuarterItemData();
        goto L26
    L19:
        if (GridHorizonParser.m(r10) == true) goto L22;
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseGameEntItem unknown column: %d", new Object[]{Integer.valueOf(r9)});
        r11 = null;
        goto L26
    }

    private AItemData G(Tab r17, TabStatic r18, AModuleData r19, Map<Long, com.yy.hiyo.gamelist.home.data.t> r20, int r21, ItemGame r22, Item r23) {
        AGameItemData r12 = null;
        if (r20.get(r22.ID) != null) goto L5;
        return null;
    L5:
        long r4 = r23.Type.longValue();
        r18.UIType.longValue();
        if (r4 != ItemType.ItemTypeTagBannerGame.getValue()) goto L9;
        r12 = new BannerGame();
    L8:
        j(r12, r20, r22.ID.longValue(), r22.Dynamic, r23);
    L94:
        if ((r12 instanceof AGameItemData) == false) goto L96;
        r12.setUserTag(r23.userTag);
    L96:
        return r12;
    L9:
        boolean r13 = false;
        if (GridHorizonParser.p(r18) == false) goto L20;
        if (r22.Dynamic.Hide.booleanValue() == true) goto L94;
        if ((r19 instanceof GridHorizonModuleData) == true) goto L16;
    L18:
        r12 = new RankItemData(r17.Items.indexOf(r23), r22.ChangedRank.intValue(), r13);
        goto L8
    L16:
        if (r17.Items.size() <= ((GridHorizonModuleData) r19).getRow()) goto L18;
        r13 = true;
        goto L18
    L20:
        if (GridHorizonParser.l(r18) == true) goto L42;
        if (GridHorizonParser.o(r18) == true) goto L42;
        if (r21 != 1) goto L25;
    L26:
        SingleItemData r0 = new SingleItemData();
        com.yy.hiyo.gamelist.home.data.t r5 = j(r0, r20, r22.ID.longValue(), r22.Dynamic, r23);
        if (r5 == null) goto L29;
        String r9 = r5.e();
    L30:
        r0.desc = r9;
        r0.type = 1;
        r0.videoUrl = "";
        r0.dataType = 2;
        if (r22.Dynamic.Hide.booleanValue() == true) goto L34;
        r12 = r0;
        goto L94
    L34:
        if (com.yy.base.utils.g.e() == false) goto L40;
        Object[] r1 = new Object[1];
        if (r5 == null) goto L38;
        String r10 = r5.f();
    L39:
        r1[0] = r10;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGameItem hide gid: %s", r1);
        goto L40
    L38:
        r10 = "";
    L40:
        r12 = null;
        goto L94
    L29:
        r9 = "";
        goto L30
    L25:
        if (GridHorizonParser.n(r18) == true) goto L26;
    L42:
        if (GridHorizonParser.o(r18) == true) goto L61;
        if (r21 != 2) goto L45;
    L46:
        CommonGameCardItemData r2 = new CommonGameCardItemData(0);
        com.yy.hiyo.gamelist.home.data.t r6 = j(r2, r20, r22.ID.longValue(), r22.Dynamic, r23);
        if (r6 == null) goto L49;
        String r11 = r6.e();
    L50:
        r2.desc = r11;
        if (r22.Dynamic.Hide.booleanValue() == true) goto L54;
    L52:
        r12 = r2;
        goto L94
    L54:
        if (com.yy.base.utils.g.e() == false) goto L40;
        Object[] r3 = new Object[1];
        if (r6 == null) goto L58;
        String r14 = r6.f();
    L59:
        r3[0] = r14;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGameItem hide gid: %s", r3);
        goto L40
    L58:
        r14 = "";
        goto L59
    L49:
        r11 = "";
        goto L50
    L45:
        if (GridHorizonParser.l(r18) == true) goto L46;
    L61:
        if (r21 != 3) goto L63;
    L79:
        r2 = new CommonGameCardItemData(2);
        com.yy.hiyo.gamelist.home.data.t r7 = j(r2, r20, r22.ID.longValue(), r22.Dynamic, r23);
        if (r7 == null) goto L82;
        String r15 = r7.e();
    L83:
        r2.desc = r15;
        if (r22.Dynamic.Hide.booleanValue() == false) goto L52;
        if (com.yy.base.utils.g.e() == false) goto L40;
        Object[] r8 = new Object[1];
        if (r7 == null) goto L91;
        String r16 = r7.f();
    L92:
        r8[0] = r16;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGameItem hide gid: %s", r8);
        goto L40
    L91:
        r16 = "";
        goto L92
    L82:
        r15 = "";
        goto L83
    L63:
        if (GridHorizonParser.o(r18) == true) goto L79;
        CommonGameCardItemData r110 = new CommonGameCardItemData(2);
        com.yy.hiyo.gamelist.home.data.t r24 = j(r110, r20, r22.ID.longValue(), r22.Dynamic, r23);
        if (r22.Dynamic.Hide.booleanValue() == true) goto L69;
        r12 = r110;
    L77:
        if (com.yy.base.utils.g.e() == false) goto L94;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseHomeItem unknown gameColumn: %d", new Object[]{Integer.valueOf(r21)});
        goto L94
    L69:
        if (com.yy.base.utils.g.e() == false) goto L75;
        Object[] r25 = new Object[1];
        if (r24 == null) goto L73;
        String r26 = r24.f();
    L74:
        r25[0] = r26;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGameItem hide gid: %s", r25);
        goto L75
    L73:
        r26 = "";
    L75:
        r12 = null;
        goto L77
    }

    private AModuleData H(TabStatic r3, Tab r4) {
        final FlowModuleData r0 = new FlowModuleData();
        b(r0, r3, r4);
        r0.setRow(Math.max(1, com.yy.base.utils.r.p(r3.MaxRow)));
        r0.moduleId = r4.ModelID;
        r0.showModule = false;
        r0.hasMore = true;
        final androidx.lifecycle.u<List<com.yy.hiyo.gamelist.home.tag.m>> r5 = this.c;
        this.c = new c0(r0);
        com.yy.base.taskexecutor.u.W(new d0(this, r5));
        return r0;
    }

    @NotNull
    private GridModuleItemData I(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r7, @NotNull TabStatic r8, @NotNull Tab r9, int r10) {
        return J(r7, r8, r9, r10, null);
    }

    private AModuleData K(Map<Long, com.yy.hiyo.gamelist.home.data.t> r19, TabStatic r20, Tab r21, com.yy.hiyo.gamelist.home.data.u r22) {
        com.yy.hiyo.gamelist.home.data.z r9 = this.b.m(2);
        int r12 = 0;
        if (com.yy.base.utils.r.t(r9.getList()) >= 2) goto L6;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseRecommendDownloadGame size less than 2", new Object[0]);
        return null;
    L6:
        ArrayList r13 = new ArrayList(2);
        ArrayList r14 = new ArrayList(2);
        Iterator<String> r15 = r9.getList().iterator();
    L8:
        if (r15.hasNext() == false) goto L23;
        String r5 = r15.next();
        com.yy.hiyo.gamelist.home.data.t r0 = r22.d().get(r5);
        if (r0 == null) goto L11;
        long r3 = r0.h();
        ItemGame r1 = r22.b().get(Long.valueOf(r3));
        if (r1 != null) goto L15;
    L20:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseRecommendDownloadGame Dynamic is null, gid: %s", new Object[]{r5});
    L21:
        r12 = 0;
        goto L8
    L15:
        if (r1.Dynamic.__isDefaultInstance() == false) goto L20;
        CommonGameCardItemData r2 = new CommonGameCardItemData(r12);
        j(r2, r19, r3, r1.Dynamic, null);
        r13.add(r2);
        r14.add(r5);
        if (com.yy.base.utils.r.t(r13) != 2) goto L21;
    L11:
        Object[] r4 = new Object[1];
        r4[r12] = r5;
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseRecommendDownloadGame HomeCardData is null, gid: %s", r4);
    L23:
        if (r13.size() != 2) goto L26;
        GridModuleItemData r6 = new GridModuleItemData();
        b(r6, r20, r21);
        r6.column = 2;
        r6.row = 1;
        r6.itemList.addAll(r13);
        r9.b(r14);
        return r6;
    L26:
        return null;
    }

    private LinearModuleItemData L(Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, TabStatic r10, Tab r11) {
        LinearModuleItemData r7 = new LinearModuleItemData();
        b(r7, r10, r11);
        int r5 = com.yy.base.utils.r.p(r10.MaxRow);
        r7.row = r5;
        r7.orientation = 1;
        r7.prefetchItemCount = r5;
        k(r9, r11, r10, r7, r5, 1);
        return r7;
    }

    private LinearModuleItemData M(Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, Tab r10, TabStatic r11) {
        LinearModuleItemData r7 = new LinearModuleItemData();
        b(r7, r11, r10);
        r7.row = r11.MaxRow.intValue();
        r7.orientation = 0;
        r7.prefetchItemCount = 3;
        r7.headerMargin = AModuleData.DP_15;
        r7.moduleMarginTop = AModuleData.DP_5;
        r7.getContentMargin().a();
        r7.moreIconId = R.drawable.home_module_more_icon;
        r7.hasMore = true;
        r7.jumpUri = "hago://channel/channelList";
        r7.bottomMoreText = com.yy.base.utils.x0.k(R.string.short_tips_bottom_more_party);
        r7.moduleMoreTop = com.yy.base.utils.w0.d(8.0f);
        r7.itemDecoration = new b(this, r7);
        k(r9, r10, r11, r7, r10.Items.size(), 0);
        return r7;
    }

    private AItemData N(Map<Long, com.yy.hiyo.gamelist.home.data.t> r8, AModuleData r9, TabStatic r10, Item r11) {
        ChannelGameItemData r12 = new ChannelGameItemData();
        com.yy.hiyo.gamelist.home.data.t r13 = j(r12, r8, r11.Game.ID.longValue(), r11.Game.Dynamic, r11);
        if (r13 == null) goto L5;
        String r14 = r13.e();
    L6:
        r12.desc = r14;
        return r12;
    L5:
        r14 = "";
        goto L6
    }

    private AItemData O(ItemRoom r4, AModuleData r5, boolean r6) {
        RoomItemData r0 = new RoomItemData();
        r0.tagId = t(r4.TagID);
        r0.ownerUid = r4.Owner.longValue();
        r0.roomId = r4.ID;
        r0.color = r5.bgColor;
        r0.playNum = r4.PlayerNum.longValue();
        r0.name = r4.Name;
        r0.isFollow = r4.IsFollow.booleanValue();
        r0.avatar = r4.URL;
        r0.pluginType = r4.PluginType.longValue();
        r0.avatarList = r4.Avatars;
        r0.useNewStyle = r6;
        r0.entranceIconText = p1.I(r4.EntranceIconMsg);
        r0.entranceIconUrl = p1.I(r4.EntranceIconUrl);
        return r0;
    }

    private GridModuleItemData P(Map<Long, com.yy.hiyo.gamelist.home.data.t> r17, TabStatic r18, Tab r19, int r20) {
        GridModuleItemData r11 = new GridModuleItemData();
        b(r11, r18, r19);
        r11.column = r20;
        r11.row = r18.MaxRow.intValue();
        if (com.yy.base.utils.r.f(r19.Items) == true) goto L12;
        Iterator<Item> r12 = r19.Items.iterator();
        int r14 = 0;
    L6:
        if (r12.hasNext() == false) goto L12;
        Item r15 = r12.next();
        AItemData r0 = c(r17, r19, r18, r15, r11, 0);
        if (r0 == null) goto L10;
        r0.moduleData = r11;
        r11.itemList.add(r0);
        r0.moduleRow = r14 / r20;
        r0.moduleColumn = r14 % r20;
        r0.contentId = r15.ContentId;
        r0.itemId = r15.ItemID;
    L11:
        r14 = r14 + 1;
        goto L6
    L10:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseTag home item failed, item: %s", new Object[]{v(r15)});
    L12:
        return r11;
    }

    private AModuleData Q(Map<Long, com.yy.hiyo.gamelist.home.data.t> r20, TabStatic r21, Tab r22, int r23) {
        GridModuleItemData r11 = new GridModuleItemData();
        b(r11, r21, r22);
        r11.column = r23;
        int r0 = r21.MaxRow.intValue();
        r11.row = r0;
        int r13 = (r11.column * r0) + 1;
        if (com.yy.base.utils.r.f(r22.Items) == true) goto L28;
        Iterator<Item> r14 = r22.Items.iterator();
        int r6 = 0;
        boolean r16 = false;
    L6:
        if (r14.hasNext() == false) goto L28;
        Item r5 = r14.next();
        if (r6 >= r13) goto L10;
        int r17 = r11.column;
    L11:
        if (r6 == 0) goto L13;
    L15:
        Item r18 = r5;
        AItemData r1 = c(r20, r22, r21, r18, r11, r17);
    L16:
        if (r1 == null) goto L22;
        r1.moduleData = r11;
        Item r2 = r18;
        r1.contentId = r2.ContentId;
        r1.itemId = r2.ItemID;
        if (r6 >= r13) goto L20;
        r11.itemList.add(r1);
        int r3 = r11.column;
        r1.moduleRow = r6 / r3;
        int r7 = r6 % r3;
    L21:
        r1.moduleColumn = r7;
    L23:
        if (r6 != 0) goto L26;
        if (r16 == false) goto L26;
        int r8 = r6 + r23;
    L27:
        r6 = r8 + 1;
    L26:
        r8 = r6;
        goto L27
    L20:
        r11.moreList.add(r1);
        int r9 = r6 - r13;
        int r4 = r11.column;
        r1.moduleRow = r9 / r4;
        r7 = r9 % r4;
        goto L21
    L22:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseTopGameModule home item failed, item: %s", new Object[]{v(r18)});
        goto L23
    L13:
        if (r5.Game.__isDefaultInstance() == true) goto L15;
        TopGameData r19 = new TopGameData();
        r18 = r5;
        j(r19, r20, r5.Game.ID.longValue(), r5.Game.Dynamic, r18);
        r1 = r19;
        r16 = true;
        goto L16
    L10:
        r17 = 3;
    L28:
        return r11;
    }

    private List<AItemData> R(com.yy.hiyo.gamelist.home.data.u r17) {
        System.nanoTime();
        ArrayList r1 = new ArrayList(16);
        List<Tab> r2 = r17.f();
        Map<Long, TabStatic> r3 = r17.c();
        Map<Long, com.yy.hiyo.gamelist.home.data.t> r4 = r17.e();
        Iterator<Tab> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L91;
        Tab r6 = r5.next();
        TabStatic r7 = r3.get(r6.TID);
        if (r7 == null) goto L7;
        int r10 = com.yy.base.utils.r.p(r7.UIType);
        if (com.yy.base.utils.g.e() == false) goto L11;
    L12:
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseUiData: %s, uiType: %d, tabType: %s, tid: %s, size: %d, ItemPerRow %d, MaxRow %d, MaxColumn: %d, tagId size:%d", new Object[]{r7.Name, Integer.valueOf(r10), r7.TabType, r6.TID, Integer.valueOf(com.yy.base.utils.r.t(r6.Items)), r7.ItemPerRow, r7.MaxRow, r7.MaxColumn, Integer.valueOf(com.yy.base.utils.r.t(r6.TagIds))});
    L13:
        AModuleData r11 = null;
        k0 r14 = s(r6, r7);
        if (r14 == null) goto L18;
        r11 = r14.b(r4, r7, r6);
    L65:
        if (r11 == null) goto L4;
        r11.moduleToken = r6.ModelToken;
        r11.moduleId = r6.ModelID;
        if (com.yy.base.utils.r.f(r6.TagIds) == true) goto L69;
        r11.tagIds.addAll(r6.TagIds);
    L69:
        r1.add(r11);
        if ((r11 instanceof CoinActivityModuleData) == true) goto L87;
        if ((r11 instanceof CoinGradeModuleData) == true) goto L87;
        TabTypeEnum r8 = r11.typeEnum;
        if (r8 == TabTypeEnum.TabHot_3_19) goto L86;
        if (r8 == TabTypeEnum.TabNewbieMustPlay_3_19) goto L86;
        if (r10 == TabUIType.TabUITypeChannelClientEntrance.getValue()) goto L81;
        if (r11.typeEnum != TabTypeEnum.TabTypeMyGame) goto L4;
        String r9 = "hago://game/myGameList";
    L82:
        r11.jumpUri = r9;
        goto L4
    L81:
        r11.bottomMoreText = com.yy.base.utils.x0.k(R.string.short_tips_bottom_more_party);
        r9 = "hago://channel/channelList";
    L86:
        r11.bottomMoreText = CommonExtensionsKt.c(com.yy.base.utils.x0.k(R.string.more_game));
    L87:
        Iterator<AItemData> r12 = r11.itemList.iterator();
    L89:
        if (r12.hasNext() == false) goto L4;
        r12.next().isGold = true;
        goto L89
    L18:
        if (r10 != TabUIType.TabUITypeBannerRoom.getValue()) goto L20;
    L64:
        r11 = M(r4, r6, r7);
        goto L65
    L20:
        if (r10 == TabUIType.TabUITypeBannerRoom_User.getValue()) goto L64;
        if (r10 != TabUIType.TabUITypeButton_n_3.getValue()) goto L26;
        r11 = P(r4, r7, r6, 3);
        goto L65
    L26:
        if (r10 != TabUIType.TabUITypeNews.getValue()) goto L29;
        r11 = L(r4, r7, r6);
        goto L65
    L29:
        if (r10 != TabUIType.TabUITypeClientEnt.getValue()) goto L32;
        r11 = C(r4, r6, r7);
        goto L65
    L32:
        if (r10 != TabUIType.TabUITypeGrid_n_2.getValue()) goto L34;
    L63:
        r11 = I(r4, r7, r6, 2);
        goto L65
    L34:
        if (r10 == TabUIType.TabUITypeGrid_n_2_Withtag.getValue()) goto L63;
        if (r10 == TabUIType.TabUITypeChannelClientEntrance.getValue()) goto L63;
        if (r10 != TabUIType.TabUITypeGrid_n_3.getValue()) goto L41;
    L62:
        r11 = I(r4, r7, r6, 3);
        goto L65
    L41:
        if (r10 == TabUIType.TabUITypeGrid_n_3_Withtag.getValue()) goto L62;
        if (r10 != TabUIType.TabUITypeCommonSlider.getValue()) goto L46;
    L61:
        r11 = f(r4, r7, r6);
        goto L65
    L46:
        if (r10 == TabUIType.TabUITypeGameBanner.getValue()) goto L61;
        if (r10 != TabUIType.TabUITypeDownloaded.getValue()) goto L52;
        r11 = K(r4, r7, r6, r17);
        goto L65
    L52:
        if (r10 != TabUIType.TabUITypeTags.getValue()) goto L55;
        r11 = H(r7, r6);
        goto L65
    L55:
        if (r10 != TabUIType.TabUITypeGameWithHeaderBanner.getValue()) goto L58;
        r11 = Q(r4, r7, r6, 3);
        goto L65
    L58:
        if (r10 != TabUIType.TabUITypeGold_H5_Act.getValue()) goto L60;
        r11 = B(r4, r7, r6);
        goto L65
    L60:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "unknown type: %d", new Object[]{Integer.valueOf(r10)});
        goto L65
    L11:
        if (com.yy.base.g.f == false) goto L13;
    L7:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseUiData TabStatic is null, tid: %s", new Object[]{r6.TID});
        goto L4
    L91:
        return r1;
    }

    public static /* synthetic */ void o(FlowModuleData r0, List r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void p(List r0, com.yy.hiyo.game.service.i r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void q(e0 r0, androidx.lifecycle.u r1) {
        r0.y(r1);
    }

    private void r() {
        ServiceManagerProxy.d().d(com.yy.hiyo.coins.base.g.class, new c(this));
    }

    @Nullable
    private k0 s(Tab r4, TabStatic r5) {
        Iterator<k0> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        k0 r1 = r0.next();
        if (r1.c(r4, r5) == false) goto L4;
        return r1;
    L8:
        return null;
    }

    private String t(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return "";
    L10:
        return com.yy.base.utils.json.a.f(r5).optString("tagId");
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("FTHomePage.Data.HomeUiParse", "tag %s", e, new Object[]{r5});
        return "";
    }

    private void u() {
        this.d.add(new com.yy.hiyo.gamelist.home.adapter.module.recommend.d(this));
        this.d.add(new q0(this));
        this.d.add(new RoomCategoryModuleParser(this));
        this.d.add(new FollowerOnlineModuleParser(this));
        this.d.add(new ListenTogetherModuleParser(this));
        this.d.add(new BbsTagModuleParse(this));
        this.d.add(new BbsPostModuleParser(this));
        this.d.add(new RoomGameMatchParser(this));
        this.d.add(new TopEntryModuleParser(this));
        this.d.add(new com.yy.hiyo.gamelist.home.adapter.item.videogame.d(this));
        this.d.add(new m0(this));
        this.d.add(new s(this));
        this.d.add(new CoinParser(this));
        this.d.add(new GameCategoryListModuleParser(this));
        this.d.add(new GameCategoryParser(this));
        this.d.add(new com.yy.hiyo.gamelist.home.adapter.item.big.e(this));
        this.d.add(new FavoriteModuleParser(this));
        this.d.add(new com.yy.hiyo.gamelist.home.data.parse.c(this));
        this.d.add(new r0(this));
        this.d.add(new com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.a(this));
        this.d.add(new RecommendGameModuleParser(this));
        this.d.add(new y(this));
        this.d.add(new MyGameModuleParser(this));
        this.d.add(new BbsDiscoverPeopleModuleParser(this));
        this.d.add(new OperateGameModuleParser(this));
        this.d.add(new ThreeDFriendsModuleParser(this));
        this.d.add(new com.yy.hiyo.gamelist.home.nativead.e(this));
        this.d.add(new GridHorizonParser(this));
    }

    private String v(Item r3) {
        if (r3 != null) goto L5;
        return "null";
    L5:
        return "type: " + r3.Type + ", id " + r3.ItemID;
    }

    private static /* synthetic */ void w(List r0, com.yy.hiyo.game.service.i r1) {
        r1.addOrUpdateNoneModeGameInfo(r0);
    }

    private static /* synthetic */ void x(FlowModuleData r5, List r6) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGameTagModule tags size: %d", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r6))});
    L6:
        if (com.yy.base.utils.r.f(r6) == true) goto L12;
        ArrayList r0 = new ArrayList();
        Iterator r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L11;
        com.yy.hiyo.gamelist.home.tag.m r1 = (com.yy.hiyo.gamelist.home.tag.m) r7.next();
        TagItemData r3 = new TagItemData();
        r3.moduleData = r5;
        r3.text = p1.I(r1.b());
        r3.moduleData = r5;
        String r2 = p1.I(r1.a());
        r3.tagId = r2;
        r3.contentId = r2;
        r0.add(r3);
        goto L9
    L11:
        r5.itemList.clear();
        r5.itemList.addAll(r0);
        r5.showModule = true;
    L13:
        r5.notifyItemDataChange();
        return;
    L12:
        r5.showModule = false;
        goto L13
    }

    private /* synthetic */ void y(androidx.lifecycle.u r6) {
        if (com.yy.appbase.account.b.n() <= 0) goto L8;
        if (r6 == null) goto L6;
        GameTagModel.a.t().o(r6);
    L6:
        GameTagModel.a.t().k(this.c);
        return;
    }

    private AItemData z(AModuleData r5, TabStatic r6, int r7, ItemBanner r8) {
        if (r6.UIType.longValue() != TabUIType.TabUITypeBanner.getValue()) goto L7;
        BannerItemData r9 = new BannerItemData();
    L5:
        r9.name = r8.Title;
        r9.bannerUrl = r8.URL;
        r9.gameUrl = r8.MainImg;
        r9.jumpUri = r8.JumpUri;
        return r9;
    L7:
        if (r6.UIType.longValue() != TabUIType.TabUITypeGold_H5_Act.getValue()) goto L10;
        r9 = new CoinBannerItemData();
        goto L5
    L10:
        if (r7 != 1) goto L13;
        SingleItemData r10 = new SingleItemData();
        r10.desc = r8.BDesc;
        r10.type = 1;
        r10.videoUrl = "";
        AGameItemData r11 = r10;
    L22:
        String r12 = r8.URL;
        r11.squareCover = r12;
        r11.rectangleCover = r12;
        r11.bgColor = com.yy.base.utils.i.b(r8.BColor);
        r11.title = r8.Title;
        r11.dataType = 3;
        r11.jumpUri = r8.JumpUri;
        r11.gameSvgaUrl = r8.ActSVGA;
        return r11;
    L13:
        if (r7 != 2) goto L16;
        r11 = new CommonGameCardItemData(0);
    L15:
        r11.desc = r8.BDesc;
        goto L22
    L16:
        if (r7 != 3) goto L19;
        r11 = new CommonGameCardItemData(2);
        goto L15
    L19:
        if (r7 != 4) goto L21;
        r11 = new QuarterItemData();
        goto L22
    L21:
        com.yy.base.logger.m.w("FTHomePage.Data.HomeUiParse", "parseHomeItem unknown gameColumn: %d", new Object[]{Integer.valueOf(r7)});
        r11 = new CommonGameCardItemData(2);
        goto L15
    }

    public GridModuleItemData C(Map<Long, com.yy.hiyo.gamelist.home.data.t> r11, Tab r12, TabStatic r13) {
        GridModuleItemData r7 = new GridModuleItemData();
        b(r7, r13, r12);
        AModuleData.a r0 = r7.contentMargin;
        r0.b = 0;
        r0.d = 0;
        int r1 = 2;
        r7.column = 2;
        int r2 = r13.MaxRow.intValue();
        r7.row = r2;
        if (r2 == 0) goto L6;
        r1 = r2;
    L6:
        r7.row = r1;
        if (com.yy.base.utils.r.f(r12.Items) == true) goto L14;
        Iterator<Item> r8 = r12.Items.iterator();
    L10:
        if (r8.hasNext() == false) goto L14;
        Item r9 = r8.next();
        AItemData r3 = c(r11, r12, r13, r9, r7, 0);
        int r4 = r7.itemList.size();
        if (r3 == null) goto L10;
        r3.moduleData = r7;
        r7.itemList.add(r3);
        int r5 = r7.column;
        r3.moduleRow = r4 / r5;
        r3.moduleColumn = r4 % r5;
        r3.contentId = r9.ContentId;
        r3.itemId = r9.ItemID;
    L14:
        return r7;
    }

    @Nullable
    public <T extends AGameItemData> com.yy.hiyo.gamelist.home.data.t E(T r3, com.yy.hiyo.gamelist.home.data.t r4, long r5, GameItemDynamic r7, Item r8) {
        if (r4 != null) goto L5;
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseGameData HomeCardData is null while id: %d", new Object[]{Long.valueOf(r5)});
        return null;
    L5:
        if (r8 == null) goto L7;
        r4.t(r8.userTag);
    L7:
        com.yy.hiyo.gamelist.home.data.t.s(r3, r4);
        if (r7 == null) goto L21;
        r3.tagUrl = r7.FlagsURL;
        r3.player = r7.NPCount.intValue();
        r3.gameSvgaUrl = r7.ActSVGA;
        GameInfo r6 = r3.gameInfo;
        if (r6 == null) goto L13;
        r3.gameLabel = r6.getGameLabel();
    L13:
        if (r7.Flags.longValue() <= 0) goto L16;
        r3.setFlagIcon(new com.yy.hiyo.gamelist.home.data.c(r7.Flags.longValue()));
    L16:
        if (r7.isBanner.booleanValue() == false) goto L19;
        r3.addExt("is_banner", Boolean.TRUE);
        r3.addExt("banner_img", r7.bannerImgUrl + "");
    L19:
        if (com.yy.base.utils.r.e(r7.downLoadTxt) == true) goto L21;
        r3.addExt("download_text", r7.downLoadTxt);
    L21:
        return r4;
    }

    @NotNull
    public GridModuleItemData J(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, @NotNull TabStatic r10, @NotNull Tab r11, int r12, @org.jetbrains.annotations.Nullable Function1<? super Item, ? extends AItemData> r13) {
        return d(new GridModuleItemData(), r9, r10, r11, r12, r10.MaxRow.intValue(), null);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public void a(boolean r3, boolean r4) {
        Iterator<k0> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    public <T extends AModuleData> void b(T r3, TabStatic r4, Tab r5) {
        r3.bgUrl = r4.BgURL;
        r3.title = r4.Name;
        r3.emojIcon = r4.Icon;
        r3.desc = r4.Desc;
        r3.tabId = r5.TID.longValue();
        r3.tabUiType = r4.UIType.longValue();
        r3.extendInfo = r5.ExtendInfo;
        r3.imgUrl = r4.ImgUrl;
        r3.isGold = r4.IsGold.booleanValue();
        r3.typeEnum = r4.TabType;
        r3.tabContentType = r4.content_type.intValue();
        r3.maxColumn = r4.MaxColumn.intValue();
        boolean r6 = r3.isGold;
        if (r6 == false) goto L6;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "doSetGold isGold:%b", new Object[]{Boolean.valueOf(r6)});
        r();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    public AItemData c(Map<Long, com.yy.hiyo.gamelist.home.data.t> r17, Tab r18, TabStatic r19, Item r20, AModuleData r21, int r22) {
        boolean r7 = true;
        AItemData r13 = null;
        if (r20.Type.longValue() != ItemType.ItemTypeReservation.getValue()) goto L21;
        ItemReservation r14 = r20.Reservation;
        if (r14 == null) goto L19;
        SingleItemData r15 = new SingleItemData();
        com.yy.hiyo.gamelist.home.data.t r0 = j(r15, r17, r14.ID.longValue(), r14.dynamic, r20);
        r15.desc = r14.Desc;
        if (TextUtils.isEmpty(r14.Icon) == true) goto L9;
        r15.rectangleCover = r14.Icon;
    L9:
        r15.type = r14.ResType.intValue();
        r15.videoUrl = r14.ResURL;
        r15.dataType = 1;
        r15.id = r14.ID.longValue();
        r15.reserved = r14.Reserved.booleanValue();
        if (r14.dynamic.Hide.booleanValue() == true) goto L13;
        r13 = r15;
    L68:
        if (r13 == null) goto L70;
        r13.moduleData = r21;
        r13.contentId = r20.ContentId;
        r13.itemId = r20.ItemID;
    L70:
        return r13;
    L13:
        if (com.yy.base.utils.g.e() == false) goto L68;
        Object[] r1 = new Object[1];
        if (r0 == null) goto L17;
        String r2 = r0.f();
    L18:
        r1[0] = r2;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseHomeItem hide gid: %s", r1);
        goto L68
    L17:
        r2 = "";
        goto L18
    L19:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseHomeItem type is Reservation, but item is null", new Object[0]);
        goto L68
    L21:
        if (r20.Type.longValue() != ItemType.ItemTypeBanner.getValue()) goto L27;
        ItemBanner r3 = r20.Banner;
        if (r3 == null) goto L25;
        r13 = z(r21, r19, r22, r3);
        goto L68
    L25:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is banner, but banner item is null", new Object[0]);
        goto L68
    L27:
        if (r20.Type.longValue() != ItemType.ItemTypeGame.getValue()) goto L29;
    L64:
        ItemGame r6 = r20.Game;
        if (r6 == null) goto L67;
        r13 = G(r18, r19, r21, r17, r22, r6, r20);
        goto L68
    L67:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is game, but item is null", new Object[0]);
        goto L68
    L29:
        if (r20.Type.longValue() == ItemType.ItemTypeTagBannerGame.getValue()) goto L64;
        if (r20.Type.longValue() != ItemType.ItemTypeRoom.getValue()) goto L42;
        ItemRoom r4 = r20.Room;
        if (r4 != null) goto L36;
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is room, but item is null", new Object[0]);
        goto L68
    L36:
        if (r19.UIType.longValue() == TabUIType.TabUITypeBannerRoom_User.getValue()) goto L39;
        r7 = false;
    L39:
        r13 = O(r4, r21, r7);
        goto L68
    L42:
        if (r20.Type.longValue() != ItemType.ItemTypeClientEnt.getValue()) goto L48;
        ItemClientEnt r5 = r20.ClientEnt;
        if (r5 == null) goto L46;
        r13 = D(r21, r5);
        goto L68
    L46:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is client ent, but item is null", new Object[0]);
        goto L68
    L48:
        if (r20.Type.longValue() != ItemType.ItemTypeGameEnt.getValue()) goto L56;
        ItemGameEnt r8 = r20.GameEnt;
        if (r8 == null) goto L54;
        r13 = F(r21, r8, r22, r19);
        if (r13 == null) goto L68;
        r13.contentId = r20.ContentId;
        r13.itemId = r20.ItemID;
        goto L68
    L54:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is game ent, but item is null", new Object[0]);
        goto L68
    L56:
        if (r20.Type.longValue() != ItemType.ItemTypeRoomGame.getValue()) goto L59;
        r13 = N(r17, r21, r19, r20);
        goto L68
    L59:
        if (r20.Type.longValue() != ItemType.ItemTypeChannelClientEnt.getValue()) goto L68;
        ItemChannelClientEnt r9 = r20.ChannelClientEnt;
        if (r9 == null) goto L63;
        r13 = A(r9);
        goto L68
    L63:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseBanner type is ChannelClient ent, but item is null", new Object[0]);
        goto L68
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    @NotNull
    public GridModuleItemData d(@NonNull GridModuleItemData r19, @NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r20, @NotNull TabStatic r21, @NotNull Tab r22, int r23, int r24, @org.jetbrains.annotations.Nullable Function2<? super Integer, ? super Item, ? extends AItemData> r25) {
        b(r19, r21, r22);
        r19.column = r23;
        r19.row = r24;
        if (com.yy.base.utils.r.f(r22.Items) == true) goto L32;
        if (r23 > 0) goto L8;
        if (r24 <= 0) goto L8;
        r19.column = (int) Math.ceil((r22.Items.size() * 1.0f) / r19.row);
    L13:
        int r6 = r19.column * r19.row;
        Iterator<Item> r16 = r22.Items.iterator();
        int r5 = 0;
    L15:
        if (r16.hasNext() == false) goto L32;
        Item r4 = r16.next();
        if (r5 >= r6) goto L19;
        int r17 = r19.column;
    L20:
        if (r25 == null) goto L22;
        AItemData r0 = r25.invoke(Integer.valueOf(r5), r4);
    L23:
        if (r0 == null) goto L29;
        r0.moduleData = r19;
        r0.contentId = r4.ContentId;
        r0.itemId = r4.ItemID;
        if (r5 >= r6) goto L27;
        r19.itemList.add(r0);
        int r1 = r19.column;
        r0.moduleRow = r5 / r1;
        int r7 = r5 % r1;
    L28:
        r0.moduleColumn = r7;
    L30:
        r5 = r5 + 1;
        r6 = r6;
        goto L15
    L27:
        r19.moreList.add(r0);
        int r8 = r5 - r6;
        int r2 = r19.column;
        r0.moduleRow = r8 / r2;
        r7 = r8 % r2;
        goto L28
    L29:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseGridTab home item failed, item: %s", new Object[]{v(r4)});
        goto L30
    L22:
        r0 = c(r20, r22, r21, r4, r19, r17);
        goto L23
    L19:
        r17 = 3;
    L8:
        if (r24 > 0) goto L11;
        if (r23 <= 0) goto L11;
        int r3 = (int) Math.ceil((r22.Items.size() * 1.0f) / r19.column);
    L12:
        r19.row = r3;
    L11:
        r3 = Math.min((int) Math.ceil((r22.Items.size() * 1.0f) / r19.column), r19.row);
    L32:
        if (r19.column <= 0) goto L34;
    L38:
        ItemAdvertising r9 = r22.client_replace_item.advertising;
        if (r9.ad_loc_id.intValue() > 0) goto L41;
    L48:
        return r19;
    L41:
        if ((r9.replace_pos.intValue() - 1) >= r19.itemList.size()) goto L48;
        com.yy.base.logger.m.l("FTHomePage.Data.HomeUiParse", "parseGridTab tab %s, %s, ad, %s, pos: %d, ad: %s", new Object[]{r22.TID, r21.Name, r9.ad_loc_id, r9.replace_pos});
        AItemData r10 = r19.itemList.get(r9.replace_pos.intValue() - 1);
        if ((r10 instanceof CommonGameCardItemData) == false) goto L47;
        CommonGameCardItemData r11 = (CommonGameCardItemData) r10;
        if (r11.getAd() != null) goto L47;
        r11.setAd(r9);
    L47:
        NativeAdCache.a.e(new com.yy.hiyo.gamelist.home.nativead.b(r19.tabId, r9.ad_loc_id.intValue()));
        goto L48
    L34:
        if (r21.UIType.longValue() != TabUIType.TabUITypeGrid_n_2.getValue()) goto L36;
        int r12 = 2;
    L37:
        r19.column = r12;
        com.yy.base.logger.m.e("FTHomePage.Data.HomeUiParse", new RuntimeException("parseGridTab column < 0, ui type " + r21.UIType + ", new column " + r19.column));
        goto L38
    L36:
        r12 = 3;
        goto L37
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    public /* synthetic */ void e() {
        f0.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    public LinearModuleItemData f(Map<Long, com.yy.hiyo.gamelist.home.data.t> r2, TabStatic r3, Tab r4) {
        return n(r2, r3, r4, new LinearModuleItemData());
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    @NonNull
    public com.yy.hiyo.gamelist.home.data.u g() {
        return this.e;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void h() {
        h0.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    public p0<List<AItemData>> i(com.yy.hiyo.gamelist.home.data.u r2, p0<com.yy.hiyo.gamelist.home.data.u> r3) {
        this.e = r2;
        if (r3.b() == false) goto L5;
        List<AItemData> r4 = R(r2);
        this.a.clear();
        this.a.addAll(r4);
        boolean r5 = true;
    L7:
        return new p0(r5, r4);
    L5:
        r4 = new ArrayList(this.a);
        r5 = false;
        goto L7
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    @Nullable
    public <T extends AGameItemData> com.yy.hiyo.gamelist.home.data.t j(T r8, Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, long r10, GameItemDynamic r12, Item r13) {
        return E(r8, r9.get(Long.valueOf(r10)), r10, r12, r13);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    public void k(Map<Long, com.yy.hiyo.gamelist.home.data.t> r16, Tab r17, TabStatic r18, LinearModuleItemData r19, int r20, int r21) {
        if (com.yy.base.utils.r.f(r17.Items) == false) goto L5;
        return;
    L5:
        Iterator<Item> r11 = r17.Items.iterator();
        int r13 = 0;
    L7:
        if (r11.hasNext() == false) goto L27;
        Item r14 = r11.next();
        AItemData r0 = c(r16, r17, r18, r14, r19, 1);
        if (r0 == null) goto L24;
        r0.contentId = r14.ContentId;
        r0.itemId = r14.ItemID;
        r0.moduleData = r19;
        if (r13 >= r20) goto L17;
        r19.itemList.add(r0);
        if (r21 != 1) goto L15;
        r0.moduleRow = r13;
    L20:
        r0.moduleColumn = 0;
    L25:
        r13 = r13 + 1;
        goto L7
    L15:
        if (r21 != 0) goto L25;
        r0.moduleRow = 0;
        r0.moduleColumn = r13;
        goto L25
    L17:
        r19.moreList.add(r0);
        if (r21 != 1) goto L21;
        r0.moduleRow = r13 - r20;
        goto L20
    L21:
        if (r21 != 0) goto L25;
        r0.moduleRow = 0;
        r0.moduleColumn = r13 - r20;
        goto L25
    L24:
        com.yy.base.logger.m.d("FTHomePage.Data.HomeUiParse", "parseLinearItemList failed, item: %s", new Object[]{v(r14)});
        goto L25
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void l() {
        h0.d(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void m(Object r1) {
        h0.c(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.j0
    public LinearModuleItemData n(Map<Long, com.yy.hiyo.gamelist.home.data.t> r9, TabStatic r10, Tab r11, LinearModuleItemData r12) {
        b(r12, r10, r11);
        r12.row = r10.MaxRow.intValue();
        r12.orientation = 0;
        r12.prefetchItemCount = 3;
        r12.marginRight = 0;
        r12.headerMargin = AModuleData.DP_15;
        r12.moduleMarginTop = AModuleData.DP_5;
        r12.getContentMargin().a();
        r12.bgColor = r10.BgColor;
        r12.moreIconId = R.drawable.home_module_more_icon;
        r12.itemDecoration = new a(this, r12);
        int r6 = r11.Items.size();
        if (r6 <= 0) goto L5;
        k(r9, r11, r10, r12, r6, 0);
    L5:
        return r12;
    }
}
