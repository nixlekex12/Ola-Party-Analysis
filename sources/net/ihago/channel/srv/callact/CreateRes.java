package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateRes extends AndroidMessage<CreateRes, Builder> {
    public static final ProtoAdapter<CreateRes> ADAPTER = null;
    public static final Parcelable.Creator<CreateRes> CREATOR = null;
    public static final String DEFAULT_AWARD_ERROR_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 10)
    public final ActInfo act_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String award_error_reason;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<CreateRes, Builder> {
        public ActInfo act_info;
        public String award_error_reason;
        public Result result;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        public Builder award_error_reason(String r1) {
            this.award_error_reason = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateRes build() {
            return new CreateRes(this.result, this.act_info, this.award_error_reason, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateRes> r0 = ProtoAdapter.newMessageAdapter(CreateRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CreateRes(Result r2, ActInfo r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CreateRes(Result r2, ActInfo r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.act_info = r3;
        this.award_error_reason = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateRes) == true) goto L8;
        return false;
    L8:
        CreateRes r6 = (CreateRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L17;
        if (Internal.equals(this.award_error_reason, r6.award_error_reason) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActInfo r6 = this.act_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.award_error_reason;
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
        r0.result = this.result;
        r0.act_info = this.act_info;
        r0.award_error_reason = this.award_error_reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
