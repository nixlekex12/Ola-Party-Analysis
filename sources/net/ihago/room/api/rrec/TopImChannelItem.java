package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TopImChannelItem extends AndroidMessage<TopImChannelItem, Builder> {
    public static final ProtoAdapter<TopImChannelItem> ADAPTER = null;
    public static final Parcelable.Creator<TopImChannelItem> CREATOR = null;
    public static final TopImRoomType DEFAULT_ROOM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _room_type_value;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 3)
    public final RoomTabItem ch;

    @WireField(adapter = "net.ihago.room.api.rrec.TopImChannnel4Follow#ADAPTER", tag = 2)
    public final TopImChannnel4Follow follow;

    @WireField(adapter = "net.ihago.room.api.rrec.TopImChannelItem$TopImRoomType#ADAPTER", tag = 1)
    public final TopImRoomType room_type;

    public static final class Builder extends Message.Builder<TopImChannelItem, Builder> {
        private int _room_type_value;
        public RoomTabItem ch;
        public TopImChannnel4Follow follow;
        public TopImRoomType room_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._room_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TopImChannelItem build() {
            return new TopImChannelItem(this.room_type, this._room_type_value, this.follow, this.ch, super.buildUnknownFields());
        }

        public Builder ch(RoomTabItem r1) {
            this.ch = r1;
            return this;
        }

        public Builder follow(TopImChannnel4Follow r1) {
            this.follow = r1;
            return this;
        }

        public Builder room_type(TopImRoomType r2) {
            this.room_type = r2;
            if (r2 == TopImRoomType.UNRECOGNIZED) goto L5;
            this._room_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    public static final enum TopImRoomType extends Enum<TopImRoomType> implements WireEnum {
        private static final /* synthetic */ TopImRoomType[] $VALUES = null;
        public static final ProtoAdapter<TopImRoomType> ADAPTER = null;
        public static final TopImRoomType TOPIMROOMTYPE_CHAT = null;
        public static final TopImRoomType TOPIMROOMTYPE_FOLLOW = null;
        public static final TopImRoomType TOPIMROOMTYPE_UNSPECIFIED = null;
        public static final TopImRoomType UNRECOGNIZED = null;
        private final int value;

        static {
            TopImRoomType r0 = new TopImRoomType("TOPIMROOMTYPE_UNSPECIFIED", 0, 0);
            TOPIMROOMTYPE_UNSPECIFIED = r0;
            TopImRoomType r1 = new TopImRoomType("TOPIMROOMTYPE_FOLLOW", 1, 1);
            TOPIMROOMTYPE_FOLLOW = r1;
            TopImRoomType r3 = new TopImRoomType("TOPIMROOMTYPE_CHAT", 2, 2);
            TOPIMROOMTYPE_CHAT = r3;
            TopImRoomType r5 = new TopImRoomType("UNRECOGNIZED", 3, -1);
            UNRECOGNIZED = r5;
            $VALUES = new TopImRoomType[]{r0, r1, r3, r5};
            ADAPTER = ProtoAdapter.newEnumAdapter(TopImRoomType.class);
        }

        private TopImRoomType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static TopImRoomType fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return UNRECOGNIZED;
        L10:
            return TOPIMROOMTYPE_CHAT;
        L12:
            return TOPIMROOMTYPE_FOLLOW;
        L14:
            return TOPIMROOMTYPE_UNSPECIFIED;
        }

        public static TopImRoomType valueOf(String r1) {
            return (TopImRoomType) Enum.valueOf(TopImRoomType.class, r1);
        }

        public static TopImRoomType[] values() {
            return (TopImRoomType[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<TopImChannelItem> r0 = ProtoAdapter.newMessageAdapter(TopImChannelItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_TYPE = TopImRoomType.TOPIMROOMTYPE_UNSPECIFIED;
    }

    public TopImChannelItem(TopImRoomType r7, int r8, TopImChannnel4Follow r9, RoomTabItem r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TopImChannelItem(TopImRoomType r2, int r3, TopImChannnel4Follow r4, RoomTabItem r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_ROOM_TYPE.getValue();
        this.room_type = r2;
        this._room_type_value = r3;
        this.follow = r4;
        this.ch = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TopImChannelItem) == true) goto L8;
        return false;
    L8:
        TopImChannelItem r6 = (TopImChannelItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._room_type_value), Integer.valueOf(r6._room_type_value)) == false) goto L19;
        if (Internal.equals(this.follow, r6.follow) == false) goto L19;
        if (Internal.equals(this.ch, r6.ch) == false) goto L19;
        return true;
    }

    public final int getRoom_typeValue() {
        return this._room_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        TopImRoomType r2 = this.room_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._room_type_value) * 37;
        TopImChannnel4Follow r6 = this.follow;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomTabItem r9 = this.ch;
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
        r0.room_type = this.room_type;
        Builder.access$002(r0, this._room_type_value);
        r0.follow = this.follow;
        r0.ch = this.ch;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
