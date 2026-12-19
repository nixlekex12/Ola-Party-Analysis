package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerFindAllInnerGameRes extends AndroidMessage<ServerFindAllInnerGameRes, Builder> {
    public static final ProtoAdapter<ServerFindAllInnerGameRes> ADAPTER = null;
    public static final Parcelable.Creator<ServerFindAllInnerGameRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.AllInnerGameMeta#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<AllInnerGameMeta> all_inner_game_meta;

    @WireField(adapter = "net.ihago.rec.srv.home.GameBizInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, GameBizInfo> gameBizInfoMap;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ServerFindAllInnerGameRes, Builder> {
        public List<AllInnerGameMeta> all_inner_game_meta;
        public Map<String, GameBizInfo> gameBizInfoMap;
        public Result result;

        public Builder() {
            this.all_inner_game_meta = Internal.newMutableList();
            this.gameBizInfoMap = Internal.newMutableMap();
        }

        public Builder all_inner_game_meta(List<AllInnerGameMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.all_inner_game_meta = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerFindAllInnerGameRes build() {
            return new ServerFindAllInnerGameRes(this.result, this.all_inner_game_meta, this.gameBizInfoMap, super.buildUnknownFields());
        }

        public Builder gameBizInfoMap(Map<String, GameBizInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameBizInfoMap = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerFindAllInnerGameRes> r0 = ProtoAdapter.newMessageAdapter(ServerFindAllInnerGameRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ServerFindAllInnerGameRes(Result r2, List<AllInnerGameMeta> r3, Map<String, GameBizInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ServerFindAllInnerGameRes(Result r2, List<AllInnerGameMeta> r3, Map<String, GameBizInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.all_inner_game_meta = Internal.immutableCopyOf("all_inner_game_meta", r3);
        this.gameBizInfoMap = Internal.immutableCopyOf("gameBizInfoMap", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerFindAllInnerGameRes) == true) goto L8;
        return false;
    L8:
        ServerFindAllInnerGameRes r6 = (ServerFindAllInnerGameRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.all_inner_game_meta.equals(r6.all_inner_game_meta) == false) goto L17;
        if (this.gameBizInfoMap.equals(r6.gameBizInfoMap) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.all_inner_game_meta.hashCode()) * 37) + this.gameBizInfoMap.hashCode();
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
        r0.all_inner_game_meta = Internal.copyOf(this.all_inner_game_meta);
        r0.gameBizInfoMap = Internal.copyOf(this.gameBizInfoMap);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
