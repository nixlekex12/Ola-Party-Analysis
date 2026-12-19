package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameBizInfoMultiModInfo extends AndroidMessage<GameBizInfoMultiModInfo, Builder> {
    public static final ProtoAdapter<GameBizInfoMultiModInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameBizInfoMultiModInfo> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.MultiModeInfoObj#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Map<Integer, MultiModeInfoObj> MultiModeInfoObjMap;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GameBizInfoMultiModInfo, Builder> {
        public Map<Integer, MultiModeInfoObj> MultiModeInfoObjMap;

        public Builder() {
            this.MultiModeInfoObjMap = Internal.newMutableMap();
        }

        public Builder MultiModeInfoObjMap(Map<Integer, MultiModeInfoObj> r1) {
            Internal.checkElementsNotNull(r1);
            this.MultiModeInfoObjMap = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameBizInfoMultiModInfo build() {
            return new GameBizInfoMultiModInfo(this.MultiModeInfoObjMap, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GameBizInfoMultiModInfo> r0 = ProtoAdapter.newMessageAdapter(GameBizInfoMultiModInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameBizInfoMultiModInfo(Map<Integer, MultiModeInfoObj> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GameBizInfoMultiModInfo(Map<Integer, MultiModeInfoObj> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.MultiModeInfoObjMap = Internal.immutableCopyOf("MultiModeInfoObjMap", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameBizInfoMultiModInfo) == true) goto L8;
        return false;
    L8:
        GameBizInfoMultiModInfo r6 = (GameBizInfoMultiModInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.MultiModeInfoObjMap.equals(r6.MultiModeInfoObjMap) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.MultiModeInfoObjMap.hashCode();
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
        r0.MultiModeInfoObjMap = Internal.copyOf(this.MultiModeInfoObjMap);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
