package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FeedbackReq extends AndroidMessage<FeedbackReq, Builder> {
    public static final ProtoAdapter<FeedbackReq> ADAPTER = null;
    public static final Parcelable.Creator<FeedbackReq> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String act_id;

    @WireField(adapter = "net.ihago.channel.srv.callact.FeedbackInfo#ADAPTER", tag = 2)
    public final FeedbackInfo info;

    public static final class Builder extends Message.Builder<FeedbackReq, Builder> {
        public String act_id;
        public FeedbackInfo info;

        public Builder() {
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FeedbackReq build() {
            return new FeedbackReq(this.act_id, this.info, super.buildUnknownFields());
        }

        public Builder info(FeedbackInfo r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FeedbackReq> r0 = ProtoAdapter.newMessageAdapter(FeedbackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FeedbackReq(String r2, FeedbackInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FeedbackReq(String r2, FeedbackInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.act_id = r2;
        this.info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FeedbackReq) == true) goto L8;
        return false;
    L8:
        FeedbackReq r6 = (FeedbackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L15;
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.act_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        FeedbackInfo r6 = this.info;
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
        r0.act_id = this.act_id;
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
