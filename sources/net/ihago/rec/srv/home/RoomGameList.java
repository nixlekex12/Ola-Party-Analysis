package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomGameList extends AndroidMessage<RoomGameList, Builder> {
    public static final ProtoAdapter<RoomGameList> ADAPTER = null;
    public static final Parcelable.Creator<RoomGameList> CREATOR = null;
    public static final Integer DEFAULT_GAME_ROOM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameSceneInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameSceneInfo> game_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer game_room_type;

    public static final class Builder extends Message.Builder<RoomGameList, Builder> {
        public List<GameSceneInfo> game_list;
        public int game_room_type;

        public Builder() {
            this.game_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomGameList build() {
            return new RoomGameList(Integer.valueOf(this.game_room_type), this.game_list, super.buildUnknownFields());
        }

        public Builder game_list(List<GameSceneInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_list = r1;
            return this;
        }

        public Builder game_room_type(Integer r1) {
            this.game_room_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomGameList> r0 = ProtoAdapter.newMessageAdapter(RoomGameList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_ROOM_TYPE = 0;
    }

    public RoomGameList(Integer r2, List<GameSceneInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomGameList(Integer r2, List<GameSceneInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.game_room_type = r2;
        this.game_list = Internal.immutableCopyOf("game_list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomGameList) == true) goto L8;
        return false;
    L8:
        RoomGameList r6 = (RoomGameList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.game_room_type, r6.game_room_type) == false) goto L15;
        if (this.game_list.equals(r6.game_list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.game_room_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.game_list.hashCode();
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
        r0.game_room_type = this.game_room_type.intValue();
        r0.game_list = Internal.copyOf(this.game_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
