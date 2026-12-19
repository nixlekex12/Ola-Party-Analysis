package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddCpMicwaveReq extends AndroidMessage<AddCpMicwaveReq, Builder> {
    public static final ProtoAdapter<AddCpMicwaveReq> ADAPTER = null;
    public static final Parcelable.Creator<AddCpMicwaveReq> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_SEQ_ID = "";
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<AddCpMicwaveReq, Builder> {
        public long amount;
        public long id;
        public String seq_id;
        public String source;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddCpMicwaveReq build() {
            return new AddCpMicwaveReq(this.seq_id, this.source, Long.valueOf(this.id), Long.valueOf(this.amount), this.uids, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddCpMicwaveReq> r0 = ProtoAdapter.newMessageAdapter(AddCpMicwaveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_AMOUNT = 0L;
    }

    public AddCpMicwaveReq(String r8, String r9, Long r10, Long r11, List<Long> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AddCpMicwaveReq(String r2, String r3, Long r4, Long r5, List<Long> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.seq_id = r2;
        this.source = r3;
        this.id = r4;
        this.amount = r5;
        this.uids = Internal.immutableCopyOf("uids", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddCpMicwaveReq) == true) goto L8;
        return false;
    L8:
        AddCpMicwaveReq r6 = (AddCpMicwaveReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L21;
        if (Internal.equals(this.source, r6.source) == false) goto L21;
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.amount, r6.amount) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.source;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.amount;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.uids.hashCode();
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
        r0.seq_id = this.seq_id;
        r0.source = this.source;
        r0.id = this.id.longValue();
        r0.amount = this.amount.longValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
