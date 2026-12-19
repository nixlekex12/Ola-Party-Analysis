package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameConf extends AndroidMessage<GameConf, Builder> {
    public static final ProtoAdapter<GameConf> ADAPTER = null;
    public static final Parcelable.Creator<GameConf> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameMeta#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, GameMeta> data;

    public static final class Builder extends Message.Builder<GameConf, Builder> {
        public Map<String, GameMeta> data;

        public Builder() {
            this.data = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameConf build() {
            return new GameConf(this.data, super.buildUnknownFields());
        }

        public Builder data(Map<String, GameMeta> r1) {
            Internal.checkElementsNotNull(r1);
            this.data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameConf> r0 = ProtoAdapter.newMessageAdapter(GameConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameConf(Map<String, GameMeta> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GameConf(Map<String, GameMeta> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.data = Internal.immutableCopyOf(RemoteMessageConst.DATA, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameConf) == true) goto L8;
        return false;
    L8:
        GameConf r6 = (GameConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.data.equals(r6.data) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.data.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.data = Internal.copyOf(this.data);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
