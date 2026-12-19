package net.ihago.money.api.truthordare;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetSeatsReq extends AndroidMessage<SetSeatsReq, Builder> {
    public static final ProtoAdapter<SetSeatsReq> ADAPTER = null;
    public static final Parcelable.Creator<SetSeatsReq> CREATOR = null;
    public static final Integer DEFAULT_GAME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer game_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> seats;

    public static final class Builder extends Message.Builder<SetSeatsReq, Builder> {
        public int game_type;
        public List<Long> seats;

        public Builder() {
            this.seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetSeatsReq build() {
            return new SetSeatsReq(this.seats, Integer.valueOf(this.game_type), super.buildUnknownFields());
        }

        public Builder game_type(Integer r1) {
            this.game_type = r1.intValue();
            return this;
        }

        public Builder seats(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seats = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetSeatsReq> r0 = ProtoAdapter.newMessageAdapter(SetSeatsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_TYPE = 0;
    }

    public SetSeatsReq(List<Long> r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetSeatsReq(List<Long> r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seats = Internal.immutableCopyOf("seats", r2);
        this.game_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetSeatsReq) == true) goto L8;
        return false;
    L8:
        SetSeatsReq r6 = (SetSeatsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.seats.equals(r6.seats) == false) goto L15;
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.seats.hashCode()) * 37;
        Integer r2 = this.game_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.seats = Internal.copyOf(this.seats);
        r0.game_type = this.game_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
