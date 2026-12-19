package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartPkReq extends AndroidMessage<StartPkReq, Builder> {
    public static final ProtoAdapter<StartPkReq> ADAPTER = null;
    public static final Parcelable.Creator<StartPkReq> CREATOR = null;
    public static final String DEFAULT_CUSTOM_PUNISH_TEXT = "";
    public static final Long DEFAULT_PK_SECONDS = null;
    public static final Boolean DEFAULT_PLAY_AGAIN = null;
    public static final String DEFAULT_PUNISH_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String custom_punish_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long pk_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean play_again;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String punish_id;

    public static final class Builder extends Message.Builder<StartPkReq, Builder> {
        public String custom_punish_text;
        public long pk_seconds;
        public boolean play_again;
        public String punish_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartPkReq build() {
            return new StartPkReq(this.punish_id, this.custom_punish_text, Long.valueOf(this.pk_seconds), Boolean.valueOf(this.play_again), super.buildUnknownFields());
        }

        public Builder custom_punish_text(String r1) {
            this.custom_punish_text = r1;
            return this;
        }

        public Builder pk_seconds(Long r3) {
            this.pk_seconds = r3.longValue();
            return this;
        }

        public Builder play_again(Boolean r1) {
            this.play_again = r1.booleanValue();
            return this;
        }

        public Builder punish_id(String r1) {
            this.punish_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StartPkReq> r0 = ProtoAdapter.newMessageAdapter(StartPkReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PK_SECONDS = 0L;
        DEFAULT_PLAY_AGAIN = Boolean.FALSE;
    }

    public StartPkReq(String r7, String r8, Long r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public StartPkReq(String r2, String r3, Long r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.punish_id = r2;
        this.custom_punish_text = r3;
        this.pk_seconds = r4;
        this.play_again = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartPkReq) == true) goto L8;
        return false;
    L8:
        StartPkReq r6 = (StartPkReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.punish_id, r6.punish_id) == false) goto L19;
        if (Internal.equals(this.custom_punish_text, r6.custom_punish_text) == false) goto L19;
        if (Internal.equals(this.pk_seconds, r6.pk_seconds) == false) goto L19;
        if (Internal.equals(this.play_again, r6.play_again) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.punish_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.custom_punish_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.pk_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.play_again;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.custom_punish_text = this.custom_punish_text;
        r0.pk_seconds = this.pk_seconds.longValue();
        r0.play_again = this.play_again.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
