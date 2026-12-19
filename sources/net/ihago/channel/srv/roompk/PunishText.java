package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishText extends AndroidMessage<PunishText, Builder> {
    public static final ProtoAdapter<PunishText> ADAPTER = null;
    public static final Parcelable.Creator<PunishText> CREATOR = null;
    public static final String DEFAULT_PUNISH_ID = "";
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String punish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String text;

    public static final class Builder extends Message.Builder<PunishText, Builder> {
        public String punish_id;
        public String text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishText build() {
            return new PunishText(this.punish_id, this.text, super.buildUnknownFields());
        }

        public Builder punish_id(String r1) {
            this.punish_id = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PunishText> r0 = ProtoAdapter.newMessageAdapter(PunishText.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PunishText(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PunishText(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.punish_id = r2;
        this.text = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishText) == true) goto L8;
        return false;
    L8:
        PunishText r6 = (PunishText) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L15;
        if (Internal.equals(this.text, r6.text) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.punish_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.text;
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
        r0.punish_id = this.punish_id;
        r0.text = this.text;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
