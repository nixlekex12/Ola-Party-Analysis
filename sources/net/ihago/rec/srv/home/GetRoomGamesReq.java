package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomGamesReq extends AndroidMessage<GetRoomGamesReq, Builder> {
    public static final ProtoAdapter<GetRoomGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomGamesReq> CREATOR = null;
    public static final Integer DEFAULT_ENTRY_TYPE = null;
    public static final Integer DEFAULT_FORCE_FILTER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer entry_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer force_filter;

    public static final class Builder extends Message.Builder<GetRoomGamesReq, Builder> {
        public int entry_type;
        public int force_filter;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomGamesReq build() {
            return new GetRoomGamesReq(Integer.valueOf(this.entry_type), Integer.valueOf(this.force_filter), super.buildUnknownFields());
        }

        public Builder entry_type(Integer r1) {
            this.entry_type = r1.intValue();
            return this;
        }

        public Builder force_filter(Integer r1) {
            this.force_filter = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomGamesReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTRY_TYPE = 0;
        DEFAULT_FORCE_FILTER = 0;
    }

    public GetRoomGamesReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRoomGamesReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.entry_type = r2;
        this.force_filter = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomGamesReq) == true) goto L8;
        return false;
    L8:
        GetRoomGamesReq r6 = (GetRoomGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.entry_type, r6.entry_type) == false) goto L15;
        if (Internal.equals(this.force_filter, r6.force_filter) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.entry_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.force_filter;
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
        r0.entry_type = this.entry_type.intValue();
        r0.force_filter = this.force_filter.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
