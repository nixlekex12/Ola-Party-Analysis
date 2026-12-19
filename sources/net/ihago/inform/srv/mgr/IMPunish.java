package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IMPunish extends AndroidMessage<IMPunish, Builder> {
    public static final ProtoAdapter<IMPunish> ADAPTER = null;
    public static final Parcelable.Creator<IMPunish> CREATOR = null;
    public static final String DEFAULT_AUDIO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String audio;

    public static final class Builder extends Message.Builder<IMPunish, Builder> {
        public String audio;

        public Builder() {
        }

        public Builder audio(String r1) {
            this.audio = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IMPunish build() {
            return new IMPunish(this.audio, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<IMPunish> r0 = ProtoAdapter.newMessageAdapter(IMPunish.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public IMPunish(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public IMPunish(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.audio = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMPunish) == true) goto L8;
        return false;
    L8:
        IMPunish r6 = (IMPunish) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.audio, r6.audio) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.audio;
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
        r0.audio = this.audio;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
