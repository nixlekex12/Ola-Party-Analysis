package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class IMReplyInfo extends AndroidMessage<IMReplyInfo, Builder> {
    public static final ProtoAdapter<IMReplyInfo> ADAPTER = null;
    public static final Parcelable.Creator<IMReplyInfo> CREATOR = null;
    public static final String DEFAULT_REFERENCE_SUMMARY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reference_summary;

    @WireField(adapter = "biz.ReplyReference#ADAPTER", tag = 1)
    public final ReplyReference reply_to;

    @WireField(adapter = "biz.ReplyReference#ADAPTER", tag = 2)
    public final ReplyReference root_reply_to;

    public static final class Builder extends Message.Builder<IMReplyInfo, Builder> {
        public String reference_summary;
        public ReplyReference reply_to;
        public ReplyReference root_reply_to;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public IMReplyInfo build() {
            return new IMReplyInfo(this.reply_to, this.root_reply_to, this.reference_summary, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder reference_summary(String r1) {
            this.reference_summary = r1;
            return this;
        }

        public Builder reply_to(ReplyReference r1) {
            this.reply_to = r1;
            return this;
        }

        public Builder root_reply_to(ReplyReference r1) {
            this.root_reply_to = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IMReplyInfo> r0 = ProtoAdapter.newMessageAdapter(IMReplyInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public IMReplyInfo(ReplyReference r2, ReplyReference r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public IMReplyInfo(ReplyReference r2, ReplyReference r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.reply_to = r2;
        this.root_reply_to = r3;
        this.reference_summary = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMReplyInfo) == true) goto L8;
        return false;
    L8:
        IMReplyInfo r6 = (IMReplyInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.reply_to, r6.reply_to) == false) goto L17;
        if (Internal.equals(this.root_reply_to, r6.root_reply_to) == false) goto L17;
        if (Internal.equals(this.reference_summary, r6.reference_summary) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        ReplyReference r2 = this.reply_to;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ReplyReference r6 = this.root_reply_to;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reference_summary;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.reply_to = this.reply_to;
        r0.root_reply_to = this.root_reply_to;
        r0.reference_summary = this.reference_summary;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
