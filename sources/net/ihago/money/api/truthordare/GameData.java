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
public final class GameData extends AndroidMessage<GameData, Builder> {
    public static final ProtoAdapter<GameData> ADAPTER = null;
    public static final Parcelable.Creator<GameData> CREATOR = null;
    public static final Integer DEFAULT_GAME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer game_type;

    @WireField(adapter = "net.ihago.money.api.truthordare.PunishmentResult#ADAPTER", tag = 2)
    public final PunishmentResult last_punish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> selected_seats;

    public static final class Builder extends Message.Builder<GameData, Builder> {
        public int game_type;
        public PunishmentResult last_punish;
        public List<Long> selected_seats;

        public Builder() {
            this.selected_seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameData build() {
            return new GameData(this.selected_seats, this.last_punish, Integer.valueOf(this.game_type), super.buildUnknownFields());
        }

        public Builder game_type(Integer r1) {
            this.game_type = r1.intValue();
            return this;
        }

        public Builder last_punish(PunishmentResult r1) {
            this.last_punish = r1;
            return this;
        }

        public Builder selected_seats(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.selected_seats = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameData> r0 = ProtoAdapter.newMessageAdapter(GameData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_TYPE = 0;
    }

    public GameData(List<Long> r2, PunishmentResult r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameData(List<Long> r2, PunishmentResult r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.selected_seats = Internal.immutableCopyOf("selected_seats", r2);
        this.last_punish = r3;
        this.game_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameData) == true) goto L8;
        return false;
    L8:
        GameData r6 = (GameData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.selected_seats.equals(r6.selected_seats) == false) goto L17;
        if (Internal.equals(this.last_punish, r6.last_punish) == false) goto L17;
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.selected_seats.hashCode()) * 37;
        PunishmentResult r2 = this.last_punish;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.game_type;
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
        r0.selected_seats = Internal.copyOf(this.selected_seats);
        r0.last_punish = this.last_punish;
        r0.game_type = this.game_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
