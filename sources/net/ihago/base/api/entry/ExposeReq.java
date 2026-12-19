package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExposeReq extends AndroidMessage<ExposeReq, Builder> {
    public static final ProtoAdapter<ExposeReq> ADAPTER = null;
    public static final Parcelable.Creator<ExposeReq> CREATOR = null;
    public static final String DEFAULT_SEQ = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.entry.ExposeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ExposeItem> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String seq;

    public static final class Builder extends Message.Builder<ExposeReq, Builder> {
        public List<ExposeItem> list;
        public String seq;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExposeReq build() {
            return new ExposeReq(this.list, this.seq, super.buildUnknownFields());
        }

        public Builder list(List<ExposeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ExposeReq> r0 = ProtoAdapter.newMessageAdapter(ExposeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ExposeReq(List<ExposeItem> r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ExposeReq(List<ExposeItem> r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.list = Internal.immutableCopyOf("list", r2);
        this.seq = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExposeReq) == true) goto L8;
        return false;
    L8:
        ExposeReq r6 = (ExposeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.list.equals(r6.list) == false) goto L15;
        if (Internal.equals(this.seq, r6.seq) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.list.hashCode()) * 37;
        String r2 = this.seq;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.list = Internal.copyOf(this.list);
        r0.seq = this.seq;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
