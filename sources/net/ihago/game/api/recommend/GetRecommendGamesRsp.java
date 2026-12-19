package net.ihago.game.api.recommend;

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
public final class GetRecommendGamesRsp extends AndroidMessage<GetRecommendGamesRsp, Builder> {
    public static final ProtoAdapter<GetRecommendGamesRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendGamesRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.game.api.recommend.ChannelInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<ChannelInfo> cinfos;

    @WireField(adapter = "net.ihago.game.api.recommend.GameInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<GameInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_new_user;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRecommendGamesRsp, Builder> {
        public List<ChannelInfo> cinfos;
        public List<GameInfo> infos;
        public boolean is_new_user;
        public Result result;

        public Builder() {
            this.infos = Internal.newMutableList();
            this.cinfos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendGamesRsp build() {
            return new GetRecommendGamesRsp(this.result, this.infos, this.cinfos, Boolean.valueOf(this.is_new_user), super.buildUnknownFields());
        }

        public Builder cinfos(List<ChannelInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cinfos = r1;
            return this;
        }

        public Builder infos(List<GameInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder is_new_user(Boolean r1) {
            this.is_new_user = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendGamesRsp> r0 = ProtoAdapter.newMessageAdapter(GetRecommendGamesRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_NEW_USER = Boolean.FALSE;
    }

    public GetRecommendGamesRsp(Result r7, List<GameInfo> r8, List<ChannelInfo> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRecommendGamesRsp(Result r2, List<GameInfo> r3, List<ChannelInfo> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.infos = Internal.immutableCopyOf("infos", r3);
        this.cinfos = Internal.immutableCopyOf("cinfos", r4);
        this.is_new_user = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendGamesRsp) == true) goto L8;
        return false;
    L8:
        GetRecommendGamesRsp r6 = (GetRecommendGamesRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.infos.equals(r6.infos) == false) goto L19;
        if (this.cinfos.equals(r6.cinfos) == false) goto L19;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L19;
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
        int r5 = (((((r1 + r4) * 37) + this.infos.hashCode()) * 37) + this.cinfos.hashCode()) * 37;
        Boolean r6 = this.is_new_user;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.infos = Internal.copyOf(this.infos);
        r0.cinfos = Internal.copyOf(this.cinfos);
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
