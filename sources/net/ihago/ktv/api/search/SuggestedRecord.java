package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SuggestedRecord extends AndroidMessage<SuggestedRecord, Builder> {
    public static final ProtoAdapter<SuggestedRecord> ADAPTER = null;
    public static final Parcelable.Creator<SuggestedRecord> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final SuggestedRecordType DEFAULT_TYPE = null;
    public static final String DEFAULT_VALUE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String id;

    @WireField(adapter = "net.ihago.ktv.api.search.SuggestedRecordType#ADAPTER", tag = 1)
    public final SuggestedRecordType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String value;

    public static final class Builder extends Message.Builder<SuggestedRecord, Builder> {
        private int _type_value;
        public String id;
        public SuggestedRecordType type;
        public String value;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SuggestedRecord build() {
            return new SuggestedRecord(this.type, this._type_value, this.value, this.id, super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder type(SuggestedRecordType r2) {
            this.type = r2;
            if (r2 == SuggestedRecordType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder value(String r1) {
            this.value = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SuggestedRecord> r0 = ProtoAdapter.newMessageAdapter(SuggestedRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = SuggestedRecordType.kSuggestedIsSong;
    }

    public SuggestedRecord(SuggestedRecordType r7, int r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SuggestedRecord(SuggestedRecordType r2, int r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.value = r4;
        this.id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SuggestedRecord) == true) goto L8;
        return false;
    L8:
        SuggestedRecord r6 = (SuggestedRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L19;
        if (Internal.equals(this.value, r6.value) == false) goto L19;
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        SuggestedRecordType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        String r6 = this.value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.value = this.value;
        r0.id = this.id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
