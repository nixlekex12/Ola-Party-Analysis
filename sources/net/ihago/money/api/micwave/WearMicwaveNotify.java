package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WearMicwaveNotify extends AndroidMessage<WearMicwaveNotify, Builder> {
    public static final ProtoAdapter<WearMicwaveNotify> ADAPTER = null;
    public static final Parcelable.Creator<WearMicwaveNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Long> info;

    public static final class Builder extends Message.Builder<WearMicwaveNotify, Builder> {
        public Map<Long, Long> info;

        public Builder() {
            this.info = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WearMicwaveNotify build() {
            return new WearMicwaveNotify(this.info, super.buildUnknownFields());
        }

        public Builder info(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WearMicwaveNotify> r0 = ProtoAdapter.newMessageAdapter(WearMicwaveNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public WearMicwaveNotify(Map<Long, Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public WearMicwaveNotify(Map<Long, Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.info = Internal.immutableCopyOf("info", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WearMicwaveNotify) == true) goto L8;
        return false;
    L8:
        WearMicwaveNotify r6 = (WearMicwaveNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.info.equals(r6.info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.info.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.info = Internal.copyOf(this.info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
