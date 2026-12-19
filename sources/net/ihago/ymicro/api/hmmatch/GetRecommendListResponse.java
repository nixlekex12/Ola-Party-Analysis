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
public final class GetRecommendListResponse extends AndroidMessage<GetRecommendListResponse, Builder> {
    public static final ProtoAdapter<GetRecommendListResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendListResponse> CREATOR = null;
    public static final Integer DEFAULT_ABOUT_TO_EXPIRE_TIMES = null;
    public static final Boolean DEFAULT_HAS_AUTH = null;
    public static final Integer DEFAULT_REMAINING_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer about_to_expire_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean has_auth;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.RecommendListItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RecommendListItem> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer remaining_times;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRecommendListResponse, Builder> {
        public int about_to_expire_times;
        public boolean has_auth;
        public List<RecommendListItem> list;
        public int remaining_times;
        public Result result;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        public Builder about_to_expire_times(Integer r1) {
            this.about_to_expire_times = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendListResponse build() {
            return new GetRecommendListResponse(this.result, this.list, Integer.valueOf(this.remaining_times), Integer.valueOf(this.about_to_expire_times), Boolean.valueOf(this.has_auth), super.buildUnknownFields());
        }

        public Builder has_auth(Boolean r1) {
            this.has_auth = r1.booleanValue();
            return this;
        }

        public Builder list(List<RecommendListItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder remaining_times(Integer r1) {
            this.remaining_times = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendListResponse> r0 = ProtoAdapter.newMessageAdapter(GetRecommendListResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAINING_TIMES = 0;
        DEFAULT_ABOUT_TO_EXPIRE_TIMES = 0;
        DEFAULT_HAS_AUTH = Boolean.FALSE;
    }

    public GetRecommendListResponse(Result r8, List<RecommendListItem> r9, Integer r10, Integer r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetRecommendListResponse(Result r2, List<RecommendListItem> r3, Integer r4, Integer r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.remaining_times = r4;
        this.about_to_expire_times = r5;
        this.has_auth = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendListResponse) == true) goto L8;
        return false;
    L8:
        GetRecommendListResponse r6 = (GetRecommendListResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.list.equals(r6.list) == false) goto L21;
        if (Internal.equals(this.remaining_times, r6.remaining_times) == false) goto L21;
        if (Internal.equals(this.about_to_expire_times, r6.about_to_expire_times) == false) goto L21;
        if (Internal.equals(this.has_auth, r6.has_auth) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.list.hashCode()) * 37;
        Integer r6 = this.remaining_times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.about_to_expire_times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.has_auth;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.list = Internal.copyOf(this.list);
        r0.remaining_times = this.remaining_times.intValue();
        r0.about_to_expire_times = this.about_to_expire_times.intValue();
        r0.has_auth = this.has_auth.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
