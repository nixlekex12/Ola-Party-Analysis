package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OpenRoomCalculatorReq extends AndroidMessage<OpenRoomCalculatorReq, Builder> {
    public static final ProtoAdapter<OpenRoomCalculatorReq> ADAPTER = null;
    public static final Parcelable.Creator<OpenRoomCalculatorReq> CREATOR = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer play_type;

    public static final class Builder extends Message.Builder<OpenRoomCalculatorReq, Builder> {
        public List<Integer> game_id;
        public int play_type;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OpenRoomCalculatorReq build() {
            return new OpenRoomCalculatorReq(Integer.valueOf(this.play_type), this.game_id, super.buildUnknownFields());
        }

        public Builder game_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OpenRoomCalculatorReq> r0 = ProtoAdapter.newMessageAdapter(OpenRoomCalculatorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PLAY_TYPE = 0;
    }

    public OpenRoomCalculatorReq(Integer r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public OpenRoomCalculatorReq(Integer r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.play_type = r2;
        this.game_id = Internal.immutableCopyOf("game_id", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenRoomCalculatorReq) == true) goto L8;
        return false;
    L8:
        OpenRoomCalculatorReq r6 = (OpenRoomCalculatorReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L15;
        if (this.game_id.equals(r6.game_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.play_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.game_id.hashCode();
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
        r0.play_type = this.play_type.intValue();
        r0.game_id = Internal.copyOf(this.game_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
