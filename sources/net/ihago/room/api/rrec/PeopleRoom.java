package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PeopleRoom extends AndroidMessage<PeopleRoom, Builder> {
    public static final ProtoAdapter<PeopleRoom> ADAPTER = null;
    public static final Parcelable.Creator<PeopleRoom> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_PLAYER_NUM = null;
    public static final Integer DEFAULT_ROOM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer room_type;

    public static final class Builder extends Message.Builder<PeopleRoom, Builder> {
        public String cid;
        public String game_id;
        public int player_num;
        public int room_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PeopleRoom build() {
            return new PeopleRoom(this.cid, Integer.valueOf(this.room_type), Integer.valueOf(this.player_num), this.game_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder player_num(Integer r1) {
            this.player_num = r1.intValue();
            return this;
        }

        public Builder room_type(Integer r1) {
            this.room_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PeopleRoom> r0 = ProtoAdapter.newMessageAdapter(PeopleRoom.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_TYPE = 0;
        DEFAULT_PLAYER_NUM = 0;
    }

    public PeopleRoom(String r7, Integer r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PeopleRoom(String r2, Integer r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.room_type = r3;
        this.player_num = r4;
        this.game_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PeopleRoom) == true) goto L8;
        return false;
    L8:
        PeopleRoom r6 = (PeopleRoom) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L19;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.room_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.player_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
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
        r0.cid = this.cid;
        r0.room_type = this.room_type.intValue();
        r0.player_num = this.player_num.intValue();
        r0.game_id = this.game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
