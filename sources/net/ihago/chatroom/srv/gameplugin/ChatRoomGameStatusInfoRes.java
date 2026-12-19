package net.ihago.chatroom.srv.gameplugin;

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
public final class ChatRoomGameStatusInfoRes extends AndroidMessage<ChatRoomGameStatusInfoRes, Builder> {
    public static final ProtoAdapter<ChatRoomGameStatusInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<ChatRoomGameStatusInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.GameContext#ADAPTER", tag = 11)
    public final GameContext game_ctx;

    @WireField(adapter = "net.ihago.chatroom.srv.gameplugin.GameContext#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<GameContext> game_ctxs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ChatRoomGameStatusInfoRes, Builder> {
        public GameContext game_ctx;
        public List<GameContext> game_ctxs;
        public Result result;

        public Builder() {
            this.game_ctxs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatRoomGameStatusInfoRes build() {
            return new ChatRoomGameStatusInfoRes(this.result, this.game_ctx, this.game_ctxs, super.buildUnknownFields());
        }

        public Builder game_ctx(GameContext r1) {
            this.game_ctx = r1;
            return this;
        }

        public Builder game_ctxs(List<GameContext> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ctxs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChatRoomGameStatusInfoRes> r0 = ProtoAdapter.newMessageAdapter(ChatRoomGameStatusInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ChatRoomGameStatusInfoRes(Result r2, GameContext r3, List<GameContext> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChatRoomGameStatusInfoRes(Result r2, GameContext r3, List<GameContext> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.game_ctx = r3;
        this.game_ctxs = Internal.immutableCopyOf("game_ctxs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatRoomGameStatusInfoRes) == true) goto L8;
        return false;
    L8:
        ChatRoomGameStatusInfoRes r6 = (ChatRoomGameStatusInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.game_ctx, r6.game_ctx) == false) goto L17;
        if (this.game_ctxs.equals(r6.game_ctxs) == false) goto L17;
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
        GameContext r6 = this.game_ctx;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.game_ctxs.hashCode();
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
        r0.game_ctx = this.game_ctx;
        r0.game_ctxs = Internal.copyOf(this.game_ctxs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
