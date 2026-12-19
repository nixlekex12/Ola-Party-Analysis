package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetOperateGamesReq extends AndroidMessage<GetOperateGamesReq, Builder> {
    public static final ProtoAdapter<GetOperateGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetOperateGamesReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.game.srv.gameinfo.GameTab#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GameTab> tabs;

    public static final class Builder extends Message.Builder<GetOperateGamesReq, Builder> {
        public List<GameTab> tabs;

        public Builder() {
            this.tabs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetOperateGamesReq build() {
            return new GetOperateGamesReq(this.tabs, super.buildUnknownFields());
        }

        public Builder tabs(List<GameTab> r1) {
            Internal.checkElementsNotNull(r1);
            this.tabs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetOperateGamesReq> r0 = ProtoAdapter.newMessageAdapter(GetOperateGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetOperateGamesReq(List<GameTab> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetOperateGamesReq(List<GameTab> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tabs = Internal.immutableCopyOf("tabs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetOperateGamesReq) == true) goto L8;
        return false;
    L8:
        GetOperateGamesReq r6 = (GetOperateGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tabs.equals(r6.tabs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tabs.hashCode();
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
        r0.tabs = Internal.copyOf(this.tabs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
