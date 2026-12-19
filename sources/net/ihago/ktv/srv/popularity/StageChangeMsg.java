package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StageChangeMsg extends AndroidMessage<StageChangeMsg, Builder> {
    public static final ProtoAdapter<StageChangeMsg> ADAPTER = null;
    public static final Parcelable.Creator<StageChangeMsg> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.RoomPopStageInfo#ADAPTER", tag = 1)
    public final RoomPopStageInfo cur_pop_stage;

    public static final class Builder extends Message.Builder<StageChangeMsg, Builder> {
        public RoomPopStageInfo cur_pop_stage;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StageChangeMsg build() {
            return new StageChangeMsg(this.cur_pop_stage, super.buildUnknownFields());
        }

        public Builder cur_pop_stage(RoomPopStageInfo r1) {
            this.cur_pop_stage = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StageChangeMsg> r0 = ProtoAdapter.newMessageAdapter(StageChangeMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public StageChangeMsg(RoomPopStageInfo r2) {
        this(r2, ByteString.EMPTY);
    }

    public StageChangeMsg(RoomPopStageInfo r2, ByteString r3) {
        super(ADAPTER, r3);
        this.cur_pop_stage = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StageChangeMsg) == true) goto L8;
        return false;
    L8:
        StageChangeMsg r6 = (StageChangeMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.cur_pop_stage, r6.cur_pop_stage) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        RoomPopStageInfo r2 = this.cur_pop_stage;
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
        r0.cur_pop_stage = this.cur_pop_stage;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
