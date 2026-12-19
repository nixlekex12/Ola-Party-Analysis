package net.ihago.money.api.activitycenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import moneycom.yy.hiyo.proto.EPrizeType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListBasePrizeReq extends AndroidMessage<ListBasePrizeReq, Builder> {
    public static final ProtoAdapter<ListBasePrizeReq> ADAPTER = null;
    public static final Parcelable.Creator<ListBasePrizeReq> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.activitycenter.ListBasePrizeReq$filterField#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<filterField> filter_fields;

    @WireField(adapter = "net.ihago.money.api.activitycenter.ListBasePrizeReq$prizeField#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<prizeField> prize_fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<ListBasePrizeReq, Builder> {
        public List<filterField> filter_fields;
        public List<prizeField> prize_fields;
        public long sequence;

        public Builder() {
            this.prize_fields = Internal.newMutableList();
            this.filter_fields = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListBasePrizeReq build() {
            return new ListBasePrizeReq(Long.valueOf(this.sequence), this.prize_fields, this.filter_fields, super.buildUnknownFields());
        }

        public Builder filter_fields(List<filterField> r1) {
            Internal.checkElementsNotNull(r1);
            this.filter_fields = r1;
            return this;
        }

        public Builder prize_fields(List<prizeField> r1) {
            Internal.checkElementsNotNull(r1);
            this.prize_fields = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    public static final class filterField extends AndroidMessage<filterField, Builder> {
        public static final ProtoAdapter<filterField> ADAPTER = null;
        public static final Parcelable.Creator<filterField> CREATOR = null;
        public static final String DEFAULT_KEY = "";
        public static final String DEFAULT_VAL = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String key;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String val;

        public static final class Builder extends Message.Builder<filterField, Builder> {
            public String key;
            public String val;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public filterField build() {
                return new filterField(this.key, this.val, super.buildUnknownFields());
            }

            public Builder key(String r1) {
                this.key = r1;
                return this;
            }

            public Builder val(String r1) {
                this.val = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<filterField> r0 = ProtoAdapter.newMessageAdapter(filterField.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public filterField(String r2, String r3) {
            this(r2, r3, ByteString.EMPTY);
        }

        public filterField(String r2, String r3, ByteString r4) {
            super(ADAPTER, r4);
            this.key = r2;
            this.val = r3;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof filterField) == true) goto L8;
            return false;
        L8:
            filterField r6 = (filterField) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L15:
            return false;
        L11:
            if (Internal.equals(this.key, r6.key) == false) goto L15;
            if (Internal.equals(this.val, r6.val) == false) goto L15;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.key;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            String r6 = this.val;
            if (r6 == null) goto L11;
            r3 = r6.hashCode();
        L11:
            int r7 = r5 + r3;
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
            r0.key = this.key;
            r0.val = this.val;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class prizeField extends AndroidMessage<prizeField, Builder> {
        public static final ProtoAdapter<prizeField> ADAPTER = null;
        public static final Parcelable.Creator<prizeField> CREATOR = null;
        public static final Long DEFAULT_PRIZE_ID = null;
        public static final EPrizeType DEFAULT_PRIZE_TYPE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;
        private int _prize_type_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long prize_id;

        @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeType#ADAPTER", tag = 1)
        public final EPrizeType prize_type;

        public static final class Builder extends Message.Builder<prizeField, Builder> {
            private int _prize_type_value;
            public long prize_id;
            public EPrizeType prize_type;

            public Builder() {
            }

            static /* synthetic */ int access$002(Builder r0, int r1) {
                r0._prize_type_value = r1;
                return r1;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public prizeField build() {
                return new prizeField(this.prize_type, this._prize_type_value, Long.valueOf(this.prize_id), super.buildUnknownFields());
            }

            public Builder prize_id(Long r3) {
                this.prize_id = r3.longValue();
                return this;
            }

            public Builder prize_type(EPrizeType r2) {
                this.prize_type = r2;
                if (r2 == EPrizeType.UNRECOGNIZED) goto L5;
                this._prize_type_value = r2.getValue();
            L5:
                return this;
            }
        }

        static {
            ProtoAdapter<prizeField> r0 = ProtoAdapter.newMessageAdapter(prizeField.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_PRIZE_TYPE = EPrizeType.EPrizeNone;
            DEFAULT_PRIZE_ID = 0L;
        }

        public prizeField(EPrizeType r2, int r3, Long r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public prizeField(EPrizeType r2, int r3, Long r4, ByteString r5) {
            super(ADAPTER, r5);
            DEFAULT_PRIZE_TYPE.getValue();
            this.prize_type = r2;
            this._prize_type_value = r3;
            this.prize_id = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof prizeField) == true) goto L8;
            return false;
        L8:
            prizeField r6 = (prizeField) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L17;
            if (Internal.equals(Integer.valueOf(this._prize_type_value), Integer.valueOf(r6._prize_type_value)) == false) goto L17;
            if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L17;
            return true;
        }

        public final int getPrize_typeValue() {
            return this._prize_type_value;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = unknownFields().hashCode() * 37;
            EPrizeType r2 = this.prize_type;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (((r1 + r4) * 37) + this._prize_type_value) * 37;
            Long r6 = this.prize_id;
            if (r6 == null) goto L11;
            r3 = r6.hashCode();
        L11:
            int r7 = r5 + r3;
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
            r0.prize_type = this.prize_type;
            Builder.access$002(r0, this._prize_type_value);
            r0.prize_id = this.prize_id.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<ListBasePrizeReq> r0 = ProtoAdapter.newMessageAdapter(ListBasePrizeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public ListBasePrizeReq(Long r2, List<prizeField> r3, List<filterField> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListBasePrizeReq(Long r2, List<prizeField> r3, List<filterField> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sequence = r2;
        this.prize_fields = Internal.immutableCopyOf("prize_fields", r3);
        this.filter_fields = Internal.immutableCopyOf("filter_fields", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListBasePrizeReq) == true) goto L8;
        return false;
    L8:
        ListBasePrizeReq r6 = (ListBasePrizeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (this.prize_fields.equals(r6.prize_fields) == false) goto L17;
        if (this.filter_fields.equals(r6.filter_fields) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.prize_fields.hashCode()) * 37) + this.filter_fields.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.prize_fields = Internal.copyOf(this.prize_fields);
        r0.filter_fields = Internal.copyOf(this.filter_fields);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
