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
public final class RoomCatGame extends AndroidMessage<RoomCatGame, Builder> {
    public static final ProtoAdapter<RoomCatGame> ADAPTER = null;
    public static final Parcelable.Creator<RoomCatGame> CREATOR = null;
    public static final Integer DEFAULT_CAT_GAME_TYPE = null;
    public static final String DEFAULT_CAT_NAME = "";
    public static final Boolean DEFAULT_IS_OUTTER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer cat_game_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cat_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_outter;

    public static final class Builder extends Message.Builder<RoomCatGame, Builder> {
        public int cat_game_type;
        public String cat_name;
        public List<String> gids;
        public boolean is_outter;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomCatGame build() {
            return new RoomCatGame(this.cat_name, this.gids, Boolean.valueOf(this.is_outter), Integer.valueOf(this.cat_game_type), super.buildUnknownFields());
        }

        public Builder cat_game_type(Integer r1) {
            this.cat_game_type = r1.intValue();
            return this;
        }

        public Builder cat_name(String r1) {
            this.cat_name = r1;
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder is_outter(Boolean r1) {
            this.is_outter = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomCatGame> r0 = ProtoAdapter.newMessageAdapter(RoomCatGame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OUTTER = Boolean.FALSE;
        DEFAULT_CAT_GAME_TYPE = 0;
    }

    public RoomCatGame(String r7, List<String> r8, Boolean r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RoomCatGame(String r2, List<String> r3, Boolean r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cat_name = r2;
        this.gids = Internal.immutableCopyOf("gids", r3);
        this.is_outter = r4;
        this.cat_game_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomCatGame) == true) goto L8;
        return false;
    L8:
        RoomCatGame r6 = (RoomCatGame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cat_name, r6.cat_name) == false) goto L19;
        if (this.gids.equals(r6.gids) == false) goto L19;
        if (Internal.equals(this.is_outter, r6.is_outter) == false) goto L19;
        if (Internal.equals(this.cat_game_type, r6.cat_game_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cat_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gids.hashCode()) * 37;
        Boolean r6 = this.is_outter;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.cat_game_type;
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
        r0.cat_name = this.cat_name;
        r0.gids = Internal.copyOf(this.gids);
        r0.is_outter = this.is_outter.booleanValue();
        r0.cat_game_type = this.cat_game_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
