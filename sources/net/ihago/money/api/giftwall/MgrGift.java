package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrGift extends AndroidMessage<MgrGift, Builder> {
    public static final ProtoAdapter<MgrGift> ADAPTER = null;
    public static final Parcelable.Creator<MgrGift> CREATOR = null;
    public static final Long DEFAULT_ADD_TIME = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_CORNER_ICON = "";
    public static final Long DEFAULT_CORNER_ICON_TIME = null;
    public static final String DEFAULT_DETAIL = "";
    public static final String DEFAULT_EDITER = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_PROP_ID = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final String DEFAULT_STATIC_ICON = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long add_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> apps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String corner_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long corner_icon_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String editer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> langs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> regions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String static_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 21)
    public final List<Long> white_list;

    public static final class Builder extends Message.Builder<MgrGift, Builder> {
        public long add_time;
        public List<String> apps;
        public long card_id;
        public String corner_icon;
        public long corner_icon_time;
        public String detail;
        public String editer;
        public Map<String, String> langs;
        public String name;
        public long prop_id;
        public List<String> regions;
        public long start_time;
        public String static_icon;
        public int status;
        public long update_time;
        public List<Long> white_list;

        public Builder() {
            this.apps = Internal.newMutableList();
            this.regions = Internal.newMutableList();
            this.langs = Internal.newMutableMap();
            this.white_list = Internal.newMutableList();
        }

        public Builder add_time(Long r3) {
            this.add_time = r3.longValue();
            return this;
        }

        public Builder apps(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.apps = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrGift build() {
            return new MgrGift(this, super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder corner_icon(String r1) {
            this.corner_icon = r1;
            return this;
        }

        public Builder corner_icon_time(Long r3) {
            this.corner_icon_time = r3.longValue();
            return this;
        }

        public Builder detail(String r1) {
            this.detail = r1;
            return this;
        }

        public Builder editer(String r1) {
            this.editer = r1;
            return this;
        }

        public Builder langs(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder regions(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder static_icon(String r1) {
            this.static_icon = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder white_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.white_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrGift> r0 = ProtoAdapter.newMessageAdapter(MgrGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROP_ID = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_START_TIME = 0L;
        DEFAULT_CARD_ID = 0L;
        DEFAULT_CORNER_ICON_TIME = 0L;
        DEFAULT_ADD_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public MgrGift(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.prop_id = Long.valueOf(r3.prop_id);
        this.apps = Internal.immutableCopyOf("apps", r3.apps);
        this.regions = Internal.immutableCopyOf("regions", r3.regions);
        this.status = Integer.valueOf(r3.status);
        this.start_time = Long.valueOf(r3.start_time);
        this.card_id = Long.valueOf(r3.card_id);
        this.corner_icon = r3.corner_icon;
        this.name = r3.name;
        this.static_icon = r3.static_icon;
        this.langs = Internal.immutableCopyOf("langs", r3.langs);
        this.corner_icon_time = Long.valueOf(r3.corner_icon_time);
        this.editer = r3.editer;
        this.detail = r3.detail;
        this.white_list = Internal.immutableCopyOf("white_list", r3.white_list);
        this.add_time = Long.valueOf(r3.add_time);
        this.update_time = Long.valueOf(r3.update_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrGift) == true) goto L8;
        return false;
    L8:
        MgrGift r6 = (MgrGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L43;
        if (this.apps.equals(r6.apps) == false) goto L43;
        if (this.regions.equals(r6.regions) == false) goto L43;
        if (Internal.equals(this.status, r6.status) == false) goto L43;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L43;
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L43;
        if (Internal.equals(this.corner_icon, r6.corner_icon) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (Internal.equals(this.static_icon, r6.static_icon) == false) goto L43;
        if (this.langs.equals(r6.langs) == false) goto L43;
        if (Internal.equals(this.corner_icon_time, r6.corner_icon_time) == false) goto L43;
        if (Internal.equals(this.editer, r6.editer) == false) goto L43;
        if (Internal.equals(this.detail, r6.detail) == false) goto L43;
        if (this.white_list.equals(r6.white_list) == false) goto L43;
        if (Internal.equals(this.add_time, r6.add_time) == false) goto L43;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.prop_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.apps.hashCode()) * 37) + this.regions.hashCode()) * 37;
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.start_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.card_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.corner_icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.static_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.langs.hashCode()) * 37;
        Long r24 = this.corner_icon_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.editer;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.detail;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this.white_list.hashCode()) * 37;
        Long r33 = this.add_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.update_time;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.prop_id = this.prop_id.longValue();
        r0.apps = Internal.copyOf(this.apps);
        r0.regions = Internal.copyOf(this.regions);
        r0.status = this.status.intValue();
        r0.start_time = this.start_time.longValue();
        r0.card_id = this.card_id.longValue();
        r0.corner_icon = this.corner_icon;
        r0.name = this.name;
        r0.static_icon = this.static_icon;
        r0.langs = Internal.copyOf(this.langs);
        r0.corner_icon_time = this.corner_icon_time.longValue();
        r0.editer = this.editer;
        r0.detail = this.detail;
        r0.white_list = Internal.copyOf(this.white_list);
        r0.add_time = this.add_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
