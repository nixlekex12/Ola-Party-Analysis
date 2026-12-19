package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FeedbackInfo extends AndroidMessage<FeedbackInfo, Builder> {
    public static final ProtoAdapter<FeedbackInfo> ADAPTER = null;
    public static final Parcelable.Creator<FeedbackInfo> CREATOR = null;
    public static final String DEFAULT_APPRAISE_ID = "";
    public static final String DEFAULT_CONTENT = "";
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String appraise_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer source;

    public static final class Builder extends Message.Builder<FeedbackInfo, Builder> {
        public String appraise_id;
        public String content;
        public int source;

        public Builder() {
        }

        public Builder appraise_id(String r1) {
            this.appraise_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FeedbackInfo build() {
            return new FeedbackInfo(Integer.valueOf(this.source), this.appraise_id, this.content, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FeedbackInfo> r0 = ProtoAdapter.newMessageAdapter(FeedbackInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE = 0;
    }

    public FeedbackInfo(Integer r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FeedbackInfo(Integer r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.source = r2;
        this.appraise_id = r3;
        this.content = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FeedbackInfo) == true) goto L8;
        return false;
    L8:
        FeedbackInfo r6 = (FeedbackInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L17;
        if (Internal.equals(this.appraise_id, r6.appraise_id) == false) goto L17;
        if (Internal.equals(this.content, r6.content) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.appraise_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.content;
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
        r0.source = this.source.intValue();
        r0.appraise_id = this.appraise_id;
        r0.content = this.content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
