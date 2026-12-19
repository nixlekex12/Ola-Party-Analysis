package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishNotify extends AndroidMessage<PunishNotify, Builder> {
    public static final ProtoAdapter<PunishNotify> ADAPTER = null;
    public static final Parcelable.Creator<PunishNotify> CREATOR = null;
    public static final String DEFAULT_CUSTOM_PUNISH_MSG = "";
    public static final String DEFAULT_PUNISH_ID = "";
    public static final Long DEFAULT_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String custom_punish_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String punish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> punish_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seconds;

    public static final class Builder extends Message.Builder<PunishNotify, Builder> {
        public String custom_punish_msg;
        public String punish_id;
        public Map<String, String> punish_text;
        public long seconds;

        public Builder() {
            this.punish_text = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishNotify build() {
            return new PunishNotify(this.punish_id, this.punish_text, Long.valueOf(this.seconds), this.custom_punish_msg, super.buildUnknownFields());
        }

        public Builder custom_punish_msg(String r1) {
            this.custom_punish_msg = r1;
            return this;
        }

        public Builder punish_id(String r1) {
            this.punish_id = r1;
            return this;
        }

        public Builder punish_text(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.punish_text = r1;
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PunishNotify> r0 = ProtoAdapter.newMessageAdapter(PunishNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SECONDS = 0L;
    }

    public PunishNotify(String r7, Map<String, String> r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PunishNotify(String r2, Map<String, String> r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.punish_id = r2;
        this.punish_text = Internal.immutableCopyOf("punish_text", r3);
        this.seconds = r4;
        this.custom_punish_msg = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishNotify) == true) goto L8;
        return false;
    L8:
        PunishNotify r6 = (PunishNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L19;
        if (this.punish_text.equals(r6.punish_text) == false) goto L19;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L19;
        if (Internal.equals(this.custom_punish_msg, r6.custom_punish_msg) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.punish_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.punish_text.hashCode()) * 37;
        Long r6 = this.seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.custom_punish_msg;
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
        r0.punish_id = this.punish_id;
        r0.punish_text = Internal.copyOf(this.punish_text);
        r0.seconds = this.seconds.longValue();
        r0.custom_punish_msg = this.custom_punish_msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
