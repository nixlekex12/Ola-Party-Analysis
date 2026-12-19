package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeterminationReq extends AndroidMessage<DeterminationReq, Builder> {
    public static final ProtoAdapter<DeterminationReq> ADAPTER = null;
    public static final Parcelable.Creator<DeterminationReq> CREATOR = null;
    public static final DataType DEFAULT_DATA_TYPE = null;
    public static final ByteString DEFAULT_SAMPLE = null;
    public static final String DEFAULT_SONG_ID = "";
    public static final Integer DEFAULT_TERM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _data_type_value;

    @WireField(adapter = "net.ihago.room.srv.micup.DataType#ADAPTER", tag = 2)
    public final DataType data_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 1)
    public final ByteString sample;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer term;

    public static final class Builder extends Message.Builder<DeterminationReq, Builder> {
        private int _data_type_value;
        public DataType data_type;
        public ByteString sample;
        public String song_id;
        public int term;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._data_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeterminationReq build() {
            return new DeterminationReq(this.sample, this.data_type, this._data_type_value, this.song_id, Integer.valueOf(this.term), super.buildUnknownFields());
        }

        public Builder data_type(DataType r2) {
            this.data_type = r2;
            if (r2 == DataType.UNRECOGNIZED) goto L5;
            this._data_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder sample(ByteString r1) {
            this.sample = r1;
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder term(Integer r1) {
            this.term = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DeterminationReq> r0 = ProtoAdapter.newMessageAdapter(DeterminationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SAMPLE = ByteString.EMPTY;
        DEFAULT_DATA_TYPE = DataType.UnknownData;
        DEFAULT_TERM = 0;
    }

    public DeterminationReq(ByteString r8, DataType r9, int r10, String r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public DeterminationReq(ByteString r2, DataType r3, int r4, String r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_DATA_TYPE.getValue();
        this.sample = r2;
        this.data_type = r3;
        this._data_type_value = r4;
        this.song_id = r5;
        this.term = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeterminationReq) == true) goto L8;
        return false;
    L8:
        DeterminationReq r6 = (DeterminationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.sample, r6.sample) == false) goto L21;
        if (Internal.equals(this.data_type, r6.data_type) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._data_type_value), Integer.valueOf(r6._data_type_value)) == false) goto L21;
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L21;
        if (Internal.equals(this.term, r6.term) == false) goto L21;
        return true;
    }

    public final int getData_typeValue() {
        return this._data_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        ByteString r2 = this.sample;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        DataType r6 = this.data_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._data_type_value) * 37;
        String r9 = this.song_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.term;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sample = this.sample;
        r0.data_type = this.data_type;
        Builder.access$002(r0, this._data_type_value);
        r0.song_id = this.song_id;
        r0.term = this.term.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
