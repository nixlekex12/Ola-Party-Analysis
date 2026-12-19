package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetRoomFrameRes extends AndroidMessage<BatchGetRoomFrameRes, Builder> {
    public static final ProtoAdapter<BatchGetRoomFrameRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetRoomFrameRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilege.BatchGetRoomFrameRes$RoomFrame#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomFrame> frame_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<BatchGetRoomFrameRes, Builder> {
        public List<RoomFrame> frame_list;
        public Result result;

        public Builder() {
            this.frame_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetRoomFrameRes build() {
            return new BatchGetRoomFrameRes(this.result, this.frame_list, super.buildUnknownFields());
        }

        public Builder frame_list(List<RoomFrame> r1) {
            Internal.checkElementsNotNull(r1);
            this.frame_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class RoomFrame extends AndroidMessage<RoomFrame, Builder> {
        public static final ProtoAdapter<RoomFrame> ADAPTER = null;
        public static final Parcelable.Creator<RoomFrame> CREATOR = null;
        public static final String DEFAULT_ROOM_ID = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
        public final Reward frame;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String room_id;

        public static final class Builder extends Message.Builder<RoomFrame, Builder> {
            public Reward frame;
            public String room_id;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public RoomFrame build() {
                return new RoomFrame(this.room_id, this.frame, super.buildUnknownFields());
            }

            public Builder frame(Reward r1) {
                this.frame = r1;
                return this;
            }

            public Builder room_id(String r1) {
                this.room_id = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<RoomFrame> r0 = ProtoAdapter.newMessageAdapter(RoomFrame.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public RoomFrame(String r2, Reward r3) {
            this(r2, r3, ByteString.EMPTY);
        }

        public RoomFrame(String r2, Reward r3, ByteString r4) {
            super(ADAPTER, r4);
            this.room_id = r2;
            this.frame = r3;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof RoomFrame) == true) goto L8;
            return false;
        L8:
            RoomFrame r6 = (RoomFrame) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L15:
            return false;
        L11:
            if (Internal.equals(this.room_id, r6.room_id) == false) goto L15;
            if (Internal.equals(this.frame, r6.frame) == false) goto L15;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.room_id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Reward r6 = this.frame;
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
            r0.room_id = this.room_id;
            r0.frame = this.frame;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<BatchGetRoomFrameRes> r0 = ProtoAdapter.newMessageAdapter(BatchGetRoomFrameRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetRoomFrameRes(Result r2, List<RoomFrame> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetRoomFrameRes(Result r2, List<RoomFrame> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.frame_list = Internal.immutableCopyOf("frame_list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetRoomFrameRes) == true) goto L8;
        return false;
    L8:
        BatchGetRoomFrameRes r6 = (BatchGetRoomFrameRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.frame_list.equals(r6.frame_list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.frame_list.hashCode();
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
        r0.result = this.result;
        r0.frame_list = Internal.copyOf(this.frame_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
