package net.ihago.ymicro.api.hmmatch;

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
public final class GetMatchInfoResponse extends AndroidMessage<GetMatchInfoResponse, Builder> {
    public static final ProtoAdapter<GetMatchInfoResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetMatchInfoResponse> CREATOR = null;
    public static final Boolean DEFAULT_HAS_AUTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean has_auth;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.MatchCard#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MatchCard> match_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMatchInfoResponse, Builder> {
        public boolean has_auth;
        public List<MatchCard> match_list;
        public Result result;

        public Builder() {
            this.match_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMatchInfoResponse build() {
            return new GetMatchInfoResponse(this.result, this.match_list, Boolean.valueOf(this.has_auth), super.buildUnknownFields());
        }

        public Builder has_auth(Boolean r1) {
            this.has_auth = r1.booleanValue();
            return this;
        }

        public Builder match_list(List<MatchCard> r1) {
            Internal.checkElementsNotNull(r1);
            this.match_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMatchInfoResponse> r0 = ProtoAdapter.newMessageAdapter(GetMatchInfoResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_AUTH = Boolean.FALSE;
    }

    public GetMatchInfoResponse(Result r2, List<MatchCard> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMatchInfoResponse(Result r2, List<MatchCard> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.match_list = Internal.immutableCopyOf("match_list", r3);
        this.has_auth = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMatchInfoResponse) == true) goto L8;
        return false;
    L8:
        GetMatchInfoResponse r6 = (GetMatchInfoResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.match_list.equals(r6.match_list) == false) goto L17;
        if (Internal.equals(this.has_auth, r6.has_auth) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.match_list.hashCode()) * 37;
        Boolean r6 = this.has_auth;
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
        r0.match_list = Internal.copyOf(this.match_list);
        r0.has_auth = this.has_auth.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
