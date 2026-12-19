package net.ihago.ymicro.srv.gamemall;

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
public final class GetGameSkinConfRes extends AndroidMessage<GetGameSkinConfRes, Builder> {
    public static final ProtoAdapter<GetGameSkinConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameSkinConfRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.gamemall.GameSkin#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GameSkin> game_skins;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameSkinConfRes, Builder> {
        public List<GameSkin> game_skins;
        public Result result;

        public Builder() {
            this.game_skins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameSkinConfRes build() {
            return new GetGameSkinConfRes(this.result, this.game_skins, super.buildUnknownFields());
        }

        public Builder game_skins(List<GameSkin> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_skins = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameSkinConfRes> r0 = ProtoAdapter.newMessageAdapter(GetGameSkinConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameSkinConfRes(Result r2, List<GameSkin> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetGameSkinConfRes(Result r2, List<GameSkin> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.game_skins = Internal.immutableCopyOf("game_skins", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameSkinConfRes) == true) goto L8;
        return false;
    L8:
        GetGameSkinConfRes r6 = (GetGameSkinConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.game_skins.equals(r6.game_skins) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.game_skins.hashCode();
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
        r0.game_skins = Internal.copyOf(this.game_skins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
