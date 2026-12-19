package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinReq extends AndroidMessage<JoinReq, Builder> {
    public static final ProtoAdapter<JoinReq> ADAPTER = null;
    public static final Parcelable.Creator<JoinReq> CREATOR = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Integer DEFAULT_TEAM_FLAG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_flag;

    public static final class Builder extends Message.Builder<JoinReq, Builder> {
        public String pk_id;
        public int team_flag;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinReq build() {
            return new JoinReq(this.pk_id, Integer.valueOf(this.team_flag), super.buildUnknownFields());
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder team_flag(Integer r1) {
            this.team_flag = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<JoinReq> r0 = ProtoAdapter.newMessageAdapter(JoinReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_FLAG = 0;
    }

    public JoinReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public JoinReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pk_id = r2;
        this.team_flag = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinReq) == true) goto L8;
        return false;
    L8:
        JoinReq r6 = (JoinReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L15;
        if (Internal.equals(this.team_flag, r6.team_flag) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_flag;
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
        r0.pk_id = this.pk_id;
        r0.team_flag = this.team_flag.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
