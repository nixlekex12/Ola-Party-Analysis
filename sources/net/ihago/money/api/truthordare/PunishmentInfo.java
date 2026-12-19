package net.ihago.money.api.truthordare;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishmentInfo extends AndroidMessage<PunishmentInfo, Builder> {
    public static final ProtoAdapter<PunishmentInfo> ADAPTER = null;
    public static final Parcelable.Creator<PunishmentInfo> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final Integer DEFAULT_TP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tp;

    public static final class Builder extends Message.Builder<PunishmentInfo, Builder> {
        public String content;
        public int tp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishmentInfo build() {
            return new PunishmentInfo(Integer.valueOf(this.tp), this.content, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder tp(Integer r1) {
            this.tp = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PunishmentInfo> r0 = ProtoAdapter.newMessageAdapter(PunishmentInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TP = 0;
    }

    public PunishmentInfo(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PunishmentInfo(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tp = r2;
        this.content = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishmentInfo) == true) goto L8;
        return false;
    L8:
        PunishmentInfo r6 = (PunishmentInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tp, r6.tp) == false) goto L15;
        if (Internal.equals(this.content, r6.content) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tp;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tp = this.tp.intValue();
        r0.content = this.content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
