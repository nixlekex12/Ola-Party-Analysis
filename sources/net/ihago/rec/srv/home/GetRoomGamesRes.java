package net.ihago.rec.srv.home;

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
public final class GetRoomGamesRes extends AndroidMessage<GetRoomGamesRes, Builder> {
    public static final ProtoAdapter<GetRoomGamesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomGamesRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_RADIO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_radio;

    @WireField(adapter = "net.ihago.rec.srv.home.GameVo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<GameVo> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> popuplist;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.rec.srv.home.RoomCatGame#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<RoomCatGame> room_cat_games;

    @WireField(adapter = "net.ihago.rec.srv.home.RoomGameList#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomGameList> room_game_list;

    public static final class Builder extends Message.Builder<GetRoomGamesRes, Builder> {
        public boolean is_radio;
        public List<GameVo> list;
        public List<String> popuplist;
        public Result result;
        public List<RoomCatGame> room_cat_games;
        public List<RoomGameList> room_game_list;

        public Builder() {
            this.room_game_list = Internal.newMutableList();
            this.popuplist = Internal.newMutableList();
            this.list = Internal.newMutableList();
            this.room_cat_games = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomGamesRes build() {
            return new GetRoomGamesRes(this.result, this.room_game_list, this.popuplist, Boolean.valueOf(this.is_radio), this.list, this.room_cat_games, super.buildUnknownFields());
        }

        public Builder is_radio(Boolean r1) {
            this.is_radio = r1.booleanValue();
            return this;
        }

        public Builder list(List<GameVo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder popuplist(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.popuplist = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_cat_games(List<RoomCatGame> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_cat_games = r1;
            return this;
        }

        public Builder room_game_list(List<RoomGameList> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_game_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomGamesRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomGamesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_RADIO = Boolean.FALSE;
    }

    public GetRoomGamesRes(Result r9, List<RoomGameList> r10, List<String> r11, Boolean r12, List<GameVo> r13, List<RoomCatGame> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomGamesRes(Result r2, List<RoomGameList> r3, List<String> r4, Boolean r5, List<GameVo> r6, List<RoomCatGame> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.room_game_list = Internal.immutableCopyOf("room_game_list", r3);
        this.popuplist = Internal.immutableCopyOf("popuplist", r4);
        this.is_radio = r5;
        this.list = Internal.immutableCopyOf("list", r6);
        this.room_cat_games = Internal.immutableCopyOf("room_cat_games", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomGamesRes) == true) goto L8;
        return false;
    L8:
        GetRoomGamesRes r6 = (GetRoomGamesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.room_game_list.equals(r6.room_game_list) == false) goto L23;
        if (this.popuplist.equals(r6.popuplist) == false) goto L23;
        if (Internal.equals(this.is_radio, r6.is_radio) == false) goto L23;
        if (this.list.equals(r6.list) == false) goto L23;
        if (this.room_cat_games.equals(r6.room_cat_games) == false) goto L23;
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
        int r5 = (((((r1 + r4) * 37) + this.room_game_list.hashCode()) * 37) + this.popuplist.hashCode()) * 37;
        Boolean r6 = this.is_radio;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.list.hashCode()) * 37) + this.room_cat_games.hashCode();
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
        r0.room_game_list = Internal.copyOf(this.room_game_list);
        r0.popuplist = Internal.copyOf(this.popuplist);
        r0.is_radio = this.is_radio.booleanValue();
        r0.list = Internal.copyOf(this.list);
        r0.room_cat_games = Internal.copyOf(this.room_cat_games);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
