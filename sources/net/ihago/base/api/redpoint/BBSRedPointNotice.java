package net.ihago.base.api.redpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BBSRedPointNotice extends AndroidMessage<BBSRedPointNotice, Builder> {
    public static final ProtoAdapter<BBSRedPointNotice> ADAPTER = null;
    public static final Parcelable.Creator<BBSRedPointNotice> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.base.api.redpoint.BBSPostNotice#ADAPTER", tag = 3)
    public final BBSPostNotice post_notice;

    @WireField(adapter = "net.ihago.base.api.redpoint.BBSReplyNotice#ADAPTER", tag = 4)
    public final BBSReplyNotice reply_notice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<BBSRedPointNotice, Builder> {
        public Header header;
        public BBSPostNotice post_notice;
        public BBSReplyNotice reply_notice;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BBSRedPointNotice build() {
            return new BBSRedPointNotice(this.header, Integer.valueOf(this.uri), this.post_notice, this.reply_notice, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder post_notice(BBSPostNotice r1) {
            this.post_notice = r1;
            return this;
        }

        public Builder reply_notice(BBSReplyNotice r1) {
            this.reply_notice = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BBSRedPointNotice> r0 = ProtoAdapter.newMessageAdapter(BBSRedPointNotice.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public BBSRedPointNotice(Header r7, Integer r8, BBSPostNotice r9, BBSReplyNotice r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BBSRedPointNotice(Header r2, Integer r3, BBSPostNotice r4, BBSReplyNotice r5, ByteString r6) {
        super(ADAPTER, r6);
        this.header = r2;
        this.uri = r3;
        this.post_notice = r4;
        this.reply_notice = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BBSRedPointNotice) == true) goto L8;
        return false;
    L8:
        BBSRedPointNotice r6 = (BBSRedPointNotice) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(this.post_notice, r6.post_notice) == false) goto L19;
        if (Internal.equals(this.reply_notice, r6.reply_notice) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BBSPostNotice r9 = this.post_notice;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BBSReplyNotice r12 = this.reply_notice;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.post_notice = this.post_notice;
        r0.reply_notice = this.reply_notice;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
