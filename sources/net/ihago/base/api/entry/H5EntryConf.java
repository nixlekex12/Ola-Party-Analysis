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
public final class H5EntryConf extends AndroidMessage<H5EntryConf, Builder> {
    public static final ProtoAdapter<H5EntryConf> ADAPTER = null;
    public static final Parcelable.Creator<H5EntryConf> CREATOR = null;
    public static final Integer DEFAULT_T = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.entry.H5Entry#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<H5Entry> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer t;

    public static final class Builder extends Message.Builder<H5EntryConf, Builder> {
        public List<H5Entry> list;
        public int t;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public H5EntryConf build() {
            return new H5EntryConf(Integer.valueOf(this.t), this.list, super.buildUnknownFields());
        }

        public Builder list(List<H5Entry> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder t(Integer r1) {
            this.t = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<H5EntryConf> r0 = ProtoAdapter.newMessageAdapter(H5EntryConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_T = 0;
    }

    public H5EntryConf(Integer r2, List<H5Entry> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public H5EntryConf(Integer r2, List<H5Entry> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.t = r2;
        this.list = Internal.immutableCopyOf("list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof H5EntryConf) == true) goto L8;
        return false;
    L8:
        H5EntryConf r6 = (H5EntryConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.t, r6.t) == false) goto L15;
        if (this.list.equals(r6.list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.t;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.list.hashCode();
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
        r0.t = this.t.intValue();
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
