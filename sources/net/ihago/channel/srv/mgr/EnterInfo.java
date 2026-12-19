package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EnterInfo extends AndroidMessage<EnterInfo, Builder> {
    public static final ProtoAdapter<EnterInfo> ADAPTER = null;
    public static final Parcelable.Creator<EnterInfo> CREATOR = null;
    public static final String DEFAULT_OPEN_GAME_ID = "";
    public static final Integer DEFAULT_OPEN_GAME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String open_game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer open_game_type;

    public static final class Builder extends Message.Builder<EnterInfo, Builder> {
        public String open_game_id;
        public int open_game_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EnterInfo build() {
            return new EnterInfo(Integer.valueOf(this.open_game_type), this.open_game_id, super.buildUnknownFields());
        }

        public Builder open_game_id(String r1) {
            this.open_game_id = r1;
            return this;
        }

        public Builder open_game_type(Integer r1) {
            this.open_game_type = r1.intValue();
            return this;
        }
    }

    public static final enum OpenGameType extends Enum<OpenGameType> implements WireEnum {
        private static final /* synthetic */ OpenGameType[] $VALUES = null;
        public static final ProtoAdapter<OpenGameType> ADAPTER = null;
        public static final OpenGameType DO_NOT_USE = null;
        public static final OpenGameType ROOM_ACT = null;
        public static final OpenGameType ROOM_GAME = null;
        public static final OpenGameType UNRECOGNIZED = null;
        private final int value;

        static {
            OpenGameType r0 = new OpenGameType("DO_NOT_USE", 0, 0);
            DO_NOT_USE = r0;
            OpenGameType r1 = new OpenGameType("ROOM_GAME", 1, 1);
            ROOM_GAME = r1;
            OpenGameType r3 = new OpenGameType("ROOM_ACT", 2, 2);
            ROOM_ACT = r3;
            OpenGameType r5 = new OpenGameType("UNRECOGNIZED", 3, -1);
            UNRECOGNIZED = r5;
            $VALUES = new OpenGameType[]{r0, r1, r3, r5};
            ADAPTER = ProtoAdapter.newEnumAdapter(OpenGameType.class);
        }

        private OpenGameType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static OpenGameType fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return UNRECOGNIZED;
        L10:
            return ROOM_ACT;
        L12:
            return ROOM_GAME;
        L14:
            return DO_NOT_USE;
        }

        public static OpenGameType valueOf(String r1) {
            return (OpenGameType) Enum.valueOf(OpenGameType.class, r1);
        }

        public static OpenGameType[] values() {
            return (OpenGameType[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<EnterInfo> r0 = ProtoAdapter.newMessageAdapter(EnterInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_GAME_TYPE = 0;
    }

    public EnterInfo(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public EnterInfo(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.open_game_type = r2;
        this.open_game_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EnterInfo) == true) goto L8;
        return false;
    L8:
        EnterInfo r6 = (EnterInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.open_game_type, r6.open_game_type) == false) goto L15;
        if (Internal.equals(this.open_game_id, r6.open_game_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.open_game_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.open_game_id;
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
        r0.open_game_type = this.open_game_type.intValue();
        r0.open_game_id = this.open_game_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
