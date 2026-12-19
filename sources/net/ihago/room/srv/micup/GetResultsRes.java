package net.ihago.room.srv.micup;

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
public final class GetResultsRes extends AndroidMessage<GetResultsRes, Builder> {
    public static final ProtoAdapter<GetResultsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetResultsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.micup.PlayerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PlayerInfo> players;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    public static final class Builder extends Message.Builder<GetResultsRes, Builder> {
        public List<PlayerInfo> players;
        public Result res;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetResultsRes build() {
            return new GetResultsRes(this.res, this.players, super.buildUnknownFields());
        }

        public Builder players(List<PlayerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetResultsRes> r0 = ProtoAdapter.newMessageAdapter(GetResultsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetResultsRes(Result r2, List<PlayerInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetResultsRes(Result r2, List<PlayerInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.res = r2;
        this.players = Internal.immutableCopyOf("players", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetResultsRes) == true) goto L8;
        return false;
    L8:
        GetResultsRes r6 = (GetResultsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L15;
        if (this.players.equals(r6.players) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.players.hashCode();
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
        r0.res = this.res;
        r0.players = Internal.copyOf(this.players);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
