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
public final class ServerGetGameInfoByGidsRes extends AndroidMessage<ServerGetGameInfoByGidsRes, Builder> {
    public static final ProtoAdapter<ServerGetGameInfoByGidsRes> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetGameInfoByGidsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.ServerInnerGinfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, ServerInnerGinfo> gameInfoMap;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ServerGetGameInfoByGidsRes, Builder> {
        public Map<String, ServerInnerGinfo> gameInfoMap;
        public Result result;

        public Builder() {
            this.gameInfoMap = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetGameInfoByGidsRes build() {
            return new ServerGetGameInfoByGidsRes(this.result, this.gameInfoMap, super.buildUnknownFields());
        }

        public Builder gameInfoMap(Map<String, ServerInnerGinfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameInfoMap = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetGameInfoByGidsRes> r0 = ProtoAdapter.newMessageAdapter(ServerGetGameInfoByGidsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ServerGetGameInfoByGidsRes(Result r2, Map<String, ServerInnerGinfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ServerGetGameInfoByGidsRes(Result r2, Map<String, ServerInnerGinfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.gameInfoMap = Internal.immutableCopyOf("gameInfoMap", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetGameInfoByGidsRes) == true) goto L8;
        return false;
    L8:
        ServerGetGameInfoByGidsRes r6 = (ServerGetGameInfoByGidsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.gameInfoMap.equals(r6.gameInfoMap) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.gameInfoMap.hashCode();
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
        r0.gameInfoMap = Internal.copyOf(this.gameInfoMap);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
