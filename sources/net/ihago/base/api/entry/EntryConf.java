package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class EntryConf extends AndroidMessage<EntryConf, Builder> {
    public static final ProtoAdapter<EntryConf> ADAPTER = null;
    public static final Parcelable.Creator<EntryConf> CREATOR = null;
    public static final Integer DEFAULT_T = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.entry.IconEntry#ADAPTER", tag = 3)
    public final IconEntry icon_entry;

    @WireField(adapter = "net.ihago.base.api.entry.Popup#ADAPTER", tag = 2)
    public final Popup popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer t;

    public static final class Builder extends Message.Builder<EntryConf, Builder> {
        public IconEntry icon_entry;
        public Popup popup;
        public int t;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntryConf build() {
            return new EntryConf(Integer.valueOf(this.t), this.popup, this.icon_entry, super.buildUnknownFields());
        }

        public Builder icon_entry(IconEntry r1) {
            this.icon_entry = r1;
            return this;
        }

        public Builder popup(Popup r1) {
            this.popup = r1;
            return this;
        }

        public Builder t(Integer r1) {
            this.t = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EntryConf> r0 = ProtoAdapter.newMessageAdapter(EntryConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_T = 0;
    }

    public EntryConf(Integer r2, Popup r3, IconEntry r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public EntryConf(Integer r2, Popup r3, IconEntry r4, ByteString r5) {
        super(ADAPTER, r5);
        this.t = r2;
        this.popup = r3;
        this.icon_entry = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntryConf) == true) goto L8;
        return false;
    L8:
        EntryConf r6 = (EntryConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.t, r6.t) == false) goto L17;
        if (Internal.equals(this.popup, r6.popup) == false) goto L17;
        if (Internal.equals(this.icon_entry, r6.icon_entry) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.t;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Popup r6 = this.popup;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        IconEntry r9 = this.icon_entry;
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
        r0.t = this.t.intValue();
        r0.popup = this.popup;
        r0.icon_entry = this.icon_entry;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
