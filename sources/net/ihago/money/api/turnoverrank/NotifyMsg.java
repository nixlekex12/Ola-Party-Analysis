package net.ihago.money.api.turnoverrank;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyMsg extends AndroidMessage<NotifyMsg, Builder> {
    public static final ProtoAdapter<NotifyMsg> ADAPTER = null;
    public static final Parcelable.Creator<NotifyMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.turnoverrank.GetShineScore#ADAPTER", tag = 10)
    public final GetShineScore get_score;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<NotifyMsg, Builder> {
        public GetShineScore get_score;
        public Header header;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyMsg build() {
            return new NotifyMsg(this.header, Integer.valueOf(this.uri), this.get_score, super.buildUnknownFields());
        }

        public Builder get_score(GetShineScore r1) {
            this.get_score = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyMsg> r0 = ProtoAdapter.newMessageAdapter(NotifyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public NotifyMsg(Header r2, Integer r3, GetShineScore r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyMsg(Header r2, Integer r3, GetShineScore r4, ByteString r5) {
        super(ADAPTER, r5);
        this.header = r2;
        this.uri = r3;
        this.get_score = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyMsg) == true) goto L8;
        return false;
    L8:
        NotifyMsg r6 = (NotifyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L17;
        if (Internal.equals(this.uri, r6.uri) == false) goto L17;
        if (Internal.equals(this.get_score, r6.get_score) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        GetShineScore r9 = this.get_score;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.get_score = this.get_score;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
