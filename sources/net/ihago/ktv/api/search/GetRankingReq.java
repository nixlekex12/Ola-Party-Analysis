package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRankingReq extends AndroidMessage<GetRankingReq, Builder> {
    public static final ProtoAdapter<GetRankingReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRankingReq> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final RankingType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cursor;

    @WireField(adapter = "net.ihago.ktv.api.search.RankingType#ADAPTER", tag = 1)
    public final RankingType type;

    public static final class Builder extends Message.Builder<GetRankingReq, Builder> {
        private int _type_value;
        public String cursor;
        public RankingType type;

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
        public GetRankingReq build() {
            return new GetRankingReq(this.type, this._type_value, this.cursor, super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder type(RankingType r2) {
            this.type = r2;
            if (r2 == RankingType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetRankingReq> r0 = ProtoAdapter.newMessageAdapter(GetRankingReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = RankingType.kRankingAll;
    }

    public GetRankingReq(RankingType r2, int r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRankingReq(RankingType r2, int r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.cursor = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRankingReq) == true) goto L8;
        return false;
    L8:
        GetRankingReq r6 = (GetRankingReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L17;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L17;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        RankingType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        String r6 = this.cursor;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.cursor = this.cursor;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
