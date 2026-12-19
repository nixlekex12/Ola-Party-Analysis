package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomCalculatorTypeRes extends AndroidMessage<GetRoomCalculatorTypeRes, Builder> {
    public static final ProtoAdapter<GetRoomCalculatorTypeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomCalculatorTypeRes> CREATOR = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 11)
    public final List<Integer> game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer play_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRoomCalculatorTypeRes, Builder> {
        public List<Integer> game_id;
        public int play_type;
        public Result result;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomCalculatorTypeRes build() {
            return new GetRoomCalculatorTypeRes(this.result, Integer.valueOf(this.play_type), this.game_id, super.buildUnknownFields());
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

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomCalculatorTypeRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomCalculatorTypeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PLAY_TYPE = 0;
    }

    public GetRoomCalculatorTypeRes(Result r2, Integer r3, List<Integer> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRoomCalculatorTypeRes(Result r2, Integer r3, List<Integer> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.play_type = r3;
        this.game_id = Internal.immutableCopyOf("game_id", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomCalculatorTypeRes) == true) goto L8;
        return false;
    L8:
        GetRoomCalculatorTypeRes r6 = (GetRoomCalculatorTypeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L17;
        if (this.game_id.equals(r6.game_id) == false) goto L17;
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
        Integer r6 = this.play_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.game_id.hashCode();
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
        r0.play_type = this.play_type.intValue();
        r0.game_id = Internal.copyOf(this.game_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
