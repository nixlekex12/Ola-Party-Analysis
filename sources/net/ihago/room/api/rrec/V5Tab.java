package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class V5Tab extends AndroidMessage<V5Tab, Builder> {
    public static final ProtoAdapter<V5Tab> ADAPTER = null;
    public static final Parcelable.Creator<V5Tab> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_END_COLOR = "";
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_DEFAULT = null;
    public static final Long DEFAULT_MIN_CHANNEL_COUNT = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_POS = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.room.api.rrec.V5SortItem#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<V5SortItem> Items;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String end_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_default;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long min_channel_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer top_tab_type;

    public static final class Builder extends Message.Builder<V5Tab, Builder> {
        public List<V5SortItem> Items;
        public int cat_id;
        public String color;
        public String end_color;
        public boolean has_more;
        public String icon;
        public long id;
        public boolean is_default;
        public long min_channel_count;
        public String name;
        public long offset;
        public int pos;
        public String token;
        public int top_tab_type;

        public Builder() {
            this.Items = Internal.newMutableList();
        }

        public Builder Items(List<V5SortItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.Items = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5Tab build() {
            return new V5Tab(Long.valueOf(this.id), this.name, this.icon, Integer.valueOf(this.pos), Boolean.valueOf(this.is_default), this.color, this.end_color, Long.valueOf(this.min_channel_count), Integer.valueOf(this.cat_id), Integer.valueOf(this.top_tab_type), this.token, this.Items, Long.valueOf(this.offset), Boolean.valueOf(this.has_more), super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder end_color(String r1) {
            this.end_color = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder is_default(Boolean r1) {
            this.is_default = r1.booleanValue();
            return this;
        }

        public Builder min_channel_count(Long r3) {
            this.min_channel_count = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<V5Tab> r0 = ProtoAdapter.newMessageAdapter(V5Tab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_POS = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_IS_DEFAULT = r2;
        DEFAULT_MIN_CHANNEL_COUNT = 0L;
        DEFAULT_CAT_ID = 0;
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_OFFSET = 0L;
        DEFAULT_HAS_MORE = r2;
    }

    public V5Tab(Long r17, String r18, String r19, Integer r20, Boolean r21, String r22, String r23, Long r24, Integer r25, Integer r26, String r27, List<V5SortItem> r28, Long r29, Boolean r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public V5Tab(Long r4, String r5, String r6, Integer r7, Boolean r8, String r9, String r10, Long r11, Integer r12, Integer r13, String r14, List<V5SortItem> r15, Long r16, Boolean r17, ByteString r18) {
        super(ADAPTER, r18);
        this.id = r4;
        this.name = r5;
        this.icon = r6;
        this.pos = r7;
        this.is_default = r8;
        this.color = r9;
        this.end_color = r10;
        this.min_channel_count = r11;
        this.cat_id = r12;
        this.top_tab_type = r13;
        this.token = r14;
        this.Items = Internal.immutableCopyOf("Items", r15);
        this.offset = r16;
        this.has_more = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5Tab) == true) goto L8;
        return false;
    L8:
        V5Tab r6 = (V5Tab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L39;
        if (Internal.equals(this.name, r6.name) == false) goto L39;
        if (Internal.equals(this.icon, r6.icon) == false) goto L39;
        if (Internal.equals(this.pos, r6.pos) == false) goto L39;
        if (Internal.equals(this.is_default, r6.is_default) == false) goto L39;
        if (Internal.equals(this.color, r6.color) == false) goto L39;
        if (Internal.equals(this.end_color, r6.end_color) == false) goto L39;
        if (Internal.equals(this.min_channel_count, r6.min_channel_count) == false) goto L39;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L39;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L39;
        if (Internal.equals(this.token, r6.token) == false) goto L39;
        if (this.Items.equals(r6.Items) == false) goto L39;
        if (Internal.equals(this.offset, r6.offset) == false) goto L39;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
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
        Integer r12 = this.pos;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_default;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.end_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.min_channel_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.cat_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.top_tab_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.token;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.Items.hashCode()) * 37;
        Long r36 = this.offset;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.has_more;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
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
        r0.pos = this.pos.intValue();
        r0.is_default = this.is_default.booleanValue();
        r0.color = this.color;
        r0.end_color = this.end_color;
        r0.min_channel_count = this.min_channel_count.longValue();
        r0.cat_id = this.cat_id.intValue();
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.token = this.token;
        r0.Items = Internal.copyOf(this.Items);
        r0.offset = this.offset.longValue();
        r0.has_more = this.has_more.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
