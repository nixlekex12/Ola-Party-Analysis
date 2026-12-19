package net.ihago.money.api.floatingwindow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CloseNotify extends AndroidMessage<CloseNotify, Builder> {
    public static final ProtoAdapter<CloseNotify> ADAPTER = null;
    public static final Parcelable.Creator<CloseNotify> CREATOR = null;
    public static final String DEFAULT_FROM_SNAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String from_sname;

    public static final class Builder extends Message.Builder<CloseNotify, Builder> {
        public String from_sname;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CloseNotify build() {
            return new CloseNotify(this.from_sname, super.buildUnknownFields());
        }

        public Builder from_sname(String r1) {
            this.from_sname = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CloseNotify> r0 = ProtoAdapter.newMessageAdapter(CloseNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CloseNotify(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public CloseNotify(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.from_sname = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CloseNotify) == true) goto L8;
        return false;
    L8:
        CloseNotify r6 = (CloseNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.from_sname, r6.from_sname) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.from_sname;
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
        r0.from_sname = this.from_sname;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
