package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VoteUpdateNotify extends AndroidMessage<VoteUpdateNotify, Builder> {
    public static final ProtoAdapter<VoteUpdateNotify> ADAPTER = null;
    public static final Parcelable.Creator<VoteUpdateNotify> CREATOR = null;
    public static final EUri DEFAULT_URI = null;
    public static final Long DEFAULT_VOTE_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.vote.OptionStatItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<OptionStatItem> update_info;

    @WireField(adapter = "net.ihago.money.api.vote.EUri#ADAPTER", tag = 2)
    public final EUri uri;

    @WireField(adapter = "net.ihago.money.api.vote.VoteItem#ADAPTER", tag = 4)
    public final VoteItem vote_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long vote_num;

    public static final class Builder extends Message.Builder<VoteUpdateNotify, Builder> {
        private int _uri_value;
        public Header header;
        public List<OptionStatItem> update_info;
        public EUri uri;
        public VoteItem vote_info;
        public long vote_num;

        public Builder() {
            this.update_info = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VoteUpdateNotify build() {
            return new VoteUpdateNotify(this.header, this.uri, this._uri_value, this.update_info, this.vote_info, Long.valueOf(this.vote_num), super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder update_info(List<OptionStatItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.update_info = r1;
            return this;
        }

        public Builder uri(EUri r2) {
            this.uri = r2;
            if (r2 == EUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder vote_info(VoteItem r1) {
            this.vote_info = r1;
            return this;
        }

        public Builder vote_num(Long r3) {
            this.vote_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<VoteUpdateNotify> r0 = ProtoAdapter.newMessageAdapter(VoteUpdateNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = EUri.URI_NONE;
        DEFAULT_VOTE_NUM = 0L;
    }

    public VoteUpdateNotify(Header r9, EUri r10, int r11, List<OptionStatItem> r12, VoteItem r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public VoteUpdateNotify(Header r2, EUri r3, int r4, List<OptionStatItem> r5, VoteItem r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.update_info = Internal.immutableCopyOf("update_info", r5);
        this.vote_info = r6;
        this.vote_num = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VoteUpdateNotify) == true) goto L8;
        return false;
    L8:
        VoteUpdateNotify r6 = (VoteUpdateNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (this.update_info.equals(r6.update_info) == false) goto L23;
        if (Internal.equals(this.vote_info, r6.vote_info) == false) goto L23;
        if (Internal.equals(this.vote_num, r6.vote_num) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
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
        EUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this._uri_value) * 37) + this.update_info.hashCode()) * 37;
        VoteItem r9 = this.vote_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.vote_num;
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.update_info = Internal.copyOf(this.update_info);
        r0.vote_info = this.vote_info;
        r0.vote_num = this.vote_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
