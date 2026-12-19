package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameMetaRes extends AndroidMessage<GetGameMetaRes, Builder> {
    public static final ProtoAdapter<GetGameMetaRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameMetaRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameMeta#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, GameMeta> game_meta_map;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameMetaRes, Builder> {
        public Map<String, GameMeta> game_meta_map;
        public Result result;

        public Builder() {
            this.game_meta_map = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameMetaRes build() {
            return new GetGameMetaRes(this.result, this.game_meta_map, super.buildUnknownFields());
        }

        public Builder game_meta_map(Map<String, GameMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_meta_map = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameMetaRes> r0 = ProtoAdapter.newMessageAdapter(GetGameMetaRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameMetaRes(Result r2, Map<String, GameMeta> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetGameMetaRes(Result r2, Map<String, GameMeta> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.game_meta_map = Internal.immutableCopyOf("game_meta_map", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameMetaRes) == true) goto L8;
        return false;
    L8:
        GetGameMetaRes r6 = (GetGameMetaRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.game_meta_map.equals(r6.game_meta_map) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.game_meta_map.hashCode();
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
        r0.game_meta_map = Internal.copyOf(this.game_meta_map);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
