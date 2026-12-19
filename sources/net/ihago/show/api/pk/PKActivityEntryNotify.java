package net.ihago.show.api.pk;

import android.os.Parcelable;
import biz.ActivityEntry;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PKActivityEntryNotify extends AndroidMessage<PKActivityEntryNotify, Builder> {
    public static final ProtoAdapter<PKActivityEntryNotify> ADAPTER = null;
    public static final Parcelable.Creator<PKActivityEntryNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ActivityEntry#ADAPTER", tag = 1)
    public final ActivityEntry activity_entry;

    public static final class Builder extends Message.Builder<PKActivityEntryNotify, Builder> {
        public ActivityEntry activity_entry;

        public Builder() {
        }

        public Builder activity_entry(ActivityEntry r1) {
            this.activity_entry = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PKActivityEntryNotify build() {
            return new PKActivityEntryNotify(this.activity_entry, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<PKActivityEntryNotify> r0 = ProtoAdapter.newMessageAdapter(PKActivityEntryNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PKActivityEntryNotify(ActivityEntry r2) {
        this(r2, ByteString.EMPTY);
    }

    public PKActivityEntryNotify(ActivityEntry r2, ByteString r3) {
        super(ADAPTER, r3);
        this.activity_entry = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PKActivityEntryNotify) == true) goto L8;
        return false;
    L8:
        PKActivityEntryNotify r6 = (PKActivityEntryNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.activity_entry, r6.activity_entry) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ActivityEntry r2 = this.activity_entry;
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
        r0.activity_entry = this.activity_entry;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
