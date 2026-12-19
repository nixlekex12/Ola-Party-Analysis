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
public final class GetMatchHistoryResponse extends AndroidMessage<GetMatchHistoryResponse, Builder> {
    public static final ProtoAdapter<GetMatchHistoryResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetMatchHistoryResponse> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.GetMatchHistoryResponse$MatchItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MatchItem> history;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMatchHistoryResponse, Builder> {
        public List<MatchItem> history;
        public Result result;

        public Builder() {
            this.history = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMatchHistoryResponse build() {
            return new GetMatchHistoryResponse(this.result, this.history, super.buildUnknownFields());
        }

        public Builder history(List<MatchItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.history = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class MatchItem extends AndroidMessage<MatchItem, Builder> {
        public static final ProtoAdapter<MatchItem> ADAPTER = null;
        public static final Parcelable.Creator<MatchItem> CREATOR = null;
        public static final Boolean DEFAULT_USED_PACKAGE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "net.ihago.ymicro.api.hmmatch.UserInfo#ADAPTER", tag = 2)
        public final UserInfo be_matched_user;

        @WireField(adapter = "net.ihago.ymicro.api.hmmatch.UserInfo#ADAPTER", tag = 1)
        public final UserInfo match_user;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
        public final Boolean used_package;

        public static final class Builder extends Message.Builder<MatchItem, Builder> {
            public UserInfo be_matched_user;
            public UserInfo match_user;
            public boolean used_package;

            public Builder() {
            }

            public Builder be_matched_user(UserInfo r1) {
                this.be_matched_user = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public MatchItem build() {
                return new MatchItem(this.match_user, this.be_matched_user, Boolean.valueOf(this.used_package), super.buildUnknownFields());
            }

            public Builder match_user(UserInfo r1) {
                this.match_user = r1;
                return this;
            }

            public Builder used_package(Boolean r1) {
                this.used_package = r1.booleanValue();
                return this;
            }
        }

        static {
            ProtoAdapter<MatchItem> r0 = ProtoAdapter.newMessageAdapter(MatchItem.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_USED_PACKAGE = Boolean.FALSE;
        }

        public MatchItem(UserInfo r2, UserInfo r3, Boolean r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public MatchItem(UserInfo r2, UserInfo r3, Boolean r4, ByteString r5) {
            super(ADAPTER, r5);
            this.match_user = r2;
            this.be_matched_user = r3;
            this.used_package = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof MatchItem) == true) goto L8;
            return false;
        L8:
            MatchItem r6 = (MatchItem) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.match_user, r6.match_user) == false) goto L17;
            if (Internal.equals(this.be_matched_user, r6.be_matched_user) == false) goto L17;
            if (Internal.equals(this.used_package, r6.used_package) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            UserInfo r2 = this.match_user;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            UserInfo r6 = this.be_matched_user;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Boolean r9 = this.used_package;
            if (r9 == null) goto L15;
            r3 = r9.hashCode();
        L15:
            int r10 = r8 + r3;
            this.hashCode = r10;
            return r10;
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L17:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.match_user = this.match_user;
            r0.be_matched_user = this.be_matched_user;
            r0.used_package = this.used_package.booleanValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetMatchHistoryResponse> r0 = ProtoAdapter.newMessageAdapter(GetMatchHistoryResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMatchHistoryResponse(Result r2, List<MatchItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMatchHistoryResponse(Result r2, List<MatchItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.history = Internal.immutableCopyOf("history", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMatchHistoryResponse) == true) goto L8;
        return false;
    L8:
        GetMatchHistoryResponse r6 = (GetMatchHistoryResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.history.equals(r6.history) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.history.hashCode();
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
        r0.history = Internal.copyOf(this.history);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
