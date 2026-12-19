package net.ihago.money.api.activitycenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import moneycom.yy.hiyo.proto.EPrizeType;
import moneycom.yy.hiyo.proto.EPrizeValueType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListBasePrizeRes extends AndroidMessage<ListBasePrizeRes, Builder> {
    public static final ProtoAdapter<ListBasePrizeRes> ADAPTER = null;
    public static final Parcelable.Creator<ListBasePrizeRes> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.activitycenter.ListBasePrizeRes$prizeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<prizeItem> list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<ListBasePrizeRes, Builder> {
        public List<prizeItem> list;
        public Result result;
        public long sequence;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListBasePrizeRes build() {
            return new ListBasePrizeRes(this.result, Long.valueOf(this.sequence), this.list, super.buildUnknownFields());
        }

        public Builder list(List<prizeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    public static final class prizeItem extends AndroidMessage<prizeItem, Builder> {
        public static final ProtoAdapter<prizeItem> ADAPTER = null;
        public static final Parcelable.Creator<prizeItem> CREATOR = null;
        public static final String DEFAULT_H5_ICON_URL = "";
        public static final String DEFAULT_ICON_URL = "";
        public static final Long DEFAULT_PRIZE_DIAMONDS = null;
        public static final String DEFAULT_PRIZE_ICON_URL = "";
        public static final Long DEFAULT_PRIZE_ID = null;
        public static final String DEFAULT_PRIZE_NAME = "";
        public static final EPrizeType DEFAULT_PRIZE_TYPE = null;
        public static final EPrizeValueType DEFAULT_VALUE_TYPE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;
        private int _prize_type_value;
        private int _value_type_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
        public final String h5_icon_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public final String icon_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
        public final Map<String, String> map_extend;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
        public final Long prize_diamonds;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
        public final String prize_icon_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long prize_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String prize_name;

        @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeType#ADAPTER", tag = 1)
        public final EPrizeType prize_type;

        @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeValueType#ADAPTER", tag = 9)
        public final EPrizeValueType value_type;

        public static final class Builder extends Message.Builder<prizeItem, Builder> {
            private int _prize_type_value;
            private int _value_type_value;
            public String h5_icon_url;
            public String icon_url;
            public Map<String, String> map_extend;
            public long prize_diamonds;
            public String prize_icon_url;
            public long prize_id;
            public String prize_name;
            public EPrizeType prize_type;
            public EPrizeValueType value_type;

            public Builder() {
                this.map_extend = Internal.newMutableMap();
            }

            static /* synthetic */ int access$002(Builder r0, int r1) {
                r0._prize_type_value = r1;
                return r1;
            }

            static /* synthetic */ int access$102(Builder r0, int r1) {
                r0._value_type_value = r1;
                return r1;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public prizeItem build() {
                return new prizeItem(this.prize_type, this._prize_type_value, Long.valueOf(this.prize_id), this.prize_name, this.icon_url, this.h5_icon_url, this.prize_icon_url, Long.valueOf(this.prize_diamonds), this.map_extend, this.value_type, this._value_type_value, super.buildUnknownFields());
            }

            public Builder h5_icon_url(String r1) {
                this.h5_icon_url = r1;
                return this;
            }

            public Builder icon_url(String r1) {
                this.icon_url = r1;
                return this;
            }

            public Builder map_extend(Map<String, String> r1) {
                Internal.checkElementsNotNull(r1);
                this.map_extend = r1;
                return this;
            }

            public Builder prize_diamonds(Long r3) {
                this.prize_diamonds = r3.longValue();
                return this;
            }

            public Builder prize_icon_url(String r1) {
                this.prize_icon_url = r1;
                return this;
            }

            public Builder prize_id(Long r3) {
                this.prize_id = r3.longValue();
                return this;
            }

            public Builder prize_name(String r1) {
                this.prize_name = r1;
                return this;
            }

            public Builder prize_type(EPrizeType r2) {
                this.prize_type = r2;
                if (r2 == EPrizeType.UNRECOGNIZED) goto L5;
                this._prize_type_value = r2.getValue();
            L5:
                return this;
            }

            public Builder value_type(EPrizeValueType r2) {
                this.value_type = r2;
                if (r2 == EPrizeValueType.UNRECOGNIZED) goto L5;
                this._value_type_value = r2.getValue();
            L5:
                return this;
            }
        }

        static {
            ProtoAdapter<prizeItem> r0 = ProtoAdapter.newMessageAdapter(prizeItem.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_PRIZE_TYPE = EPrizeType.EPrizeNone;
            DEFAULT_PRIZE_ID = 0L;
            DEFAULT_PRIZE_DIAMONDS = 0L;
            DEFAULT_VALUE_TYPE = EPrizeValueType.EPrizeValueNone;
        }

        public prizeItem(EPrizeType r14, int r15, Long r16, String r17, String r18, String r19, String r20, Long r21, Map<String, String> r22, EPrizeValueType r23, int r24) {
            this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
        }

        public prizeItem(EPrizeType r2, int r3, Long r4, String r5, String r6, String r7, String r8, Long r9, Map<String, String> r10, EPrizeValueType r11, int r12, ByteString r13) {
            super(ADAPTER, r13);
            this._prize_type_value = DEFAULT_PRIZE_TYPE.getValue();
            this._value_type_value = DEFAULT_VALUE_TYPE.getValue();
            this.prize_type = r2;
            this._prize_type_value = r3;
            this.prize_id = r4;
            this.prize_name = r5;
            this.icon_url = r6;
            this.h5_icon_url = r7;
            this.prize_icon_url = r8;
            this.prize_diamonds = r9;
            this.map_extend = Internal.immutableCopyOf("map_extend", r10);
            this.value_type = r11;
            this._value_type_value = r12;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof prizeItem) == true) goto L8;
            return false;
        L8:
            prizeItem r6 = (prizeItem) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L33:
            return false;
        L11:
            if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L33;
            if (Internal.equals(Integer.valueOf(this._prize_type_value), Integer.valueOf(r6._prize_type_value)) == false) goto L33;
            if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L33;
            if (Internal.equals(this.prize_name, r6.prize_name) == false) goto L33;
            if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L33;
            if (Internal.equals(this.h5_icon_url, r6.h5_icon_url) == false) goto L33;
            if (Internal.equals(this.prize_icon_url, r6.prize_icon_url) == false) goto L33;
            if (Internal.equals(this.prize_diamonds, r6.prize_diamonds) == false) goto L33;
            if (this.map_extend.equals(r6.map_extend) == false) goto L33;
            if (Internal.equals(this.value_type, r6.value_type) == false) goto L33;
            if (Internal.equals(Integer.valueOf(this._value_type_value), Integer.valueOf(r6._value_type_value)) == false) goto L33;
            return true;
        }

        public final int getPrize_typeValue() {
            return this._prize_type_value;
        }

        public final int getValue_typeValue() {
            return this._value_type_value;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L37;
            int r1 = unknownFields().hashCode() * 37;
            EPrizeType r2 = this.prize_type;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (((r1 + r4) * 37) + this._prize_type_value) * 37;
            Long r6 = this.prize_id;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.prize_name;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            String r12 = this.icon_url;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            String r15 = this.h5_icon_url;
            if (r15 == null) goto L23;
            int r16 = r15.hashCode();
        L24:
            int r17 = (r14 + r16) * 37;
            String r18 = this.prize_icon_url;
            if (r18 == null) goto L27;
            int r19 = r18.hashCode();
        L28:
            int r20 = (r17 + r19) * 37;
            Long r21 = this.prize_diamonds;
            if (r21 == null) goto L31;
            int r22 = r21.hashCode();
        L32:
            int r23 = (((r20 + r22) * 37) + this.map_extend.hashCode()) * 37;
            EPrizeValueType r24 = this.value_type;
            if (r24 == null) goto L35;
            r3 = r24.hashCode();
        L35:
            int r25 = ((r23 + r3) * 37) + this._value_type_value;
            this.hashCode = r25;
            return r25;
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
        L37:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.prize_type = this.prize_type;
            Builder.access$002(r0, this._prize_type_value);
            r0.prize_id = this.prize_id.longValue();
            r0.prize_name = this.prize_name;
            r0.icon_url = this.icon_url;
            r0.h5_icon_url = this.h5_icon_url;
            r0.prize_icon_url = this.prize_icon_url;
            r0.prize_diamonds = this.prize_diamonds.longValue();
            r0.map_extend = Internal.copyOf(this.map_extend);
            r0.value_type = this.value_type;
            Builder.access$102(r0, this._value_type_value);
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<ListBasePrizeRes> r0 = ProtoAdapter.newMessageAdapter(ListBasePrizeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public ListBasePrizeRes(Result r2, Long r3, List<prizeItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListBasePrizeRes(Result r2, Long r3, List<prizeItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.sequence = r3;
        this.list = Internal.immutableCopyOf("list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListBasePrizeRes) == true) goto L8;
        return false;
    L8:
        ListBasePrizeRes r6 = (ListBasePrizeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (this.list.equals(r6.list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.list.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
