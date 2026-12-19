package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Tab extends AndroidMessage<Tab, Builder> {
    public static final ProtoAdapter<Tab> ADAPTER = null;
    public static final Parcelable.Creator<Tab> CREATOR = null;
    public static final Boolean DEFAULT_CANFILLBYSPECIALTABCONTENT = null;
    public static final String DEFAULT_EXTENDINFO = "";
    public static final String DEFAULT_MODELID = "";
    public static final String DEFAULT_MODELTOKEN = "";
    public static final Long DEFAULT_TID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String ExtendInfo;

    @WireField(adapter = "net.ihago.rec.srv.home.Item#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Item> Items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ModelID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String ModelToken;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long TID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 21)
    public final List<String> TagIds;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 24)
    public final List<String> bottomRecGameIcons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean canFillBySpecialTabContent;

    @WireField(adapter = "net.ihago.rec.srv.home.Item#ADAPTER", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Item client_replace_item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final List<String> forYouBottomRecGIDs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 23)
    public final List<String> gameTags;

    @WireField(adapter = "net.ihago.rec.srv.home.GoldCoinGrade#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final List<GoldCoinGrade> goldCoinGrades;

    public static final class Builder extends Message.Builder<Tab, Builder> {
        public String ExtendInfo;
        public List<Item> Items;
        public String ModelID;
        public String ModelToken;
        public long TID;
        public List<String> TagIds;
        public List<String> bottomRecGameIcons;
        public boolean canFillBySpecialTabContent;
        public Item client_replace_item;
        public List<String> forYouBottomRecGIDs;
        public List<String> gameTags;
        public List<GoldCoinGrade> goldCoinGrades;

        public Builder() {
            this.Items = Internal.newMutableList();
            this.TagIds = Internal.newMutableList();
            this.gameTags = Internal.newMutableList();
            this.bottomRecGameIcons = Internal.newMutableList();
            this.forYouBottomRecGIDs = Internal.newMutableList();
            this.goldCoinGrades = Internal.newMutableList();
        }

        public Builder ExtendInfo(String r1) {
            this.ExtendInfo = r1;
            return this;
        }

        public Builder Items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.Items = r1;
            return this;
        }

        public Builder ModelID(String r1) {
            this.ModelID = r1;
            return this;
        }

        public Builder ModelToken(String r1) {
            this.ModelToken = r1;
            return this;
        }

        public Builder TID(Long r3) {
            this.TID = r3.longValue();
            return this;
        }

        public Builder TagIds(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.TagIds = r1;
            return this;
        }

        public Builder bottomRecGameIcons(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.bottomRecGameIcons = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Tab build() {
            return new Tab(Long.valueOf(this.TID), this.Items, this.ModelToken, this.ModelID, this.ExtendInfo, this.TagIds, Boolean.valueOf(this.canFillBySpecialTabContent), this.gameTags, this.bottomRecGameIcons, this.forYouBottomRecGIDs, this.goldCoinGrades, this.client_replace_item, super.buildUnknownFields());
        }

        public Builder canFillBySpecialTabContent(Boolean r1) {
            this.canFillBySpecialTabContent = r1.booleanValue();
            return this;
        }

        public Builder client_replace_item(Item r1) {
            this.client_replace_item = r1;
            return this;
        }

        public Builder forYouBottomRecGIDs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.forYouBottomRecGIDs = r1;
            return this;
        }

        public Builder gameTags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameTags = r1;
            return this;
        }

        public Builder goldCoinGrades(List<GoldCoinGrade> r1) {
            Internal.checkElementsNotNull(r1);
            this.goldCoinGrades = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Tab> r0 = ProtoAdapter.newMessageAdapter(Tab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0L;
        DEFAULT_CANFILLBYSPECIALTABCONTENT = Boolean.FALSE;
    }

    public Tab(Long r15, List<Item> r16, String r17, String r18, String r19, List<String> r20, Boolean r21, List<String> r22, List<String> r23, List<String> r24, List<GoldCoinGrade> r25, Item r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public Tab(Long r2, List<Item> r3, String r4, String r5, String r6, List<String> r7, Boolean r8, List<String> r9, List<String> r10, List<String> r11, List<GoldCoinGrade> r12, Item r13, ByteString r14) {
        super(ADAPTER, r14);
        this.TID = r2;
        this.Items = Internal.immutableCopyOf("Items", r3);
        this.ModelToken = r4;
        this.ModelID = r5;
        this.ExtendInfo = r6;
        this.TagIds = Internal.immutableCopyOf("TagIds", r7);
        this.canFillBySpecialTabContent = r8;
        this.gameTags = Internal.immutableCopyOf("gameTags", r9);
        this.bottomRecGameIcons = Internal.immutableCopyOf("bottomRecGameIcons", r10);
        this.forYouBottomRecGIDs = Internal.immutableCopyOf("forYouBottomRecGIDs", r11);
        this.goldCoinGrades = Internal.immutableCopyOf("goldCoinGrades", r12);
        this.client_replace_item = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tab) == true) goto L8;
        return false;
    L8:
        Tab r6 = (Tab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.TID, r6.TID) == false) goto L35;
        if (this.Items.equals(r6.Items) == false) goto L35;
        if (Internal.equals(this.ModelToken, r6.ModelToken) == false) goto L35;
        if (Internal.equals(this.ModelID, r6.ModelID) == false) goto L35;
        if (Internal.equals(this.ExtendInfo, r6.ExtendInfo) == false) goto L35;
        if (this.TagIds.equals(r6.TagIds) == false) goto L35;
        if (Internal.equals(this.canFillBySpecialTabContent, r6.canFillBySpecialTabContent) == false) goto L35;
        if (this.gameTags.equals(r6.gameTags) == false) goto L35;
        if (this.bottomRecGameIcons.equals(r6.bottomRecGameIcons) == false) goto L35;
        if (this.forYouBottomRecGIDs.equals(r6.forYouBottomRecGIDs) == false) goto L35;
        if (this.goldCoinGrades.equals(r6.goldCoinGrades) == false) goto L35;
        if (Internal.equals(this.client_replace_item, r6.client_replace_item) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.TID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.Items.hashCode()) * 37;
        String r6 = this.ModelToken;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.ModelID;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.ExtendInfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.TagIds.hashCode()) * 37;
        Boolean r15 = this.canFillBySpecialTabContent;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((((((((r14 + r16) * 37) + this.gameTags.hashCode()) * 37) + this.bottomRecGameIcons.hashCode()) * 37) + this.forYouBottomRecGIDs.hashCode()) * 37) + this.goldCoinGrades.hashCode()) * 37;
        Item r18 = this.client_replace_item;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.TID = this.TID.longValue();
        r0.Items = Internal.copyOf(this.Items);
        r0.ModelToken = this.ModelToken;
        r0.ModelID = this.ModelID;
        r0.ExtendInfo = this.ExtendInfo;
        r0.TagIds = Internal.copyOf(this.TagIds);
        r0.canFillBySpecialTabContent = this.canFillBySpecialTabContent.booleanValue();
        r0.gameTags = Internal.copyOf(this.gameTags);
        r0.bottomRecGameIcons = Internal.copyOf(this.bottomRecGameIcons);
        r0.forYouBottomRecGIDs = Internal.copyOf(this.forYouBottomRecGIDs);
        r0.goldCoinGrades = Internal.copyOf(this.goldCoinGrades);
        r0.client_replace_item = this.client_replace_item;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
