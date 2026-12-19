package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Item extends AndroidMessage<Item, Builder> {
    public static final ProtoAdapter<Item> ADAPTER = null;
    public static final Parcelable.Creator<Item> CREATOR = null;
    public static final String DEFAULT_CONTENTID = "";
    public static final String DEFAULT_ITEMID = "";
    public static final Long DEFAULT_TABUITYPE = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemBanner#ADAPTER", tag = 24)
    public final ItemBanner Banner;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemChannelClientEnt#ADAPTER", tag = 45)
    public final ItemChannelClientEnt ChannelClientEnt;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemClassification#ADAPTER", tag = 23)
    public final ItemClassification Classification;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemClientEnt#ADAPTER", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final ItemClientEnt ClientEnt;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemCommon#ADAPTER", tag = 43)
    public final ItemCommon Common;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ContentId;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemGame#ADAPTER", tag = 20)
    public final ItemGame Game;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemGameEnt#ADAPTER", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final ItemGameEnt GameEnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String ItemID;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemQuickJoin#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final ItemQuickJoin QuickJoin;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemReservation#ADAPTER", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final ItemReservation Reservation;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemRoom#ADAPTER", tag = 21)
    public final ItemRoom Room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long Type;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemAdvertising#ADAPTER", tag = 51)
    public final ItemAdvertising advertising;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemTag#ADAPTER", tag = 44)
    public final ItemTag gameTag;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemTypeMLBBOperEnt#ADAPTER", tag = 50)
    public final ItemTypeMLBBOperEnt itemTypeMLBBOper;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemTypeTopPullDownEnt#ADAPTER", tag = 48)
    public final ItemTypeTopPullDownEnt itemTypeTopPullDownEnt;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemGameRankMini#ADAPTER", tag = 47)
    public final ItemGameRankMini item_game_rank_mini;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long tabUIType;

    @WireField(adapter = "net.ihago.rec.srv.home.UITypeItemData#ADAPTER", tag = 49)
    public final UITypeItemData uITypeItemData;

    @WireField(adapter = "net.ihago.rec.srv.home.UserTag#ADAPTER", tag = 46)
    public final UserTag userTag;

    public static final class Builder extends Message.Builder<Item, Builder> {
        public ItemBanner Banner;
        public ItemChannelClientEnt ChannelClientEnt;
        public ItemClassification Classification;
        public ItemClientEnt ClientEnt;
        public ItemCommon Common;
        public String ContentId;
        public ItemGame Game;
        public ItemGameEnt GameEnt;
        public String ItemID;
        public ItemQuickJoin QuickJoin;
        public ItemReservation Reservation;
        public ItemRoom Room;
        public long Type;
        public ItemAdvertising advertising;
        public ItemTag gameTag;
        public ItemTypeMLBBOperEnt itemTypeMLBBOper;
        public ItemTypeTopPullDownEnt itemTypeTopPullDownEnt;
        public ItemGameRankMini item_game_rank_mini;
        public long tabUIType;
        public UITypeItemData uITypeItemData;
        public UserTag userTag;

        public Builder() {
        }

        public Builder Banner(ItemBanner r1) {
            this.Banner = r1;
            return this;
        }

        public Builder ChannelClientEnt(ItemChannelClientEnt r1) {
            this.ChannelClientEnt = r1;
            return this;
        }

        public Builder Classification(ItemClassification r1) {
            this.Classification = r1;
            return this;
        }

        public Builder ClientEnt(ItemClientEnt r1) {
            this.ClientEnt = r1;
            return this;
        }

        public Builder Common(ItemCommon r1) {
            this.Common = r1;
            return this;
        }

        public Builder ContentId(String r1) {
            this.ContentId = r1;
            return this;
        }

        public Builder Game(ItemGame r1) {
            this.Game = r1;
            return this;
        }

        public Builder GameEnt(ItemGameEnt r1) {
            this.GameEnt = r1;
            return this;
        }

        public Builder ItemID(String r1) {
            this.ItemID = r1;
            return this;
        }

        public Builder QuickJoin(ItemQuickJoin r1) {
            this.QuickJoin = r1;
            return this;
        }

        public Builder Reservation(ItemReservation r1) {
            this.Reservation = r1;
            return this;
        }

        public Builder Room(ItemRoom r1) {
            this.Room = r1;
            return this;
        }

        public Builder Type(Long r3) {
            this.Type = r3.longValue();
            return this;
        }

        public Builder advertising(ItemAdvertising r1) {
            this.advertising = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Item build() {
            return new Item(this, super.buildUnknownFields());
        }

        public Builder gameTag(ItemTag r1) {
            this.gameTag = r1;
            return this;
        }

        public Builder itemTypeMLBBOper(ItemTypeMLBBOperEnt r1) {
            this.itemTypeMLBBOper = r1;
            return this;
        }

        public Builder itemTypeTopPullDownEnt(ItemTypeTopPullDownEnt r1) {
            this.itemTypeTopPullDownEnt = r1;
            return this;
        }

        public Builder item_game_rank_mini(ItemGameRankMini r1) {
            this.item_game_rank_mini = r1;
            return this;
        }

        public Builder tabUIType(Long r3) {
            this.tabUIType = r3.longValue();
            return this;
        }

        public Builder uITypeItemData(UITypeItemData r1) {
            this.uITypeItemData = r1;
            return this;
        }

        public Builder userTag(UserTag r1) {
            this.userTag = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_TABUITYPE = 0L;
    }

    public Item(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.Type = Long.valueOf(r3.Type);
        this.ContentId = r3.ContentId;
        this.ItemID = r3.ItemID;
        this.tabUIType = Long.valueOf(r3.tabUIType);
        this.Game = r3.Game;
        this.Room = r3.Room;
        this.QuickJoin = r3.QuickJoin;
        this.Classification = r3.Classification;
        this.Banner = r3.Banner;
        this.Reservation = r3.Reservation;
        this.ClientEnt = r3.ClientEnt;
        this.GameEnt = r3.GameEnt;
        this.Common = r3.Common;
        this.gameTag = r3.gameTag;
        this.ChannelClientEnt = r3.ChannelClientEnt;
        this.userTag = r3.userTag;
        this.item_game_rank_mini = r3.item_game_rank_mini;
        this.itemTypeTopPullDownEnt = r3.itemTypeTopPullDownEnt;
        this.uITypeItemData = r3.uITypeItemData;
        this.itemTypeMLBBOper = r3.itemTypeMLBBOper;
        this.advertising = r3.advertising;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Item) == true) goto L8;
        return false;
    L8:
        Item r6 = (Item) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L53:
        return false;
    L11:
        if (Internal.equals(this.Type, r6.Type) == false) goto L53;
        if (Internal.equals(this.ContentId, r6.ContentId) == false) goto L53;
        if (Internal.equals(this.ItemID, r6.ItemID) == false) goto L53;
        if (Internal.equals(this.tabUIType, r6.tabUIType) == false) goto L53;
        if (Internal.equals(this.Game, r6.Game) == false) goto L53;
        if (Internal.equals(this.Room, r6.Room) == false) goto L53;
        if (Internal.equals(this.QuickJoin, r6.QuickJoin) == false) goto L53;
        if (Internal.equals(this.Classification, r6.Classification) == false) goto L53;
        if (Internal.equals(this.Banner, r6.Banner) == false) goto L53;
        if (Internal.equals(this.Reservation, r6.Reservation) == false) goto L53;
        if (Internal.equals(this.ClientEnt, r6.ClientEnt) == false) goto L53;
        if (Internal.equals(this.GameEnt, r6.GameEnt) == false) goto L53;
        if (Internal.equals(this.Common, r6.Common) == false) goto L53;
        if (Internal.equals(this.gameTag, r6.gameTag) == false) goto L53;
        if (Internal.equals(this.ChannelClientEnt, r6.ChannelClientEnt) == false) goto L53;
        if (Internal.equals(this.userTag, r6.userTag) == false) goto L53;
        if (Internal.equals(this.item_game_rank_mini, r6.item_game_rank_mini) == false) goto L53;
        if (Internal.equals(this.itemTypeTopPullDownEnt, r6.itemTypeTopPullDownEnt) == false) goto L53;
        if (Internal.equals(this.uITypeItemData, r6.uITypeItemData) == false) goto L53;
        if (Internal.equals(this.itemTypeMLBBOper, r6.itemTypeMLBBOper) == false) goto L53;
        if (Internal.equals(this.advertising, r6.advertising) == false) goto L53;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L89;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.Type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ContentId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.ItemID;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.tabUIType;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ItemGame r15 = this.Game;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ItemRoom r18 = this.Room;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ItemQuickJoin r21 = this.QuickJoin;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ItemClassification r24 = this.Classification;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ItemBanner r27 = this.Banner;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ItemReservation r30 = this.Reservation;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        ItemClientEnt r33 = this.ClientEnt;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        ItemGameEnt r36 = this.GameEnt;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        ItemCommon r39 = this.Common;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        ItemTag r42 = this.gameTag;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        ItemChannelClientEnt r45 = this.ChannelClientEnt;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        UserTag r48 = this.userTag;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        ItemGameRankMini r51 = this.item_game_rank_mini;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        ItemTypeTopPullDownEnt r54 = this.itemTypeTopPullDownEnt;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        UITypeItemData r57 = this.uITypeItemData;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        ItemTypeMLBBOperEnt r60 = this.itemTypeMLBBOper;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        ItemAdvertising r63 = this.advertising;
        if (r63 == null) goto L87;
        r3 = r63.hashCode();
    L87:
        int r64 = r62 + r3;
        this.hashCode = r64;
        return r64;
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L89:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.Type = this.Type.longValue();
        r0.ContentId = this.ContentId;
        r0.ItemID = this.ItemID;
        r0.tabUIType = this.tabUIType.longValue();
        r0.Game = this.Game;
        r0.Room = this.Room;
        r0.QuickJoin = this.QuickJoin;
        r0.Classification = this.Classification;
        r0.Banner = this.Banner;
        r0.Reservation = this.Reservation;
        r0.ClientEnt = this.ClientEnt;
        r0.GameEnt = this.GameEnt;
        r0.Common = this.Common;
        r0.gameTag = this.gameTag;
        r0.ChannelClientEnt = this.ChannelClientEnt;
        r0.userTag = this.userTag;
        r0.item_game_rank_mini = this.item_game_rank_mini;
        r0.itemTypeTopPullDownEnt = this.itemTypeTopPullDownEnt;
        r0.uITypeItemData = this.uITypeItemData;
        r0.itemTypeMLBBOper = this.itemTypeMLBBOper;
        r0.advertising = this.advertising;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
