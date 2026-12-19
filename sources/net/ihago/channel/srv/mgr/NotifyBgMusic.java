package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyBgMusic extends AndroidMessage<NotifyBgMusic, Builder> {
    public static final ProtoAdapter<NotifyBgMusic> ADAPTER = null;
    public static final Parcelable.Creator<NotifyBgMusic> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_MANUAL = null;
    public static final Long DEFAULT_OPER_UID = null;
    public static final Boolean DEFAULT_PLAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean manual;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long oper_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean play;

    public static final class Builder extends Message.Builder<NotifyBgMusic, Builder> {
        public String cid;
        public boolean manual;
        public long oper_uid;
        public boolean play;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyBgMusic build() {
            return new NotifyBgMusic(Long.valueOf(this.oper_uid), Boolean.valueOf(this.play), Boolean.valueOf(this.manual), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder manual(Boolean r1) {
            this.manual = r1.booleanValue();
            return this;
        }

        public Builder oper_uid(Long r3) {
            this.oper_uid = r3.longValue();
            return this;
        }

        public Builder play(Boolean r1) {
            this.play = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyBgMusic> r0 = ProtoAdapter.newMessageAdapter(NotifyBgMusic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPER_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_PLAY = r1;
        DEFAULT_MANUAL = r1;
    }

    public NotifyBgMusic(Long r7, Boolean r8, Boolean r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifyBgMusic(Long r2, Boolean r3, Boolean r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.oper_uid = r2;
        this.play = r3;
        this.manual = r4;
        this.cid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyBgMusic) == true) goto L8;
        return false;
    L8:
        NotifyBgMusic r6 = (NotifyBgMusic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.oper_uid, r6.oper_uid) == false) goto L19;
        if (Internal.equals(this.play, r6.play) == false) goto L19;
        if (Internal.equals(this.manual, r6.manual) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.oper_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.play;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.manual;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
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
        r0.oper_uid = this.oper_uid.longValue();
        r0.play = this.play.booleanValue();
        r0.manual = this.manual.booleanValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
