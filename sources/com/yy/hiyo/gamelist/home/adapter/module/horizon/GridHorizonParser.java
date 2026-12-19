package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import com.live.party.R;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.bannergame.BannerGame;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.item.quarter.QuarterItemData;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.parse.q;
import com.yy.hiyo.gamelist.home.data.t;
import com.yy.hiyo.gamelist.home.nativead.NativeAdCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemAdvertising;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GridHorizonParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @Nullable
    private volatile GridHorizonModuleData d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@NotNull TabStatic r3) {
            Intrinsics.checkNotNullParameter(r3, "tabStatic");
            int r1 = (int) r3.UIType.longValue();
            TabTypeEnum r4 = r3.TabType;
            if (r1 != TabUIType.TabUITypeGrid_1_n_slider.getValue()) goto L5;
        L18:
            return true;
        L5:
            if (r1 == TabUIType.TabUITypeGrid_2_n_slider.getValue()) goto L18;
            if (r1 == TabUIType.TabUITypeList_3_n_slider.getValue()) goto L18;
            if (r1 == TabUIType.TabUITypeGameGrid_long_1_n_slider.getValue()) goto L18;
            if (r4 == TabTypeEnum.TabTagGameAutoFill) goto L18;
            if (r4 == TabTypeEnum.TabChannelSpecialEnt) goto L18;
            if (r4 == TabTypeEnum.TabTypeAutoRefreshGame) goto L18;
            return false;
        }

        @JvmStatic
        public final boolean b(@NotNull TabStatic r4) {
            Intrinsics.checkNotNullParameter(r4, "tabStatic");
            TabTypeEnum r0 = r4.TabType;
            int r5 = (int) r4.UIType.longValue();
            if (r5 != TabUIType.TabUITypeGrid_n_3.getValue()) goto L5;
        L27:
            return false;
        L5:
            if (r5 == TabUIType.TabUITypeTagGrid_n_3.getValue()) goto L27;
            if (r0 != TabTypeEnum.TabNewbieAdvance) goto L9;
        L26:
            return true;
        L9:
            if (r0 == TabTypeEnum.TabPlayTime) goto L26;
            if (r0 == TabTypeEnum.TabFriendsPlaying) goto L26;
            if (r0 == TabTypeEnum.TabNearbyPlaying) goto L26;
            if (r0 == TabTypeEnum.TabNeverPlayed) goto L26;
            if (r0 == TabTypeEnum.TabYouMayKnow) goto L26;
            if (r0 == TabTypeEnum.TabNearby) goto L26;
            if (r0 == TabTypeEnum.TabGrayTabGames) goto L26;
            if (r0 == TabTypeEnum.TabRecommand_3_37) goto L26;
            if (r0 != TabTypeEnum.TabTypeAutoRefreshGame) goto L27;
            goto L26
        }

        @JvmStatic
        public final boolean c(@NotNull TabStatic r2) {
            Intrinsics.checkNotNullParameter(r2, "tabStatic");
            return false;
        }

        @JvmStatic
        public final boolean d(@NotNull TabStatic r2) {
            Intrinsics.checkNotNullParameter(r2, "tabStatic");
            TabTypeEnum r0 = r2.TabType;
            if (a(r2) == true) goto L5;
        L13:
            return false;
        L5:
            if (r0 != TabTypeEnum.TabTagDownloadedButNotPlay) goto L7;
        L12:
            return true;
        L7:
            if (r0 == TabTypeEnum.TabNotPlayRecently) goto L12;
            if (r0 == TabTypeEnum.TabNewGame) goto L12;
            if (r0 != TabTypeEnum.TabReservation) goto L13;
            goto L12
        }

        @JvmStatic
        public final boolean e(@NotNull TabStatic r4) {
            Intrinsics.checkNotNullParameter(r4, "tabStatic");
            TabTypeEnum r0 = r4.TabType;
            int r5 = (int) r4.UIType.longValue();
            if (r5 != TabUIType.TabUITypeGrid_n_2.getValue()) goto L5;
        L15:
            return false;
        L5:
            if (r5 == TabUIType.TabUITypeGrid_n_2_Withtag.getValue()) goto L15;
            if (r0 != TabTypeEnum.TabMoreGame) goto L9;
        L14:
            return true;
        L9:
            if (r0 == TabTypeEnum.TabNewbieMustPlay) goto L14;
            if (r0 == TabTypeEnum.TabTagGameAutoFill) goto L14;
            if (r0 != TabTypeEnum.TabTypeAutoRefreshGame) goto L15;
            goto L14
        }

        @JvmStatic
        public final boolean f(@NotNull TabStatic r2) {
            Intrinsics.checkNotNullParameter(r2, "tabStatic");
            if (r2.TabType != TabTypeEnum.TabRankGame) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TabTypeEnum.values().length];
            r0[TabTypeEnum.TabNewbieMustPlay.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[TabTypeEnum.TabChannelSpecialEnt.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        f = new a(null);
    }

    public GridHorizonParser(@NotNull final j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = k.b(GridHorizonParser$mChannelSpecialParser$2.INSTANCE);
        this.c = k.b(new GridHorizonParser$mGameDispatchCallBack$2(r2, this));
    }

    public static final /* synthetic */ void e(GridHorizonParser r0, GridHorizonModuleData r1, Map r2, TabStatic r3, Tab r4) {
        r0.i(r1, r2, r3, r4);
    }

    private final q f() {
        return (q) this.b.getValue();
    }

    private final m g() {
        return (m) this.c.getValue();
    }

    private final void h(GridHorizonModuleData r4, TabStatic r5) {
        TabTypeEnum r0 = r5.TabType;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L9;
        int r6 = r4.itemList.size() - (r4.getRow() * r4.getColumn());
        if (r6 <= 0) goto L18;
        r4.contentMargin.d = 0;
        String r7 = x0.l(R.string.short_tips_more_games, new Object[]{Integer.valueOf(r6)});
    L11:
        r4.bottomMoreText = r7;
        return;
    L18:
        return;
    L9:
        if (r1 == 2) goto L12;
        r7 = "";
        goto L11
    L12:
        f().b(r4, r5);
        return;
    L5:
        r1 = b.a[r0.ordinal()];
        goto L7
    }

    private final void i(GridHorizonModuleData r7, Map<Long, t> r8, TabStatic r9, Tab r10) {
        r7.itemList.clear();
        r7.moreList.clear();
        int r0 = r10.Items.size();
        Long r1 = r9.MaxColumn;
        Intrinsics.checkNotNullExpressionValue(r1, "tabStatic.MaxColumn");
        if (r1.longValue() <= 0) goto L5;
        r0 = (int) r9.MaxColumn.longValue();
    L5:
        r7.setColumn(Math.min((int) Math.ceil(r10.Items.size() / r7.getRow()), r0));
        if (r7.getColumn() > 0) goto L9;
        r7.setColumn(Math.max(1, r10.Items.size()));
    L9:
        if (r9.TabType != TabTypeEnum.TabChannelSpecialEnt) goto L11;
        f().c(r7, r8, r9, r10);
    L13:
        if (r9.TabType != TabTypeEnum.TabTypeAutoRefreshGame) goto L15;
        v.r().a(l.Z);
    L15:
        Item r11 = r10.client_replace_item;
        if (r11 == null) goto L30;
        ItemAdvertising r12 = r11.advertising;
        if (r12 == null) goto L31;
        Integer r13 = r12.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r13, "ad.ad_loc_id");
        if (r13.intValue() <= 0) goto L32;
        List<AItemData> r14 = r7.itemList;
        Intrinsics.checkNotNullExpressionValue(r14, "moduleData.itemList");
        Object r15 = r.k0(r14, r12.replace_pos.intValue() - 1);
        if ((r15 instanceof CommonGameCardItemData) == false) goto L24;
        CommonGameCardItemData r16 = (CommonGameCardItemData) r15;
    L25:
        if (r16 == null) goto L28;
        r16.setAd(r12);
    L28:
        NativeAdCache r17 = NativeAdCache.a;
        long r2 = r7.tabId;
        Integer r18 = r12.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r18, "ad.ad_loc_id");
        r17.e(new com.yy.hiyo.gamelist.home.nativead.b(r2, r18.intValue()));
        return;
    L24:
        r16 = null;
        goto L25
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L11:
        j(r7, r8, r9, r10);
        goto L13
    }

    private final void j(GridHorizonModuleData r18, Map<Long, t> r19, TabStatic r20, Tab r21) {
        int r14 = r18.getColumn() * r18.getRow();
        if (r14 > 0) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(r21.Items) == true) goto L21;
        Iterator<Item> r15 = r21.Items.iterator();
        int r11 = 0;
    L8:
        if (r15.hasNext() == false) goto L22;
        int r16 = r11 + 1;
        Item r4 = r15.next();
        if (r11 >= r14) goto L12;
        int r6 = r18.getColumn();
    L13:
        j0 r0 = d();
        Intrinsics.checkNotNullExpressionValue(r4, "item");
        AItemData r9 = r0.c(r19, r21, r20, r4, r18, r6);
        if (r9 == null) goto L16;
        k(r9, r18, r11, r14, r20);
    L16:
        r11 = r16;
        goto L8
    L12:
        r6 = 3;
        goto L13
    L22:
        return;
    }

    private final void k(AItemData r2, GridHorizonModuleData r3, int r4, int r5, TabStatic r6) {
        if (r4 >= r5) goto L4;
        r3.itemList.add(r2);
    L5:
        r2.moduleRow = r4 / r3.getColumn();
        r2.moduleColumn = r4 % r3.getColumn();
        if ((r2 instanceof CommonGameCardItemData) == false) goto L17;
        CommonGameCardItemData r7 = (CommonGameCardItemData) r2;
        if (r7.getUiType() != 0) goto L11;
        r7.setUiType(1);
    L14:
        if (r6.TabType != TabTypeEnum.TabTypeAutoRefreshGame) goto L25;
        r7.setUseCrossFade(true);
        return;
    L25:
        return;
    L11:
        if (r7.getUiType() != 2) goto L14;
        r7.setUiType(3);
        goto L14
    L17:
        if ((r2 instanceof QuarterItemData) == false) goto L21;
        AGameItemData r8 = (QuarterItemData) r2;
        int r9 = 20033;
    L19:
        r8.setViewType(r9);
        return;
    L21:
        if ((r2 instanceof BannerGame) == false) goto L23;
        return;
    L23:
        if ((r2 instanceof SingleItemData) == false) goto L29;
        r8 = (SingleItemData) r2;
        r9 = 20034;
        goto L19
    L29:
        return;
    L4:
        r3.moreList.add(r2);
        r4 = r4 - r5;
        goto L5
    }

    @JvmStatic
    public static final boolean l(@NotNull TabStatic r1) {
        return f.b(r1);
    }

    @JvmStatic
    public static final boolean m(@NotNull TabStatic r1) {
        return f.c(r1);
    }

    @JvmStatic
    public static final boolean n(@NotNull TabStatic r1) {
        return f.d(r1);
    }

    @JvmStatic
    public static final boolean o(@NotNull TabStatic r1) {
        return f.e(r1);
    }

    @JvmStatic
    public static final boolean p(@NotNull TabStatic r1) {
        return f.f(r1);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r11, @NotNull TabStatic r12, @NotNull Tab r13) {
        Intrinsics.checkNotNullParameter(r11, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r12, "tabStatic");
        Intrinsics.checkNotNullParameter(r13, "tab");
        if (r12.TabType == TabTypeEnum.TabTypeAutoRefreshGame) goto L5;
        GridHorizonModuleData r0 = new GridHorizonModuleData();
    L10:
        d().b(r0, r12, r13);
        int r2 = (int) r12.UIType.longValue();
        boolean r3 = false;
        int r4 = 1;
        if (r2 != TabUIType.TabUITypeGrid_1_n_slider.getValue()) goto L14;
    L12:
        boolean r1 = true;
    L18:
        if (r1 == false) goto L21;
    L48:
        r0.setRow(r4);
        i(r0, r11, r12, r13);
        h(r0, r12);
        return r0;
    L21:
        if (r2 != TabUIType.TabUITypeGrid_2_n_slider.getValue()) goto L24;
    L22:
        boolean r5 = true;
    L28:
        if (r5 == false) goto L34;
        Long r6 = r12.MaxRow;
        Intrinsics.checkNotNullExpressionValue(r6, "tabStatic.MaxRow");
        if (r6.longValue() <= 0) goto L32;
        r4 = Math.min((int) r12.MaxRow.longValue(), 2);
    L32:
        r4 = 2;
        goto L48
    L34:
        if (r2 != TabUIType.TabUITypeList_3_n_slider.getValue()) goto L37;
    L35:
        r3 = true;
    L39:
        Long r7 = r12.MaxRow;
        Intrinsics.checkNotNullExpressionValue(r7, "tabStatic.MaxRow");
        long r8 = r7.longValue();
        if (r3 == false) goto L46;
        if (r8 <= 0) goto L44;
        r4 = Math.min((int) r12.MaxRow.longValue(), 3);
        goto L48
    L44:
        r4 = 3;
        goto L48
    L46:
        if (r8 <= 0) goto L32;
        r4 = (int) r12.MaxRow.longValue();
        goto L48
    L37:
        if (r2 != TabUIType.TabUITypeGrid_n_3.getValue()) goto L39;
    L24:
        if (r2 == TabUIType.TabUITypeGrid_n_2.getValue()) goto L22;
        r5 = false;
        goto L28
    L14:
        if (r2 == TabUIType.TabUITypeGameGrid_long_1_n_slider.getValue()) goto L12;
        r1 = false;
        goto L18
    L5:
        if (this.d != null) goto L8;
        this.d = new GridHorizonModuleData();
        com.yy.appbase.growth.f r9 = new com.yy.appbase.growth.f(this.d, g());
        v.r().e(l.X, r9);
        r0 = this.d;
        Intrinsics.e(r0);
        goto L10
    L8:
        return this.d;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        return f.a(r3);
    }
}
