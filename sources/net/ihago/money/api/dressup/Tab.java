package net.ihago.money.api.dressup;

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
    public static final Long DEFAULT_DOWN_TS = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ICON_SELECT = "";
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_ALL = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_UP_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long down_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon_select;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_all;

    @WireField(adapter = "net.ihago.money.api.dressup.MallItem#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<MallItem> mall_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.dressup.Tab#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<Tab> sub_tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long up_ts;

    @WireField(adapter = "net.ihago.money.api.dressup.WardrobeItem#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<WardrobeItem> wardrobe_items;

    public static final class Builder extends Message.Builder<Tab, Builder> {
        public long down_ts;
        public String icon;
        public String icon_select;
        public long id;
        public boolean is_all;
        public List<MallItem> mall_items;
        public String name;
        public List<Tab> sub_tabs;
        public long up_ts;
        public List<WardrobeItem> wardrobe_items;

        public Builder() {
            this.sub_tabs = Internal.newMutableList();
            this.mall_items = Internal.newMutableList();
            this.wardrobe_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Tab build() {
            return new Tab(Long.valueOf(this.id), this.name, this.icon, this.icon_select, Boolean.valueOf(this.is_all), this.sub_tabs, this.mall_items, this.wardrobe_items, Long.valueOf(this.up_ts), Long.valueOf(this.down_ts), super.buildUnknownFields());
        }

        public Builder down_ts(Long r3) {
            this.down_ts = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder icon_select(String r1) {
            this.icon_select = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder is_all(Boolean r1) {
            this.is_all = r1.booleanValue();
            return this;
        }

        public Builder mall_items(List<MallItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.mall_items = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder sub_tabs(List<Tab> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_tabs = r1;
            return this;
        }

        public Builder up_ts(Long r3) {
            this.up_ts = r3.longValue();
            return this;
        }

        public Builder wardrobe_items(List<WardrobeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.wardrobe_items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Tab> r0 = ProtoAdapter.newMessageAdapter(Tab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_IS_ALL = Boolean.FALSE;
        DEFAULT_UP_TS = 0L;
        DEFAULT_DOWN_TS = 0L;
    }

    public Tab(Long r13, String r14, String r15, String r16, Boolean r17, List<Tab> r18, List<MallItem> r19, List<WardrobeItem> r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public Tab(Long r2, String r3, String r4, String r5, Boolean r6, List<Tab> r7, List<MallItem> r8, List<WardrobeItem> r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.id = r2;
        this.name = r3;
        this.icon = r4;
        this.icon_select = r5;
        this.is_all = r6;
        this.sub_tabs = Internal.immutableCopyOf("sub_tabs", r7);
        this.mall_items = Internal.immutableCopyOf("mall_items", r8);
        this.wardrobe_items = Internal.immutableCopyOf("wardrobe_items", r9);
        this.up_ts = r10;
        this.down_ts = r11;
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
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.icon, r6.icon) == false) goto L31;
        if (Internal.equals(this.icon_select, r6.icon_select) == false) goto L31;
        if (Internal.equals(this.is_all, r6.is_all) == false) goto L31;
        if (this.sub_tabs.equals(r6.sub_tabs) == false) goto L31;
        if (this.mall_items.equals(r6.mall_items) == false) goto L31;
        if (this.wardrobe_items.equals(r6.wardrobe_items) == false) goto L31;
        if (Internal.equals(this.up_ts, r6.up_ts) == false) goto L31;
        if (Internal.equals(this.down_ts, r6.down_ts) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon_select;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_all;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((((((r14 + r16) * 37) + this.sub_tabs.hashCode()) * 37) + this.mall_items.hashCode()) * 37) + this.wardrobe_items.hashCode()) * 37;
        Long r18 = this.up_ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.down_ts;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.name = this.name;
        r0.icon = this.icon;
        r0.icon_select = this.icon_select;
        r0.is_all = this.is_all.booleanValue();
        r0.sub_tabs = Internal.copyOf(this.sub_tabs);
        r0.mall_items = Internal.copyOf(this.mall_items);
        r0.wardrobe_items = Internal.copyOf(this.wardrobe_items);
        r0.up_ts = this.up_ts.longValue();
        r0.down_ts = this.down_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
